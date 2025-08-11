
package patterns.gof.behavioral.template;

public class Coffee extends DrinkMaker {
    protected void brew() {
        System.out.println("Dripping coffee through filter");
    }

    protected void addExtras() {
        System.out.println("Adding sugar and milk");
    }
}
