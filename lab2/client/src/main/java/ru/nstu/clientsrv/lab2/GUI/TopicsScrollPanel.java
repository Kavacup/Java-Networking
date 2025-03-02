package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;
import java.awt.*;

public class TopicsScrollPanel extends JPanel {
    public TopicsScrollPanel() {
        setLayout(new BorderLayout());

        JPanel topicsPanel = new JPanel();
        topicsPanel.setLayout(new BoxLayout(topicsPanel, BoxLayout.Y_AXIS));

        JScrollPane jScrollPane = new JScrollPane(topicsPanel);
        jScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        topicsPanel.setLayout(new BoxLayout(topicsPanel, BoxLayout.Y_AXIS));
        ButtonGroup buttonGroup = new ButtonGroup();
        for (int i = 1; i <= 8; i++) {
            TopicRadioButton topicRadioButton = new TopicRadioButton("Topic " + i);
            topicsPanel.add(topicRadioButton);
            buttonGroup.add(topicRadioButton.getJRadioButton());
        }

        add(jScrollPane, BorderLayout.CENTER);
    }
}
