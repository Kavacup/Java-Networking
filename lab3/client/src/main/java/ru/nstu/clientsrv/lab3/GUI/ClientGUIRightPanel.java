package ru.nstu.clientsrv.lab3.GUI;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class ClientGUIRightPanel extends JPanel {
    private final ClientApp parentApp;
    private final InboxScrollPanel inboxScrollPanel;
    private final MessageSenderField messageSenderField;

    public ClientGUIRightPanel(ClientApp parentFrame) {
        this.parentApp = parentFrame;
        BorderLayout borderLayout = new BorderLayout();
        setLayout(borderLayout);

        JLabel label = new JLabel("Inbox", JLabel.CENTER);
        add(label, BorderLayout.NORTH);
        inboxScrollPanel = new InboxScrollPanel(this);
        add(inboxScrollPanel, BorderLayout.CENTER);
        messageSenderField = new MessageSenderField(this);
        add(messageSenderField, BorderLayout.SOUTH);
    }

    public ClientApp getParentApp() {
        return parentApp;
    }

    public InboxScrollPanel getInboxScrollPanel() {
        return inboxScrollPanel;
    }

    public MessageSenderField getMessageSenderField() {
        return messageSenderField;
    }
}