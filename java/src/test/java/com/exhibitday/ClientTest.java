package com.exhibitday;

import com.exhibitday.models.Task;
import com.exhibitday.requests.AssetsUpdateRequest;
import com.exhibitday.requests.CostInput;
import com.exhibitday.requests.EventsAttachmentsUploadRequest;
import com.exhibitday.requests.EventsCreateRequest;
import com.exhibitday.requests.EventsDatesUpdateRequest;
import com.exhibitday.requests.EventsGiveawaysCreateRequest;
import com.exhibitday.requests.EventsGiveawaysUpdateRequest;
import com.exhibitday.requests.EventsListRequest;
import com.exhibitday.requests.EventsStaffListRequest;
import com.exhibitday.requests.TasksAttachmentsUploadRequest;
import com.exhibitday.requests.TasksCreateRequest;
import com.exhibitday.requests.TasksUpdateRequest;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;

/** A small test program with no test framework. Round trip on a test workspace: ClientTest live KEY_FILE BASE_URL */
public final class ClientTest {
    private static int failed;

    public static void main(String[] args) throws Exception {
        if (args.length > 0) {
            live(Files.readString(Path.of(args[1])), args[2]);
            System.exit(failed);
        }
        test("sends the key and reads a record", () -> {
            try (Server s = new Server(answer(200, "{\"id\":5,\"name\":\"Expo\",\"something_new\":1}"))) {
                var event = s.client().events().get(5);
                equal("Expo", event.getName());
                equal(true, event.getAdditionalProperties().containsKey("something_new"));
                equal("/v1/events/info?id=5", s.calls.get(0).url);
                equal("Bearer test-key", s.calls.get(0).authorization);
            }
        });
        test("needs a key", () -> thrown(ExhibitDayException.class, () -> ExhibitDayClient.create(" ")));
        test("left out and null are different", () -> {
            try (Server s = new Server(answer(200, "{}"))) {
                s.client().tasks().update(new TasksUpdateRequest().id(1).clear("due_date").name("Caf\u00e9"));
                equal("{\"id\":1,\"due_date\":null,\"name\":\"Caf\u00e9\"}", s.calls.get(0).body);
            }
        });
        test("required values are checked first", () -> {
            try (Server s = new Server()) {
                thrown(IllegalArgumentException.class, () -> s.client().events().create(new EventsCreateRequest().name("x")));
                equal(0, s.calls.size());
            }
        });
        test("dates, costs, lists and custom fields", () -> {
            try (Server s = new Server(answer(200, "{}"), answer(200, "{}"), answer(200, "{}"), answer(200, "{\"list_data\":[]}"))) {
                s.client().tasks().update(new TasksUpdateRequest().id(1).dueDate(LocalDate.of(2027, 5, 1)).contributorUserIds(List.of("a", "b")));
                equal("{\"id\":1,\"due_date\":\"2027-05-01\",\"contributor_user_ids\":[\"a\",\"b\"]}", s.calls.get(0).body);
                s.client().events().giveaways().update(new EventsGiveawaysUpdateRequest().id(1).cost(CostInput.of(new BigDecimal("12.5"))));
                equal("{\"id\":1,\"cost\":{\"amount\":12.5}}", s.calls.get(1).body);
                s.client().assets().update(new AssetsUpdateRequest().id(1).customField(77, "Blue"));
                equal("{\"id\":1,\"custom_77\":\"Blue\"}", s.calls.get(2).body);
                s.client().events().staff().list(new EventsStaffListRequest().filterByAttendeeUserIds(List.of("a", "b")).limit(2));
                equal(true, s.calls.get(3).url.endsWith("?filter_by_attendee_user_ids=%5B%22a%22%2C%22b%22%5D&%24limit=2"));
            }
        });
        test("reads every page and stops", () -> {
            try (Server s = new Server(answer(200, "{\"has_more\":true,\"list_data\":[{\"id\":1},{\"id\":2}]}"),
                answer(200, "{\"has_more\":false,\"list_data\":[{\"id\":3}]}"), answer(200, "{\"has_more\":true,\"list_data\":[]}"))) {
                List<Long> ids = new ArrayList<>();
                for (Task task : s.client().tasks().listAll()) ids.add(task.getId());
                equal(List.of(1L, 2L, 3L), ids);
                equal(true, s.calls.get(1).url.endsWith("?%24limit=100&%24offset=2"));
                for (Task task : s.client().tasks().listAll()) throw new AssertionError("There should be none.");
            }
        });
        test("a create repeats with the same key", () -> {
            try (Server s = new Server(answer(503, "{}"), answer(0, ""), answer(200, "{\"id\":9}"), answer(200, "{\"id\":9}"))) {
                equal(9L, s.client().tasks().create(new TasksCreateRequest().name("Carpet")).getId());
                equal(3, s.calls.size());
                equal(1L, s.calls.stream().map(c -> c.idempotencyKey).distinct().count());
                s.client().tasks().create(new TasksCreateRequest().name("Carpet"), "mine");
                equal("mine", s.calls.get(3).idempotencyKey);
            }
        });
        test("an unsafe change is never repeated after a failure", () -> {
            for (Answer answer : List.of(answer(500, "{}"), answer(0, ""))) {
                try (Server s = new Server(answer)) {
                    thrown(ExhibitDayException.class, () -> s.client().tasks().update(new TasksUpdateRequest().id(1)));
                    equal(1, s.calls.size());
                }
            }
        });
        test("a key in use is repeated, other conflicts are not", () -> {
            try (Server s = new Server(answer(409, "{\"error_code\":\"idempotency_key_in_use\"}"), answer(200, "{\"id\":9}"), answer(409, "{\"error_code\":\"record_changed\"}"))) {
                s.client().tasks().create(new TasksCreateRequest().name("Carpet"));
                var error = thrown(ApiException.Conflict.class, () -> s.client().events().dates().update(new EventsDatesUpdateRequest().eventId(1).dateTypeId(1)));
                equal("record_changed", error.getErrorCode());
                equal(3, s.calls.size());
            }
        });
        test("a rate limit waits as told", () -> {
            try (Server s = new Server(answer(429, "{}", "Retry-After", "1"), answer(200, "{}"), answer(429, "{}", "Retry-After", "3600"))) {
                long start = System.nanoTime();
                s.client().tasks().update(new TasksUpdateRequest().id(1));
                equal(true, System.nanoTime() - start >= 1_000_000_000L);
                equal(Duration.ofHours(1), thrown(ApiException.RateLimit.class, () -> s.client().tasks().get(1)).getRetryAfter());
                equal(3, s.calls.size());
            }
        });
        test("error details, and an answer that is not JSON", () -> {
            try (Server s = new Server(answer(404, "{\"message\":\"Task not found.\",\"error_code\":\"not_found\"}", "X-Request-Id", "abc"), answer(500, "<html>"), answer(200, "<html>"))) {
                ExhibitDayClient client = s.client(0, 60_000);
                equal("404 not_found: Task not found. (request abc)", thrown(ApiException.NotFound.class, () -> client.tasks().get(1)).getMessage());
                equal("<html>", thrown(ApiException.Server.class, () -> client.tasks().get(1)).getBody());
                thrown(ExhibitDayException.class, () -> client.tasks().get(1));
            }
        });
        test("a redirect is not followed", () -> {
            try (Server s = new Server(answer(302, "", "Location", "/elsewhere"))) {
                equal(302, thrown(ApiException.class, () -> s.client().tasks().get(1)).getStatusCode());
                equal(1, s.calls.size());
            }
        });
        test("a time limit", () -> {
            try (Server s = new Server(answer(-1, ""))) {
                thrown(ExhibitDayConnectionException.class, () -> s.client(0, 200).tasks().get(1));
            }
        });
        test("upload and download", () -> {
            try (Server s = new Server(answer(200, "{}"), answer(200, "%PDF", "Content-Disposition", "attachment; filename=\"x.pdf\"; filename*=UTF-8''..%2FCaf%C3%A9.pdf"))) {
                s.client().events().attachments().upload(new EventsAttachmentsUploadRequest().eventId(1).description("Floor plan").file(new FileUpload("Caf\u00e9 \"1\".pdf", "data".getBytes(StandardCharsets.UTF_8))));
                equal(true, s.calls.get(0).body.contains("name=\"file\"; filename=\"Caf\u00e9 %221%22.pdf\"") && s.calls.get(0).body.contains("Floor plan"));
                DownloadedFile file = s.client().events().attachments().download(1);
                equal("Caf\u00e9.pdf", file.getFileName());
                equal("%PDF", new String(file.getContent(), StandardCharsets.UTF_8));
            }
        });
        test("several files in one call", () -> {
            try (Server s = new Server(answer(200, "{\"list_data\":[]}"), answer(200, "{\"list_data\":[]}"))) {
                FileUpload one = new FileUpload("one.txt", new byte[] {1}), two = new FileUpload("two.txt", new byte[] {2});
                s.client().tasks().attachments().upload(new TasksAttachmentsUploadRequest().taskId(1).file(List.of(one, two)));
                equal(true, s.calls.get(0).body.contains("filename=\"one.txt\"") && s.calls.get(0).body.contains("filename=\"two.txt\""));
                s.client().tasks().attachments().upload(new TasksAttachmentsUploadRequest().taskId(1).file(one));
                equal(true, s.calls.get(1).body.contains("filename=\"one.txt\""));
            }
        });
        System.out.println(failed == 0 ? "All tests passed." : failed + " failed.");
        System.exit(failed);
    }

    private static void live(String key, String baseUrl) throws Exception {
        ExhibitDayClient client = ExhibitDayClient.builder().apiKey(key).baseUrl(baseUrl).build();
        var made = client.events().create(new EventsCreateRequest().name("SDK test (Java) Caf\u00e9").startDate(LocalDate.of(2027, 5, 10)).endDate("2027-05-12"));
        try {
            var task = client.tasks().create(new TasksCreateRequest().name("Order carpet").eventId(made.getId()).dueDate("2027-05-01"));
            client.tasks().update(new TasksUpdateRequest().id(task.getId()).clear("due_date"));
            test("clear a due date", () -> { String due = client.tasks().get(task.getId()).getDueDate(); equal(true, due == null || due.isEmpty()); });
            var gift = client.events().giveaways().create(new EventsGiveawaysCreateRequest().eventId(made.getId()).name("Pens").cost(new BigDecimal("12.5")));
            test("a cost", () -> equal(0, new BigDecimal("12.5").compareTo(client.events().giveaways().get(gift.getId()).getCost().getAmount())));
            byte[] content = "hello".getBytes(StandardCharsets.UTF_8);
            client.events().attachments().upload(new EventsAttachmentsUploadRequest().eventId(made.getId()).description("Plan").file(new FileUpload("Caf\u00e9 plan.txt", content)));
            test("a file round trip", () -> {
                var back = client.events().attachments().download(client.events().attachments().list(made.getId()).getListData().get(0).getId());
                equal("Caf\u00e9 plan.txt", back.getFileName());
                equal(true, Arrays.equals(content, back.getContent()));
            });
            test("two files in one call", () -> equal(2, client.tasks().attachments().upload(new TasksAttachmentsUploadRequest().taskId(task.getId())
                .file(List.of(new FileUpload("one.txt", new byte[] {49}), new FileUpload("two.txt", new byte[] {50})))).getListData().size()));
            test("every page", () -> {
                int read = 0;
                for (var event : client.events().listAll()) read++;
                equal(client.events().list(new EventsListRequest().limit(1)).getTotalRecords(), read);
            });
        } finally {
            client.events().delete(made.getId());
        }
        test("cleaned up", () -> thrown(ApiException.NotFound.class, () -> client.events().get(made.getId())));
    }

    private interface Body { void run() throws Exception; }

    private static void test(String name, Body body) {
        try {
            body.run();
            System.out.println("ok   " + name);
        } catch (Throwable error) {
            failed++;
            System.out.println("FAIL " + name + ": " + error);
            error.printStackTrace(System.out);
        }
    }

    private static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + ", got " + actual);
    }

    private static <T extends Throwable> T thrown(Class<T> type, Body body) {
        try {
            body.run();
        } catch (Throwable error) {
            if (type.isInstance(error)) return type.cast(error);
            throw new AssertionError("Expected " + type.getSimpleName() + ", got " + error, error);
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }

    private static Answer answer(int status, String body, String... headers) { return new Answer(status, body, headers); }

    /** Status 0 closes the connection and -1 never answers. */
    private static final class Answer {
        final int status;
        final String body;
        final String[] headers;
        Answer(int status, String body, String[] headers) { this.status = status; this.body = body; this.headers = headers; }
    }

    private static final class Seen { String url, body, authorization, idempotencyKey; }

    /** Answers each call with the next prepared answer and remembers what was asked. */
    private static final class Server implements AutoCloseable {
        final List<Seen> calls = new ArrayList<>();
        private final HttpServer http = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        private final java.util.concurrent.ExecutorService threads = Executors.newCachedThreadPool(r -> { Thread t = new Thread(r); t.setDaemon(true); return t; });
        private final List<Answer> answers;

        Server(Answer... answers) throws IOException {
            this.answers = new ArrayList<>(List.of(answers));
            http.setExecutor(threads);
            http.createContext("/", this::handle);
            http.start();
        }

        private void handle(HttpExchange exchange) throws IOException {
            Seen seen = new Seen();
            seen.url = exchange.getRequestURI().toString();
            seen.body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            seen.authorization = exchange.getRequestHeaders().getFirst("Authorization");
            seen.idempotencyKey = exchange.getRequestHeaders().getFirst("Idempotency-Key");
            Answer answer;
            synchronized (this) { calls.add(seen); answer = answers.remove(0); }
            if (answer.status == -1) return;
            if (answer.status == 0) { exchange.close(); return; }
            for (int i = 0; i < answer.headers.length; i += 2) exchange.getResponseHeaders().add(answer.headers[i], answer.headers[i + 1]);
            byte[] body = answer.body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(answer.status, body.length == 0 ? -1 : body.length);
            if (body.length > 0) exchange.getResponseBody().write(body);
            exchange.close();
        }

        ExhibitDayClient client() { return client(2, 60_000); }

        ExhibitDayClient client(int maxRetries, long timeout) {
            return ExhibitDayClient.builder().apiKey("test-key").baseUrl("http://127.0.0.1:" + http.getAddress().getPort()).maxRetries(maxRetries).timeout(Duration.ofMillis(timeout)).build();
        }

        @Override
        public void close() { http.stop(0); threads.shutdownNow(); }
    }
}
