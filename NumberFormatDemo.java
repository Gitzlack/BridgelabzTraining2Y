import java.util.Scanner;

class NumberFormatDemo {

    /**
     * Method to generate NumberFormatException.
     * Attempts to parse a non-numeric string into an integer.
     *
     * @param inputString The string to attempt parsing.
     */
    public static void generateNumberFormatException(String inputString) {
        System.out.println("Attempting to parse \"" + inputString + "\" into an integer (will throw NFE):");
        // This line will generate a NumberFormatException if inputString is not a valid integer
        int number = Integer.parseInt(inputString);
        System.out.println("Parsed number: " + number);
    }

    /**
     * Method to demonstrate handling of NumberFormatException.
     * Uses a try-catch block to catch and handle the exception.
     *
     * @param inputString The string to attempt parsing.
     */
    public static void handleNumberFormatException(String inputString) {
        System.out.println("Attempting to parse \"" + inputString + "\" with exception handling:");
        try {
            int number = Integer.parseInt(inputString);
            System.out.println("Parsed number: " + number);
        } catch (NumberFormatException e) {
            System.err.println("Caught NumberFormatException: " + e.getMessage());
            System.err.println("Input string \"" + inputString + "\" is not a valid number format.");
        } catch (RuntimeException e) { // Generic catch for other potential runtime exceptions
            System.err.println("Caught a generic RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string that might not be a number (e.g., \"abc\" or \"123\"): ");
        String userInputString = scanner.nextLine();

        System.out.println("\nDemonstrating NumberFormatException:");

        // First, call the method that generates the exception
        System.out.println("\n--- Generating NumberFormatException ---");
        try {
            generateNumberFormatException(userInputString);
        } catch (NumberFormatException e) {
            System.err.println("Caught NumberFormatException in main after generateNumberFormatException(): " + e.getMessage());
            System.err.println("Program would have stopped without this try-catch in main.");
        }


        // Then, call the method that handles the exception
        System.out.println("\n--- Handling NumberFormatException ---");
        handleNumberFormatException(userInputString);

        scanner.close();
    }
}
