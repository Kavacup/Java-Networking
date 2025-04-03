package ru.nstu.clientsrv.lab2.GUI;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ItemEvent;
import java.io.IOException;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.EmptyBorder;

import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.messagetypes.ClientTopicSub;
import ru.nstu.clientsrv.lab2.messages.messagetypes.ClientTopicUnsub;

public class TopicRadioButton extends JPanel {
    private final ClientApp parentApp;
    private final JRadioButton jRadioButton;
    private final JLabel topicLabel;

    public TopicRadioButton(String topic, ClientApp parentApp) {
        this.parentApp = parentApp;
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
            IClientSideHandler clientSideHandler = parentApp.getClientSideHandler();
            Topic changingTopic = new Topic(topicLabel.getText());
            Client thisClient = new Client(parentApp.getUsername());
            if (jRadioButton.isSelected()) {
                ClientTopicSub clientTopicSub = new ClientTopicSub(changingTopic, thisClient);
                try {
                    clientTopicSub.clientAction(clientSideHandler);
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            } else {
                ClientTopicUnsub clientTopicUnsub = new ClientTopicUnsub(changingTopic, thisClient);
                try {
                    clientTopicUnsub.clientAction(clientSideHandler);
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        });
    }

    public JRadioButton getJRadioButton() {
        return jRadioButton;
    }

    public String getTopic() {
        return topicLabel.getText();
    }
}
