import java.util.Scanner;

/**
 * Problem FC-1: Prime Number Flowchart
 *
 * ASCII flowchart of the prime-check algorithm (factors up to sqrt(N)):
 *
 *                    +------------------+
 *                    |      START       |
 *                    +--------+---------+
 *                             |
 *                             v
 *                    +--------+---------+
 *                    |    INPUT N       |
 *                    +--------+---------+
 *                             |
 *                             v
 *                      +------+------+
 *                      |  N <= 1 ?   |
 *                      +--+-------+--+
 *                    Yes  |       |  No
 *                         v       v
 *              +----------+    +--+------------------+
 *              | Not Prime|    | isPrime = true      |
 *              |   STOP   |    | i = 2               |
 *              +----------+    +----------+----------+
 *                                         |
 *                                         v
 *                              +----------+-----------+
 *                     +------->|  i * i <= N ?        |
 *                     |        +----+-----------+-----+
 *                     |          Yes|           |No
 *                     |             v           v
 *                     |      +------+------+  +-+------------------+
 *                     |      | N % i == 0? |  | isPrime == true?   |
 *                     |      +--+-------+--+  +--+------------+----+
 *                     |      Yes|       |No    Yes|            |No
 *                     |         v       v         v            v
 *                     |  +------+--+  i = i+1  +--+--+    +----+-----+
 *                     |  |isPrime= |     |     |Prime|    |Not Prime |
 *                     |  | false   |     |     |STOP |    |STOP      |
 *                     |  +----+----+     |     +-----+    +----------+
 *                     |       |          |
 *                     +-------+----------+
 *                             |
 *                             v  (after loop when isPrime became false,
 *                                 skip remaining factors and report Not Prime)
 */
public class PrimeNumberFlowchart {

    public static String checkPrime(int n) {
        if (n <= 1) {
            return "Not Prime";
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return "Not Prime";
            }
        }
        return "Prime";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer N (> 1): ");
        int n = scanner.nextInt();
        System.out.println(checkPrime(n));
        scanner.close();
    }
}
