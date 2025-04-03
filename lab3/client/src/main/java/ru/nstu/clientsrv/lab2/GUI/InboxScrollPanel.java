package ru.nstu.clientsrv.lab2.GUI;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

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

        add(jScrollPane, BorderLayout.CENTER);
    }

    public JPanel getInboxPanel() {
        return inboxPanel;
    }

    public JScrollPane getJScrollPane() {
        return jScrollPane;
    }
}
