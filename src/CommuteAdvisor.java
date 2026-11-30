import java.util.ArrayList;
import java.util.List;

public class CommuteAdvisor {

    public static String recommend(Profile profile, Weather weather) {
        //collect every failed limit so the user hears about all of them and understands the recommendation
        List<String> failures = new ArrayList<>();

        //limits are inclusive so a temperature exactly at a threshold still would count as walkable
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

        //returns text, in the future this can be changed to colors
        if (failures.isEmpty()) {
            return "Walk: Temperature, wind, and rain are all within your limits.";
        }
        return "Take the bus: " + String.join("; ", failures) + ".";
    }
}