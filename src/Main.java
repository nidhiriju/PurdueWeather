import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        //testing to see if profilecreator works

        Profile profile = ProfileCreator.createProfile();
        try {
            ProfileStorage.saveProfile(profile);
            IO.println("Saved profile for " + profile.getName());
        } catch (IOException e) {
            IO.println("Could not save profile: " + e.getMessage());
        }
    }
}