public class Weather {
    private final double temperature;
    private final double windSpeed;
    private final double precipitation;

    public Weather(double temperature, double windSpeed, double precipitation) {
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.precipitation = precipitation;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public double getPrecipitation() {
        return precipitation;
    }
}