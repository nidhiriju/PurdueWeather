public class IntConsoleInput {

    //reads text and parses it ourselves so a typo like re-prompts instead of crashing
    public static int readInt(String prompt) {
        while (true) {
            String input = IO.readln(prompt).trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                IO.println("Please enter a whole number.");
            }
        }
    }

    //readIntAtLeast and readIntInRange are built on readInt so the logic exists in one place
    public static int readIntAtLeast(String prompt, int min) {
        int value = readInt(prompt);
        while (value < min) {
            IO.println("Please enter " + min + " or more.");
            value = readInt(prompt);
        }
        return value;
    }

    public static int readIntInRange(String prompt, int min, int max) {
        int value = readInt(prompt);
        while (value < min || value > max) {
            IO.println("Please enter a number from " + min + " to " + max + ".");
            value = readInt(prompt);
        }
        return value;
    }
}