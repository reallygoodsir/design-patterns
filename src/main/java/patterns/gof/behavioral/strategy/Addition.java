package patterns.gof.behavioral.strategy;

public class Addition implements Operation {
    public int execute(int a, int b) {
        return a + b;
    }
}

