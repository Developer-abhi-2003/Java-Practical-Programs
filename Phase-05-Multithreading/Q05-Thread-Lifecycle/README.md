# Q05 – Thread Lifecycle in Java

## Aim
To write a Java program to demonstrate the different states of the thread lifecycle.

## Description
The Thread Lifecycle describes the different states through which a thread passes during its execution, from creation to termination.

Java provides the `Thread.State` enum to represent six official thread states.

## Thread States

1. **NEW:** A thread object is created but its execution has not started.
2. **RUNNABLE:** A thread is ready to execute or is currently executing.
3. **BLOCKED:** A thread is waiting to acquire a monitor lock.
4. **WAITING:** A thread waits indefinitely for another thread to perform an action.
5. **TIMED_WAITING:** A thread waits for a specified period.
6. **TERMINATED:** A thread has completed its execution.

## Concepts Used

- Thread class
- `start()` method
- `run()` method
- `getState()` method
- `sleep()` method
- `wait()` and `notify()` methods
- `synchronized` keyword
- `interrupt()` method
- `join()` method
- `CountDownLatch` for thread coordination

## Program Output

```text
NEW State: NEW
RUNNABLE State: RUNNABLE
TERMINATED State: TERMINATED
TIMED_WAITING State: TIMED_WAITING
Timed thread interrupted.
WAITING State: WAITING
BLOCKED State: BLOCKED
Blocked thread acquired lock.

All six thread states demonstrated.
```

## Important Note
Java officially defines six thread states in the `Thread.State` enum. RUNNING is not a separate state; actual execution is included in RUNNABLE.

## Conclusion
The Java program successfully demonstrates all six official states of the thread lifecycle and explains how a thread transitions between them.