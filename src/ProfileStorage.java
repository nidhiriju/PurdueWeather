import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ProfileStorage {
    //since this is a relative path, the program must be run from the project's main folder
    private static final String PATH = "data/profiles.csv";

    public static void saveProfile(Profile profile) throws IOException {
        writeProfiles(List.of(profile), true);
    }

    //edit and delete use this since appending can't change or remove an existing line
    public static void saveAllProfiles(List<Profile> profiles) throws IOException {
        writeProfiles(profiles, false);
    }

    public static List<Profile> loadProfiles() {
        List<Profile> profiles = new ArrayList<>();

        //no file yet is normal on the first run, so it is not an error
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

    //if append = true adds profile to the end of the file, append = false replaces its contents
    private static void writeProfiles(List<Profile> profiles, boolean append) throws IOException {
        //validation loop before try block because if the loop ran inside the try block after opening the file
        //and threw an IllegalArgumentException on the profile, the file would already be blank and all previously
        //saved profiles would be permanently lost
        for (Profile profile : profiles) {
            if (profile.getName().contains(",")) {
                throw new IllegalArgumentException("Profile name cannot contain a comma.");
            }
        }

        //data/ is git-ignored so it won't exist on a fresh clone, by doing this it automatically creates the folder first
        new File(PATH).getParentFile().mkdirs();

        try (PrintWriter pw = new PrintWriter(new FileOutputStream(PATH, append))) {
            for (Profile profile : profiles) {
                pw.println(profile.getName() + "," + profile.getMinTemp() + "," + profile.getMaxTemp()
                        + "," + profile.getMaxWind() + "," + profile.getMaxRain());
            }
        }
    }

    //returns null for a bad line instead of throwing, so one edited typo doesn't block every other profile from loading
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