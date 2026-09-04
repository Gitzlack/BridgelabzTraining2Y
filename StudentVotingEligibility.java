import java.util.Scanner;

// Check voting eligibility for 10 students based on age
public class StudentVotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define an array of 10 integer elements for student ages
        final int studentCount = 10;
        int[] ages = new int[studentCount];

        // Take user input for each student's age
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid age. Please enter an integer.");
                input.close();
                System.exit(1);
            }
            ages[i] = input.nextInt();
        }

        // Loop through ages using length and print voting eligibility
        for (int i = 0; i < ages.length; i++) {
            int age = ages[i];
            if (age < 0) {
                System.out.println("Invalid age");
            } else if (age >= 18) {
                System.out.println("The student with the age " + age + " can vote.");
            } else {
                System.out.println("The student with the age " + age + " cannot vote.");
            }
        }

        input.close();
    }
}
