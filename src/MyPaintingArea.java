package paint;

import java.awt.Graphics;
import java.util.ArrayList;

public class MyPaintingArea {
    private ArrayList<Shape> shapes;

    public MyPaintingArea() {
        shapes = new ArrayList<>();
    }

    public void addShape(Shape s) {
        shapes.add(s);
    }

    public void removeShape(Shape s) {
        shapes.remove(s);
    }

    public void drawAll(Graphics g) {
        for (Shape s : shapes) {
            s.draw(g);
        }
    }
}
