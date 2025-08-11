package patterns.gof.behavioral.template;

public abstract class DrinkMaker {

    // Template Method
    public final void prepareDrink() {
        boilWater();
        brew();
        pourIntoCup();
        addExtras();
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    protected abstract void brew();          // step to override
    protected abstract void addExtras();     // step to override

    private void pourIntoCup() {
        System.out.println("Pouring into cup");
    }
}

