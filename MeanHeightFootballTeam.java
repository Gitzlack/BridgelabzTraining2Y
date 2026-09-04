import java.util.Scanner;

// Find the mean height of 11 football players
public class MeanHeightFootballTeam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int teamSize = 11;
        double[] heights = new double[teamSize];

        // Get height values from the user
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Height must be a number.");
                input.close();
                System.exit(1);
            }
            double height = input.nextDouble();
            if (height <= 0) {
                System.err.println("Invalid height. Height must be a positive number.");
                input.close();
                System.exit(1);
            }
            heights[i] = height;
        }

        // Sum all heights
        double sum = 0.0;
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Mean = sum of all elements / number of elements
        double meanHeight = sum / heights.length;
        System.out.println("Mean height of the football team: " + meanHeight);

        input.close();
    }
}
