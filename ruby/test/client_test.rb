# frozen_string_literal: true

# A small test program with no test framework.
#   ruby test/client_test.rb                          against a server on this computer
#   ruby test/client_test.rb live KEY_FILE BASE_URL   a round trip on a test workspace
require "socket"
require_relative "../lib/exhibitday"

$failed = 0

def test(name)
  yield
  puts "ok   #{name}"
rescue StandardError => e
  $failed += 1
  puts "FAIL #{name}: #{e.class}: #{e.message}\n  #{e.backtrace.first(4).join("\n  ")}"
end

def equal(expected, actual)
  raise "Expected #{expected.inspect}, got #{actual.inspect}" unless expected == actual
end

def raised(kind)
  yield
rescue kind => e
  e
else
  raise "Expected #{kind}"
end

Seen = Struct.new(:verb, :url, :headers, :body)

# Answers each call with the next prepared answer and remembers what was asked. :drop closes the connection, :never waits.
class Server
  attr_reader :calls

  def initialize(*answers)
    @calls = []
    @tcp = TCPServer.new("127.0.0.1", 0)
    @thread = Thread.new do
      answers.each do |status, body, headers|
        socket = @tcp.accept
        verb, url = socket.gets.split
        asked = {}
        while (line = socket.gets.chomp) != ""
          key, value = line.split(": ", 2)
          asked[key.downcase] = value
        end
        @calls << Seen.new(verb, url, asked, socket.read(asked["content-length"].to_i))
        sleep if status == :never
        unless status == :drop
          socket.write("HTTP/1.1 #{status} X\r\nContent-Length: #{body.bytesize}\r\nConnection: close\r\n")
          (headers || {}).each { |k, v| socket.write("#{k}: #{v}\r\n") }
          socket.write("\r\n", body)
        end
        socket.close
      end
    end
  end

  def client(**options)
    ExhibitDay::Client.new("test-key", base_url: "http://127.0.0.1:#{@tcp.addr[1]}", **options)
  end
end

if ARGV.first == "live"
  client = ExhibitDay::Client.new(File.read(ARGV[1]), base_url: ARGV[2])
  event = client.events.create(name: "SDK test (Ruby) Café", start_date: Date.new(2027, 5, 10), end_date: "2027-05-12")
  begin
    task = client.tasks.create(name: "Order carpet", event_id: event[:id], due_date: "2027-05-01")
    client.tasks.update(id: task[:id], due_date: nil)
    test("clear a due date") { equal("", client.tasks.get(task[:id])[:due_date].to_s) }
    gift = client.events.giveaways.create(event_id: event[:id], name: "Pens", cost: 12.5)
    test("a cost") { equal(12.5, client.events.giveaways.get(gift[:id])[:cost][:amount]) }
    client.events.attachments.upload(event_id: event[:id], description: "Plan", file: ["Café plan.txt", "hello"])
    test("a file round trip") do
      back = client.events.attachments.download(client.events.attachments.list(event[:id]).first[:id])
      equal(["Café plan.txt", "hello"], [back.filename, back.content])
    end
    test("two files in one call") { equal(2, client.tasks.attachments.upload(task_id: task[:id], file: [["one.txt", "1"], ["two.txt", "2"]]).length) }
    test("every page") { equal(client.events.list(limit: 1).total_records, client.events.list_all(page_size: 40).count) }
  ensure
    client.events.delete(event[:id])
  end
  test("cleaned up") { raised(ExhibitDay::NotFoundError) { client.events.get(event[:id]) } }
  exit($failed)
end

test("sends the key and reads a record") do
  s = Server.new([200, '{"id":5,"name":"Expo"}'])
  equal("Expo", s.client.events.get(5)[:name])
  equal(["GET", "/v1/events/info?id=5", "Bearer test-key"], [s.calls[0].verb, s.calls[0].url, s.calls[0].headers["authorization"]])
end
test("needs a key and hides it") do
  raised(ExhibitDay::Error) { ExhibitDay::Client.new(" ") }
  equal(false, ExhibitDay::Client.new("secret").inspect.include?("secret"))
end
test("left out and nil are different") do
  s = Server.new([200, "{}"])
  s.client.tasks.update(id: 1, due_date: nil, name: "Café")
  equal('{"id":1,"due_date":null,"name":"Café"}', s.calls[0].body.force_encoding("UTF-8").then { |b| JSON.generate(JSON.parse(b).slice("id", "due_date", "name")) })
  equal(3, JSON.parse(s.calls[0].body).length)
end
test("dates, costs, lists and custom fields") do
  s = Server.new([200, "{}"], [200, "{}"], [200, '{"list_data":[]}'])
  s.client.tasks.update(id: 1, due_date: Date.new(2027, 5, 1), contributor_user_ids: %w[a b])
  equal({ "id" => 1, "due_date" => "2027-05-01", "contributor_user_ids" => %w[a b] }, JSON.parse(s.calls[0].body))
  s.client.assets.update(id: 1, cost: { amount: 12.5 }, custom_fields: { 77 => "Blue" })
  equal({ "id" => 1, "cost" => { "amount" => 12.5 }, "custom_77" => "Blue" }, JSON.parse(s.calls[1].body))
  s.client.events.staff.list(filter_by_attendee_user_ids: %w[a b], limit: 2)
  equal("filter_by_attendee_user_ids=%5B%22a%22%2C%22b%22%5D&%24limit=2", s.calls[2].url.split("?")[1])
end
test("reads every page and stops") do
  s = Server.new([200, '{"has_more":true,"list_data":[{"id":1},{"id":2}]}'], [200, '{"has_more":false,"list_data":[{"id":3}]}'], [200, '{"has_more":true,"list_data":[]}'])
  equal([1, 2, 3], s.client.tasks.list_all(page_size: 2).map { |t| t[:id] })
  equal("%24limit=2&%24offset=2", s.calls[1].url.split("?")[1])
  s.client.tasks.list_all { raise "There should be none." }
end
test("a create repeats with the same key") do
  s = Server.new([503, "{}"], [:drop], [200, '{"id":9}'], [200, '{"id":9}'])
  equal(9, s.client.tasks.create(name: "Carpet")[:id])
  equal([3, 1], [s.calls.length, s.calls.map { |c| c.headers["idempotency-key"] }.uniq.length])
  s.client.tasks.create(name: "Carpet", idempotency_key: "mine")
  equal("mine", s.calls[3].headers["idempotency-key"])
end
test("an unsafe change is never repeated after a failure") do
  [[500, "{}"], [:drop]].each do |answer|
    s = Server.new(answer, answer)
    raised(ExhibitDay::Error) { s.client.tasks.update(id: 1) }
    raised(ExhibitDay::Error) { s.client(max_retries: 0).tasks.delete(1) }
    equal(2, s.calls.length)
  end
end
test("a key in use is repeated, other conflicts are not") do
  s = Server.new([409, '{"error_code":"idempotency_key_in_use"}'], [200, '{"id":9}'], [409, '{"error_code":"record_changed"}'])
  s.client.tasks.create(name: "Carpet")
  equal("record_changed", raised(ExhibitDay::ConflictError) { s.client.events.dates.update(event_id: 1, date_type_id: 1) }.error_code)
  equal(3, s.calls.length)
end
test("a rate limit waits as told") do
  s = Server.new([429, "{}", { "Retry-After" => "1" }], [200, "{}"], [429, "{}", { "Retry-After" => "3600" }])
  start = Time.now
  s.client.tasks.update(id: 1)
  equal(true, Time.now - start >= 1)
  equal(3600.0, raised(ExhibitDay::RateLimitError) { s.client.tasks.get(1) }.retry_after)
end
test("error details, and an answer that is not JSON") do
  s = Server.new([404, '{"message":"Task not found.","error_code":"not_found"}', { "X-Request-Id" => "abc" }], [500, "<html>"], [200, "<html>"], [302, "", { "Location" => "/x" }])
  c = s.client(max_retries: 0)
  equal("404 not_found: Task not found. (request abc)", raised(ExhibitDay::NotFoundError) { c.tasks.get(1) }.message)
  equal("<html>", raised(ExhibitDay::ServerError) { c.tasks.get(1) }.body)
  raised(ExhibitDay::Error) { c.tasks.get(1) }
  equal(302, raised(ExhibitDay::APIError) { c.tasks.get(1) }.status_code)
end
test("a time limit") { raised(ExhibitDay::ConnectionError) { Server.new([:never]).client(timeout: 0.2, max_retries: 0).tasks.get(1) } }
test("upload and download") do
  s = Server.new([200, "{}"], [200, "%PDF\xFF".b, { "Content-Disposition" => "attachment; filename=\"x.pdf\"; filename*=UTF-8''..%2FCaf%C3%A9.pdf" }], [200, '{"list_data":[]}'])
  s.client.events.attachments.upload(event_id: 1, description: "Floor plan", file: ['Café "1".pdf', "data\xFF".b])
  equal(true, s.calls[0].body.b.include?("name=\"file\"; filename=\"Café %221%22.pdf\"".b) && s.calls[0].body.b.include?("data\xFF".b))
  file = s.client.events.attachments.download(1)
  equal(["Café.pdf", "%PDF\xFF".b], [file.filename, file.content])
  s.client.tasks.attachments.upload(task_id: 1, file: [["one.txt", "1"], Pathname(__dir__) / "../LICENSE"])
  equal(2, s.calls[2].body.b.scan("filename=").length)
end
puts $failed.zero? ? "All tests passed." : "#{$failed} failed."
exit($failed)
