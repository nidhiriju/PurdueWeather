import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        //testing to see if profile selector works
        Profile selectedProfile = ProfileSelector.selectProfile();
        IO.println("Using profile: " + selectedProfile.getName());
    }
}