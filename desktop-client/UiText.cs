using System.Globalization;
using System.IO;
using System.Windows;

namespace CastDrivePC;

internal static class UiText
{
    private static readonly string Preference = Path.Combine(
        Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData),
        "CastDrivePC", "language.txt");

    internal static string Language { get; private set; } = "en";
    internal static string LanguagePreference { get; private set; } = "system";

    internal static string ResolveLanguage(string preference, CultureInfo systemLanguage)
    {
        if (preference is "en" or "zh-CN" or "zh-TW") return preference;
        if (systemLanguage.TwoLetterISOLanguageName != "zh") return "en";
        var name = systemLanguage.Name;
        return name.Contains("Hant", StringComparison.OrdinalIgnoreCase)
            || name.EndsWith("-TW", StringComparison.OrdinalIgnoreCase)
            || name.EndsWith("-HK", StringComparison.OrdinalIgnoreCase)
            || name.EndsWith("-MO", StringComparison.OrdinalIgnoreCase) ? "zh-TW" : "zh-CN";
    }

    internal static string ResolveLanguage(string preference) =>
        ResolveLanguage(preference, CultureInfo.CurrentUICulture);

    private static ResourceDictionary? _languageResources;

    internal static void Initialize()
    {
        if (File.Exists(Preference))
        {
            try
            {
                var saved = File.ReadAllText(Preference).Trim();
                if (saved is "en" or "zh-CN" or "zh-TW" or "system") LanguagePreference = saved;
            }
            catch (IOException) { }
            catch (UnauthorizedAccessException) { }
        }
        ApplyLanguage(ResolveLanguage(LanguagePreference));
    }

    internal static void ApplyLanguage(string language)
    {
        var dictionary = new ResourceDictionary
        {
            Source = new Uri($"pack://application:,,,/CastDrivePC;component/Languages/{language}.xaml", UriKind.Absolute)
        };
        var resources = Application.Current.Resources;
        if (_languageResources == null)
            resources.MergedDictionaries.Add(dictionary);
        else
            resources.MergedDictionaries[resources.MergedDictionaries.IndexOf(_languageResources)] = dictionary;
        _languageResources = dictionary;
        Language = language;
        Application.Current.Resources["WindowLanguage"] = System.Windows.Markup.XmlLanguage.GetLanguage(Language);
        Application.Current.Resources["WindowFont"] = new System.Windows.Media.FontFamily(Language switch
        {
            "zh-TW" => "Segoe UI, Microsoft JhengHei UI, Microsoft JhengHei",
            "zh-CN" => "Segoe UI, Microsoft YaHei UI, Microsoft YaHei",
            _ => "Segoe UI"
        });
    }

    internal static string Get(string key, params object?[] args)
    {
        var text = (string)Application.Current.FindResource(key);
        return args.Length == 0 ? text : string.Format(CultureInfo.CurrentCulture, text, args);
    }

    internal static string? SaveLanguage(string language)
    {
        try
        {
            Directory.CreateDirectory(Path.GetDirectoryName(Preference)!);
            File.WriteAllText(Preference, language);
            LanguagePreference = language;
        }
        catch (Exception ex) when (ex is IOException or UnauthorizedAccessException)
        {
            return ex.Message;
        }
        return null;
    }
}
