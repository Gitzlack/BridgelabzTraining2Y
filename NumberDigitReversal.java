import java.util.Scanner;

/**
 * Problem PC-2: Number Digit Reversal
 * Reverses the digits of an integer using remainder and integer division.
 */
public class NumberDigitReversal {

    public static int reverseDigits(int n) {
        int sign = n < 0 ? -1 : 1;
        int remaining = Math.abs(n);
        int reversed = 0;
        while (remaining > 0) {
            int lastDigit = remaining % 10;
            reversed = reversed * 10 + lastDigit;
            remaining = remaining / 10;
        }
        return reversed * sign;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer N: ");
        int n = scanner.nextInt();
        System.out.println("Reversed number = " + reverseDigits(n));

        System.out.println("Example N = 1234 -> " + reverseDigits(1234));
        System.out.println("Example N = 806 -> " + reverseDigits(806));
        scanner.close();
    }
}
