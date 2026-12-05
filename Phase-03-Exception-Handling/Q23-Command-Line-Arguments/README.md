# Q23 – Command-Line Arguments in Java

## Aim
Write a Java program to demonstrate command-line value passing.

## Objectives
- Understand command-line arguments in Java.
- Learn how to pass values during program execution.
- Understand the use of the `String[] args` parameter.
- Access individual command-line arguments using array indexing.

## Theory

Command-line arguments are values passed to a Java program when it is executed.

These arguments allow users to provide input to a program without using the `Scanner` class or taking input interactively from the keyboard.

In Java, command-line arguments are received through the `String[] args` parameter of the `main()` method.

### Main Method Syntax

```java
public static void main(String[] args)
```

**Explanation:**

- `public`: Makes the main method accessible to the JVM.
- `static`: Allows the JVM to call the method without creating an object.
- `void`: Indicates that the method does not return any value.
- `String[]`: Represents an array of strings.
- `args`: Stores the command-line arguments passed to the program.

### Accessing Command-Line Arguments

Arguments are stored in an array and accessed using their index numbers.

| Argument | Array Index |
|---|---|
| First argument | `args[0]` |
| Second argument | `args[1]` |
| Third argument | `args[2]` |

**Important:** Array indexing in Java starts from 0.

### Data Type of Command-Line Arguments

All command-line arguments are received as strings, even if numeric values are passed.

For example, if we pass `20`, Java receives it as `"20"`.

To convert a string into an integer, we can use:

```java
Integer.parseInt(args[1]);
```

## Source Code

**Q23.java**

```java
public class Q23 {
    public static void main(String[] args) {

        System.out.println("First Argument: " + args[0]);
        System.out.println("Second Argument: " + args[1]);
        System.out.println("Third Argument: " + args[2]);

    }
}
```

## Program Execution

In IntelliJ IDEA:

1. Open Run → Edit Configurations.
2. Select the Q23 run configuration.
3. Enter the following values in the Program Arguments field:

```text
Abhishek 20 BCA
```

4. Click Apply and Run.

## Output

```text
First Argument : Abhishek
Second Argument : 20
Third Argument : BCA

Process finished with exit code 0
```

## Working of the Program

1. The JVM calls the `main()` method when the program starts.
2. The command-line values are stored in the `String[] args` array.
3. The first argument is accessed using `args[0]`.
4. The second argument is accessed using `args[1]`.
5. The third argument is accessed using `args[2]`.
6. The `System.out.println()` statements display the values on the console.

## Important Concepts

- **Command-Line Arguments:** Values supplied to a program during execution.
- **String Array:** Stores all command-line arguments as strings.
- **Array Indexing:** Used to access individual arguments.
- **Integer.parseInt():** Converts a numeric string into an integer.
- **main() Method:** Entry point of a Java application.

## Conclusion

This practical demonstrates how to pass values to a Java program using command-line arguments. It explains how the `String[] args` parameter stores the arguments and how individual values can be accessed using array indexing.