import java.util.Scanner;

// Find BMI and weight status for a team of persons
public class BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Number of persons must be a positive integer.");
            input.close();
            System.exit(1);
        }
        int numberOfPersons = input.nextInt();
        if (numberOfPersons <= 0) {
            System.err.println("Invalid input. Number of persons must be a positive integer.");
            input.close();
            System.exit(1);
        }

        double[] weight = new double[numberOfPersons];
        double[] height = new double[numberOfPersons];
        double[] bmi = new double[numberOfPersons];
        String[] weightStatus = new String[numberOfPersons];

        // Take weight (kg) and height (cm) for each person
        for (int i = 0; i < weight.length; i++) {
            System.out.print("Enter weight of person " + (i + 1) + " (in kg): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid weight. Please enter a positive number.");
                input.close();
                System.exit(1);
            }
            double enteredWeight = input.nextDouble();
            if (enteredWeight <= 0) {
                System.err.println("Invalid weight. Weight must be a positive number.");
                input.close();
                System.exit(1);
            }

            System.out.print("Enter height of person " + (i + 1) + " (in cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid height. Please enter a positive number.");
                input.close();
                System.exit(1);
            }
            double enteredHeight = input.nextDouble();
            if (enteredHeight <= 0) {
                System.err.println("Invalid height. Height must be a positive number.");
                input.close();
                System.exit(1);
            }

            weight[i] = enteredWeight;
            height[i] = enteredHeight;
        }

        // Calculate BMI using height in meters and determine weight status
        for (int i = 0; i < bmi.length; i++) {
            double heightInMeters = height[i] / 100.0;
            bmi[i] = weight[i] / (heightInMeters * heightInMeters);

            if (bmi[i] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi[i] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("Height(cm)\tWeight(kg)\tBMI\t\tStatus");
        for (int i = 0; i < weight.length; i++) {
            System.out.println(height[i] + "\t\t" + weight[i] + "\t\t" + bmi[i] + "\t" + weightStatus[i]);
        }

        input.close();
    }
}
