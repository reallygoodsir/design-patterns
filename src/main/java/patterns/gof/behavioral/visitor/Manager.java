package patterns.gof.behavioral.visitor;

public class Manager implements Employee {
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public int getTeamSize() {
        return 5;
    }
}
