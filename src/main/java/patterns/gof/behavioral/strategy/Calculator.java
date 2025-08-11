package patterns.gof.behavioral.strategy;

public class Calculator {
    private Operation strategy;

    public void setStrategy(Operation strategy) {
        this.strategy = strategy;
    }

    public int calculate(int a, int b) {
        return strategy.execute(a, b);
    }
}

