import acm.graphics.GImage;
import acm.program.GraphicsProgram;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Problem67 extends GraphicsProgram {
    private static final int FIELD_SIZE = 40;
    private JTextField textField;
    private JButton button;

    public void init() {
        textField = new JTextField(FIELD_SIZE);
        textField.addActionListener(this);
        add(textField, BorderLayout.NORTH);

        button = new JButton("Add");
        button.addActionListener(this);
        add(button, BorderLayout.NORTH);
//        addActionListeners();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == textField || e.getSource() == button) { // e.getActionCommand("Add")
            showImage(textField.getText());
            textField.setText("");
        }
    }

    private void showImage(String path) {
        try {
            GImage image = new GImage(path);

            image.scale(Math.min(getWidth() / image.getWidth(), getHeight() / image.getHeight()));
            double x = getWidth() / 2.0 - image.getWidth() / 2.0;
            double y = getHeight() / 2.0 - image.getHeight() / 2.0;
            add(image, x, y);
        } catch (Exception e) {
            e.printStackTrace();
            removeAll();
        }
    }
}
