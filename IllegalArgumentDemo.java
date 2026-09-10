import java.util.Scanner;

class IllegalArgumentDemo {

    /**
     * Method to generate IllegalArgumentException.
     * Uses the substring() method with startIndex greater than endIndex.
     *
     * @param text The input string.
     * @param startIndex The starting index for substring.
     * @param endIndex The ending index for substring.
     */
    public static void generateIllegalArgumentException(String text, int startIndex, int endIndex) {
        System.out.println("Attempting to create substring with start index > end index (will throw IAE):");
        // This line will generate an IllegalArgumentException
        System.out.println("Substring: " + text.substring(startIndex, endIndex));
    }

    /**
     * Method to demonstrate handling of IllegalArgumentException.
     * Uses a try-catch block to catch and handle the exception.
     *
     * @param text The input string.
     * @param startIndex The starting index for substring.
     * @param endIndex The ending index for substring.
     */
    public static void handleIllegalArgumentException(String text, int startIndex, int endIndex) {
        System.out.println("Attempting to create substring with start index > end index with exception handling:");
        try {
            System.out.println("Substring: " + text.substring(startIndex, endIndex));
        } catch (IllegalArgumentException e) {
            System.err.println("Caught IllegalArgumentException: " + e.getMessage());
            System.err.println("Start index (" + startIndex + ") cannot be greater than end index (" + endIndex + ").");
        } catch (RuntimeException e) { // Generic catch for other potential runtime exceptions
            System.err.println("Caught a generic RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String userInputString = scanner.nextLine();

        // For demonstration, we'll intentionally use invalid indices
        int badStartIndex = 5;
        int badEndIndex = 2;

        System.out.println("\nDemonstrating IllegalArgumentException:");

        // First, call the method that generates the exception
        System.out.println("\n--- Generating IllegalArgumentException ---");
        System.out.println("Trying substring from index " + badStartIndex + " to " + badEndIndex + " on string \"" + userInputString + "\"");
        try {
            generateIllegalArgumentException(userInputString, badStartIndex, badEndIndex);
        } catch (IllegalArgumentException e) {
            System.err.println("Caught IllegalArgumentException in main after generateIllegalArgumentException(): " + e.getMessage());
            System.err.println("Program would have stopped without this try-catch in main.");
        }


        // Then, call the method that handles the exception
        System.out.println("\n--- Handling IllegalArgumentException ---");
        System.out.println("Trying substring from index " + badStartIndex + " to " + badEndIndex + " on string \"" + userInputString + "\" with handling.");
        handleIllegalArgumentException(userInputString, badStartIndex, badEndIndex);

        scanner.close();
    }
}
