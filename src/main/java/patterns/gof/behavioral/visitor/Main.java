package patterns.gof.behavioral.visitor;

public class Main {
    public static void main(String[] args) {
        Employee dev = new Developer();
        Employee mgr = new Manager();

        Visitor reportGenerator = new ReportVisitor();

        dev.accept(reportGenerator);
        mgr.accept(reportGenerator);
    }
}
