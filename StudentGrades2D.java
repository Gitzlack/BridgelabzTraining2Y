import java.util.Scanner;

// Compute percentage and grade using a 2D array for subject marks
public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Number of students must be a positive integer.");
            input.close();
            System.exit(1);
        }
        int numberOfStudents = input.nextInt();
        if (numberOfStudents <= 0) {
            System.err.println("Invalid input. Number of students must be a positive integer.");
            input.close();
            System.exit(1);
        }

        // marks[i][0] = Physics, [i][1] = Chemistry, [i][2] = Maths
        double[][] marks = new double[numberOfStudents][3];
        double[] percentages = new double[numberOfStudents];
        String[] grades = new String[numberOfStudents];

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter Physics marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid marks. Please enter a non-negative number.");
                input.next();
                i--;
                continue;
            }
            double physics = input.nextDouble();

            System.out.print("Enter Chemistry marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid marks. Please enter a non-negative number.");
                input.next();
                i--;
                continue;
            }
            double chemistry = input.nextDouble();

            System.out.print("Enter Maths marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid marks. Please enter a non-negative number.");
                input.next();
                i--;
                continue;
            }
            double maths = input.nextDouble();

            if (physics < 0 || chemistry < 0 || maths < 0) {
                System.err.println("Invalid marks. Marks cannot be negative. Enter again.");
                i--;
                continue;
            }

            marks[i][0] = physics;
            marks[i][1] = chemistry;
            marks[i][2] = maths;
        }

        for (int i = 0; i < marks.length; i++) {
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;

            if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else if (percentages[i] >= 40) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        System.out.println("Physics\tChemistry\tMaths\tPercentage\tGrade");
        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i][0] + "\t" + marks[i][1] + "\t\t" + marks[i][2] + "\t" + percentages[i] + "\t\t" + grades[i]);
        }

        input.close();
    }
}
