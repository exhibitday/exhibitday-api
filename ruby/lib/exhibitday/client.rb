# frozen_string_literal: true

module ExhibitDay
  # The ExhibitDay API client. Create one and keep it: it is safe to use from several threads.
  class Client < RootResource
    # @param api_key [String, nil] your workspace's API key. Left out, it is read from EXHIBITDAY_API_KEY.
    # @param timeout [Numeric] seconds to wait for each part of an answer
    # @param max_retries [Integer] how many times to repeat a call that failed and is safe to repeat
    # @param base_url [String] only for testing against another address
    def initialize(api_key = nil, timeout: 60, max_retries: 2, base_url: "https://api.exhibitday.com")
      super(Transport.new(api_key, base_url, timeout, max_retries))
    end
  end
end
