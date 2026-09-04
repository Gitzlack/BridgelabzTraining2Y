import java.util.Scanner;

// Find the frequency of each digit in a number using arrays
public class DigitFrequency {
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

        int[] digits = new int[count];
        int valueForDigits = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = valueForDigits % 10;
            valueForDigits /= 10;
        }

        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        System.out.println("Digit\tFrequency");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + "\t" + frequency[i]);
            }
        }

        input.close();
    }
}
