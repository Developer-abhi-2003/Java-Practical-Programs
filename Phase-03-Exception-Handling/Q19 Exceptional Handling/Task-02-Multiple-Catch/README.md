# Task 2 – Exception Handling Using Multiple Catch Blocks

## Aim

To write a Java program to demonstrate exception handling using multiple `catch` blocks.

## Objectives

- To understand the concept of multiple catch blocks.
- To handle different types of exceptions in a single program.
- To understand the use of `ArithmeticException` and `InputMismatchException`.
- To learn how Java identifies and executes the appropriate catch block.

## Theory

In Java, a single `try` block can be followed by multiple `catch` blocks to handle different types of exceptions.

Each `catch` block is designed to handle a particular type of exception.

When an exception occurs inside the `try` block, Java checks the available `catch` blocks in order and executes the first compatible one.

### Exceptions Demonstrated

**1. ArithmeticException**

Occurs during certain invalid arithmetic operations, such as integer division by zero.

**2. InputMismatchException**

Occurs when the input provided by the user does not match the expected data type.

For example, entering a string such as `abc` when an integer is expected using `Scanner.nextInt()`.

## Program Structure

```text
Task-02-Multiple-Catch/
│
├── README.md
│
└── src/
    └── Task2.java
```

## Source Code

### Task2.java

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Task2 {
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
        catch (InputMismatchException e) {
            System.out.println("Exception caught: Please enter integers only.");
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

### Case 2: InputMismatchException

```text
Enter Numerator : sd
Exception caught : Please enter intgers only.
Program continues normally.
```

### Case 3: ArithmeticException

```text
Enter Numerator : 4
Enter Denominator : 0
Exception caught : Cannot divide by zero.
Program continues normally.
```

## Explanation

1. The `Scanner` class is used to accept input from the user.
2. The `try` block contains the statements that may generate exceptions.
3. The first `catch` block handles `ArithmeticException`, which occurs when an integer is divided by zero.
4. The second `catch` block handles `InputMismatchException`, which occurs when the user enters an incorrect data type.
5. The reference variable `e` refers to the exception object and can be used to access its information.
6. Java executes only the first compatible `catch` block.
7. After handling the exception, the program continues with the statement following the catch blocks.

## Important Concepts

| Concept | Description |
|---|---|
| Multiple Catch Blocks | Multiple catch blocks used with a single try block |
| ArithmeticException | Handles certain invalid arithmetic operations |
| InputMismatchException | Handles input that does not match the expected type |
| Scanner | Accepts input from the user |
| e | Reference variable referring to the exception object |
| getMessage() | Returns the exception message |
| printStackTrace() | Prints exception details and the stack trace |

## Conclusion

In this practical, we successfully implemented exception handling using multiple `catch` blocks.

We demonstrated how Java handles `ArithmeticException` and `InputMismatchException` separately within a single program.

Thus, we learned how multiple catch blocks help handle different types of exceptions and maintain the normal flow of program execution.