package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;
import java.awt.*;

public class UserNamePicker extends JPanel {
    public UserNamePicker() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JLabel label = new JLabel("Enter your name: ", JLabel.LEFT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT); // for the boxlayout, as it is a crap
        add(label);

        JTextField textField = new JTextField(20);
        textField.setMinimumSize(new Dimension(200, 30));
        textField.setPreferredSize(new Dimension(200, 30));
        textField.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(textField);
    }
}
