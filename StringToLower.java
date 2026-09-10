import java.util.Scanner;

class StringToLower {

    /**
     * Converts a string to lowercase using charAt() and ASCII value manipulation.
     *
     * @param text The input string.
     * @return A new string with all uppercase characters converted to lowercase.
     */
    public static String toLowerCaseCustom(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            // Check if the character is an uppercase letter
            if (ch >= 'A' && ch <= 'Z') {
                // Convert to lowercase by adding the ASCII difference
                result.append((char) (ch + 32));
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

        System.out.print("Enter a string to convert to lowercase: ");
        String userInputString = scanner.nextLine();

        // Convert using user-defined method
        String customLowerCase = toLowerCaseCustom(userInputString);
        System.out.println("Custom to lowercase: " + customLowerCase);

        // Convert using built-in toLowerCase() method
        String builtInLowerCase = userInputString.toLowerCase();
        System.out.println("Built-in toLowerCase(): " + builtInLowerCase);

        // Compare the two results
        boolean comparisonResult = compareStringsUsingCharAt(customLowerCase, builtInLowerCase);
        System.out.println("Comparison of custom and built-in lowercase strings: " + comparisonResult);

        // Verify with built-in String.equals()
        boolean equalsCheck = customLowerCase.equals(builtInLowerCase);
        System.out.println("Verification with String.equals(): " + equalsCheck);

        scanner.close();
    }
}
