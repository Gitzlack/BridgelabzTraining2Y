import java.util.Scanner;

// Print the multiplication table of a number from 1 to 10 using an array
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get an integer input and store it in the number variable
        System.out.print("Enter a number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Please enter an integer.");
            input.close();
            System.exit(1);
        }
        int number = input.nextInt();

        // Array to store multiplication results from 1 to 10
        int tableSize = 10;
        int[] multiplicationTable = new int[tableSize];

        // Run a loop from 1 to 10 and store the results
        for (int i = 1; i <= tableSize; i++) {
            multiplicationTable[i - 1] = number * i;
        }

        // Display results from the array
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = i + 1;
            System.out.println(number + " * " + multiplier + " = " + multiplicationTable[i]);
        }

        input.close();
    }
}
