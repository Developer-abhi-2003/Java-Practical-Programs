import java.util.InputMismatchException;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Numerator : ");
            int a = sc.nextInt();

            System.out.print("\nEnter Denominator : ");
            int b = sc.nextInt();

            int result = a/b;
            System.out.println("\nResult : " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught : Cannot divide by zero.");
        }
        catch (InputMismatchException e) {
            System.out.println("Exception caught : Please enter intgers only.");
        }
        System.out.println("Program continues normally.");
        sc.close();
    }
}