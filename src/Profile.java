public class Profile {
    private final String name;
    private final int minTemp;
    private final int maxTemp;
    private final int maxWind;
    private final int maxRain;

    public Profile(String name, int minTemp, int maxTemp, int maxWind, int maxRain) {
        this.name = name;
        this.minTemp = minTemp;
        this.maxTemp = maxTemp;
        this.maxWind = maxWind;
        this.maxRain = maxRain;
    }

    public String getName() {
        return name;
    }

    public int getMinTemp() {
        return minTemp;
    }

    public int getMaxTemp() {
        return maxTemp;
    }

    public int getMaxWind() {
        return maxWind;
    }

    public int getMaxRain() {
        return maxRain;
    }
}