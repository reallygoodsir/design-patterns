package patterns.gof.creational.singleton;

public class App {
    public static void main(String[] args) {
        // Simple test with two threads
        Runnable task = new Runnable() {
            public void run() {
                Singleton singleton = Singleton.getInstance();
                Singleton.getInstance();
                Singleton.getInstance();
                Singleton.getInstance();
                Singleton.getInstance();
                Singleton.getInstance();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();



    }
}
