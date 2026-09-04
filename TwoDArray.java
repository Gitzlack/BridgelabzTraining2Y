import java.util.Scanner;

// Create a 2D array, display its elements, and calculate their sum
public class TwoDArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take the number of rows
        System.out.print("Enter number of rows: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Rows must be an integer.");
            input.close();
            System.exit(1);
        }
        int rows = input.nextInt();

        // Take the number of columns
        System.out.print("Enter number of columns: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Columns must be an integer.");
            input.close();
            System.exit(1);
        }
        int columns = input.nextInt();

        // Validate dimensions
        if (rows <= 0 || columns <= 0) {
            System.err.println("Invalid dimensions. Rows and columns must be positive.");
            input.close();
            System.exit(1);
        }

        // Create the 2D array (matrix)
        int[][] arr = new int[rows][columns];

        // Input the elements of the 2D array
        System.out.println("Enter the elements of the 2D Array: ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (!input.hasNextInt()) {
                    System.err.println("Invalid input. Matrix elements must be integers.");
                    input.close();
                    System.exit(1);
                }
                arr[i][j] = input.nextInt();
            }
        }

        // Display the matrix and calculate the sum of all elements
        int sum = 0;
        System.out.println("The elements of the 2D Array are: ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
                sum += arr[i][j];
            }
            System.out.println();
        }

        System.out.println("The sum of the elements of the 2D Array is: " + sum);

        input.close();
    }
}
