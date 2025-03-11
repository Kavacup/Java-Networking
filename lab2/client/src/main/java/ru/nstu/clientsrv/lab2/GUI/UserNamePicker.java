package ru.nstu.clientsrv.lab2.GUI;

import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class UserNamePicker extends JPanel {
    private final ClientGUILeftPanel parent;
    private final JTextField usernameField;

    public UserNamePicker(ClientGUILeftPanel parent) {
        this.parent = parent;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JLabel label = new JLabel("Enter your name: ", JLabel.LEFT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT); // for the boxlayout, as it is a crap
        add(label);

        usernameField = new JTextField(20);
        usernameField.setMinimumSize(new Dimension(200, 30));
        usernameField.setPreferredSize(new Dimension(200, 30));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(usernameField);
    }

    public ClientGUILeftPanel getParent() {
        return parent;
    }

    public String getUsername() {
        return usernameField.getText();
    }
}
