package paint;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Paint Project");
        PaintPanel paintPanel = new PaintPanel();

        JComboBox<ShapeType> shapeBox = new JComboBox<>(ShapeType.values());
        JComboBox<ActionTypes> actionBox = new JComboBox<>(ActionTypes.values());

        shapeBox.addActionListener(e -> paintPanel.setSelectedShape((ShapeType) shapeBox.getSelectedItem()));
        actionBox.addActionListener(e -> paintPanel.setSelectedAction((ActionTypes) actionBox.getSelectedItem()));

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Shape:"));
        topPanel.add(shapeBox);
        topPanel.add(new JLabel("Action:"));
        topPanel.add(actionBox);

        frame.setLayout(new BorderLayout());
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(paintPanel, BorderLayout.CENTER);

        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
