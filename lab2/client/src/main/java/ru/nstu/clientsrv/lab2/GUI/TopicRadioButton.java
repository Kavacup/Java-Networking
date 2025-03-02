package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ItemEvent;

public class TopicRadioButton extends JPanel {
    private JRadioButton jRadioButton;

    public TopicRadioButton(String topic) {
        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;

        gridBagConstraints.gridx = 0;
        gridBagConstraints.weightx = 1.0;
        JLabel topicLabel = new JLabel(topic);
        add(topicLabel, gridBagConstraints);

        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0;
        jRadioButton = new JRadioButton();
        jRadioButton.addItemListener(e -> System.out.println("Topic " + topic + " is " +
                (e.getStateChange() == ItemEvent.SELECTED ? "checked" : "unchecked")));
        add(jRadioButton, gridBagConstraints);
    }

    public JRadioButton getJRadioButton() {
        return jRadioButton;
    }
}
