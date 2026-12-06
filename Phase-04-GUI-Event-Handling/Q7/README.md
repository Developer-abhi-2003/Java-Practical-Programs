# Q07 – Applet Demonstration

## Aim
To study and demonstrate the life cycle of a Java Applet.

## Description
An Applet is a small Java program traditionally designed to run inside a web browser or an Applet Viewer.

Unlike a standalone Java application, a traditional Applet does not require the `main()` method. Its execution and life cycle are managed by the Applet environment.

## Applet Life Cycle

The Applet life cycle consists of five important methods:

### 1. init()
- Called only once when the Applet is initialized.
- Used to initialize variables and components.

### 2. start()
- Called after the `init()` method.
- Called whenever the Applet becomes active again.
- Used to start or resume activities.

### 3. paint(Graphics g)
- Used to display text, shapes, and graphical content.
- The `Graphics` object provides methods for drawing.
- Can be called multiple times whenever the graphical content needs to be displayed or refreshed.

### 4. stop()
- Called when the Applet becomes inactive.
- Used to pause ongoing activities.

### 5. destroy()
- Called when the Applet is being unloaded.
- Used to release resources and perform cleanup.

## Life Cycle Sequence

```text
        init()
          |
          v
        start()
          |
          v
        paint()
          |
          v
        stop()
          |
          v
       destroy()
```

## Technologies Used
- Java
- Notepad
- Command Prompt (CMD)
- JDK 21

## Practical Implementation

Two Java files were used:

**1. AppletDemo.java**

A traditional Applet program demonstrating the use of `Applet` and `Graphics`.

**2. AppletLifecycleDemo.java**

A normal Java program simulating the five Applet life-cycle methods.

## Compilation and Execution

Compile the traditional Applet source:

```cmd
javac AppletDemo.java
```

The source compiled successfully using JDK 21, with a deprecation/removal warning.

Compile the life-cycle simulation:

```cmd
javac AppletLifecycleDemo.java
```

Execute the simulation:

```cmd
java AppletLifecycleDemo
```

## Expected Output

```text
Applet Initialized
Applet Started
Applet Displayed
Applet Stopped
Applet Destroyed
```

## Important Note on JDK 21
The Applet API is deprecated and marked for removal in JDK 21. The traditional Applet source can still be compiled in this environment, but JDK 21 does not include the old Applet Viewer.

The life-cycle simulation is not an actual Applet execution. It manually invokes the five methods using the `main()` method.

## Concepts Practised
- Introduction to Java Applets
- Applet life cycle
- `init()`, `start()`, `paint()`, `stop()`, and `destroy()`
- Graphics class
- Difference between Java Application and Applet
- Compilation using Command Prompt
- Applet life-cycle simulation