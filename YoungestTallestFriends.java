import java.util.Scanner;

// Find the youngest and tallest among Amar, Akbar, and Anthony
public class YoungestTallestFriends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] friends = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[friends.length];
        double[] heights = new double[friends.length];

        // Take age and height for each friend
        for (int i = 0; i < friends.length; i++) {
            System.out.print("Enter age of " + friends[i] + ": ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid age. Age must be a positive integer.");
                input.close();
                System.exit(1);
            }
            int age = input.nextInt();
            if (age <= 0) {
                System.err.println("Invalid age. Age must be a positive integer.");
                input.close();
                System.exit(1);
            }
            ages[i] = age;

            System.out.print("Enter height of " + friends[i] + " (in cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid height. Height must be a positive number.");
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

        // Find the youngest friend
        int youngestIndex = 0;
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
        }

        // Find the tallest friend
        int tallestIndex = 0;
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("Youngest friend: " + friends[youngestIndex] + " (age " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend: " + friends[tallestIndex] + " (height " + heights[tallestIndex] + ")");

        input.close();
    }
}
