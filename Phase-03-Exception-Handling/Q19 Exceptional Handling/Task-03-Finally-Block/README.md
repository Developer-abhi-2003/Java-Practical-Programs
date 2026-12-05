# Task 3 – Exception Handling Using the Finally Block

## Aim
To write a Java program demonstrating the use of the `finally` block in exception handling.

## Objectives
- To understand the purpose of the `finally` block.
- To execute cleanup operations using `finally`.
- To observe its execution during normal and exceptional conditions.

## Theory

The `finally` block in Java is used with `try-catch` statements. It normally executes whether an exception occurs or not.

It is generally used for cleanup operations, such as:
- Closing files.
- Closing database connections.
- Releasing resources.
- Closing input streams and scanners.

### Syntax

```java
try {
    // Code that may generate an exception
}
catch (ExceptionType e) {
    // Exception handling code
}
finally {
    // Cleanup code
}
```

## Program

**File Name:** `Task3.java`

```java
import java.util.Scanner;

public class Task3 {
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
        catch (java.util.InputMismatchException e) {
            System.out.println("Exception caught: Please enter integers only.");
        }
        finally {
            System.out.println("Finally block executed.");
            sc.close();
        }

        System.out.println("Program execution completed.");
    }
}
```

## Output

### Case 1: Normal Execution

**Input:**
```text
Enter numerator: 4
Enter denominator: 2
```

**Output:**
```text
Result: 2
Finally block executed.
Program execution completed.
```

### Case 2: ArithmeticException

**Input:**
```text
Enter numerator: 4
Enter denominator: 0
```

**Output:**
```text
Exception caught: Cannot divide by zero.
Finally block executed.
Program execution completed.
```

### Case 3: InputMismatchException

**Input:**
```text
Enter numerator: asdf
```

**Output:**
```text
Exception caught: Please enter integers only.
Finally block executed.
Program execution completed.
```

## Explanation

1. The `try` block contains statements that may generate exceptions.
2. The first `catch` block handles `ArithmeticException`, which occurs when an integer is divided by zero.
3. The second `catch` block handles `InputMismatchException`, which occurs when the user enters an invalid input instead of an integer.
4. The `finally` block executes after the `try-catch` execution, whether an exception occurs or not.
5. The `sc.close()` statement closes the Scanner resource.
6. The final print statement confirms that program execution has completed.

## Important Concepts

- **try:** Contains code that may generate an exception.
- **catch:** Handles an exception generated inside the `try` block.
- **finally:** Normally executes regardless of whether an exception occurs.
- **ArithmeticException:** Occurs during an invalid arithmetic operation, such as integer division by zero.
- **InputMismatchException:** Occurs when Scanner receives input that does not match the expected data type.

## Conclusion

The program successfully demonstrates the use of the `finally` block in Java exception handling. It executes in all three tested cases: normal execution, arithmetic exception, and invalid input. It also demonstrates how the `finally` block can be used to perform cleanup operations such as closing a Scanner.