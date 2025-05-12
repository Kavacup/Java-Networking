package ru.nstu.clientsrv.lab4.GUI;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ItemEvent;

import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

// import ru.nstu.clientsrv.lab4.ClientSideHandler;

public class TopicCheckBox extends JPanel {
    private final JCheckBox jCheckBox;
    private final JLabel topicLabel;

    public TopicCheckBox(String topic, ClientApp parentApp) {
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
        jCheckBox = new JCheckBox();
        add(jCheckBox, gridBagConstraints);

        jCheckBox.addItemListener((ItemEvent e) -> {
            String token = parentApp.getUuid().toString();
            // ClientSideHandler clientSideHandler = parentApp.getClientSideHandler();
            if (jCheckBox.isSelected()) {
                // clientSideHandler.subscribe(token, topic);
                parentApp.disableLowerCheckBoxes(topic);
            } else {
                // clientSideHandler.unsubscribe(token, topic);
                parentApp.enableLowerCheckBoxes(topic);
            }
        });
    }

    public JCheckBox getJCheckBox() {
        return jCheckBox;
    }

    public String getTopic() {
        return topicLabel.getText();
    }
}
