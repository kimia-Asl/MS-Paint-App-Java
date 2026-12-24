package paint;

import java.awt.*;
import java.util.ArrayList;

public class Polygon extends Shape {
    private ArrayList<Point> points; 
    private int[] xPoints;
    private int[] yPoints;
    private int nPoints;

    public Polygon(ArrayList<Point> points, Color color) {
        super(0, 0, 0, 0, color);
        this.points = new ArrayList<>();
        for (Point p : points) {
            this.points.add(new Point(p.getX(), p.getY()));
        }

        this.nPoints = points.size();
        updateBoundsAndArrays(); // محاسبه x1, y1, x2, y2 و xPoints, yPoints
    }

    private void updateBoundsAndArrays() {
        xPoints = new int[nPoints];
        yPoints = new int[nPoints];

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;

        for (int i = 0; i < nPoints; i++) {
            int x = points.get(i).getX();
            int y = points.get(i).getY();

            xPoints[i] = x;
            yPoints[i] = y;

            if (x < minX) minX = x;
            if (x > maxX) maxX = x;
            if (y < minY) minY = y;
            if (y > maxY) maxY = y;
        }

        x1 = minX;
        y1 = minY;
        x2 = maxX;
        y2 = maxY;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        if (filled) {
            g.fillPolygon(xPoints, yPoints, nPoints);
        } else {
            g.drawPolygon(xPoints, yPoints, nPoints);
        }
    }

    
    public boolean contains(int x, int y) {
        java.awt.Polygon poly = new java.awt.Polygon(xPoints, yPoints, nPoints);
        return poly.contains(x, y);
    }

    
    public void setPosition(int newX1, int newY1, int newX2, int newY2) {
        int dx = newX1 - x1;
        int dy = newY1 - y1;

        for (Point p : points) {
            p.move(dx, dy);
        }

        updateBoundsAndArrays(); //make the Coordinates and arrays
    }

    
    public void resize(int newX2, int newY2) {
        int centerX = (x1 + x2) / 2;
        int centerY = (y1 + y2) / 2;

        double scaleX = (double) (newX2 - centerX) / (x2 - centerX);
        double scaleY = (double) (newY2 - centerY) / (y2 - centerY);

        for (Point p : points) {
            int newPX = (int) (centerX + (p.getX() - centerX) * scaleX);
            int newPY = (int) (centerY + (p.getY() - centerY) * scaleY);
            p.setXY(newPX, newPY);
        }

        updateBoundsAndArrays(); 
}
}