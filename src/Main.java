import java.io.IOException;

public class Main {
    //Main picks the profile, gets the weather, and prints the final recommendation. 
    //If the weather cannot be fetched, it prints a message instead of crashing.
    public static void main(String[] args) {
        Profile profile = ProfileSelector.selectProfile();

        try {
            Weather weather = WeatherAction.fetchCurrentWeather();
            IO.println(CommuteAdvisor.recommend(profile, weather));
        } catch (IOException | InterruptedException e) {
            IO.println("Could not get the weather, so no recommendation: " + e.getMessage());
        }
    }
}