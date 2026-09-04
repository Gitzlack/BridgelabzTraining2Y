import java.util.Scanner;

/**
 * Problem PC-1: Prime Number Checker
 * Checks whether a positive integer N > 1 is Prime or Not Prime.
 * Factors are tested only up to sqrt(N).
 */
public class PrimeNumberChecker {

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer N (> 1): ");
        int n = scanner.nextInt();

        if (isPrime(n)) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }

        // Sample checks from the assignment
        System.out.println("Example N = 61 -> " + (isPrime(61) ? "Prime" : "Not Prime"));
        System.out.println("Example N = 8 -> " + (isPrime(8) ? "Prime" : "Not Prime"));
        scanner.close();
    }
}
