# Task 1 – Basic Exception Handling Using try-catch

## Aim

To write a Java program to demonstrate basic exception handling using the `try` and `catch` blocks.

## Objectives

- To understand the concept of exception handling in Java.
- To learn the use of `try` and `catch` blocks.
- To understand how Java handles arithmetic exceptions.
- To learn how a program can continue execution after handling an exception.

## Theory

An **exception** is an unwanted event that occurs during program execution and disrupts the normal flow of instructions.

Java provides an exception-handling mechanism to handle runtime errors and maintain the normal flow of a program.

The `try` and `catch` blocks are two important components of exception handling.

### 1. try Block

The `try` block contains statements that may generate an exception.

### 2. catch Block

The `catch` block handles the exception generated inside the corresponding `try` block.

### 3. ArithmeticException

`ArithmeticException` is an unchecked exception that occurs during certain invalid arithmetic operations, such as integer division by zero.

## Program Structure

```text
Task-01-Basic-Try-Catch/
│
├── README.md
│
└── src/
    └── Task1.java
```

## Source Code

### Task1.java

```java
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter numerator: ");
            int a = sc.nextInt();

            System.out.print("Enter denominator: ");
            int b = sc.nextInt();

            int result = a / b;

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught: Cannot divide by zero.");
        }

        System.out.println("Program continues normally.");

        sc.close();
    }
}
```

## Output

### Case 1: Normal Execution

```text
Enter Numerator : 4
Enter Denominator : 2
Result : 2
Program continues normally.
```

### Case 2: ArithmeticException

```text
Enter Numerator : 4
Enter Denominator : 0
Exception caught : Cannot divide by zero.
Program continues normally
```

## Explanation

1. The `Scanner` class is used to accept input from the user.
2. The `try` block contains the division operation.
3. The numerator and denominator are stored in integer variables.
4. When the denominator is zero, Java generates an `ArithmeticException`.
5. The `catch (ArithmeticException e)` block catches and handles the exception.
6. The exception message is displayed to the user.
7. After handling the exception, execution continues with the statement following the `catch` block.

## Important Concepts

| Concept | Description |
|---|---|
| Exception | An event that disrupts normal program execution |
| try | Contains code that may generate an exception |
| catch | Handles a matching exception |
| ArithmeticException | Occurs during certain invalid arithmetic operations |
| Scanner | Used to accept user input |
| e | Reference variable that refers to the caught exception object |

## Conclusion

In this practical, we successfully implemented basic exception handling using the `try` and `catch` blocks.

We demonstrated how Java handles an `ArithmeticException` when attempting to divide an integer by zero. We also learned that after an exception is successfully handled, the program can continue its normal execution.