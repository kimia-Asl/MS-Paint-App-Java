package paint;

import java.awt.*;

public class Triangle extends Shape {
    private Point p1, p2, p3;

    public Triangle(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);
        this.p1 = new Point(x1, y2);                      
        this.p2 = new Point(x2, y2);                     
        this.p3 = new Point((x1 + x2) / 2, y1);            
    }

    public void draw(Graphics g) {
        int[] xPoints = {p1.getX(), p2.getX(), p3.getX()};
        int[] yPoints = {p1.getY(), p2.getY(), p3.getY()};
        g.setColor(color);
        if (isFilled()) {
            g.fillPolygon(xPoints, yPoints, 3);
        } else {
            g.drawPolygon(xPoints, yPoints, 3);
        }
        
    }

    
    public void setPosition(int newX1, int newY1, int newX2, int newY2) {
        int dx = newX1 - x1;
        int dy = newY1 - y1;
        p1.move(dx, dy);
        p2.move(dx, dy);
        p3.move(dx, dy);
        updateBounds();
    }
    @Override
    public boolean contains(int x, int y) {
        int areaOrig = triangleArea(p1, p2, p3);
        int area1 = triangleArea(new Point(x, y), p2, p3);
        int area2 = triangleArea(p1, new Point(x, y), p3);
        int area3 = triangleArea(p1, p2, new Point(x, y));
        return areaOrig == area1 + area2 + area3;
    }

    private int triangleArea(Point a, Point b, Point c) {
        return Math.abs((a.getX() * (b.getY() - c.getY()) +
                         b.getX() * (c.getY() - a.getY()) +
                         c.getX() * (a.getY() - b.getY())) / 2);
    }


    public void resize(int newX2, int newY2) {
        int centerX = (p1.getX() + p2.getX() + p3.getX()) / 3;
        int centerY = (p1.getY() + p2.getY() + p3.getY()) / 3;

        double scaleX = (double) (newX2 - centerX) / (x2 - centerX);
        double scaleY = (double) (newY2 - centerY) / (y2 - centerY);

        p1.setXY((int)(centerX + (p1.getX() - centerX) * scaleX),
                 (int)(centerY + (p1.getY() - centerY) * scaleY));
        p2.setXY((int)(centerX + (p2.getX() - centerX) * scaleX),
                 (int)(centerY + (p2.getY() - centerY) * scaleY));
        p3.setXY((int)(centerX + (p3.getX() - centerX) * scaleX),
                 (int)(centerY + (p3.getY() - centerY) * scaleY));

        updateBounds();
    }

    private void updateBounds() {
        int minX = Math.min(p1.getX(), Math.min(p2.getX(), p3.getX()));
        int maxX = Math.max(p1.getX(), Math.max(p2.getX(), p3.getX()));
        int minY = Math.min(p1.getY(), Math.min(p2.getY(), p3.getY()));
        int maxY = Math.max(p1.getY(), Math.max(p2.getY(), p3.getY()));

        x1 = minX;
        y1 = minY;
        x2 = maxX;
        y2 = maxY;
    }
}
