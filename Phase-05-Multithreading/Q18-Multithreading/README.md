# Q18 – Multithreading in Java

## Aim
To write a Java program to demonstrate the significance of multithreading and understand how multiple threads execute concurrently within a single process.

## Introduction
Multithreading is a Java feature that allows multiple threads to execute concurrently within a single program.

A thread is a lightweight unit of execution. Multiple threads can perform different tasks at the same time, improving application responsiveness and CPU utilization.

**Example:** In a music application, one thread can play music while another downloads songs and another updates the user interface.

## Significance of Multithreading

1. **Better CPU Utilization:** Multiple threads can make effective use of available CPU resources.
2. **Improved Responsiveness:** An application can continue responding to the user while background tasks execute.
3. **Concurrent Execution:** Multiple tasks can make progress during overlapping periods.
4. **Resource Sharing:** Threads within the same process share memory and other process resources.
5. **Improved Performance:** Suitable tasks can execute more efficiently through concurrent or parallel processing.

## Ways to Create Threads in Java

Java provides two commonly used approaches:

### 1. By Extending the Thread Class

- Create a class that extends the `Thread` class.
- Override its `run()` method.
- Create an object of the class.
- Call the `start()` method to begin execution in a new thread.

### 2. By Implementing the Runnable Interface

- Create a class that implements the `Runnable` interface.
- Implement its `run()` method.
- Create an object of the class.
- Pass the object to the `Thread` constructor.
- Call the `start()` method.

## Programs Included

| File Name | Description |
|---|---|
| `MultithreadingDemo.java` | Demonstrates multithreading by extending the Thread class. |
| `RunnableDemo.java` | Demonstrates multithreading by implementing the Runnable interface. |
| `Multithreading_Demo.java` | Demonstrates both approaches together, including concurrent execution and thread completion using `join()`. |

## Important Thread Methods

| Method | Description |
|---|---|
| `start()` | Starts a new thread and internally invokes its `run()` method. |
| `run()` | Contains the task to be executed by a thread. |
| `sleep(milliseconds)` | Temporarily pauses the currently executing thread. |
| `join()` | Makes the calling thread wait until the specified thread completes. |
| `currentThread()` | Returns the currently executing thread. |
| `getName()` | Returns the name of a thread. |
| `setName()` | Sets the name of a thread. |

## Concepts Demonstrated

- Creating threads using the Thread class.
- Creating threads using the Runnable interface.
- Overriding the `run()` method.
- Starting threads using `start()`.
- Concurrent execution of multiple threads.
- Using `Thread.sleep()` to pause execution.
- Assigning and retrieving thread names.
- Using `join()` to wait for thread completion.

## Sample Output

The exact execution order may vary because thread scheduling is controlled by the JVM and operating system.

```text
Thread-Class : 1
Runnable_Interface : 1
Thread-Class : 2
Runnable_Interface : 2
Runnable_Interface : 3
Thread-Class : 3
Thread-Class : 4
Runnable_Interface : 4
Thread-Class : 5
Runnable_Interface : 5

Both threads completed successfully.
```

## Conclusion

Thus, the Java program successfully demonstrates the significance of multithreading and the two commonly used approaches to creating threads. It also illustrates concurrent execution and the use of important thread methods such as `start()`, `sleep()`, and `join()`.