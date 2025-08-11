package patterns.gof.creational.abstractfactory;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        // Create Windows UI
        GUIFactory windowsFactory = new WindowsFactory();
        Button winButton = windowsFactory.createButton();
        Checkbox winCheckbox = windowsFactory.createCheckbox();

        winButton.render();       // Output: Windows style button
        winCheckbox.tick();      // Output: Windows checkbox ticked

        // Create Mac UI
        GUIFactory macFactory = new MacFactory();
        Button macButton = macFactory.createButton();
        Checkbox macCheckbox = macFactory.createCheckbox();

        macButton.render();      // Output: Mac style button
        macCheckbox.tick();      // Output: Mac checkbox ticked
    }
}
