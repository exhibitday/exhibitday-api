package com.exhibitday;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Sends requests: adds the key, waits when asked to, and retries only what is safe to repeat. For the library's own use. */
public final class Transport {
    static final ObjectMapper JSON = new ObjectMapper()
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        .configure(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS, true);
    private static final Duration MAX_WAIT = Duration.ofSeconds(60);
    private static final Pattern ENCODED_NAME = Pattern.compile("filename\\*\\s*=\\s*UTF-8''([^;]+)", Pattern.CASE_INSENSITIVE);
    private static final Pattern PLAIN_NAME = Pattern.compile("filename\\s*=\\s*(?:\"((?:[^\"\\\\]|\\\\.)*)\"|([^;]+))", Pattern.CASE_INSENSITIVE);

    private final String key;
    private final String baseUrl;
    private final Duration timeout;
    private final int maxRetries;
    private final HttpClient http;

    Transport(ExhibitDayClient.Builder options) {
        String given = options.apiKey != null ? options.apiKey : System.getenv("EXHIBITDAY_API_KEY");
        if (given == null || given.isBlank()) {
            throw new ExhibitDayException("Set an API key, or the EXHIBITDAY_API_KEY environment variable.");
        }
        key = given.trim();
        baseUrl = options.baseUrl.replaceAll("/+$", "");
        timeout = options.timeout;
        maxRetries = options.maxRetries;
        http = options.httpClient != null ? options.httpClient
            : HttpClient.newBuilder().connectTimeout(options.timeout).followRedirects(HttpClient.Redirect.NEVER).build();
    }

    public static JavaType type(Class<?> record) { return JSON.constructType(record); }

    public static JavaType list(Class<?> item) { return JSON.getTypeFactory().constructCollectionType(List.class, item); }

    public static JavaType page(Class<?> item) { return JSON.getTypeFactory().constructParametricType(Page.class, item); }

    public <T> T send(Call call, JavaType type) {
        HttpResponse<byte[]> answer = exchange(call, "application/json");
        try {
            T result = JSON.readValue(answer.body(), type);
            if (result == null) throw new ExhibitDayException("The answer to " + call.method + " " + call.path + " is empty.");
            return result;
        } catch (IOException error) {
            throw new ExhibitDayException("The answer to " + call.method + " " + call.path + " could not be read.", error);
        }
    }

    public DownloadedFile download(Call call) {
        HttpResponse<byte[]> answer = exchange(call, "*/*");
        return new DownloadedFile(answer.body(), fileName(answer.headers().firstValue("Content-Disposition").orElse(null)),
            answer.headers().firstValue("Content-Type").orElse(null));
    }

    /** Reads page after page until the API says there are no more. */
    public static <T> Iterable<T> pages(Function<Map<String, Object>, Page<T>> read, Map<String, Object> query, int pageSize) {
        return () -> new Iterator<T>() {
            private Page<T> page;
            private Iterator<T> records;
            private int offset;

            @Override
            public boolean hasNext() {
                while (records == null || !records.hasNext()) {
                    if (page != null) {
                        if (!page.hasMore() || page.getListData().isEmpty()) return false;
                        offset += page.getListData().size();
                    }
                    Map<String, Object> values = new LinkedHashMap<>(query);
                    values.put("$limit", pageSize);
                    values.put("$offset", offset);
                    page = read.apply(values);
                    records = page.iterator();
                }
                return true;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                return records.next();
            }
        };
    }

    private HttpResponse<byte[]> exchange(Call call, String accept) {
        StringBuilder url = new StringBuilder(baseUrl).append(call.path);
        char mark = '?';
        for (Map.Entry<String, Object> value : call.query.entrySet()) {
            url.append(mark).append(encode(value.getKey())).append('=').append(encode(text(value.getValue())));
            mark = '&';
        }
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(url.toString())).timeout(timeout)
            .header("Authorization", "Bearer " + key).header("User-Agent", "exhibitday-java/" + Version.VALUE).header("Accept", accept);
        // The key is chosen once, so every retry of this call repeats the same request.
        if (call.retry == Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY) {
            request.header("Idempotency-Key", call.idempotencyKey == null || call.idempotencyKey.isEmpty() ? UUID.randomUUID().toString() : call.idempotencyKey);
        }
        BodyPublisher body = BodyPublishers.noBody();
        if (call.body != null) {
            request.header("Content-Type", "application/json");
            body = BodyPublishers.ofByteArray(json(call.body));
        } else if (call.form != null) {
            String boundary = "exhibitday-" + UUID.randomUUID();
            request.header("Content-Type", "multipart/form-data; boundary=" + boundary);
            body = BodyPublishers.ofByteArray(form(call.form, boundary));
        }
        request.method(call.method, body);
        HttpRequest ready = request.build();
        boolean repeatable = call.retry != Call.Retry.NOT_SAFE;

        for (int attempt = 0; ; attempt++) {
            HttpResponse<byte[]> response;
            try {
                response = send(ready);
            } catch (IOException error) {
                if (repeatable && attempt < maxRetries) {
                    pause(attempt, null);
                    continue;
                }
                throw new ExhibitDayConnectionException("No answer from ExhibitDay for " + call.method + " " + call.path + ".", error);
            }
            int status = response.statusCode();
            if (status >= 200 && status < 300) return response;
            Duration wait = retryAfter(response.headers().firstValue("Retry-After").orElse(null));
            ApiException.Details details = new ApiException.Details(status, new String(response.body(), StandardCharsets.UTF_8),
                response.headers().firstValue("X-Request-Id").orElse(null), wait);
            if (attempt >= maxRetries || !mayRetry(details, repeatable) || (wait != null && wait.compareTo(MAX_WAIT) > 0)) {
                throw details.toException();
            }
            pause(attempt, wait);
        }
    }

    /** The request's own time limit stops at the headers, so the whole exchange gets one too. */
    private HttpResponse<byte[]> send(HttpRequest request) throws IOException {
        CompletableFuture<HttpResponse<byte[]>> pending = http.sendAsync(request, BodyHandlers.ofByteArray());
        try {
            return pending.get(timeout.toMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException error) {
            pending.cancel(true);
            Thread.currentThread().interrupt();
            throw new ExhibitDayException("The call was interrupted.", error);
        } catch (TimeoutException error) {
            pending.cancel(true);
            throw new IOException("The answer did not arrive in time.", error);
        } catch (ExecutionException error) {
            if (error.getCause() instanceof IOException) throw (IOException) error.getCause();
            throw new ExhibitDayException("The request could not be sent.", error.getCause());
        }
    }

    private static boolean mayRetry(ApiException.Details details, boolean repeatable) {
        if (details.statusCode == 429) return true; // Refused before any work was done.
        if (!repeatable) return false;
        if (details.statusCode == 409) return "idempotency_key_in_use".equals(details.errorCode);
        return details.statusCode == 500 || details.statusCode == 502 || details.statusCode == 503 || details.statusCode == 504;
    }

    private static void pause(int attempt, Duration retryAfter) {
        double seconds = Math.min(8, 0.5 * Math.pow(2, attempt)) * (0.5 + ThreadLocalRandom.current().nextDouble() / 2);
        try {
            Thread.sleep((retryAfter == null ? 0 : retryAfter.toMillis()) + (long) (seconds * 1000));
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            throw new ExhibitDayException("The call was interrupted.", error);
        }
    }

    private static Duration retryAfter(String header) {
        try {
            return header == null ? null : Duration.ofSeconds(Math.max(0, Long.parseLong(header.trim())));
        } catch (NumberFormatException error) {
            return null;
        }
    }

    private static byte[] json(Object value) {
        try {
            return JSON.writeValueAsBytes(value);
        } catch (JsonProcessingException error) {
            throw new ExhibitDayException("A value could not be written as JSON.", error);
        }
    }

    /** How a value is written in a query string or a form. */
    private static String text(Object value) {
        if (value == null) return "";
        if (value instanceof BigDecimal) return ((BigDecimal) value).toPlainString();
        if (value instanceof Collection || value instanceof Map || value instanceof RequestValues) return new String(json(value), StandardCharsets.UTF_8);
        return value.toString();
    }

    private static String encode(String text) { return URLEncoder.encode(text, StandardCharsets.UTF_8).replace("+", "%20"); }

    private static byte[] form(Map<String, Object> values, String boundary) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        values.forEach((name, value) -> {
            boolean files = name.equals("file") && value instanceof Collection;
            for (Object item : files ? (Collection<?>) value : Collections.singletonList(value)) {
                FileUpload file = item instanceof FileUpload ? (FileUpload) item : null;
                String head = "--" + boundary + "\r\nContent-Disposition: form-data; name=" + quote(name)
                    + (file == null ? "" : "; filename=" + quote(file.getFileName()) + "\r\nContent-Type: application/octet-stream") + "\r\n\r\n";
                out.writeBytes(head.getBytes(StandardCharsets.UTF_8));
                out.writeBytes(file == null ? text(item).getBytes(StandardCharsets.UTF_8) : file.getContent());
                out.writeBytes("\r\n".getBytes(StandardCharsets.UTF_8));
            }
        });
        out.writeBytes(("--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
        return out.toByteArray();
    }

    private static String quote(String text) {
        return "\"" + text.replace("\"", "%22").replace("\r", "%0D").replace("\n", "%0A") + "\"";
    }

    private static String fileName(String header) {
        if (header == null) return null;
        String name = null;
        Matcher encoded = ENCODED_NAME.matcher(header);
        Matcher plain = PLAIN_NAME.matcher(header);
        if (encoded.find()) name = URLDecoder.decode(encoded.group(1).replace("+", "%2B"), StandardCharsets.UTF_8);
        else if (plain.find()) name = plain.group(1) != null ? plain.group(1).replaceAll("\\\\(.)", "$1") : plain.group(2);
        if (name == null) return null;
        name = name.trim().replaceAll("^.*[/\\\\]", "");
        return name.isEmpty() ? null : name;
    }
}
