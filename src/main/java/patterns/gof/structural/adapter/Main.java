package patterns.gof.structural.adapter;

public class Main {
    public static void main(String[] args) {
        Adaptee oldSystem = new Adaptee();

        Target adapter = new Adapter(oldSystem);

        adapter.request();  // Works as expected!
    }
}

