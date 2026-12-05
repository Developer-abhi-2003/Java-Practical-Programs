# Q20 – Read Data from Console and Store It in a File

## Aim
To write a Java program that reads data from the console and stores it in a file in secondary storage.

## Objectives
- To understand file handling in Java.
- To accept input from the user using the Scanner class.
- To write data into a file using the FileWriter class.
- To understand how to create and store data in a text file.

## Theory

File handling in Java allows programs to create, read, write, and modify files stored on secondary storage devices.

Java provides several classes for file handling through the `java.io` package.

In this program, we use the `FileWriter` class to write user-entered data into a text file.

### Classes and Methods Used

**1. Scanner**

The Scanner class is used to accept input from the console.

```java
Scanner sc = new Scanner(System.in);
```

**2. FileWriter**

The FileWriter class is used to write character data into a file.

```java
FileWriter fw = new FileWriter("output.txt");
```

If the file does not exist, it is created automatically.

**3. write()**

The `write()` method writes the given data into the file.

```java
fw.write(data);
```

**4. close()**

The `close()` method closes the file and releases its associated resources.

```java
fw.close();
```

**5. IOException**

IOException is used to handle input/output errors that may occur during file operations.

## Program

**File Name:** `Q20.java`

```java
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Q20 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter data to store in file: ");
        String data = sc.nextLine();

        try {
            FileWriter fw = new FileWriter("output.txt");

            fw.write(data);
            fw.close();

            System.out.println("Data successfully stored in file.");
        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
```

## Output

### Console Output

**Input:**
```text
Enter data to store in file:
Hii I am Abhishek Pandey. Java is a Programing language.
```

**Output:**
```text
Data successfully stored in file.

Process finished with exit code 0
```

### File Output

**File Name:** `output.txt`

**File Content:**
```text
Hii I am Abhishek Pandey. Java is a Programing language.
```

## Explanation

1. The Scanner class accepts text entered by the user through the console.
2. The `nextLine()` method reads the complete input line and stores it in the `data` variable.
3. The FileWriter class creates or opens the `output.txt` file.
4. The `write()` method writes the contents of the `data` variable into the file.
5. The `close()` method closes the FileWriter and ensures that the written data is flushed to the file.
6. The program displays a success message after completing the file-writing operation.
7. The catch block handles any IOException that occurs during file operations.
8. Finally, the Scanner is closed.

## Important Concepts

- **File Handling:** The process of creating, reading, writing, and managing files.
- **Scanner:** Used to accept input from the console.
- **FileWriter:** Used to write character data into a file.
- **write():** Writes data into a file.
- **close():** Closes the file resource.
- **IOException:** Handles input/output-related errors.
- **Working Directory:** The directory from which the program runs. Relative file paths are resolved against this directory.

## Conclusion

The program successfully demonstrates how to read data from the console and store it in a text file using Java file handling. The FileWriter class creates the file and writes the entered data into it.