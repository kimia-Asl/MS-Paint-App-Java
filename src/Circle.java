package paint;
import java.awt.*;

public class Circle extends Shape {
    public Circle(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);
    }
    @Override
    public boolean contains(int x, int y) {
        int r = Math.min(Math.abs(x2 - x1), Math.abs(y2 - y1));
        int centerX = Math.min(x1, x2) + r / 2;
        int centerY = Math.min(y1, y2) + r / 2;
        int dx = x - centerX;
        int dy = y - centerY;
        return dx * dx + dy * dy <= (r / 2) * (r / 2);
    }
    
    public void resize(int newX2, int newY2) {
        int dx = newX2 - x1;
        int dy = newY2 - y1;
        int diameter = Math.max(Math.abs(dx), Math.abs(dy));

        if (dx >= 0) this.x2 = x1 + diameter;
        else this.x2 = x1 - diameter;

        if (dy >= 0) this.y2 = y1 + diameter;
        else this.y2 = y1 - diameter;
    }


  
    public void draw(Graphics g) {
        g.setColor(color);
        int radius = Math.min(Math.abs(x2 - x1), Math.abs(y2 - y1));
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);
        if (isFilled()) {
            g.fillOval(x, y, radius, radius);
        } else {
            g.drawOval(x, y, radius, radius);
        }
    }
    }