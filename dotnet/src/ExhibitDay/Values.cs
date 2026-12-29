using System;
using System.Collections;
using System.Collections.Generic;
using System.Globalization;
using System.IO;
using System.Linq;
using System.Text.Json;
using System.Text.Json.Serialization;

namespace ExhibitDay
{
    /// <summary>
    /// Base class for the values you send. Only properties you set are sent. Setting a property to null is different
    /// from leaving it out: null clears a saved value.
    /// </summary>
    public abstract class RequestValues
    {
        internal Dictionary<string, object?> Values { get; } = new Dictionary<string, object?>();

        private protected T? Get<T>(string name) => Values.TryGetValue(name, out var value) ? (T?)value : default;

        private protected void Set(string name, object? value) => Values[name] = value;

        internal void Require(params string[] names)
        {
            var missing = names.Where(n => !Values.ContainsKey(n)).ToList();
            if (missing.Count > 0) throw new ArgumentException($"Set these first: {string.Join(", ", missing)}.", "request");
        }
    }

    /// <summary>A calendar date. Give it a DateTime, a DateOnly or text such as "2027-05-10".</summary>
    public readonly struct ApiDate : IEquatable<ApiDate>
    {
        private readonly string? text;

        public ApiDate(string text) => this.text = text ?? throw new ArgumentNullException(nameof(text));

        public static implicit operator ApiDate(string text) => new ApiDate(text);
        public static implicit operator ApiDate(DateTime date) => new ApiDate(date.ToString("yyyy-MM-dd", CultureInfo.InvariantCulture));
#if NET6_0_OR_GREATER
        public static implicit operator ApiDate(DateOnly date) => new ApiDate(date.ToString("yyyy-MM-dd", CultureInfo.InvariantCulture));
#endif
        public bool Equals(ApiDate other) => ToString() == other.ToString();
        public override bool Equals(object? obj) => obj is ApiDate other && Equals(other);
        public override int GetHashCode() => ToString().GetHashCode();
        public override string ToString() => text ?? "";
    }

    /// <summary>A file to send.</summary>
    public sealed class FileUpload
    {
        public FileUpload(string fileName, byte[] content)
        {
            if (string.IsNullOrWhiteSpace(fileName)) throw new ArgumentException("Give the file a name.", nameof(fileName));
            FileName = fileName;
            Content = content ?? throw new ArgumentNullException(nameof(content));
        }

        public string FileName { get; }
        public byte[] Content { get; }

        /// <summary>Reads a file from this computer.</summary>
        public static FileUpload FromPath(string path) => new FileUpload(Path.GetFileName(path), File.ReadAllBytes(path));
    }

    /// <summary>A file from ExhibitDay.</summary>
    public sealed class DownloadedFile
    {
        internal DownloadedFile(byte[] content, string? fileName, string? contentType)
        {
            Content = content;
            FileName = fileName;
            ContentType = contentType;
        }

        public byte[] Content { get; }
        public string? FileName { get; }
        public string? ContentType { get; }
    }

    /// <summary>One page of results.</summary>
    public sealed class Page<T>
    {
        /// <summary>How many records are on this page.</summary>
        [JsonPropertyName("records_found")] public int RecordsFound { get; set; }
        /// <summary>How many records match in all, when the API says.</summary>
        [JsonPropertyName("total_records")] public int? TotalRecords { get; set; }
        /// <summary>Whether there are more records after this page.</summary>
        [JsonPropertyName("has_more")] public bool? HasMore { get; set; }
        [JsonPropertyName("list_type")] public string? ListType { get; set; }
        [JsonPropertyName("list_data")] public List<T> ListData { get; set; } = new List<T>();
        /// <summary>Anything else the API sent.</summary>
        [JsonExtensionData] public Dictionary<string, JsonElement>? AdditionalProperties { get; set; }
    }

    internal static class Wire
    {
        public static readonly JsonSerializerOptions Json = new JsonSerializerOptions { Converters = { new ValuesConverter(), new DateConverter() } };

        /// <summary>How a value is written in a query string or a form.</summary>
        public static string Text(object? value)
        {
            switch (value)
            {
                case null: return "";
                case string text: return text;
                case bool flag: return flag ? "true" : "false";
                case ApiDate date: return date.ToString();
                case RequestValues _:
                case IEnumerable _: return JsonSerializer.Serialize(value, Json);
                default: return Convert.ToString(value, CultureInfo.InvariantCulture)!;
            }
        }

        private sealed class ValuesConverter : JsonConverterFactory
        {
            public override bool CanConvert(Type type) => typeof(RequestValues).IsAssignableFrom(type);
            public override JsonConverter CreateConverter(Type type, JsonSerializerOptions options) =>
                (JsonConverter)Activator.CreateInstance(typeof(Inner<>).MakeGenericType(type))!;

            private sealed class Inner<T> : JsonConverter<T> where T : RequestValues
            {
                public override T Read(ref Utf8JsonReader reader, Type type, JsonSerializerOptions options) => throw new NotSupportedException();
                public override void Write(Utf8JsonWriter writer, T value, JsonSerializerOptions options) => JsonSerializer.Serialize(writer, value.Values, options);
            }
        }

        private sealed class DateConverter : JsonConverter<ApiDate>
        {
            public override ApiDate Read(ref Utf8JsonReader reader, Type type, JsonSerializerOptions options) => throw new NotSupportedException();
            public override void Write(Utf8JsonWriter writer, ApiDate value, JsonSerializerOptions options) => writer.WriteStringValue(value.ToString());
        }
    }
}
