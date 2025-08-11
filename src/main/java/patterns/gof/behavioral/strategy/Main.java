package patterns.gof.behavioral.strategy;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        calc.setStrategy(new Addition());
        System.out.println("Add: " + calc.calculate(10, 5));  // 15

        calc.setStrategy(new Subtraction());
        System.out.println("Subtract: " + calc.calculate(10, 5));  // 5

        calc.setStrategy(new Multiplication());
        System.out.println("Multiply: " + calc.calculate(10, 5));  // 50
    }
}

