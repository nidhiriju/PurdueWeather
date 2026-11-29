import java.io.IOException;


public class Main {
    public static void main(String[] args) {
        //testing to see if profile selector works
        Profile selectedProfile = ProfileSelector.selectProfile();
        IO.println("Using profile: " + selectedProfile.getName());

        try {
            IO.println(Weather.fetchCurrentWeatherJson());
        } catch (IOException | InterruptedException e) {
            IO.println("Could not get weather: " + e.getMessage());
        }
    }
}