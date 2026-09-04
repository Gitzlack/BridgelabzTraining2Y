import java.util.Scanner;

// Find bonus for 10 employees based on years of service and total payout
public class ZaraEmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int employeeCount = 10;
        final double highBonusRate = 0.05;
        final double lowBonusRate = 0.02;
        final int highBonusServiceYears = 5;

        double[] salary = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonusAmount = new double[employeeCount];
        double[] newSalary = new double[employeeCount];

        // Take salary and years of service; re-enter on invalid values
        for (int i = 0; i < salary.length; i++) {
            System.out.print("Enter salary of employee " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid salary. Please enter a positive number.");
                input.next();
                i--;
                continue;
            }
            double enteredSalary = input.nextDouble();

            System.out.print("Enter years of service of employee " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid years of service. Please enter a non-negative number.");
                input.next();
                i--;
                continue;
            }
            double enteredYears = input.nextDouble();

            if (enteredSalary <= 0 || enteredYears < 0) {
                System.err.println("Invalid input. Salary must be positive and years of service cannot be negative. Enter again.");
                i--;
                continue;
            }

            salary[i] = enteredSalary;
            yearsOfService[i] = enteredYears;
        }

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Calculate bonus and new salary for each employee
        for (int i = 0; i < salary.length; i++) {
            if (yearsOfService[i] > highBonusServiceYears) {
                bonusAmount[i] = salary[i] * highBonusRate;
            } else {
                bonusAmount[i] = salary[i] * lowBonusRate;
            }
            newSalary[i] = salary[i] + bonusAmount[i];
            totalBonus += bonusAmount[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);

        input.close();
    }
}
