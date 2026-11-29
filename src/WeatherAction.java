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
        return parseWeather(fetchCurrentWeatherJson());
    }

    private static String fetchCurrentWeatherJson() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(WEATHER_URL)).build();

        HttpResponse<String> response;
        try {
            response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new IOException("Could not reach the weather service. Check your internet connection.", e);
        }

        if (response.statusCode() != 200) {
            throw new IOException("Weather service returned status " + response.statusCode());
        }
        return response.body();
    }

    static Weather parseWeather(String json) throws IOException {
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
        int markerStart = section.indexOf(marker);
        if (markerStart == -1) {
            throw new IOException("Weather response was missing " + key);
        }

        String valueText = section.substring(markerStart + marker.length()).split("[,}]", 2)[0];
        try {
            return Double.parseDouble(valueText.trim());
        } catch (NumberFormatException e) {
            throw new IOException("Weather response had a non-numeric " + key);
        }
    }
}