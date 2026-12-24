package paint;

import java.awt.*;

public class Oval extends Shape {
    public Oval(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);
    }
    @Override
    public void resize(int newX2, int newY2) {
        this.x2 = newX2;
        this.y2 = newY2;
    }

    public boolean contains(int x, int y) {
        int left = Math.min(x1, x2);
        int top = Math.min(y1, y2);
        int w = Math.abs(x2 - x1);
        int h = Math.abs(y2 - y1);

        if (w == 0 || h == 0) return false;

        double dx = (double)(x - (left + w / 2)) / (w / 2);
        double dy = (double)(y - (top + h / 2)) / (h / 2);
        return dx * dx + dy * dy <= 1.0;
    }

 
    public void draw(Graphics g) {
        g.setColor(color);
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);
        int w = Math.abs(x2 - x1);
        int h = Math.abs(y2 - y1);

        if (isFilled()) {
            g.fillOval(x, y, w, h);
        } else {
            g.drawOval(x, y, w, h);
        }
    }
}
