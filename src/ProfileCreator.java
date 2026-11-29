import java.io.IOException;

public class ProfileCreator {

    public static Profile createProfile() {
        Profile profile = promptForProfile();

        try {
            ProfileStorage.saveProfile(profile);
        } catch (IOException e) {
            IO.println("Could not save profile, so it won't be here next time: " + e.getMessage());
        }
        return profile;
    }

    public static Profile promptForProfile() {
        String name = readName();

        int minTemp = IntConsoleInput.readInt("Coldest temperature you'll walk in (F): ");

        int maxTemp = IntConsoleInput.readInt("Hottest temperature you'll walk in (F): ");
        while (maxTemp < minTemp) {
            IO.println("Hottest temperature can't be lower than coldest (" + minTemp + ").");
            maxTemp = IntConsoleInput.readInt("Hottest temperature you'll walk in (F): ");
        }

        int maxWind = IntConsoleInput.readNonNegInt("Strongest wind you'll walk in (mph): ");
        int maxRain = IntConsoleInput.readNonNegInt("Most rain you'll walk in (mm per hour): ");

        return new Profile(name, minTemp, maxTemp, maxWind, maxRain);
    }

    private static String readName() {
        while (true) {
            String name = IO.readln("Profile name: ").trim();

            if (name.isEmpty()) {
                IO.println("Name can't be empty.");
            } else if (name.contains(",")) {
                IO.println("Name can't contain a comma.");
            } else {
                return name;
            }
        }
    }
}