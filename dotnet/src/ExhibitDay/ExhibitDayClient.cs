using System;
using System.Net.Http;

namespace ExhibitDay
{
    /// <summary>Settings for <see cref="ExhibitDayClient"/>.</summary>
    public sealed class ExhibitDayOptions
    {
        /// <summary>Your workspace's API key. Left out, it is read from the EXHIBITDAY_API_KEY environment variable.</summary>
        public string? ApiKey { get; set; }
        /// <summary>How long to wait for each answer.</summary>
        public TimeSpan Timeout { get; set; } = TimeSpan.FromSeconds(60);
        /// <summary>How many times to repeat a call that failed and is safe to repeat.</summary>
        public int MaxRetries { get; set; } = 2;
        /// <summary>Only for testing against another address.</summary>
        public string BaseUrl { get; set; } = "https://api.exhibitday.com";
        /// <summary>Your own HttpClient, for example from IHttpClientFactory. You stay responsible for disposing it.</summary>
        public HttpClient? HttpClient { get; set; }
    }

    /// <summary>The ExhibitDay API client. Create one and keep it: it is safe to use from several threads.</summary>
    public sealed class ExhibitDayClient : RootResource, IDisposable
    {
        public ExhibitDayClient(string apiKey) : this(new ExhibitDayOptions { ApiKey = apiKey }) { }

        public ExhibitDayClient(ExhibitDayOptions? options = null) : base(new Transport(options ?? new ExhibitDayOptions())) { }

        /// <summary>Closes the connections this client opened.</summary>
        public void Dispose() => Transport.Dispose();
    }
}
