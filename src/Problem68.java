import acm.graphics.GLabel;
import acm.program.GraphicsProgram;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Problem68 extends GraphicsProgram {
    private static final int X_OFFSET = 20;
    private static final int Y_OFFSET = 20;
    private static final int FIELD_SIZE = 40;
    private JTextField textField;
    private JButton button;
    private double lastY = 0;

    public void init() {
        textField = new JTextField(FIELD_SIZE);
        textField.addActionListener(this);
        add(textField, BorderLayout.SOUTH);

        button = new JButton("Enter");
        button.addActionListener(this);
        add(button, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == textField || e.getSource() == button) {
            String message = textField.getText();
            if (!message.isEmpty()) {
                showMessage(message);
            }
            textField.setText("");
        }
    }

    private void showMessage(String message) {
        GLabel label = new GLabel(message);
        label.setFont("-20");
        lastY += Y_OFFSET + label.getHeight();
        add(label, X_OFFSET, lastY);
    }
}
