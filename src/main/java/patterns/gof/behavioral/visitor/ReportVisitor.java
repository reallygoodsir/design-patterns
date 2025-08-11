package patterns.gof.behavioral.visitor;

public class ReportVisitor implements Visitor {
    public void visit(Developer developer) {
        System.out.println("Generating report for Developer. Skill: " + developer.getSkill());
    }

    public void visit(Manager manager) {
        System.out.println("Generating report for Manager. Team size: " + manager.getTeamSize());
    }
}
