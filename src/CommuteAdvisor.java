import java.util.ArrayList;
import java.util.List;

public class CommuteAdvisor {

    public static Rec recommend(Profile profile, Weather weather) {
        List<String> failures = new ArrayList<>();

        if (weather.getTemperature() < profile.minTemp()) {
            failures.add("it's " + weather.getTemperature() + "F, colder than your "
                    + profile.minTemp() + "F minimum");
        }
        if (weather.getTemperature() > profile.maxTemp()) {
            failures.add("it's " + weather.getTemperature() + "F, hotter than your "
                    + profile.maxTemp() + "F maximum");
        }
        if (weather.getWindSpeed() > profile.maxWind()) {
            failures.add("wind is " + weather.getWindSpeed() + " mph, above your "
                    + profile.maxWind() + " mph limit");
        }
        if (weather.getPrecipitation() > profile.maxRain()) {
            failures.add("rain is " + weather.getPrecipitation() + " mm, above your "
                    + profile.maxRain() + " mm limit");
        }

        if (failures.isEmpty()) {
            return new Rec(true, "Temperature, wind, and rain are all within your limits.");
        }
        return new Rec(false, String.join("; ", failures) + ".");
    }
}