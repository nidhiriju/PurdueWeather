public class ProfileCreator {

    public static Profile createProfile() {
        String name = readName();

        int minTemp = readInt("Coldest temperature you'll walk in (F): ");

        int maxTemp = readInt("Hottest temperature you'll walk in (F): ");
        while (maxTemp < minTemp) {
            IO.println("Hottest temperature can't be lower than coldest (" + minTemp + ").");
            maxTemp = readInt("Hottest temperature you'll walk in (F): ");
        }

        int maxWind = readNonNegInt("Strongest wind you'll walk in (mph): ");
        int maxRain = readNonNegInt("Most rain you'll walk in (mm per hour): ");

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

    private static int readInt(String prompt) {
        while (true) {
            String input = IO.readln(prompt).trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                IO.println("Please enter a whole number.");
            }
        }
    }

    private static int readNonNegInt(String prompt) {
        int value = readInt(prompt);
        while (value < 0) {
            IO.println("Please enter 0 or more.");
            value = readInt(prompt);
        }
        return value;
    }
}