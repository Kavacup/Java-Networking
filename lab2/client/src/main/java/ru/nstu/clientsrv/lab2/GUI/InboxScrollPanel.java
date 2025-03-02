package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class InboxScrollPanel extends JPanel {
    private final ClientGUIRightPanel parent;
    private final JPanel inboxPanel;
    private final JScrollPane jScrollPane;

    public InboxScrollPanel(ClientGUIRightPanel parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(300, 400));
        setPreferredSize(new Dimension(300, 500));

        inboxPanel = new JPanel();
        inboxPanel.setLayout(new BoxLayout(inboxPanel, BoxLayout.Y_AXIS));

        jScrollPane = new JScrollPane(inboxPanel);
        jScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        for (int i = 1; i <= 8; i++) {
            TopicMessage message = new TopicMessage(new Date(), "Topic " + i, "User " + i,
                    "ihpoihpguhasd;ljkgbnakl;jsdgbnlkasdhnglkasdhnglkjasdkjg Message " + i);
            message.setPreferredSize(new Dimension(0, 80));
            message.setMinimumSize(new Dimension(0, 80));
            message.setMaximumSize(new Dimension(Integer.MAX_VALUE, message.getPreferredSize().height));
            message.setAlignmentX(Component.LEFT_ALIGNMENT);
            inboxPanel.add(message);
        }

        add(jScrollPane, BorderLayout.CENTER);
    }
    public JPanel getInboxPanel() {
        return inboxPanel;
    }
    public JScrollPane getJScrollPane() {
        return jScrollPane;
    }
}
