public class IntConsoleInput {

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

    public static int readNonNegInt(String prompt) {
        int value = readInt(prompt);
        while (value < 0) {
            IO.println("Please enter 0 or more.");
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