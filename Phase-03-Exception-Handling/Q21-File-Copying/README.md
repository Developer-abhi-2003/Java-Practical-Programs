# Q21 – File Copying in Java

## Aim
Write a Java program to copy the contents of one file into another file.

## Objectives
- Understand file handling in Java.
- Learn to read data from a file using `FileInputStream`.
- Learn to write data into another file using `FileOutputStream`.
- Understand the End of File (EOF) condition.

## Theory

Java provides the `java.io` package to perform file input and output operations.

For this practical, we use the following classes:

### 1. FileInputStream
- Used to read data from a file in the form of bytes.
- Reads the file byte by byte.
- Its `read()` method returns `-1` when the end of the file is reached.

### 2. FileOutputStream
- Used to write data into a file in the form of bytes.
- Its `write()` method writes a byte to the destination file.
- If the destination file does not exist, Java creates it automatically.

### 3. IOException
- It is an exception that occurs during input/output operations.
- It is handled using a `try-catch` block.

## Source Code

**Q21.java**

```java
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Q21 {
    public static void main(String[] args) {

        try {
            FileInputStream fis = new FileInputStream("input.txt");
            FileOutputStream fos = new FileOutputStream("Output.txt");

            int data;

            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            fis.close();
            fos.close();

            System.out.println("File copied successfully.");
        }
        catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
```

## Input File

**input.txt**

```text
Hello! I am Abhishek Pandey & I am learning Java File Handling.
This is my Q21 practical program.
Java provides FileInputStream and FileOutputStream classes.
```

## Output

**Console Output:**

```text
File copied successfully.

Process finished with exit code 0
```

**Destination File:** `Output.txt`

The destination file contains the same content as `input.txt`.

## Working of the Program

1. `FileInputStream` opens the source file (`input.txt`) for reading.
2. `FileOutputStream` creates the destination file (`Output.txt`) for writing.
3. An integer variable `data` stores each byte read from the source file.
4. The `read()` method reads one byte at a time.
5. The `while` loop continues until `read()` returns `-1`, indicating the end of the file.
6. The `write()` method writes each byte into the destination file.
7. Both streams are closed after copying.
8. A success message is displayed.

## Important Concepts

- **File Handling:** Performing reading and writing operations on files.
- **Byte Stream:** A stream that handles data in the form of bytes.
- **EOF (End of File):** `-1` indicates that no more data is available to read.
- **FileInputStream:** Reads bytes from a file.
- **FileOutputStream:** Writes bytes into a file.
- **IOException:** Handles input/output-related errors.

## Conclusion

This practical demonstrates how to copy the contents of one file into another using Java's `FileInputStream` and `FileOutputStream` classes. It also helps understand byte streams, file operations, and EOF handling.
