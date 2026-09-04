import java.util.Scanner;

// FizzBuzz from 0 to n, storing results in a String array
public class FizzBuzz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Please enter a positive integer.");
            input.close();
            System.exit(1);
        }
        int number = input.nextInt();

        if (number < 0) {
            System.err.println("Invalid number. Please enter a positive integer.");
            input.close();
            System.exit(1);
        }

        // Loop from 0 to the number (inclusive)
        String[] results = new String[number + 1];
        for (int i = 0; i <= number; i++) {
            if (i == 0) {
                results[i] = "0";
            } else if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }

        input.close();
    }
}
