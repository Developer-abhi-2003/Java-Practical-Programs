import java.util.InputMismatchException;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter numerator : ");
            int a = sc.nextInt();

            System.out.print("\nEnter denominator : ");
            int b = sc.nextInt();

            int result = a/b;
            System.out.println("\nResult : " + result);
        }
        catch (InputMismatchException e) {
            System.out.println("Exception caught : Please enter integers only.");
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught : Cannot divide by zero.");
        }
        finally {
            System.out.println("Finally block executed. ");
            sc.close();
        }
        System.out.println("Program execution completed.");
    }
}