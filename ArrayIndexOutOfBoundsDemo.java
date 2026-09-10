import java.util.Scanner;

class ArrayIndexOutOfBoundsDemo {

    /**
     * Method to generate ArrayIndexOutOfBoundsException.
     * Accesses an index larger than or equal to the length of the array.
     *
     * @param names An array of strings.
     * @param indexToAccess The index to attempt to access.
     */
    public static void generateArrayIndexOutOfBoundsException(String[] names, int indexToAccess) {
        System.out.println("Attempting to access array index " + indexToAccess + " (will throw AIOOBE):");
        // This line will generate an ArrayIndexOutOfBoundsException
        System.out.println("Name at index " + indexToAccess + ": " + names[indexToAccess]);
    }

    /**
     * Method to demonstrate handling of ArrayIndexOutOfBoundsException.
     * Uses a try-catch block to catch and handle the exception.
     *
     * @param names An array of strings.
     * @param indexToAccess The index to attempt to access.
     */
    public static void handleArrayIndexOutOfBoundsException(String[] names, int indexToAccess) {
        System.out.println("Attempting to access array index " + indexToAccess + " with exception handling:");
        try {
            System.out.println("Name at index " + indexToAccess + ": " + names[indexToAccess]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
            System.err.println("Cannot access index " + indexToAccess + ". Valid index range is 0 to " + (names.length - 1) + ".");
        } catch (RuntimeException e) { // Generic catch for other potential runtime exceptions
            System.err.println("Caught a generic RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define a fixed array of names for demonstration
        String[] names = {"Alice", "Bob", "Charlie"};
        System.out.println("Defined names array: " + String.join(", ", names) + " (length: " + names.length + ")");

        System.out.print("Enter an invalid index to access (e.g., " + names.length + " or -1): ");
        int userInputIndex = scanner.nextInt();

        System.out.println("\nDemonstrating ArrayIndexOutOfBoundsException:");

        // First, call the method that generates the exception
        System.out.println("\n--- Generating ArrayIndexOutOfBoundsException ---");
        try {
            generateArrayIndexOutOfBoundsException(names, userInputIndex);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Caught ArrayIndexOutOfBoundsException in main after generateArrayIndexOutOfBoundsException(): " + e.getMessage());
            System.err.println("Program would have stopped without this try-catch in main.");
        }


        // Then, call the method that handles the exception
        System.out.println("\n--- Handling ArrayIndexOutOfBoundsException ---");
        handleArrayIndexOutOfBoundsException(names, userInputIndex);

        scanner.close();
    }
}
