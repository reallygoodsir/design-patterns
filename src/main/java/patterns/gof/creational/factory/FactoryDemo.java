package patterns.gof.creational.factory;

public class FactoryDemo {
    public static void main(String[] args) {
        AnimalFactory factory = new AnimalFactory();

        Animal dog = factory.createAnimal("dog");
        dog.speak();  // Output: Woof!

        Animal cat = factory.createAnimal("cat");
        cat.speak();  // Output: Meow!
    }
}
