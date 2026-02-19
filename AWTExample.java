import java.awt.*;
import java.awt.event.*;

public class AWTExample {

    public static void main(String[] args) {

        // Create Frame
        Frame frame = new Frame("AWT Working Example");

        // Create components
        Label label = new Label("Click the button");
        Button button = new Button("Click Me");

        // Set layout
        frame.setLayout(new FlowLayout());

        // Add components to frame
        frame.add(label);
        frame.add(button);

        // Button click event
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Button Clicked!");
            }
        });

        // Window closing event (Important)
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
                System.exit(0);
            }
        });

        // Frame settings
        frame.setSize(300, 200);
        frame.setVisible(true);
    }
}
