package patterns.gof.structural.composite;

public class Main {
    public static void main(String[] args) {
        Employee dev1 = new Developer("Alice");
        Employee dev2 = new Developer("Bob");

        Manager manager = new Manager("Charlie");
        manager.add(dev1);
        manager.add(dev2);

        manager.showDetails();
    }
}

