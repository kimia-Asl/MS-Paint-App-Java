package paint;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PaintPanel extends JPanel {
    private ShapeType selectedShape = ShapeType.CIRCLE; //saving the selected shape
    private ActionTypes selectedAction = ActionTypes.DRAW; //saving the action
    private ArrayList<Shape> shapes = new ArrayList<>(); // saving a list of shapes
    private int startX, startY; //saving where the shapes are drawn to use in move and resize
    private Shape currentShape; //saving the shape is drawing

    private Shape selectedShapeForMove = null; //when a shape wants to be moved this method saves it
    private int offsetX, offsetY;

    private ArrayList<Point> polygonPoints = new ArrayList<>(); //saving the clicks

    public PaintPanel() {
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() { // setting the mouse listener for the clicks
            public void mousePressed(MouseEvent e) {
                startX = e.getX();
                startY = e.getY();

                if (selectedAction == ActionTypes.DELETE) {
                    Shape toRemove = null; 
                    for (Shape shape : shapes) {
                        if (shape.contains(startX, startY)) {
                            toRemove = shape;
                            break;
                        }
                    }
                    if (toRemove != null) {
                        shapes.remove(toRemove);
                        repaint();
                    }

                } else if (selectedAction == ActionTypes.MOVE) {
                    for (int i = shapes.size() - 1; i >= 0; i--) { //checks the shapes from the last shape
                        Shape shape = shapes.get(i);
                        if (shape.contains(startX, startY)) {
                            selectedShapeForMove = shape;
                            offsetX = startX - shape.getX1(); //saves the distance between start point and the clicked point
                            offsetY = startY - shape.getY1();
                            break;
                        }
                    }

                } else if (selectedAction == ActionTypes.FILL) {
                    for (Shape shape : shapes) {
                        if (shape.contains(startX, startY)) {
                            shape.setFilled(true);
                            repaint();
                            break;
                        }
                    }

                } else if (selectedAction == ActionTypes.DRAW && selectedShape == ShapeType.POLYGON) {
                    if (e.getClickCount() == 2 && polygonPoints.size() >= 3) {
                        Shape polygon = new Polygon(polygonPoints, Color.BLACK);
                        shapes.add(polygon);
                        polygonPoints.clear();
                        repaint();
                    } else {
                        polygonPoints.add(new Point(startX, startY));
                        repaint();
                    }
                }
            }

            public void mouseReleased(MouseEvent e) { //saves the Coordinates
                int endX = e.getX();
                int endY = e.getY();

                if (selectedAction == ActionTypes.DRAW && selectedShape != ShapeType.POLYGON) {
                    currentShape = createShape(startX, startY, endX, endY);
                    if (currentShape != null) {
                        shapes.add(currentShape);
                        repaint();
                    }

                } else if (selectedAction == ActionTypes.RESIZE) {
                    for (Shape shape : shapes) {
                        if (shape.contains(startX, startY)) {
                            shape.resize(endX, endY);
                            repaint();
                            break;
                        }
                    }

                } else if (selectedAction == ActionTypes.MOVE) {
                    selectedShapeForMove = null; //removes the selected shape
                }
            }

        });

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (selectedAction == ActionTypes.MOVE && selectedShapeForMove != null) {
                    int newX = e.getX(); //new coordinates
                    int newY = e.getY();

                    int width = selectedShapeForMove.getX2() - selectedShapeForMove.getX1();
                    int height = selectedShapeForMove.getY2() - selectedShapeForMove.getY1();

                    int newX1 = newX - offsetX;
                    int newY1 = newY - offsetY;
                    int newX2 = newX1 + width;
                    int newY2 = newY1 + height;

                    selectedShapeForMove.setPosition(newX1, newY1, newX2, newY2);
                    repaint();
                }
            }
        });
    }

    private Shape createShape(int x1, int y1, int x2, int y2) {
        Color fixedColor = Color.BLACK;

        switch (selectedShape) {
            case CIRCLE:
                return new Circle(x1, y1, x2, y2, fixedColor);
            case RECTANGLE:
                return new Rectangle(x1, y1, x2, y2, fixedColor);
            case LINE:
                return new Line(x1, y1, x2, y2, fixedColor);
            case OVAL:
                return new Oval(x1, y1, x2, y2, fixedColor);
            case TRIANGLE:
                return new Triangle(x1, y1, x2, y2, fixedColor);
            case SQUARE: 
                return new Square(x1, y1, x2, y2, fixedColor);
        }
        return null;
    }

    public void setSelectedShape(ShapeType shape) {
        this.selectedShape = shape;
    }

    public void setSelectedAction(ActionTypes action) {
        this.selectedAction = action;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Shape s : shapes) {
            s.draw(g);
        }

        if (selectedAction == ActionTypes.DRAW && selectedShape == ShapeType.POLYGON && polygonPoints.size() > 1) {
            g.setColor(Color.GRAY);
            for (int i = 0; i < polygonPoints.size() - 1; i++) {
                Point p1 = polygonPoints.get(i);
                Point p2 = polygonPoints.get(i + 1);
                g.drawLine(p1.getX(), p1.getY(), p2.getX(), p2.getY());
            }
        }
    }
}
