import java.util.Scanner;

public class Assignmentchahinaz {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num1;
        int num2;
        int num3;

        // Prompt and read first integer
        System.out.print("Enter first integer: ");
        num1 = scanner.nextInt();


        System.out.print("Enter second integer: ");
        num2 = scanner.nextInt();

        // Prompt and read third integer
        System.out.print("Enter third integer: ");
        num3 = scanner.nextInt();

        // Calculate sum
        int sum = num1 + num2 + num3;

        // Display result
        System.out.println("The sum of " + num1 + ", " + num2 + ", and " + num3 + " is: " + sum);

        }

}
