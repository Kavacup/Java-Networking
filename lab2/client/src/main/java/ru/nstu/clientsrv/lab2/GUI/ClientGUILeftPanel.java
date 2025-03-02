package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;
import java.awt.*;

public class ClientGUILeftPanel extends JPanel {
    private JPanel parentFrame;

    public ClientGUILeftPanel(JPanel parentFrame) {
        this.parentFrame = parentFrame;
        BorderLayout borderLayout = new BorderLayout();
        setLayout(borderLayout);

        JLabel label = new JLabel("Topics", JLabel.CENTER);
        add(label, BorderLayout.NORTH);

        TopicsScrollPanel topicsScrollPanel = new TopicsScrollPanel();
        add(topicsScrollPanel, BorderLayout.CENTER);

        UserNamePicker userNamePicker = new UserNamePicker();
        add(userNamePicker, BorderLayout.SOUTH);
    }

    public JPanel getParentFrame() {
        return parentFrame;
    }
}
