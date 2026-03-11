import java.util.Scanner;

public class WEEK56PROBS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is Positive and Even");
                } else {
                    System.out.println(numbers[i] + " is Positive and Odd");
                }
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is Negative");
            } else {
                System.out.println(numbers[i] + " is Zero");
            }
        }

        int first = numbers[0];
        int last  = numbers[numbers.length - 1];

        if (first == last) {
            System.out.println("The first and last elements are equal: " + first + " = " + last);
        } else if (first > last) {
            System.out.println("The first element " + first + " is greater than the last element " + last);
        } else {
            System.out.println("The first element " + first + " is less than the last element " + last);
        }

        input.close();
    }
}