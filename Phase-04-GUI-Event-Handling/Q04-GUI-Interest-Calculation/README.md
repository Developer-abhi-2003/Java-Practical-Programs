# Q04 – GUI Interest Calculation

## Aim
To develop a GUI-based Simple Interest Calculator using Java Swing.

## Description
This program creates a graphical user interface (GUI) that accepts Principal Amount, Rate of Interest, and Time from the user. When the Calculate button is clicked, it calculates Simple Interest and displays the result in the application window.

The program also handles invalid numeric input using exception handling.

## Formula

\[
SI = \frac{P \times R \times T}{100}
\]

Where:
- **P** = Principal Amount
- **R** = Rate of Interest
- **T** = Time
- **SI** = Simple Interest

## Technologies Used
- Java
- Java Swing
- IntelliJ IDEA
- JDK 21

## Swing Components Used

| Component | Purpose |
|---|---|
| `JFrame` | Creates the main application window. |
| `JLabel` | Displays labels and the calculated result. |
| `JTextField` | Accepts input from the user. |
| `JButton` | Performs the calculation when clicked. |
| `JOptionPane` | Displays an error message for invalid input. |

## Event Handling
The program uses `ActionListener` through a lambda expression to handle the Calculate button click.

When the button is clicked:
1. Input values are retrieved using `getText()`.
2. String values are converted into `double` using `Double.parseDouble()`.
3. Simple Interest is calculated.
4. The result is displayed using `JLabel.setText()`.

## Exception Handling
The program uses `NumberFormatException` to handle invalid numeric input.

If the user enters alphabetic or empty input, a message dialog appears:

`Please Enter only Numerics`

## How to Run
1. Open the project in IntelliJ IDEA.
2. Create or open `InterestCalculator.java`.
3. Run the program.
4. Enter Principal Amount, Rate of Interest, and Time.
5. Click the **Calculate** button to view the result.

## Expected Output
The application displays three input fields and a Calculate button.

After entering valid values, the calculated Simple Interest appears in the application window.

For invalid input, an error message dialog is displayed.

## Concepts Practised
- Java Swing GUI development
- JFrame and JLabel
- JTextField and JButton
- Absolute positioning using `setBounds()`
- ActionListener and lambda expressions
- String-to-double conversion
- Exception handling using try-catch
- JOptionPane message dialogs