import java.util.Scanner;

// Store digits of a number and find the largest and second largest digit
public class LargestSecondLargestDigit {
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

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        int valueForDigits = number;

        // Zero has a single digit
        if (valueForDigits == 0) {
            digits[index] = 0;
            index++;
        }

        // Extract digits until the number becomes 0 or the array is full
        while (valueForDigits != 0) {
            digits[index] = valueForDigits % 10;
            valueForDigits /= 10;
            index++;
            if (index == maxDigit) {
                break;
            }
        }

        int largest = 0;
        int secondLargest = 0;

        // Find the largest and second largest digit among stored digits
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);

        input.close();
    }
}
