import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age : ");
        int age = sc.nextInt();

        try {
            if (age < 18)
                throw new IllegalArgumentException("You are not eligible to vote.");

            System.out.println("You are eligible to vote.");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Exception caught : " + e.getMessage());
        }
        sc.close();
    }
}