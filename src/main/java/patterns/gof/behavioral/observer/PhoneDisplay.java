package patterns.gof.behavioral.observer;

public class PhoneDisplay implements Observer {
    public void update(int temperature) {
        System.out.println("Phone Display: Temperature is " + temperature + "°C");
    }
}
