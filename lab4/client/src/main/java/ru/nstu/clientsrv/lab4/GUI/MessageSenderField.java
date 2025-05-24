package ru.nstu.clientsrv.lab4.GUI;

import java.awt.Dimension;
import java.util.Collection;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ru.nstu.clientsrv.lab4.ClientSideHandler;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class MessageSenderField extends JPanel {
    private final ClientGUIRightPanel parent;
    private final JTextField textField;
    private final JComboBox<String> topicSelector;

    private final JButton sendButton;

    public MessageSenderField(ClientGUIRightPanel parent) {
        this.parent = parent;
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        textField = new JTextField(100);
        textField.setMinimumSize(new Dimension(300, 30));
        textField.setPreferredSize(new Dimension(300, 30));
        add(textField);

        topicSelector = new JComboBox<>();
        add(topicSelector);

        sendButton = new JButton("Send");
        addSendListener();
        add(sendButton);
    }

    private void addSendListener() {
        sendButton.addActionListener(e -> {
            String message = getMessage();
            clearMessage();
            ClientApp clientApp = parent.getParentApp();
            String user = clientApp.getUsername();
            String topic = topicSelector.getSelectedItem().toString();
            ClientMessage clientMessage = clientApp.formMessage(message, user, topic);
            ClientSideHandler clientSideHandler = clientApp.getClientSideHandler();
            clientSideHandler.sendMessage(clientMessage);
        });
    }

    public String getMessage() {
        return textField.getText();
    }

    public void clearMessage() {
        textField.setText(null);
    }

    public JButton getSendButton() {
        return sendButton;
    }

    public JComboBox<String> getTopicSelector() {
        return topicSelector;
    }

    public void addTopicsToComboBox(Collection<Topic> topics) {
        Object lastCheckedTopic = topicSelector.getSelectedItem();
        String lastCheckedTopicName = "";
        if (lastCheckedTopic != null)
            lastCheckedTopicName = lastCheckedTopic.toString();
        topicSelector.removeAllItems();
        boolean hasPrev = false;
        for (Topic topic : topics) {
            String topicName = topic.toString();
            topicSelector.addItem(topicName);
            if (topicName.equals(lastCheckedTopicName)) {
                topicSelector.setSelectedItem(topicName);
                hasPrev = true;
            }
        }
        if (!hasPrev) {
            topicSelector.setSelectedItem("General");
        }
    }
}
