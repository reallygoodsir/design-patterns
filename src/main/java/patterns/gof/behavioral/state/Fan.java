package patterns.gof.behavioral.state;

public class Fan {
    private FanState state;

    public Fan() {
        state = new OffState(); // default state
    }

    public void setState(FanState state) {
        this.state = state;
    }

    public void pressButton() {
        state.pressButton(this);
    }
}

