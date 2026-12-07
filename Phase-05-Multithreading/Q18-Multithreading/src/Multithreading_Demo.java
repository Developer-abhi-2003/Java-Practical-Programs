
class ThreadTask extends Thread {
    public void run(){
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

class RunnableTask implements Runnable {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
public class Multithreading_Demo {

    public static void main(String[] args) throws InterruptedException {
        ThreadTask t1 = new ThreadTask();
        t1.setName("Thread-Class");

        RunnableTask task = new RunnableTask();
        Thread t2 = new Thread(task);
        t2.setName("Runnable_Interface");

        // Starting both threads
        t1.start();
        t2.start();

        // Waiting for both threads to complete
        t1.join();
        t2.join();

        System.out.println("\nBoth threads completed succesfully.");
    }
}
