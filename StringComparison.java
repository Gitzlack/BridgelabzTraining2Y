import java.util.Scanner;

class StringComparison {

    /**
     * Compares two strings character by character using charAt() method.
     *
     * @param firstString The first string to compare.
     * @param secondString The second string to compare.
     * @return True if the strings are identical, false otherwise.
     */
    public static boolean compareStringsUsingCharAt(String firstString, String secondString) {
        // If lengths are different, strings cannot be equal
        if (firstString.length() != secondString.length()) {
            return false;
        }

        // Compare characters one by one
        for (int i = 0; i < firstString.length(); i++) {
            if (firstString.charAt(i) != secondString.charAt(i)) {
                return false; // Mismatch found
            }
        }
        return true; // All characters matched
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Fixed string for comparison (if needed, though prompt asks for user input)
        // String fixedString = "Hello";

        System.out.print("Enter the first string: ");
        String userInputString1 = scanner.nextLine();

        System.out.print("Enter the second string: ");
        String userInputString2 = scanner.nextLine();

        // Compare using custom method
        boolean customComparisonResult = compareStringsUsingCharAt(userInputString1, userInputString2);
        System.out.println("Custom comparison result (using charAt()): " + customComparisonResult);

        // Compare using built-in equals() method
        boolean builtInComparisonResult = userInputString1.equals(userInputString2);
        System.out.println("Built-in equals() method result: " + builtInComparisonResult);

        // Check if both results are the same
        if (customComparisonResult == builtInComparisonResult) {
            System.out.println("Both comparison methods yielded the same result.");
        } else {
            System.out.println("The comparison methods yielded different results, which indicates an issue.");
        }

        scanner.close();
    }
}
