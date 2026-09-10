import java.util.Scanner;

class StringToUpper {

    /**
     * Converts a string to uppercase using charAt() and ASCII value manipulation.
     *
     * @param text The input string.
     * @return A new string with all lowercase characters converted to uppercase.
     */
    public static String toUpperCaseCustom(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            // Check if the character is a lowercase letter
            if (ch >= 'a' && ch <= 'z') {
                // Convert to uppercase by subtracting the ASCII difference
                result.append((char) (ch - 32));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    /**
     * Compares two strings character by character using charAt() method.
     * This method is reused for comparison.
     *
     * @param firstString The first string to compare.
     * @param secondString The second string to compare.
     * @return True if the strings are identical, false otherwise.
     */
    public static boolean compareStringsUsingCharAt(String firstString, String secondString) {
        if (firstString.length() != secondString.length()) {
            return false;
        }

        for (int i = 0; i < firstString.length(); i++) {
            if (firstString.charAt(i) != secondString.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to convert to uppercase: ");
        String userInputString = scanner.nextLine();

        // Convert using user-defined method
        String customUpperCase = toUpperCaseCustom(userInputString);
        System.out.println("Custom to uppercase: " + customUpperCase);

        // Convert using built-in toUpperCase() method
        String builtInUpperCase = userInputString.toUpperCase();
        System.out.println("Built-in toUpperCase(): " + builtInUpperCase);

        // Compare the two results
        boolean comparisonResult = compareStringsUsingCharAt(customUpperCase, builtInUpperCase);
        System.out.println("Comparison of custom and built-in uppercase strings: " + comparisonResult);

        // Verify with built-in String.equals()
        boolean equalsCheck = customUpperCase.equals(builtInUpperCase);
        System.out.println("Verification with String.equals(): " + equalsCheck);

        scanner.close();
    }
}
