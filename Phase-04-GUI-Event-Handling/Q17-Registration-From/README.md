# Q17 – Registration Form Using Java Swing

## Aim
To develop a Registration Form using Java Swing components and implement basic event handling.

## Components Used

| Component | Purpose |
|---|---|
| JFrame | Creates the application window |
| JLabel | Displays field names and messages |
| JTextField | Accepts name, email and phone number |
| JPasswordField | Accepts password securely with masked characters |
| JComboBox | Provides Country and State selection |
| JButton | Provides Submit and Clear operations |
| ActionListener | Handles button clicks and country selection events |

## Working of the Program

1. The application displays a registration form.
2. The user can enter their name, email ID and phone number.
3. The user can enter and confirm their password.
4. Selecting a country dynamically updates the available states.
5. On clicking **Submit**, the program compares the two passwords.
6. If both passwords match, a success message is displayed.
7. If the passwords do not match, an error message is displayed.
8. The **Clear** button resets the text fields, password fields, selections and result message.

## Concepts Learned

- Creating GUI applications using Java Swing.
- Using JFrame and JLabel.
- Taking user input through JTextField and JPasswordField.
- Using JComboBox for selection-based input.
- Handling events using ActionListener.
- Dynamically updating ComboBox items.
- Comparing password character arrays using `Arrays.equals()`.
- Resetting form components programmatically.

## Program Limitation

This practical demonstrates basic password matching. It does not implement complete form validation, database storage or actual user registration.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open `Q17.java`.
3. Compile and run the program.

## Output

Add a screenshot of the running Registration Form here.

---

**Practical:** Q17 – Registration Form  
**Language:** Java  
**GUI Library:** Swing