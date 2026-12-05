# Task 6 – User-Defined Exception in Java

## Aim
To write a Java program demonstrating how to create and use a user-defined exception.

## Objectives
- To understand user-defined exceptions in Java.
- To learn how to create a custom exception class.
- To understand the use of `extends Exception`.
- To throw and handle custom exceptions using `throw`, `throws`, and `try-catch`.

## Theory

A user-defined exception is an exception created by a programmer to handle application-specific error conditions.

Java provides built-in exceptions such as `ArithmeticException`, `IOException`, and `NullPointerException`. However, sometimes these built-in exceptions are not sufficient to represent specific application requirements.

In such situations, programmers can create their own exception classes.

A custom checked exception can be created by extending the `Exception` class.

### Syntax

```java
class CustomException extends Exception {

    public CustomException(String message) {
        super(message);
    }
}
```

Here:
- `CustomException` is the name of the custom exception class.
- `extends Exception` makes it a checked exception.
- `super(message)` passes the message to the parent `Exception` class constructor.

## Program

### File 1: InvalidAgeException.java

```java
public class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}
```

### File 2: Task6.java

```java
import java.util.Scanner;

public class Task6 {

    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("You are eligible.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        try {
            checkAge(age);
        }
        catch (InvalidAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        sc.close();
    }
}
```

## Output

### Case 1: Valid Age

**Input:**
```text
Enter your age: 55
```

**Output:**
```text
You are eligible.
```

### Case 2: Invalid Age

**Input:**
```text
Enter your age: 12
```

**Output:**
```text
Exception caught: Age must be 18 or above.
```

## Explanation

1. First, a custom exception class named `InvalidAgeException` is created.
2. The custom exception class extends the built-in `Exception` class.
3. Its constructor accepts a message and passes it to the parent class using `super(message)`.
4. The `checkAge()` method checks whether the given age is below 18.
5. If the age is below 18, the `throw` keyword creates and throws an `InvalidAgeException` object.
6. The `throws` keyword in the method declaration indicates that the method may throw `InvalidAgeException`.
7. The `main()` method calls `checkAge()` inside a `try` block.
8. The `catch` block catches the custom exception and displays its message using `getMessage()`.

## Important Concepts

- **User-Defined Exception:** An exception created by a programmer to handle application-specific error conditions.
- **extends Exception:** Used to create a custom checked exception.
- **Constructor:** Initializes the custom exception object.
- **super(message):** Calls the parent class constructor and passes the exception message.
- **throw:** Explicitly throws an exception object.
- **throws:** Declares the exception that a method may throw.
- **getMessage():** Retrieves the exception message.

## Conclusion

The program successfully demonstrates the creation and handling of a user-defined exception in Java. It creates a custom `InvalidAgeException` class and throws the exception when the user's age is below 18. The exception is handled using a `try-catch` block.