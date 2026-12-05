import java.util.Scanner;

public class Task6 {

    static void checkAge(int age) throws InvalidAgeException{
        if (age <= 18){
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("You are eligible.");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age = sc.nextInt();

        try {
            checkAge(age);
        }
        catch (InvalidAgeException e) {
            System.out.println("Exception caught : " + e.getMessage());
        }

        sc.close();
    }
}