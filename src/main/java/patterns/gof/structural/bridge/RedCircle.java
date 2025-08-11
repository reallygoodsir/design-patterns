package patterns.gof.structural.bridge;

public class RedCircle implements DrawingAPI {
    public void drawCircle(int x, int y, int radius) {
        System.out.println("Drawing RED circle at (" + x + "," + y + ") with radius " + radius);
    }
}
