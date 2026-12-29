# frozen_string_literal: true

module ExhibitDay
  # Base class for every error this library raises.
  class Error < StandardError; end

  # The API could not be reached, or the answer did not arrive in time. After a change (create, update or delete),
  # check the record before sending it again: the change may have been made.
  class ConnectionError < Error; end

  # The API answered with an error. Decide what to do from {#error_code}; message text can change.
  class APIError < Error
    # @return [Integer]
    attr_reader :status_code
    # @return [String, nil] what kind of error this is
    attr_reader :error_code
    # @return [Array<String>]
    attr_reader :errors, :error_params
    # @return [String, nil] quote this when you contact support
    attr_reader :request_id
    # @return [Float, nil] how many seconds to wait before trying again, when the API says
    attr_reader :retry_after
    # @return [Hash, String] the answer as it was received
    attr_reader :body

    def initialize(status_code, body, request_id = nil, retry_after = nil)
      details = body.is_a?(Hash) ? body : {}
      @status_code = status_code
      @error_code = details[:error_code]
      @errors = details[:errors] || []
      @error_params = details[:error_params] || []
      @request_id = request_id || details[:request_id]
      @retry_after = retry_after
      @body = body
      text = "#{[status_code, @error_code].compact.join(" ")}: #{details[:message] || "The API answered with HTTP #{status_code}."}"
      super(@request_id ? "#{text} (request #{@request_id})" : text)
    end

    # @api private
    def self.for(status_code, *details)
      kind = { 400 => BadRequestError, 401 => AuthenticationError, 404 => NotFoundError, 409 => ConflictError,
               429 => RateLimitError }[status_code]
      (kind || (status_code >= 500 ? ServerError : APIError)).new(status_code, *details)
    end
  end

  # 400: something in the request is missing, invalid or not allowed.
  class BadRequestError < APIError; end

  # 401: the API key is missing or not valid.
  class AuthenticationError < APIError; end

  # 404: the record does not exist in this workspace.
  class NotFoundError < APIError; end

  # 409: the record changed, or an earlier request with the same idempotency key is unresolved.
  class ConflictError < APIError; end

  # 429: too many calls. +retry_after+ is the number of seconds to wait.
  class RateLimitError < APIError; end

  # 5xx: something went wrong at ExhibitDay.
  class ServerError < APIError; end
end
