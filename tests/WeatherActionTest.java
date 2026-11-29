import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WeatherActionTest {
    private static final String SAMPLE_JSON =
            "{\"latitude\":40.43,"
            + "\"current_units\":{\"time\":\"iso8601\",\"temperature_2m\":\"F\","
            + "\"precipitation\":\"mm\",\"wind_speed_10m\":\"mp/h\"},"
            + "\"current\":{\"time\":\"2026-11-29T14:15\",\"interval\":900,"
            + "\"temperature_2m\":38.5,\"precipitation\":0.3,\"wind_speed_10m\":9.2}}";

    @Test
    public void parsesAllThreeValuesFromCurrentSection() throws IOException {
        Weather weather = WeatherAction.parseWeather(SAMPLE_JSON);
        assertEquals(38.5, weather.getTemperature(), 0.0001);
        assertEquals(9.2, weather.getWindSpeed(), 0.0001);
        assertEquals(0.3, weather.getPrecipitation(), 0.0001);
    }

    @Test
    public void missingKeyThrowsIOException() {
        String noWind = "{\"current\":{\"temperature_2m\":38.5,\"precipitation\":0.3}}";
        assertThrows(IOException.class, () -> WeatherAction.parseWeather(noWind));
    }

    @Test
    public void missingCurrentSectionThrowsIOException() {
        assertThrows(IOException.class, () -> WeatherAction.parseWeather("{\"latitude\":40.43}"));
    }

    @Test
    public void nonNumericValueThrowsIOException() {
        String badTemp = "{\"current\":{\"temperature_2m\":abc,\"precipitation\":0.3,\"wind_speed_10m\":9.2}}";
        assertThrows(IOException.class, () -> WeatherAction.parseWeather(badTemp));
    }

    @Test
    public void emptyValueThrowsIOException() {
        String emptyTemp = "{\"current\":{\"temperature_2m\":,\"precipitation\":0.3,\"wind_speed_10m\":9.2}}";
        assertThrows(IOException.class, () -> WeatherAction.parseWeather(emptyTemp));
    }
}