import java.util.List;

public class ProfileSelector {
    public static Profile selectProfile() {
        List<Profile> profiles = ProfileStorage.loadProfiles();

        if (profiles.isEmpty()) {
            IO.println("No saved profiles found. Let's create one.");
            return ProfileCreator.createProfile();
        }

        IO.println("Saved profiles:");
        for (int i = 0; i < profiles.size(); i++) {
            IO.println((i + 1) + ". " + profiles.get(i).getName());
        }

        int createNewOption = profiles.size() + 1;
        IO.println(createNewOption + ". Create a new profile");

        int choice = IntConsoleInput.readIntInRange("Choose an option: ", 1, createNewOption);
        if (choice == createNewOption) {
            return ProfileCreator.createProfile();
        }
        return profiles.get(choice - 1);
    }
}