package paint;

import java.awt.*;

public class Rectangle extends Shape {
    public Rectangle(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);
    }

    @Override
    public boolean contains(int x, int y) {
        int left = Math.min(x1, x2);
        int top = Math.min(y1, y2);
        int width = Math.abs(x2 - x1);
        int height = Math.abs(y2 - y1);
        return (x >= left && x <= left + width && y >= top && y <= top + height);
    }

    @Override
    public void resize(int newX2, int newY2) {
        this.x2 = newX2;
        this.y2 = newY2;
    }


    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);
        int w = Math.abs(x2 - x1);
        int h = Math.abs(y2 - y1);

        if (isFilled()) {
            g.fillRect(x, y, w, h);
        } else {
            g.drawRect(x, y, w, h);
        }
    }
}
