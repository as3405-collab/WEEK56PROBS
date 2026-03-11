import java.util.Scanner;

public class WEEK56PROBS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names  = {"Amar", "Akbar", "Anthony"};
        int[]    ages   = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < 3; i++) {
            ages[i]    = input.nextInt();
            heights[i] = input.nextDouble();
        }

        int youngestIndex = 0;
        for (int i = 1; i < 3; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
        }

        int tallestIndex = 0;
        for (int i = 1; i < 3; i++) {
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("The youngest friend is " + names[youngestIndex] + " with age " + ages[youngestIndex]);
        System.out.println("The tallest friend is "  + names[tallestIndex]  + " with height " + heights[tallestIndex]);

        input.close();
    }
}