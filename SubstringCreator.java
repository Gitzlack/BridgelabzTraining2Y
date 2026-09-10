import java.util.Scanner;

class SubstringCreator {

    /**
     * Creates a substring from a given string using the charAt() method.
     *
     * @param originalString The original string.
     * @param startIndex The starting index (inclusive).
     * @param endIndex The ending index (exclusive).
     * @return The created substring.
     * @throws StringIndexOutOfBoundsException if startIndex or endIndex are out of bounds.
     * @throws IllegalArgumentException if startIndex is greater than endIndex.
     */
    public static String createSubstringUsingCharAt(String originalString, int startIndex, int endIndex) {
        if (startIndex < 0 || endIndex > originalString.length() || startIndex > endIndex) {
            if (startIndex < 0 || startIndex > originalString.length()) {
                throw new StringIndexOutOfBoundsException("Start index out of bounds: " + startIndex);
            }
            if (endIndex < 0 || endIndex > originalString.length()) {
                throw new StringIndexOutOfBoundsException("End index out of bounds: " + endIndex);
            }
            if (startIndex > endIndex) {
                throw new IllegalArgumentException("Start index cannot be greater than end index.");
            }
        }

        StringBuilder substringBuilder = new StringBuilder();
        for (int i = startIndex; i < endIndex; i++) {
            substringBuilder.append(originalString.charAt(i));
        }
        return substringBuilder.toString();
    }

    /**
     * Compares two strings character by character using charAt() method.
     * This method is reused from Problem 1.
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

        System.out.print("Enter the original string: ");
        String originalString = scanner.nextLine();

        System.out.print("Enter the start index for substring: ");
        int startIndex = scanner.nextInt();

        System.out.print("Enter the end index for substring: ");
        int endIndex = scanner.nextInt();

        String customSubstring = null;
        try {
            customSubstring = createSubstringUsingCharAt(originalString, startIndex, endIndex);
            System.out.println("Custom substring (using charAt()): " + customSubstring);
        } catch (StringIndexOutOfBoundsException | IllegalArgumentException e) {
            System.err.println("Error creating custom substring: " + e.getMessage());
        }


        String builtInSubstring = null;
        try {
            builtInSubstring = originalString.substring(startIndex, endIndex);
            System.out.println("Built-in substring() method result: " + builtInSubstring);
        } catch (StringIndexOutOfBoundsException | IllegalArgumentException e) {
            System.err.println("Error creating built-in substring: " + e.getMessage());
        }

        // Compare the two substrings if both were successfully created
        if (customSubstring != null && builtInSubstring != null) {
            boolean comparisonResult = compareStringsUsingCharAt(customSubstring, builtInSubstring);
            System.out.println("Comparison of custom and built-in substrings: " + comparisonResult);
        } else {
            System.out.println("Cannot compare substrings due to errors in creation.");
        }

        scanner.close();
    }
}
