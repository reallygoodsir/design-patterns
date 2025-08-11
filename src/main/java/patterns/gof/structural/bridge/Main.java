package patterns.gof.structural.bridge;

public class Main {
    public static void main(String[] args) {
        Shape redCircle = new Circle(10, 20, 5, new RedCircle());
        Shape blueCircle = new Circle(30, 40, 10, new BlueCircle());

        redCircle.draw();
        blueCircle.draw();
    }
}
