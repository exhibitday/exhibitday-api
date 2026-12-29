# frozen_string_literal: true

require "date"
require "json"
require "net/http"
require "openssl"
require "pathname"
require "securerandom"
require "uri"

module ExhibitDay
  # Marks an option you left out. nil is different: it clears a saved value.
  NOT_GIVEN = Object.new
  def NOT_GIVEN.inspect
    "NOT_GIVEN"
  end
  NOT_GIVEN.freeze

  # One page of results. Loop over it to read its records.
  class Page
    include Enumerable

    # @return [Hash] the whole answer
    attr_reader :raw
    # @return [Array<Hash>]
    attr_reader :list_data

    def initialize(raw)
      @raw = raw
      @list_data = raw[:list_data] || []
    end

    # How many records are on this page.
    def records_found
      raw.fetch(:records_found, list_data.length)
    end

    # How many records match in all, or nil when the API does not say.
    def total_records
      raw[:total_records]
    end

    # Whether there are more records after this page.
    def more?
      raw[:has_more] == true
    end

    def length
      list_data.length
    end
    alias size length

    def each(&block)
      return list_data.each unless block

      list_data.each(&block)
      self
    end

    def inspect
      "#<ExhibitDay::Page records_found=#{records_found} total_records=#{total_records.inspect} more?=#{more?}>"
    end
  end

  # A file from ExhibitDay.
  class DownloadedFile
    # @return [String] the bytes of the file
    attr_reader :content
    # @return [String, nil]
    attr_reader :filename, :content_type

    def initialize(content, filename, content_type)
      @content = content
      @filename = filename
      @content_type = content_type
    end

    # Writes the file to +path+ and returns that path.
    def save(path)
      File.binwrite(path, content)
      path
    end

    def inspect
      "#<ExhibitDay::DownloadedFile #{filename.inspect} #{content.bytesize} bytes>"
    end
  end

  # Sends requests: adds the key, waits when asked to, and retries only what is safe to repeat.
  # @api private
  class Transport
    MAX_WAIT = 60
    VERBS = { get: Net::HTTP::Get, post: Net::HTTP::Post, patch: Net::HTTP::Patch, delete: Net::HTTP::Delete }.freeze
    FAILURES = [IOError, SocketError, SystemCallError, Timeout::Error, OpenSSL::SSL::SSLError, Net::HTTPBadResponse,
                Net::HTTPHeaderSyntaxError, Net::ProtocolError].freeze

    def initialize(api_key, base_url, timeout, max_retries)
      @key = (api_key || ENV["EXHIBITDAY_API_KEY"]).to_s.strip
      raise Error, "Pass an API key, or set the EXHIBITDAY_API_KEY environment variable." if @key.empty?

      @base_url = base_url.sub(%r{/+\z}, "")
      @timeout = timeout
      @max_retries = max_retries
    end

    # Leaves the key out of logs and error reports.
    def inspect
      "#<ExhibitDay::Transport #{@base_url}>"
    end

    def request(verb, path, retries:, query: {}, body: nil, form: nil, idempotency_key: nil, binary: false)
      uri = URI(@base_url + path)
      pairs = given(query).map { |name, value| "#{encode(name.to_s)}=#{encode(text(value))}" }
      uri.query = pairs.join("&") unless pairs.empty?
      message = VERBS.fetch(verb).new(uri)
      message["Authorization"] = "Bearer #{@key}"
      message["User-Agent"] = "exhibitday-ruby/#{VERSION}"
      message["Accept"] = binary ? "*/*" : "application/json"
      # The key is chosen once, so every retry of this call repeats the same request.
      message["Idempotency-Key"] = idempotency_key || SecureRandom.uuid if retries == :safe_with_idempotency_key
      if body
        message["Content-Type"] = "application/json"
        message.body = JSON.generate(plain(given(body)))
      elsif form
        boundary = "exhibitday-#{SecureRandom.hex(16)}"
        message["Content-Type"] = "multipart/form-data; boundary=#{boundary}"
        message.body = multipart(given(form), boundary)
      end
      response = exchange(uri, message, retries != :not_safe)
      return DownloadedFile.new(response.body || "".b, filename(response["Content-Disposition"]), response["Content-Type"]) if binary

      result = parse(response.body)
      raise Error, "The answer to #{verb.to_s.upcase} #{path} is not valid JSON." if result.is_a?(String)

      result
    end

    # Reads page after page until the API says there are no more.
    def pages(&fetch)
      Enumerator.new do |records|
        offset = 0
        loop do
          page = fetch.call(offset)
          page.each { |record| records << record }
          break if !page.more? || page.length.zero?

          offset += page.length
        end
      end
    end

    private

    def exchange(uri, message, repeatable)
      attempt = 0
      loop do
        begin
          response = connection(uri).start { |http| http.request(message) }
        rescue *FAILURES => e
          raise ConnectionError, "No answer from ExhibitDay for #{message.method} #{uri.path}: #{e.class}" unless repeatable && attempt < @max_retries

          pause(attempt, nil)
          attempt += 1
          next
        end
        status = response.code.to_i
        return response if status.between?(200, 299)

        details = parse(response.body)
        wait = seconds(response["Retry-After"])
        unless attempt < @max_retries && may_retry?(status, details, repeatable) && (wait.nil? || wait <= MAX_WAIT)
          raise APIError.for(status, details, response["X-Request-Id"], wait)
        end

        pause(attempt, wait)
        attempt += 1
      end
    end

    def connection(uri)
      http = Net::HTTP.new(uri.host, uri.port)
      http.use_ssl = uri.scheme == "https"
      http.open_timeout = http.read_timeout = http.write_timeout = @timeout
      http.max_retries = 0 # Net::HTTP would repeat a delete on its own.
      http
    end

    def may_retry?(status, details, repeatable)
      return true if status == 429 # Refused before any work was done.
      return false unless repeatable
      return details.is_a?(Hash) && details[:error_code] == "idempotency_key_in_use" if status == 409

      [500, 502, 503, 504].include?(status)
    end

    def pause(attempt, retry_after)
      sleep((retry_after || 0) + ([8.0, 0.5 * (2**attempt)].min * rand(0.5..1.0)))
    end

    def seconds(header)
      header && [0.0, Float(header)].max
    rescue ArgumentError
      nil
    end

    # The answer as a Hash or Array, or as text when it is not JSON.
    def parse(body)
      body = body.to_s.dup.force_encoding(Encoding::UTF_8)
      result = JSON.parse(body, symbolize_names: true)
      result.is_a?(Hash) || result.is_a?(Array) ? result : body
    rescue JSON::ParserError
      body
    end

    def given(values)
      values.reject { |_, value| value.equal?(NOT_GIVEN) }
    end

    def plain(value)
      case value
      when Date, Time then value.strftime(value.is_a?(Date) && !value.is_a?(DateTime) ? "%Y-%m-%d" : "%Y-%m-%dT%H:%M:%S%:z")
      when Hash then value.transform_values { |item| plain(item) }
      when Array then value.map { |item| plain(item) }
      when Rational then value.to_f
      else defined?(BigDecimal) && value.is_a?(BigDecimal) ? value.to_f : value
      end
    end

    # How a value is written in a query string or a form.
    def text(value)
      value = plain(value)
      value.is_a?(Hash) || value.is_a?(Array) ? JSON.generate(value) : value.to_s
    end

    def encode(text)
      URI.encode_www_form_component(text).gsub("+", "%20")
    end

    def multipart(values, boundary)
      body = String.new(encoding: Encoding::BINARY)
      values.each do |name, value|
        (name == :file ? files(value) : [value]).each do |item|
          body << "--#{boundary}\r\nContent-Disposition: form-data; name=#{quote(name.to_s)}".b
          if name == :file
            file_name, content = read_file(item)
            body << "; filename=#{quote(file_name)}\r\nContent-Type: application/octet-stream\r\n\r\n".b << content.b
          else
            body << "\r\n\r\n".b << text(item).b
          end
          body << "\r\n".b
        end
      end
      body << "--#{boundary}--\r\n".b
    end

    # One file or several. A [file name, bytes] pair is one file.
    def files(value)
      value.is_a?(Array) && !value.first.is_a?(String) ? value : [value]
    end

    def read_file(value)
      case value
      when Pathname then [value.basename.to_s, value.binread]
      when Array then [value.fetch(0).to_s, value.fetch(1)]
      else
        raise ArgumentError, "A file must be a Pathname, an open file, or a [file name, bytes] pair." unless value.respond_to?(:read)

        [value.respond_to?(:path) && value.path ? File.basename(value.path) : "file", value.read]
      end
    end

    def quote(text)
      "\"#{text.encode(Encoding::UTF_8).gsub('"', "%22").gsub("\r", "%0D").gsub("\n", "%0A")}\""
    end

    def filename(header)
      return nil unless header

      header = header.dup.force_encoding(Encoding::UTF_8)
      if (match = header.match(/filename\*\s*=\s*UTF-8''([^;]+)/i))
        name = URI.decode_www_form_component(match[1].gsub("+", "%2B"))
      elsif (match = header.match(/filename\s*=\s*(?:"((?:[^"\\]|\\.)*)"|([^;]+))/i))
        name = match[1] ? match[1].gsub(/\\(.)/, '\1') : match[2]
      end
      name = name.to_s.strip.split(%r{[/\\]}).last
      name unless name.nil? || name.empty?
    end
  end
end
