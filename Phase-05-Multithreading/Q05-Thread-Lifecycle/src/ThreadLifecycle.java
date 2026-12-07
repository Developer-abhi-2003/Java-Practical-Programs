
import java.util.concurrent.CountDownLatch;

public class ThreadLifecycle {

    static volatile boolean keepRunning = true;

    // Helper method to wait until a thread reaches a particular state
    static void waitForState(Thread thread, Thread.State expectedState)
            throws InterruptedException {

        long deadline = System.nanoTime() + 5_000_000_000L;

        while (thread.getState() != expectedState) {

            if (System.nanoTime() > deadline) {
                throw new IllegalStateException(
                        "Thread did not reach " + expectedState
                );
            }

            Thread.sleep(1);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        // 1. NEW STATE
        Thread runnableThread = new Thread(() -> {

            while (keepRunning) {
                Thread.yield();
            }

        });

        System.out.println("NEW State: " + runnableThread.getState());

        // 2. RUNNABLE STATE
        runnableThread.start();

        waitForState(runnableThread, Thread.State.RUNNABLE);

        System.out.println("RUNNABLE State: " + runnableThread.getState());

        keepRunning = false;
        runnableThread.join();

        // 3. TERMINATED STATE
        System.out.println("TERMINATED State: " + runnableThread.getState());


        // 4. TIMED_WAITING STATE
        Thread timedThread = new Thread(() -> {

            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                System.out.println("Timed thread interrupted.");
            }

        });

        timedThread.start();

        waitForState(timedThread, Thread.State.TIMED_WAITING);

        System.out.println("TIMED_WAITING State: " +
                timedThread.getState());

        timedThread.interrupt();
        timedThread.join();


        // 5. WAITING STATE
        Object waitObject = new Object();

        CountDownLatch waitingReady = new CountDownLatch(1);

        Thread waitingThread = new Thread(() -> {

            synchronized (waitObject) {

                try {
                    waitingReady.countDown();
                    waitObject.wait();

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

        });

        waitingThread.start();

        waitingReady.await();

        waitForState(waitingThread, Thread.State.WAITING);

        System.out.println("WAITING State: " +
                waitingThread.getState());

        synchronized (waitObject) {
            waitObject.notify();
        }

        waitingThread.join();


        // 6. BLOCKED STATE
        Object lock = new Object();

        CountDownLatch holderReady = new CountDownLatch(1);
        CountDownLatch releaseHolder = new CountDownLatch(1);

        Thread lockHolder = new Thread(() -> {

            synchronized (lock) {

                holderReady.countDown();

                try {
                    releaseHolder.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

        });

        Thread blockedThread = new Thread(() -> {

            synchronized (lock) {
                System.out.println("Blocked thread acquired lock.");
            }

        });

        lockHolder.start();

        holderReady.await();

        blockedThread.start();

        waitForState(blockedThread, Thread.State.BLOCKED);

        System.out.println("BLOCKED State: " +
                blockedThread.getState());

        releaseHolder.countDown();

        lockHolder.join();
        blockedThread.join();

        System.out.println("\nAll six thread states demonstrated.");
    }
}
