import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Weather {
    private static final HttpClient CLIENT = HttpClient.newHttpClient();
    private static final String WEATHER_URL =
            "https://api.open-meteo.com/v1/forecast"
            + "?latitude=40.4259&longitude=-86.9081"
            + "&current=temperature_2m,precipitation,wind_speed_10m"
            + "&temperature_unit=fahrenheit&wind_speed_unit=mph&precipitation_unit=mm";

    public static String fetchCurrentWeatherJson() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(WEATHER_URL)).build();
        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Weather service returned status " + response.statusCode());
        }
        return response.body();
    }
}