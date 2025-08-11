package patterns.gof.creational.builder;

// Client code
public class SimpleBuilderDemo {
    public static void main(String[] args) {
        Person person = new Person.PersonBuilder("Alice")
                .address("123 Main St")
                .phone("555-1234")
                .build();

        person.showInfo();
    }
}

