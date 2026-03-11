import java.util.Scanner;

public class WEEK56PROBS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int employees = 10;

        double[] salary         = new double[employees];
        double[] yearsOfService = new double[employees];

        double[] newSalary   = new double[employees];
        double[] bonusAmount = new double[employees];

        double totalBonus     = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        int i = 0;
        while (i < employees) {
            double sal = input.nextDouble();
            double yos = input.nextDouble();

            if (sal <= 0 || yos < 0) {
                System.out.println("Invalid input. Please enter again for employee " + (i + 1));
                continue;
            }

            salary[i]         = sal;
            yearsOfService[i] = yos;
            i++;
        }

        for (int j = 0; j < employees; j++) {
            if (yearsOfService[j] > 5) {
                bonusAmount[j] = salary[j] * 5.0 / 100;
            } else {
                bonusAmount[j] = salary[j] * 2.0 / 100;
            }

            newSalary[j]   = salary[j] + bonusAmount[j];
            totalBonus     += bonusAmount[j];
            totalOldSalary += salary[j];
            totalNewSalary += newSalary[j];
        }

        System.out.println("Total Bonus Payout: INR "    + totalBonus);
        System.out.println("Total Old Salary: INR "      + totalOldSalary);
        System.out.println("Total New Salary: INR "      + totalNewSalary);

        input.close();
    }
}