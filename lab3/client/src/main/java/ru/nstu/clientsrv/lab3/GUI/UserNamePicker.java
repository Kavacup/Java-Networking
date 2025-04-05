package ru.nstu.clientsrv.lab3.GUI;

import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientSideHandler;

public class UserNamePicker extends JPanel {
    private final ClientGUILeftPanel parent;
    private final JTextField usernameField;
    private final JButton submitButton;

    public UserNamePicker(ClientGUILeftPanel parent) {
        this.parent = parent;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JLabel label = new JLabel("Enter your name: ", JLabel.LEFT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT); // for the boxlayout, as it is a crap
        add(label);

        usernameField = new JTextField(20);
        submitButton = new JButton("Submit");

        JPanel usernamePanel = getUsernamePanel();
        usernamePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(usernamePanel);
    }

    private JPanel getUsernamePanel() {
        JPanel usernamePanel = new JPanel();
        usernamePanel.setLayout(new BoxLayout(usernamePanel, BoxLayout.X_AXIS));
        formatUsernameField();
        formatSubmitButton();
        usernamePanel.add(usernameField);
        usernamePanel.add(submitButton);
        return usernamePanel;
    }

    private void formatUsernameField() {
        usernameField.setMinimumSize(new Dimension(200, 30));
        usernameField.setPreferredSize(new Dimension(200, 30));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void formatSubmitButton() {
        submitButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
        submitButton.addActionListener(e -> {
            acceptUsername();
        });
    }

    public void acceptUsername() {
        String username = getUsername();
        if (username.isEmpty())
            return;
        usernameField.setEditable(false);
        submitButton.setEnabled(false);
        IClientSideHandler clientSideHandler = parent.getParentFrame().getClientSideHandler();
        synchronized (clientSideHandler) {
            clientSideHandler.notify();
        }
    }

    public ClientGUILeftPanel getParentPanel() {
        return parent;
    }

    public String getUsername() {
        return usernameField.getText();
    }
}
