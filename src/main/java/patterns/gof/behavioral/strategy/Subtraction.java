package patterns.gof.behavioral.strategy;

public class Subtraction implements Operation {
    public int execute(int a, int b) {
        return a - b;
    }
}
