import java.util.Scanner;

// Store up to 10 positive numbers until 0 or a negative value, then show values and sum
public class StoreValuesAndSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array of 10 doubles and a running total
        final int maxSize = 10;
        double[] values = new double[maxSize];
        double total = 0.0;
        int index = 0;

        // Infinite loop until 0, negative, or array is full
        while (true) {
            if (index == maxSize) {
                break;
            }

            System.out.print("Enter a number (0 or negative to stop): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Please enter a number.");
                input.close();
                System.exit(1);
            }
            double enteredNumber = input.nextDouble();

            // Break if the user entered 0 or a negative number
            if (enteredNumber <= 0) {
                break;
            }

            values[index] = enteredNumber;
            index++;
        }

        // Add stored values to the total and display them
        System.out.println("Numbers entered:");
        for (int i = 0; i < index; i++) {
            System.out.println(values[i]);
            total += values[i];
        }

        System.out.println("Total: " + total);

        input.close();
    }
}
