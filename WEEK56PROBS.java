import java.util.Scanner;

public class WEEK56PROBS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] numbers = new double[10];
        double total     = 0.0;
        int index        = 0;

        while (true) {
            double userEntry = input.nextDouble();

            if (userEntry <= 0) {
                break;
            }

            if (index == 10) {
                break;
            }

            numbers[index] = userEntry;
            index++;
        }

        System.out.print("Numbers entered: ");
        for (int i = 0; i < index; i++) {
            total += numbers[i];
            System.out.print(numbers[i] + " ");
        }

        System.out.println();
        System.out.println("The sum of all numbers is " + total);

        input.close();
    }
}