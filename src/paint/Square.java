package paint;

import java.awt.*;

public class Square extends Shape {
    public Square(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);

        int size = Math.max(Math.abs(x2 - x1), Math.abs(y2 - y1));
        if (x2 < x1) this.x2 = x1 - size;
        else this.x2 = x1 + size;

        if (y2 < y1) this.y2 = y1 - size;
        else this.y2 = y1 + size;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);
        int size = Math.abs(x2 - x1); 
        if (isFilled()) {
            g.fillRect(x, y, size, size);
        } else {
            g.drawRect(x, y, size, size);
        }
    }

    @Override
    public boolean contains(int x, int y) {
        int left = Math.min(x1, x2);
        int top = Math.min(y1, y2);
        int size = Math.abs(x2 - x1);
        return (x >= left && x <= left + size && y >= top && y <= top + size);
    }

  
    public void resize(int newX2, int newY2) {
        int dx = newX2 - x1;
        int dy = newY2 - y1;
        int size = Math.max(Math.abs(dx), Math.abs(dy));

        if (dx >= 0) this.x2 = x1 + size;
        else this.x2 = x1 - size;

        if (dy >= 0) this.y2 = y1 + size;
        else this.y2 = y1 - size;
    }

}
