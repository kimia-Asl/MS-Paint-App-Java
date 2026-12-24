package paint;
import java.awt.*;

public abstract class Shape {
    protected int x1, y1, x2, y2;
    protected Color color;
    public abstract boolean contains(int x, int y);

    public Shape(int x1, int y1, int x2, int y2, Color color) {
        this.x1 = x1; this.y1 = y1;
        this.x2 = x2; this.y2 = y2;
        this.color = color;
    }
    protected boolean filled = false;

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public boolean isFilled() {
        return filled;
    }


    public int getX1() { return x1; }
    public int getY1() { return y1; }
    public int getX2() { return x2; }
    public int getY2() { return y2; }

    public void setPosition(int newX1, int newY1, int newX2, int newY2) {
        this.x1 = newX1;
        this.y1 = newY1;
        this.x2 = newX2;
        this.y2 = newY2;
    }

    public abstract void draw(Graphics g);

	public abstract void resize(int newX2, int newY2);
	
}
