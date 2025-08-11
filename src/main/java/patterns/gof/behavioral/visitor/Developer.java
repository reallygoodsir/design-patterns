package patterns.gof.behavioral.visitor;

public class Developer implements Employee {
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public String getSkill() {
        return "Java";
    }
}
