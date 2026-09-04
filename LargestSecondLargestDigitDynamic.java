import java.util.Scanner;

// Store all digits by growing the array, then find largest and second largest
public class LargestSecondLargestDigitDynamic {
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

        if (valueForDigits == 0) {
            digits[index] = 0;
            index++;
        }

        // Extract all digits; grow the array by 10 when it is full
        while (valueForDigits != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index] = valueForDigits % 10;
            valueForDigits /= 10;
            index++;
        }

        int largest = 0;
        int secondLargest = 0;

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
