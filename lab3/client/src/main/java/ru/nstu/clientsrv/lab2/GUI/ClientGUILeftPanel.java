package ru.nstu.clientsrv.lab2.GUI;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class ClientGUILeftPanel extends JPanel {
    private final ClientApp parentFrame;
    private final TopicsScrollPanel topicsScrollPanel;
    private final UserNamePicker userNamePicker;
    private final TopicAdder topicAdder;

    public ClientGUILeftPanel(ClientApp parentFrame) {
        this.parentFrame = parentFrame;
        GridBagConstraints gbc = new GridBagConstraints();
        GridBagLayout gbl = new GridBagLayout();
        setLayout(gbl);

        JLabel label = new JLabel("Topics", JLabel.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(label, gbc);

        topicsScrollPanel = new TopicsScrollPanel(this);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        add(topicsScrollPanel, gbc);

        topicAdder = new TopicAdder(this);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(topicAdder, gbc);

        userNamePicker = new UserNamePicker(this);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(userNamePicker, gbc);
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
