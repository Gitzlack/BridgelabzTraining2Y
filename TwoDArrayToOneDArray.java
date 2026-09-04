import java.util.Scanner;

// Copy a 2D array into a single-dimension array
public class TwoDArrayToOneDArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Rows must be an integer.");
            input.close();
            System.exit(1);
        }
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Columns must be an integer.");
            input.close();
            System.exit(1);
        }
        int columns = input.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.err.println("Invalid dimensions. Rows and columns must be positive.");
            input.close();
            System.exit(1);
        }

        int[][] matrix = new int[rows][columns];

        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!input.hasNextInt()) {
                    System.err.println("Invalid input. Matrix elements must be integers.");
                    input.close();
                    System.exit(1);
                }
                matrix[i][j] = input.nextInt();
            }
        }

        // Copy 2D elements into a 1D array of size rows * columns
        int[] array = new int[rows * columns];
        int index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                array[index] = matrix[i][j];
                index++;
            }
        }

        System.out.println("2D Array:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("1D Array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        input.close();
    }
}
