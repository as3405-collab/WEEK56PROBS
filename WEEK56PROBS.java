import java.util.Scanner;

public class WEEK56PROBS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define an array of 10 integer elements for student ages
        int[] ages = new int[10];

        // Take user input for each student's age
        for (int i = 0; i < ages.length; i++) {
            ages[i] = input.nextInt();
        }

        // Loop through the array and check voting eligibility
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= 18) {
                System.out.println("The student with the age " + ages[i] + " can vote");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote");
            }
        }

        input.close();
    }
}