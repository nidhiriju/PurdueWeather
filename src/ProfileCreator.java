import java.io.IOException;

public class ProfileCreator {

    public static Profile createProfile() {
        Profile profile = promptForProfile();

        try {
            ProfileStorage.saveProfile(profile);
        } catch (IOException e) {
            //user will still get a recommendation this time even if it cannot be saved
            IO.println("Could not save profile, so it won't be here next time: " + e.getMessage());
        }
        return profile;
    }

    //asks without saving, so it can both create a new profile and edit an existing one
    public static Profile promptForProfile() {
        String name = readName();

        //units are fixed to math what the WeatherAction requests from Open-Meteo, so there is no need for conversion
        int minTemp = IntConsoleInput.readInt("Coldest temperature you'll walk in (F): ");

        //the max cannot never be below the min
        int maxTemp = IntConsoleInput.readIntAtLeast("Hottest temperature you'll walk in (F): ", minTemp);

        int maxWind = IntConsoleInput.readIntAtLeast("Strongest wind you'll walk in (mph): ", 0);
        int maxRain = IntConsoleInput.readIntAtLeast("Most rain you'll walk in (mm per hour): ", 0);

        return new Profile(name, minTemp, maxTemp, maxWind, maxRain);
    }

    private static String readName() {
        while (true) {
            String name = IO.readln("Profile name: ").trim();

            if (name.isEmpty()) {
                IO.println("Name can't be empty.");
            } else if (name.contains(",")) {
                //commas would break the csv format in ProfileStorage
                IO.println("Name can't contain a comma.");
            } else {
                return name;
            }
        }
    }
}