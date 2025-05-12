package ru.nstu.clientsrv.lab4.GUI;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.Collection;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;

public class InboxScrollPanel extends JPanel {
    private final JPanel inboxPanel;
    private final JScrollPane jScrollPane;

    public InboxScrollPanel() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(300, 400));
        setPreferredSize(new Dimension(300, 500));

        inboxPanel = new JPanel();
        inboxPanel.setLayout(new BoxLayout(inboxPanel, BoxLayout.Y_AXIS));

        jScrollPane = new JScrollPane(inboxPanel);
        jScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(jScrollPane, BorderLayout.CENTER);
    }

    public JPanel getInboxPanel() {
        return inboxPanel;
    }

    public JScrollPane getJScrollPane() {
        return jScrollPane;
    }

    public void showMessages(Collection<ClientMessage> messages) {
        inboxPanel.removeAll();
        for (ClientMessage message : messages) {
            TopicMessage topicMessage = new TopicMessage(message);
            inboxPanel.add(topicMessage);
        }
        inboxPanel.revalidate();
        inboxPanel.repaint();
    }
}
