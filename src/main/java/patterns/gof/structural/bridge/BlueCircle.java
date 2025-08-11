package patterns.gof.structural.bridge;

public class BlueCircle implements DrawingAPI {
    public void drawCircle(int x, int y, int radius) {
        System.out.println("Drawing BLUE circle at (" + x + "," + y + ") with radius " + radius);
    }
}
