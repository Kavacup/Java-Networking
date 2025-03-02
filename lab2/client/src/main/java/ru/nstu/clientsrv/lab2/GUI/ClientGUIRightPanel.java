package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;
import java.awt.*;

public class ClientGUIRightPanel extends JPanel {
    private JPanel parentFrame;

    public ClientGUIRightPanel(JPanel parentFrame) {
        this.parentFrame = parentFrame;
        BorderLayout borderLayout = new BorderLayout();
        setLayout(borderLayout);

        JLabel label = new JLabel("Inbox", JLabel.CENTER);
        add(label, BorderLayout.NORTH);

        InboxScrollPanel inboxScrollPanel = new InboxScrollPanel();
        add(inboxScrollPanel, BorderLayout.CENTER);

        MessageSenderField messageSenderField = new MessageSenderField();
        add(messageSenderField, BorderLayout.SOUTH);
    }

    public JPanel getParentFrame() {
        return parentFrame;
    }
}