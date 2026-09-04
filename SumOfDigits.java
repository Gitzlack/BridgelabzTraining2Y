import java.util.Scanner;

// Compute the sum of all digits of a number using an array
public class SumOfDigits {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Take input for a number
        System.out.print("Enter a number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Number. Please enter an integer.");
            input.close();
            System.exit(1);
        }
        int number = input.nextInt();

        // Validate the user input; negative values are not allowed
        if (number < 0) {
            System.err.println("Invalid Number.");
            input.close();
            System.exit(1);
        }

        // Find the count of digits in the number (zero has one digit)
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

        // Extract digits and store them in an array
        int[] digits = new int[count];
        int valueForDigits = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = valueForDigits % 10;
            valueForDigits /= 10;
        }

        // Find the sum of the digits
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }

        // Display the sum of the digits
        System.out.println("Sum of Digits: " + sum);

        input.close();
    }
}
