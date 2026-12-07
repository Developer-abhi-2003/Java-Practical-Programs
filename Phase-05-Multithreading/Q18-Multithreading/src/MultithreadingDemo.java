
class TaskOne extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Task one : " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

class TaskTwo extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Task Two : " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
public class MultithreadingDemo {
    public static void main(String[] args) {

        TaskOne t1 = new TaskOne();
        TaskTwo t2 = new TaskTwo();

        t1.start();
        t2.start();

    }
}