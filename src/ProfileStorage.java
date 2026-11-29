import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ProfileStorage {
    private static final String PATH = "data/profiles.csv";

    public static void saveProfile(Profile profile) throws IOException {
        writeProfiles(List.of(profile), true);
    }

    public static void saveAllProfiles(List<Profile> profiles) throws IOException {
        writeProfiles(profiles, false);
    }

    public static List<Profile> loadProfiles() {
        List<Profile> profiles = new ArrayList<>();
        if (!new File(PATH).exists()) {
            return profiles;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    Profile profile = parseProfile(line);
                    if (profile != null) {
                        profiles.add(profile);
                    }
                }
            }
        } catch (IOException e) {
            IO.println("Could not read profiles file: " + e.getMessage());
        }
        return profiles;
    }

    private static void writeProfiles(List<Profile> profiles, boolean append) throws IOException {
        for (Profile profile : profiles) {
            if (profile.getName().contains(",")) {
                throw new IllegalArgumentException("Profile name cannot contain a comma.");
            }
        }
        new File(PATH).getParentFile().mkdirs();

        try (PrintWriter pw = new PrintWriter(new FileOutputStream(PATH, append))) {
            for (Profile profile : profiles) {
                pw.println(profile.getName() + "," + profile.getMinTemp() + "," + profile.getMaxTemp()
                        + "," + profile.getMaxWind() + "," + profile.getMaxRain());
            }
        }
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
}