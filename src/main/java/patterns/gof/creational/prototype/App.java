package patterns.gof.creational.prototype;

import java.util.Date;

public class App {
    public static void main(String[] args) {
        Person person = new Person("mike", new Date(), 42);

        Person clone = person.clone();
    }
}
