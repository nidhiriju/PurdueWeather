import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ProfileStorage {
    private static final String PATH = "data/profiles.csv";

    public static void saveProfile(Profile profile) throws IOException {
        requireValidName(profile);
        makeDataFolder();

        try (PrintWriter pw = new PrintWriter(new FileOutputStream(PATH, true))) {
            pw.println(toCsvLine(profile));
        }
    }

    public static void saveAllProfiles(List<Profile> profiles) throws IOException {
        for (Profile profile : profiles) {
            requireValidName(profile);
        }
        makeDataFolder();

        try (PrintWriter pw = new PrintWriter(new FileOutputStream(PATH))) {
            for (Profile profile : profiles) {
                pw.println(toCsvLine(profile));
            }
        }
    }

    public static List<Profile> loadProfiles() {
        List<Profile> profiles = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(PATH))) {
            String line = br.readLine();
            while (line != null) {
                if (!line.isBlank()) {
                    Profile profile = parseProfile(line);
                    if (profile != null) {
                        profiles.add(profile);
                    }
                }
                line = br.readLine();
            }
        } catch (FileNotFoundException e) {
        } catch (IOException e) {
            IO.println("Could not read profiles file: " + e.getMessage());
        }
        return profiles;
    }

    private static Profile parseProfile(String line) {
        String[] parts = line.split(",");
        if (parts.length != 5) {
            IO.println("Skipping malformed profile line: " + line);
            return null;
        }
        try {
            return new Profile(
                    parts[0].trim(),
                    Integer.parseInt(parts[1].trim()),
                    Integer.parseInt(parts[2].trim()),
                    Integer.parseInt(parts[3].trim()),
                    Integer.parseInt(parts[4].trim()));
        } catch (NumberFormatException e) {
            IO.println("Skipping profile line with a non-numeric value: " + line);
            return null;
        }
    }

    private static void requireValidName(Profile profile) {
        if (profile.getName().contains(",")) {
            throw new IllegalArgumentException("Profile name cannot contain a comma.");
        }
    }

    private static void makeDataFolder() {
        new File(PATH).getParentFile().mkdirs();
    }

    private static String toCsvLine(Profile profile) {
        return profile.getName() + ","
                + profile.minTemp() + ","
                + profile.maxTemp() + ","
                + profile.maxWind() + ","
                + profile.maxRain();
    }
}