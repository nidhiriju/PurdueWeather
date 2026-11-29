public class Main {
    public static void main(String[] args) {
        Profile selectedProfile = ProfileSelector.selectProfile();
        IO.println("Using profile: " + selectedProfile.getName());

        //testing the new weather and weather action classes
        try {
            Weather weather = WeatherAction.fetchCurrentWeather();
            IO.println("Temp: " + weather.getTemperature() + " F");
            IO.println("Wind: " + weather.getWindSpeed() + " mph");
            IO.println("Rain: " + weather.getPrecipitation() + " mm");
        } catch (java.io.IOException | InterruptedException e) {
            IO.println("Could not get weather: " + e.getMessage());
        }
    }
}