# Task 5 – Exception Handling Using the `throws` Keyword

## Aim
To write a Java program demonstrating the use of the `throws` keyword to declare an exception.

## Objectives
- To understand the purpose of the `throws` keyword.
- To learn how to declare exceptions in method declarations.
- To understand how exceptions are propagated to the calling method.
- To handle checked exceptions using a `try-catch` block.

## Theory

The `throws` keyword in Java is used in a method declaration to specify the exceptions that the method may throw during execution.

It informs the calling method that a particular exception may occur and must be handled or declared further.

The `throws` keyword is commonly used with checked exceptions such as `IOException` and `SQLException`.

### Syntax

```java
returnType methodName() throws ExceptionType {
    // Method body
}
```

## Program

**File Name:** `Task5.java`

```java
import java.io.IOException;

public class Task5 {

    static void checkFile() throws IOException {
        throw new IOException("File could not be accessed.");
    }

    public static void main(String[] args) {

        try {
            checkFile();
        }
        catch (IOException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program execution completed.");
    }
}
```

## Output

```text
Exception caught: File could not be accessed.
Program execution completed.

Process finished with exit code 0
```

## Explanation

1. The `IOException` class is imported from the `java.io` package.
2. The `checkFile()` method is declared using `throws IOException`.
3. Inside the method, the `throw` keyword explicitly creates and throws an `IOException` object.
4. The `main()` method calls `checkFile()` inside a `try` block.
5. The exception is propagated to the calling method, `main()`.
6. The `catch` block catches the `IOException` and displays its message using `getMessage()`.
7. After handling the exception, the program continues and displays the completion message.

## Important Concepts

- **throws:** Declares the exceptions that a method may throw.
- **throw:** Explicitly throws an exception object.
- **IOException:** A checked exception related to input/output operations.
- **Checked Exception:** An exception that the compiler requires the programmer to handle or declare.
- **Exception Propagation:** The process through which an exception moves from the method where it occurs to its caller.
- **getMessage():** Returns the detail message associated with an exception.

## Difference Between `throw` and `throws`

| throw | throws |
|---|---|
| Used to explicitly throw an exception. | Used to declare possible exceptions. |
| Used inside a method or block. | Used in a method declaration. |
| Followed by an exception object. | Followed by exception class names. |
| Throws an exception during execution. | Informs the caller about possible exceptions. |

## Conclusion

The program successfully demonstrates the use of the `throws` keyword in Java. It declares an `IOException` in the method declaration, propagates the exception to the calling method, and handles it using a `try-catch` block.