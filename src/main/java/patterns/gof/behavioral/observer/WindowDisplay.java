package patterns.gof.behavioral.observer;

public class WindowDisplay implements Observer {
    public void update(int temperature) {
        System.out.println("Window Display: Temperature is " + temperature + "°C");
    }
}
