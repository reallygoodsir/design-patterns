package patterns.gof.creational.abstractfactory;

class WindowsButton implements Button {
    public void render() {
        System.out.println("Windows style button");
    }
}
