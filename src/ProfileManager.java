import java.io.IOException;
import java.util.List;

public class ProfileManager {

    public static void manageProfiles(List<Profile> profiles) {
        IO.println("Which profile do you want to change?");
        ProfileSelector.printNumberedNames(profiles);
        int backOption = profiles.size() + 1;
        IO.println(backOption + ". Back");

        int choice = IntConsoleInput.readIntInRange("Choose an option: ", 1, backOption);
        if (choice == backOption) {
            return;
        }
        int index = choice - 1;
        String name = profiles.get(index).getName();

        IO.println("1. Edit " + name);
        IO.println("2. Delete " + name);
        IO.println("3. Back");
        int action = IntConsoleInput.readIntInRange("Choose an action: ", 1, 3);

        if (action == 1) {
            editProfile(profiles, index);
        } else if (action == 2) {
            deleteProfile(profiles, index);
        }
    }

    private static void editProfile(List<Profile> profiles, int index) {
        Profile old = profiles.get(index);
        IO.println("Current values for " + old.getName() + ": " + old.getMinTemp() + "F to "
                + old.getMaxTemp() + "F, wind up to " + old.getMaxWind() + " mph, rain up to "
                + old.getMaxRain() + " mm/hr. Enter the new values.");

        profiles.set(index, ProfileCreator.promptForProfile());
        saveChanges(profiles);
    }

    private static void deleteProfile(List<Profile> profiles, int index) {
        //deleting cannot be undone, so anything other than "y" cancels it
        String answer = IO.readln("Delete " + profiles.get(index).getName()
                + "? This cannot be undone (y/n): ").trim();
        if (!answer.equalsIgnoreCase("y")) {
            IO.println("Cancelled. Nothing was deleted.");
            return;
        }

        profiles.remove(index);
        saveChanges(profiles);
    }

    //this rewrites the whole file
    //ProfileSelector reloads afterward, so if this fails the next menu shows what is really in the data file
    private static void saveChanges(List<Profile> profiles) {
        try {
            ProfileStorage.saveAllProfiles(profiles);
            IO.println("Changes saved.");
        } catch (IOException e) {
            IO.println("Could not save changes: " + e.getMessage());
        }
    }
}