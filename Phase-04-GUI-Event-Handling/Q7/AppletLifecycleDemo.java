
public class AppletLifecycleDemo {

    public void init() {
        System.out.println("Applet Initialized");
    }

    public void start() {
        System.out.println("Applet Started");
    }

    public void paint() {
        System.out.println("Applet Displayed");
    }

    public void stop() {
        System.out.println("Applet Stopped");
    }

    public void destroy() {
        System.out.println("Applet Destroyed");
    }

    public static void main(String[] args) {

        AppletLifecycleDemo obj = new AppletLifecycleDemo();

        obj.init();
        obj.start();
        obj.paint();
        obj.stop();
        obj.destroy();
    }
}
