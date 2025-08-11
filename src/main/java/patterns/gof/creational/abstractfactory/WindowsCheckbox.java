package patterns.gof.creational.abstractfactory;

class WindowsCheckbox implements Checkbox {
    public void tick() {
        System.out.println("Windows checkbox ticked");
    }
}
