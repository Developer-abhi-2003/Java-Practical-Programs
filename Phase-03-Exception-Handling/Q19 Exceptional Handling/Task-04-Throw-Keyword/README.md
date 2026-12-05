# Task 4 – Exception Handling Using the `throw` Keyword

## Aim
To write a Java program demonstrating the use of the `throw` keyword to explicitly throw an exception.

## Objectives
- To understand the purpose of the `throw` keyword.
- To learn how to explicitly generate an exception.
- To handle the generated exception using a `catch` block.

## Theory

The `throw` keyword in Java is used to explicitly throw an exception from a method or block of code.

It allows programmers to generate exceptions when a particular condition is not satisfied.

For example, if a user is below 18 years of age, a program can explicitly throw an exception indicating that the user is not eligible to vote.

### Syntax

```java
throw new ExceptionType("Exception message");
```

Here:
- `throw` is the keyword used to throw an exception.
- `new` creates a new exception object.
- `ExceptionType` specifies the type of exception.
- The message describes the reason for the exception.

## Program

**File Name:** `Task4.java`

```java
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        try {
            if (age < 18) {
                throw new IllegalArgumentException("You are not eligible to vote.");
            }

            System.out.println("You are eligible to vote.");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        sc.close();
    }
}
```

## Output

### Case 1: Eligible Age

**Input:**
```text
Enter your age: 23
```

**Output:**
```text
You are eligible to vote.
```

### Case 2: Underage

**Input:**
```text
Enter your age: 12
```

**Output:**
```text
Exception caught: You are not eligible to vote.
```

## Explanation

1. The program accepts the user's age using the Scanner class.
2. The `try` block checks whether the age is below 18.
3. If the age is below 18, the `throw` keyword explicitly generates an `IllegalArgumentException`.
4. The thrown exception immediately stops the remaining normal execution inside the `try` block.
5. The `catch` block catches the `IllegalArgumentException`.
6. The `getMessage()` method retrieves the message associated with the exception.
7. If the age is 18 or above, the program displays that the user is eligible to vote.

## Important Concepts

- **throw:** Used to explicitly throw an exception.
- **new:** Creates an exception object.
- **IllegalArgumentException:** An unchecked exception indicating that a method or operation has received an inappropriate argument.
- **getMessage():** Returns the detail message associated with an exception.
- **catch:** Handles the exception thrown inside the `try` block.

## Conclusion

The program successfully demonstrates the use of the `throw` keyword in Java. It explicitly throws an `IllegalArgumentException` when the user's age is below 18 and handles the exception using a `catch` block.