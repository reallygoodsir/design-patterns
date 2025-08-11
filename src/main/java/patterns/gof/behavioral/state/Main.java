package patterns.gof.behavioral.state;

public class Main {
    public static void main(String[] args) {
        Fan fan = new Fan();

        fan.pressButton(); // Off -> Low
        fan.pressButton(); // Low -> High
        fan.pressButton(); // High -> Off
        fan.pressButton(); // Off -> Low
    }
}

