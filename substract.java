import java.util.Scanner;


public class substract {

    Scanner scanner = new Scanner(System.in);
    int num1;
    int num2;

    // Prompt and read first integer
    System.out.print("Enter first integer: ");
    num1 = scanner.nextInt();


    System.out.print("Enter second integer: ");
    num2 = scanner.nextInt();



    // Calculate sum
    int sub = num1 - num2 ;
    // Display result
    System.out.println("The sun of " + num1 + ", " + num2 +  " is: " + sub;
}