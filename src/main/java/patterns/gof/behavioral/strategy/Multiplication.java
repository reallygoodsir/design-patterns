package patterns.gof.behavioral.strategy;

public class Multiplication implements Operation {
    public int execute(int a, int b) {
        return a * b;
    }
}
