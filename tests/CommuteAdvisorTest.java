import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommuteAdvisorTest {
    private final Profile profile = new Profile("Test", 40, 90, 15, 1);

    @Test
    public void comfortableWeatherWalks() {
        String result = CommuteAdvisor.recommend(profile, new Weather(60, 5, 0));
        assertEquals("Walk: Temperature, wind, and rain are all within your limits.", result);
    }

    @Test
    public void tooColdTakesTheBus() {
        String result = CommuteAdvisor.recommend(profile, new Weather(30, 5, 0));
        assertTrue(result.startsWith("Take the bus"));
        assertTrue(result.contains("colder"));
    }

    @Test
    public void tooHotTakesTheBus() {
        assertTrue(CommuteAdvisor.recommend(profile, new Weather(95, 5, 0)).startsWith("Take the bus"));
    }

    @Test
    public void tooWindyTakesTheBus() {
        assertTrue(CommuteAdvisor.recommend(profile, new Weather(60, 20, 0)).startsWith("Take the bus"));
    }

    @Test
    public void tooRainyTakesTheBus() {
        assertTrue(CommuteAdvisor.recommend(profile, new Weather(60, 5, 2.5)).startsWith("Take the bus"));
    }

    @Test
    public void weatherExactlyAtEveryLimitStillWalks() {
        assertTrue(CommuteAdvisor.recommend(profile, new Weather(40, 15, 1)).startsWith("Walk"));
        assertTrue(CommuteAdvisor.recommend(profile, new Weather(90, 15, 1)).startsWith("Walk"));
    }

    @Test
    public void zeroRainLimitWalksInDryWeather() {
        Profile dryOnly = new Profile("Dry", 40, 90, 15, 0);
        assertTrue(CommuteAdvisor.recommend(dryOnly, new Weather(60, 5, 0)).startsWith("Walk"));
    }

    @Test
    public void reasonListsEveryFailedLimit() {
        String result = CommuteAdvisor.recommend(profile, new Weather(30, 20, 0));
        assertTrue(result.contains("colder"));
        assertTrue(result.contains("wind"));
    }
}