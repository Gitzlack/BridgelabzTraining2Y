import java.util.Scanner;

class StringIndexOutOfBoundsDemo {

    /**
     * Method to generate StringIndexOutOfBoundsException.
     * Accesses an index beyond the length of the string.
     *
     * @param text The input string.
     */
    public static void generateStringIndexOutOfBoundsException(String text) {
        System.out.println("Attempting to access character beyond string length (will throw SIOOBE):");
        // This line will generate a StringIndexOutOfBoundsException
        System.out.println("Character at index " + text.length() + ": " + text.charAt(text.length()));
    }

    /**
     * Method to demonstrate handling of StringIndexOutOfBoundsException.
     * Uses a try-catch block to catch and handle the exception.
     *
     * @param text The input string.
     */
    public static void handleStringIndexOutOfBoundsException(String text) {
        int invalidIndex = text.length(); // An index that is definitely out of bounds
        System.out.println("Attempting to access character at index " + invalidIndex + " with exception handling:");
        try {
            System.out.println("Character: " + text.charAt(invalidIndex));
        } catch (StringIndexOutOfBoundsException e) {
            System.err.println("Caught StringIndexOutOfBoundsException: " + e.getMessage());
            System.err.println("Cannot access index " + invalidIndex + ". Valid index range is 0 to " + (text.length() - 1) + ".");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String userInputString = scanner.nextLine();

        System.out.println("\nDemonstrating StringIndexOutOfBoundsException:");

        // First, call the method that generates the exception
        System.out.println("\n--- Generating StringIndexOutOfBoundsException ---");
        try {
            generateStringIndexOutOfBoundsException(userInputString);
        } catch (StringIndexOutOfBoundsException e) {
            System.err.println("Caught StringIndexOutOfBoundsException in main after generateStringIndexOutOfBoundsException(): " + e.getMessage());
            System.err.println("Program would have stopped without this try-catch in main.");
        }


        // Then, call the method that handles the exception
        System.out.println("\n--- Handling StringIndexOutOfBoundsException ---");
        handleStringIndexOutOfBoundsException(userInputString);

        scanner.close();
    }
}
