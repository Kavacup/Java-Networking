package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class TopicMessage extends JPanel {
    public TopicMessage(Date date, String topicName, String sender, String message) {
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        setLayout(gridBagLayout);

        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;

        gridBagConstraints.gridx = 0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        JLabel dateLabel = new JLabel(formatDate(date), JLabel.LEFT);
        dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(dateLabel, gridBagConstraints);

        gridBagConstraints.gridx = 1;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        JLabel topicNameLabel = new JLabel(topicName, JLabel.CENTER);
        topicNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(topicNameLabel, gridBagConstraints);

        gridBagConstraints.gridx = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        JLabel senderLabel = new JLabel(sender, JLabel.RIGHT);
        senderLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(senderLabel, gridBagConstraints);

        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = GridBagConstraints.BOTH;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        JLabel messageLabel = new JLabel(message, JLabel.LEFT);
        messageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(messageLabel, gridBagConstraints);
    }

    String formatDate(Date date) {
        java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("HH:mm:ss");
        formatter.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return formatter.format(date);
    }
}
