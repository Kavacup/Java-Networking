package ru.nstu.clientsrv.lab4.GUI;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ItemEvent;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.EmptyBorder;

public class TopicRadioButton extends JPanel {
    private final JRadioButton jRadioButton;
    private final JLabel topicLabel;

    public TopicRadioButton(String topic, ClientApp parentApp) {
        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;

        gridBagConstraints.gridx = 0;
        gridBagConstraints.weightx = 1.0;
        topicLabel = new JLabel(topic);
        add(topicLabel, gridBagConstraints);

        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0;
        jRadioButton = new JRadioButton();
        add(jRadioButton, gridBagConstraints);

        jRadioButton.addItemListener((ItemEvent e) -> {
            // TODO force re-poll of messages
        });
    }

    public JRadioButton getJRadioButton() {
        return jRadioButton;
    }

    public String getTopic() {
        return topicLabel.getText();
    }
}
