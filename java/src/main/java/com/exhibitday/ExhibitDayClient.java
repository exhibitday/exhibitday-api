package com.exhibitday;

import com.exhibitday.resources.RootResource;
import java.net.http.HttpClient;
import java.time.Duration;

/** The ExhibitDay API client. Create one and keep it: it is safe to use from several threads. */
public final class ExhibitDayClient extends RootResource {
    private ExhibitDayClient(Builder options) { super(new Transport(options)); }

    /** A client for the workspace this API key belongs to. */
    public static ExhibitDayClient create(String apiKey) { return builder().apiKey(apiKey).build(); }

    /** A client that reads its API key from the EXHIBITDAY_API_KEY environment variable. */
    public static ExhibitDayClient create() { return builder().build(); }

    public static Builder builder() { return new Builder(); }

    /** Settings for a client. */
    public static final class Builder {
        String apiKey;
        String baseUrl = "https://api.exhibitday.com";
        Duration timeout = Duration.ofSeconds(60);
        int maxRetries = 2;
        HttpClient httpClient;

        private Builder() { }

        /** Your workspace's API key. Left out, it is read from the EXHIBITDAY_API_KEY environment variable. */
        public Builder apiKey(String value) { apiKey = value; return this; }

        /** How long to wait for each answer. Default: 60 seconds. */
        public Builder timeout(Duration value) { timeout = value; return this; }

        /** How many times to repeat a call that failed and is safe to repeat. Default: 2. */
        public Builder maxRetries(int value) { maxRetries = value; return this; }

        /** Only for testing against another address. */
        public Builder baseUrl(String value) { baseUrl = value; return this; }

        /** Your own HttpClient, for example to use a proxy. */
        public Builder httpClient(HttpClient value) { httpClient = value; return this; }

        public ExhibitDayClient build() { return new ExhibitDayClient(this); }
    }
}
