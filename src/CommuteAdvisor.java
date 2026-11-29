import java.util.ArrayList;
import java.util.List;

public class CommuteAdvisor {

    public static Recommendation recommend(Profile profile, Weather weather) {
        List<String> failures = new ArrayList<>();

        if (weather.getTemperature() < profile.getMinTemp()) {
            failures.add("it's " + weather.getTemperature() + "F, colder than your "
                    + profile.getMinTemp() + "F minimum");
        }
        if (weather.getTemperature() > profile.getMaxTemp()) {
            failures.add("it's " + weather.getTemperature() + "F, hotter than your "
                    + profile.getMaxTemp() + "F maximum");
        }
        if (weather.getWindSpeed() > profile.getMaxWind()) {
            failures.add("wind is " + weather.getWindSpeed() + " mph, above your "
                    + profile.getMaxWind() + " mph limit");
        }
        if (weather.getPrecipitation() > profile.getMaxRain()) {
            failures.add("rain is " + weather.getPrecipitation() + " mm, above your "
                    + profile.getMaxRain() + " mm limit");
        }

        if (failures.isEmpty()) {
            return new Recommendation(true, "Temperature, wind, and rain are all within your limits.");
        }
        return new Recommendation(false, String.join("; ", failures) + ".");
    }
}