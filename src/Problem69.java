import acm.program.Program;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class Problem69 extends Program {
    private JTextArea chatArea;
    private JTextField textField;

    public void init() {
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(chatArea.getFont().deriveFont(20f));
        add(new JScrollPane(chatArea), CENTER);

        textField = new JTextField(30);
        textField.addActionListener(this);
        add(textField, SOUTH);
        add(new JButton("Enter"), SOUTH);

        addActionListeners();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Enter") || e.getSource() == textField) {
            String text = textField.getText();
            if (!text.isEmpty()) {
                chatArea.append(text + "\n");
                chatArea.setCaretPosition(chatArea.getDocument().getLength()); // scroll to bottom
                textField.setText("");
            }
        }
    }
}