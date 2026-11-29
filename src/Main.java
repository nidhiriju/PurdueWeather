import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Profile profile = ProfileSelector.selectProfile();

        try {
            Weather weather = WeatherAction.fetchCurrentWeather();
            Recommendation recommendation = CommuteAdvisor.recommend(profile, weather);

            String decision = recommendation.shouldWalk() ? "Walk" : "Take the bus";
            IO.println(decision + ": " + recommendation.getReason());
        } catch (IOException | InterruptedException e) {
            IO.println("Could not get the weather, so no recommendation: " + e.getMessage());
        }
    }
}