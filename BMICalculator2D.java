import java.util.Scanner;

// Find BMI and weight status using a 2D array for weight, height, and BMI
public class BMICalculator2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Number of persons must be a positive integer.");
            input.close();
            System.exit(1);
        }
        int number = input.nextInt();
        if (number <= 0) {
            System.err.println("Invalid input. Number of persons must be a positive integer.");
            input.close();
            System.exit(1);
        }

        // personData[i][0] = weight, [i][1] = height (cm), [i][2] = BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < personData.length; i++) {
            System.out.print("Enter weight of person " + (i + 1) + " (in kg): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid weight. Please enter a positive number.");
                input.next();
                i--;
                continue;
            }
            double enteredWeight = input.nextDouble();

            System.out.print("Enter height of person " + (i + 1) + " (in cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid height. Please enter a positive number.");
                input.next();
                i--;
                continue;
            }
            double enteredHeight = input.nextDouble();

            if (enteredWeight <= 0 || enteredHeight <= 0) {
                System.err.println("Invalid input. Weight and height must be positive. Enter again.");
                i--;
                continue;
            }

            personData[i][0] = enteredWeight;
            personData[i][1] = enteredHeight;
        }

        for (int i = 0; i < personData.length; i++) {
            double heightInMeters = personData[i][1] / 100.0;
            personData[i][2] = personData[i][0] / (heightInMeters * heightInMeters);

            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("Height(cm)\tWeight(kg)\tBMI\t\tStatus");
        for (int i = 0; i < personData.length; i++) {
            System.out.println(personData[i][1] + "\t\t" + personData[i][0] + "\t\t" + personData[i][2] + "\t" + weightStatus[i]);
        }

        input.close();
    }
}
