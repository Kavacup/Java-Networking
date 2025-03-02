package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;
import java.awt.*;

public class MessageSenderField extends JPanel {
    public MessageSenderField() {
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        JTextField textField = new JTextField(100);
        textField.setMinimumSize(new Dimension(300, 30));
        textField.setPreferredSize(new Dimension(300, 30));
        add(textField);

        JButton sendButton = new JButton("Send");
        add(sendButton);
    }
}
