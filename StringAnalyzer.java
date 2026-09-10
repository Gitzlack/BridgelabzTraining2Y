import java.util.Scanner;

// Find all occurrences of a character in a string using charAt()
public class StringAnalyzer {
    // Find all indexes of a character in a string and return them in an array
    public static int[] findAllIndexes(String text, char ch) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ch) {
                count++;
            }
        }

        int[] indexes = new int[count];
        int j = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ch) {
                indexes[j] = i;
                j++;
            }
        }
        return indexes;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a text: ");
        String text = input.nextLine();

        System.out.print("Enter a character to find the occurrences: ");
        String characterInput = input.next();
        if (characterInput.length() == 0) {
            System.err.println("Invalid input. Please enter a character.");
            input.close();
            System.exit(1);
        }
        char ch = characterInput.charAt(0);

        int[] indexes = findAllIndexes(text, ch);

        System.out.println("Indexes of the character '" + ch + "': ");
        for (int i = 0; i < indexes.length; i++) {
            System.out.print(indexes[i] + " ");
        }
        System.out.println();

        input.close();
    }
}
