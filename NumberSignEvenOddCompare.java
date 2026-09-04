import java.util.Scanner;

// Classify 5 numbers as positive/negative/zero, even/odd, and compare first vs last
public class NumberSignEvenOddCompare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Integer array of 5 elements
        final int size = 5;
        int[] numbers = new int[size];

        // Get user input and store in the array
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Please enter an integer.");
                input.close();
                System.exit(1);
            }
            numbers[i] = input.nextInt();
        }

        // Classify each number
        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];
            if (number > 0) {
                if (number % 2 == 0) {
                    System.out.println(number + " is positive and even.");
                } else {
                    System.out.println(number + " is positive and odd.");
                }
            } else if (number < 0) {
                System.out.println(number + " is negative.");
            } else {
                System.out.println(number + " is zero.");
            }
        }

        // Compare the first and last elements of the array
        int firstElement = numbers[0];
        int lastElement = numbers[numbers.length - 1];
        if (firstElement == lastElement) {
            System.out.println("First and last elements are equal.");
        } else if (firstElement > lastElement) {
            System.out.println("First element is greater than the last element.");
        } else {
            System.out.println("First element is less than the last element.");
        }

        input.close();
    }
}
