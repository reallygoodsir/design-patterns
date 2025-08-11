package patterns.gof.behavioral.state;

public class OffState implements FanState {
    public void pressButton(Fan fan) {
        System.out.println("Turning fan to LOW speed.");
        fan.setState(new LowState());
    }
}

