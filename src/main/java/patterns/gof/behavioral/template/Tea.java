package patterns.gof.behavioral.template;

public class Tea extends DrinkMaker {
    protected void brew() {
        System.out.println("Steeping the tea");
    }

    protected void addExtras() {
        System.out.println("Adding lemon");
    }
}
