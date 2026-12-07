
class Taskone implements Runnable {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Task One : " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

class Tasktwo implements Runnable {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Task Two : " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
public class RunnableDemo {

    public static void main (String[] args) {

        Taskone obj1 = new Taskone();
        Tasktwo obj2 = new Tasktwo();

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();;
        t2.start();
    }
}
