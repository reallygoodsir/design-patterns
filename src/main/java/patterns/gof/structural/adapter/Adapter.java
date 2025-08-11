package patterns.gof.structural.adapter;

public class Adapter implements Target {
    private Adaptee adaptee;

    public Adapter(Adaptee adaptee) {
        this.adaptee = adaptee;
    }

    public void request() {
        // Translate the call
        adaptee.specificRequest();
    }
}
