import java.util.Scanner;

// Save odd and even numbers from 1 to n into separate arrays and print them
public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Please enter a natural number.");
            input.close();
            System.exit(1);
        }
        int number = input.nextInt();

        // Natural numbers are positive integers starting from 1
        if (number < 1) {
            System.err.println("Error: Not a natural number.");
            input.close();
            System.exit(1);
        }

        int arraySize = number / 2 + 1;
        int[] evenNumbers = new int[arraySize];
        int[] oddNumbers = new int[arraySize];
        int evenIndex = 0;
        int oddIndex = 0;

        // Save odd or even values from 1 to number
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }
        System.out.println();

        System.out.print("Even numbers: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();

        input.close();
    }
}
