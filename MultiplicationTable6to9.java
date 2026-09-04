import java.util.Scanner;

// Find the multiplication table of a number from 6 to 9
public class MultiplicationTable6to9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Please enter an integer.");
            input.close();
            System.exit(1);
        }
        int number = input.nextInt();

        int startMultiplier = 6;
        int endMultiplier = 9;
        int resultCount = endMultiplier - startMultiplier + 1;
        int[] multiplicationResult = new int[resultCount];

        // Store multiplication results for 6 through 9
        for (int i = startMultiplier; i <= endMultiplier; i++) {
            multiplicationResult[i - startMultiplier] = number * i;
        }

        // Display results from the array
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }

        input.close();
    }
}
