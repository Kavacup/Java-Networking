package ru.nstu.clientsrv.lab2.GUI;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Date;

import javax.swing.JLabel;
import javax.swing.JPanel;

import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;

public class TopicMessage extends JPanel {
    public TopicMessage(Date date, String topicName, String sender, String message) {
        setPreferredSize(new Dimension(0, 80));
        setMinimumSize(new Dimension(0, 80));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, getPreferredSize().height));
        setAlignmentX(Component.LEFT_ALIGNMENT);

        layoutContainer(date, topicName, sender, message);
    }

    public TopicMessage(ClientMessage clientMessage) {
        this(clientMessage.getDate(), clientMessage.getTopic().toString(), clientMessage.getUser(),
                clientMessage.getMessage());
    }

    private void layoutContainer(Date date, String topicName, String sender, String message) {
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        setLayout(gridBagLayout);

        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;

        addDateLabel(gridBagConstraints, date);
        addTopicLabel(gridBagConstraints, topicName);
        addSenderLabel(gridBagConstraints, sender);
        addMessageLabel(gridBagConstraints, message);
    }

    private void addDateLabel(GridBagConstraints gridBagConstraints, Date date) {
        gridBagConstraints.gridx = 0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        JLabel dateLabel = new JLabel(formatDate(date), JLabel.LEFT);
        dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(dateLabel, gridBagConstraints);
    }

    private void addTopicLabel(GridBagConstraints gridBagConstraints, String topicName) {
        gridBagConstraints.gridx = 1;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        JLabel topicLabel = new JLabel(topicName, JLabel.CENTER);
        topicLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(topicLabel, gridBagConstraints);
    }

    private void addSenderLabel(GridBagConstraints gridBagConstraints, String sender) {
        gridBagConstraints.gridx = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        JLabel senderLabel = new JLabel(sender, JLabel.RIGHT);
        senderLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(senderLabel, gridBagConstraints);
    }

    private void addMessageLabel(GridBagConstraints gridBagConstraints, String message) {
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
