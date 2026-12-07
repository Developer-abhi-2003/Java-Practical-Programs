# Q22 – Event Delegation Model in Java

## Aim
To demonstrate the Event Delegation Model in Java using Swing components and the ActionListener interface.

## Components Used

| Component | Purpose |
|---|---|
| JFrame | Creates the application window |
| JLabel | Displays messages inside the GUI |
| JButton | Generates action events when clicked |
| ActionListener | Listens for action events |
| ActionEvent | Represents information about an action event |
| Lambda Expression | Provides a concise implementation of the event listener |

## Introduction

The Event Delegation Model is an event-handling mechanism in Java in which an event source generates an event and delegates its handling to a registered event listener.

It separates event generation from event handling.

## Main Components of the Event Delegation Model

### 1. Event Source
An object that generates an event.

Example: JButton.

### 2. Event Object
An object that contains information about the event.

Example: ActionEvent.

### 3. Event Listener
An object that waits for and receives events from an event source.

Example: ActionListener.

### 4. Event Handler
The method that executes when an event occurs.

Example: actionPerformed().

## Working of the Program

1. A JFrame is created with a JLabel and two buttons: Submit and Clear.
2. An ActionListener is registered with both buttons.
3. When the Submit button is clicked, an ActionEvent is generated.
4. The listener receives the event and identifies the source using `e.getSource()`.
5. If the Submit button is clicked, the label displays "Submit Button Clicked".
6. If the Clear button is clicked, the label displays "Form Cleared".

## Concepts Learned

- Introduction to the Event Delegation Model.
- Event Source, Event Object and Event Listener.
- Event handling using ActionListener.
- ActionEvent class.
- Registering listeners using `addActionListener()`.
- Identifying event sources using `getSource()`.
- Implementing event handling using lambda expressions.
- Using one common listener for multiple buttons.

## Lambda Expression

The program uses a lambda expression to implement the ActionListener functional interface.

`ActionListener` is a functional interface because it contains one abstract method: `actionPerformed(ActionEvent e)`.

## Output

Add a screenshot of the running Event Delegation Model application here.

---

**Practical:** Q22 – Event Delegation Model  
**Language:** Java  
**GUI Library:** Swing