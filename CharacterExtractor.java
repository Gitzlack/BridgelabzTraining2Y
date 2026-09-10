import java.util.Scanner;
import java.util.Arrays; // For comparing char arrays

class CharacterExtractor {

    /**
     * Extracts all characters from a string into a char array using charAt().
     *
     * @param text The input string.
     * @return A char array containing all characters of the string.
     */
    public static char[] getCharactersUsingCharAt(String text) {
        char[] characters = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }
        return characters;
    }

    /**
     * Compares two char arrays for equality.
     *
     * @param array1 The first char array.
     * @param array2 The second char array.
     * @return True if both arrays have the same length and elements, false otherwise.
     */
    public static boolean compareCharArrays(char[] array1, char[] array2) {
        if (array1.length != array2.length) {
            return false;
        }
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String userInputString = scanner.nextLine();

        // Get characters using user-defined method
        char[] customCharArray = getCharactersUsingCharAt(userInputString);
        System.out.println("Characters using custom method: " + Arrays.toString(customCharArray));

        // Get characters using built-in toCharArray() method
        char[] builtInCharArray = userInputString.toCharArray();
        System.out.println("Characters using toCharArray() method: " + Arrays.toString(builtInCharArray));

        // Compare the two char arrays
        boolean comparisonResult = compareCharArrays(customCharArray, builtInCharArray);
        System.out.println("Comparison of custom and built-in char arrays: " + comparisonResult);

        // Verify with built-in Arrays.equals() for char arrays
        boolean builtInArrayEqualsCheck = Arrays.equals(customCharArray, builtInCharArray);
        System.out.println("Verification with Arrays.equals(): " + builtInArrayEqualsCheck);

        scanner.close();
    }
}
