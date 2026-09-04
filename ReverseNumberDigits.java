import java.util.Scanner;

// Reverse a number by storing its digits in an array and printing them in reverse
public class ReverseNumberDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Number. Please enter an integer.");
            input.close();
            System.exit(1);
        }
        int number = input.nextInt();

        if (number < 0) {
            System.err.println("Invalid Number.");
            input.close();
            System.exit(1);
        }

        // Count digits in the number
        int count = 0;
        int temp = number;
        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp /= 10;
            }
        }

        // Store digits from least significant to most significant
        int[] digits = new int[count];
        int valueForDigits = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = valueForDigits % 10;
            valueForDigits /= 10;
        }

        // Reverse the digits array
        int[] reversedDigits = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversedDigits[i] = digits[digits.length - 1 - i];
        }

        System.out.print("Digits in reverse order: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();

        input.close();
    }
}
