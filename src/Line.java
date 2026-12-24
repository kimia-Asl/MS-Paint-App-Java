package paint;

import java.awt.*;

public class Line extends Shape {
    public Line(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);
    }
    @Override
    public boolean contains(int x, int y) {
        double distance = ptLineDist(x1, y1, x2, y2, x, y);
        return distance <= 5; 
    }
    @Override
    public void resize(int newX2, int newY2) {
        this.x2 = newX2;
        this.y2 = newY2;
    }

    private double ptLineDist(int x1, int y1, int x2, int y2, int px, int py) {
        double dx = x2 - x1;
        double dy = y2 - y1;

        if (dx == 0 && dy == 0) return Math.hypot(px - x1, py - y1);

        double t = ((px - x1) * dx + (py - y1) * dy) / (dx * dx + dy * dy);
        t = Math.max(0, Math.min(1, t));

        double projX = x1 + t * dx;
        double projY = y1 + t * dy;

        return Math.hypot(px - projX, py - projY);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.drawLine(x1, y1, x2, y2);
    }
}
