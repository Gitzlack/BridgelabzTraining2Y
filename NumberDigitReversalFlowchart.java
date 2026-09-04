import java.util.Scanner;

/**
 * Problem FC-2: Number Digit Reversal Flowchart
 *
 * ASCII flowchart:
 *
 *              +------------------+
 *              |      START       |
 *              +--------+---------+
 *                       |
 *                       v
 *              +--------+---------+
 *              |    INPUT N       |
 *              | reversed = 0     |
 *              +--------+---------+
 *                       |
 *                       v
 *              +--------+---------+
 *         +--->|   N > 0 ?        |
 *         |    +----+-------+-----+
 *         |      Yes|       |No
 *         |         v       v
 *         |  +------+----+  +------------------+
 *         |  | digit=N%10|  | OUTPUT reversed  |
 *         |  | reversed =|  |      STOP        |
 *         |  | reversed*10| +------------------+
 *         |  |   + digit |
 *         |  | N = N / 10|
 *         |  +-----+-----+
 *         |        |
 *         +--------+
 */
public class NumberDigitReversalFlowchart {

    public static int reverseDigits(int n) {
        int remaining = n;
        int reversed = 0;
        while (remaining > 0) {
            int lastDigit = remaining % 10;
            reversed = reversed * 10 + lastDigit;
            remaining = remaining / 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a non-negative integer N: ");
        int n = scanner.nextInt();
        System.out.println("Reversed number = " + reverseDigits(n));
        scanner.close();
    }
}
