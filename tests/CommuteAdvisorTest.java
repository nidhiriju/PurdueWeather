import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommuteAdvisorTest {
    private final Profile profile = new Profile("Test", 40, 90, 15, 1);

    @Test
    public void comfortableWeatherWalks() {
        Recommendation result = CommuteAdvisor.recommend(profile, new Weather(60, 5, 0));
        assertTrue(result.shouldWalk());
        assertEquals("Temperature, wind, and rain are all within your limits.", result.getReason());
    }

    @Test
    public void tooColdTakesTheBus() {
        Recommendation result = CommuteAdvisor.recommend(profile, new Weather(30, 5, 0));
        assertFalse(result.shouldWalk());
        assertTrue(result.getReason().contains("colder"));
    }

    @Test
    public void tooHotTakesTheBus() {
        assertFalse(CommuteAdvisor.recommend(profile, new Weather(95, 5, 0)).shouldWalk());
    }

    @Test
    public void tooWindyTakesTheBus() {
        assertFalse(CommuteAdvisor.recommend(profile, new Weather(60, 20, 0)).shouldWalk());
    }

    @Test
    public void tooRainyTakesTheBus() {
        assertFalse(CommuteAdvisor.recommend(profile, new Weather(60, 5, 2.5)).shouldWalk());
    }

    // Limits are inclusive, so exactly hitting every threshold must still walk.
    @Test
    public void weatherExactlyAtEveryLimitStillWalks() {
        assertTrue(CommuteAdvisor.recommend(profile, new Weather(40, 15, 1)).shouldWalk());
        assertTrue(CommuteAdvisor.recommend(profile, new Weather(90, 15, 1)).shouldWalk());
    }

    @Test
    public void zeroRainLimitWalksInDryWeather() {
        Profile dryOnly = new Profile("Dry", 40, 90, 15, 0);
        assertTrue(CommuteAdvisor.recommend(dryOnly, new Weather(60, 5, 0)).shouldWalk());
    }

    @Test
    public void reasonListsEveryFailedLimit() {
        Recommendation result = CommuteAdvisor.recommend(profile, new Weather(30, 20, 0));
        assertTrue(result.getReason().contains("colder"));
        assertTrue(result.getReason().contains("wind"));
    }
}