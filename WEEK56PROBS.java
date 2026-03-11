import java.util.Scanner;

public class WEEK56PROBS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = Math.abs(input.nextInt());

        int digitCount = 0;
        int temp       = number;
        if (temp == 0) {
            digitCount = 1;
        } else {
            while (temp != 0) {
                digitCount++;
                temp = temp / 10;
            }
        }

        int[] digitsArray = new int[digitCount];
        temp = number;
        for (int i = digitCount - 1; i >= 0; i--) {
            digitsArray[i] = temp % 10;
            temp           = temp / 10;
        }

        int[] frequency = new int[10];
        for (int i = 0; i < digitCount; i++) {
            frequency[digitsArray[i]]++;
        }

        System.out.println("Digit frequencies in the number " + number + ":");
        for (int d = 0; d <= 9; d++) {
            if (frequency[d] > 0) {
                System.out.println("Digit " + d + " appears " + frequency[d] + " time(s)");
            }
        }

        input.close();
    }
}