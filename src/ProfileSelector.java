import java.util.List;

public class ProfileSelector {

    public static Profile selectProfile() {
        while (true) {
            //loops because managing profiles changes the list, so the menu is constantly rebuilt
            List<Profile> profiles = ProfileStorage.loadProfiles();

            if (profiles.isEmpty()) {
                IO.println("No saved profiles found. Let's create one.");
                return ProfileCreator.createProfile();
            }

            IO.println("Saved profiles:");
            printNumberedNames(profiles);

            //the two additional options are numbered after the profiles so profile numbers stay 1, 2, 3...
            int createNewOption = profiles.size() + 1;
            int manageOption = profiles.size() + 2;
            IO.println(createNewOption + ". Create a new profile");
            IO.println(manageOption + ". Edit or delete a profile");

            int choice = IntConsoleInput.readIntInRange("Choose an option: ", 1, manageOption);
            if (choice == manageOption) {
                ProfileManager.manageProfiles(profiles);
            } else if (choice == createNewOption) {
                return ProfileCreator.createProfile();
            } else {
                //the menu counts from 1, but the list position starts at 0
                return profiles.get(choice - 1);
            }
        }
    }

    //printNumberedNames is not private because ProfileManager reuses it so both menus number profiles identically
    static void printNumberedNames(List<Profile> profiles) {
        for (int i = 0; i < profiles.size(); i++) {
            IO.println((i + 1) + ". " + profiles.get(i).getName());
        }
    }
}