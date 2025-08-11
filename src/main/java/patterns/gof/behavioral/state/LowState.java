package patterns.gof.behavioral.state;

public class LowState implements FanState {
    public void pressButton(Fan fan) {
        System.out.println("Turning fan to HIGH speed.");
        fan.setState(new HighState());
    }
}

