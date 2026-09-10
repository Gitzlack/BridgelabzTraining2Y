import java.util.Scanner;

class NullPointerDemo {

    /**
     * Method to generate NullPointerException.
     * Calls a method on a null String object.
     */
    public static void generateNullPointerException() {
        String text = null;
        System.out.println("Attempting to get length of a null string (will throw NPE):");
        // This line will generate a NullPointerException
        System.out.println("Length: " + text.length());
    }

    /**
     * Method to demonstrate handling of NullPointerException.
     * Uses a try-catch block to catch and handle the exception.
     */
    public static void handleNullPointerException() {
        String text = null;
        System.out.println("Attempting to get length of a null string with exception handling:");
        try {
            System.out.println("Length: " + text.length());
        } catch (NullPointerException e) {
            System.err.println("Caught NullPointerException: " + e.getMessage());
            System.err.println("Cannot perform operation on a null string.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Demonstrating NullPointerException:");

        // First, call the method that generates the exception
        System.out.println("\n--- Generating NullPointerException ---");
        try {
            generateNullPointerException();
        } catch (NullPointerException e) {
            System.err.println("Caught NullPointerException in main after generateNullPointerException(): " + e.getMessage());
            System.err.println("Program would have stopped without this try-catch in main.");
        }


        // Then, call the method that handles the exception
        System.out.println("\n--- Handling NullPointerException ---");
        handleNullPointerException();

        scanner.close();
    }
}
