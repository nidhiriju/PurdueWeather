import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherAction {
    private static final String WEATHER_URL =
            "https://api.open-meteo.com/v1/forecast"
            + "?latitude=40.4259&longitude=-86.9081"
            + "&current=temperature_2m,precipitation,wind_speed_10m"
            + "&temperature_unit=fahrenheit&wind_speed_unit=mph&precipitation_unit=mm";

    public static Weather fetchCurrentWeather() throws IOException, InterruptedException {
        String json = fetchCurrentWeatherJson();
        return parseWeather(json);
    }

    private static String fetchCurrentWeatherJson() throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(WEATHER_URL))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Weather service returned status " + response.statusCode());
        }
        return response.body();
    }

    private static Weather parseWeather(String json) throws IOException {
        int currentStart = json.indexOf("\"current\":");
        if (currentStart == -1) {
            throw new IOException("Weather response had no current conditions");
        }
        String current = json.substring(currentStart);

        return new Weather(
                extractNumber(current, "temperature_2m"),
                extractNumber(current, "wind_speed_10m"),
                extractNumber(current, "precipitation"));
    }

    private static double extractNumber(String section, String key) throws IOException {
        String marker = "\"" + key + "\":";
        int valueStart = section.indexOf(marker);
        if (valueStart == -1) {
            throw new IOException("Weather response was missing " + key);
        }
        valueStart += marker.length();

        int valueEnd = section.indexOf(',', valueStart);
        int closingBrace = section.indexOf('}', valueStart);
        if (valueEnd == -1 || (closingBrace != -1 && closingBrace < valueEnd)) {
            valueEnd = closingBrace;
        }

        try {
            return Double.parseDouble(section.substring(valueStart, valueEnd).trim());
        } catch (NumberFormatException e) {
            throw new IOException("Weather response had a non-numeric " + key);
        }
    }
}