package ru.nstu.clientsrv.lab2.GUI;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class ClientGUILeftPanel extends JPanel {
    private final ClientApp parentFrame;
    private final TopicsScrollPanel topicsScrollPanel;
    private final UserNamePicker userNamePicker;

    public ClientGUILeftPanel(ClientApp parentFrame) {
        this.parentFrame = parentFrame;
        BorderLayout borderLayout = new BorderLayout();
        setLayout(borderLayout);

        JLabel label = new JLabel("Topics", JLabel.CENTER);
        add(label, BorderLayout.NORTH);

        topicsScrollPanel = new TopicsScrollPanel(this);
        add(topicsScrollPanel, BorderLayout.CENTER);

        userNamePicker = new UserNamePicker(this);
        add(userNamePicker, BorderLayout.SOUTH);
    }

    public ClientApp getParentFrame() {
        return parentFrame;
    }

    public TopicsScrollPanel getTopicsScrollPanel() {
        return topicsScrollPanel;
    }

    public UserNamePicker getUserNamePicker() {
        return userNamePicker;
    }
}
