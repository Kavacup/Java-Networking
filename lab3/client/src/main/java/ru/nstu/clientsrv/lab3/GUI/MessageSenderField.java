package ru.nstu.clientsrv.lab3.GUI;

import java.awt.Dimension;
import java.io.IOException;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab3.messages.messagetypes.ClientTopicMessage;

public class MessageSenderField extends JPanel {
    private final ClientGUIRightPanel parent;
    private final JTextField textField;
    private final JButton sendButton;

    public MessageSenderField(ClientGUIRightPanel parent) {
        this.parent = parent;
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        textField = new JTextField(100);
        textField.setMinimumSize(new Dimension(300, 30));
        textField.setPreferredSize(new Dimension(300, 30));
        add(textField);

        sendButton = new JButton("Send");
        addSendListener();
        add(sendButton);
    }

    private void addSendListener() {
        sendButton.addActionListener(e -> {
            String message = getMessage();
            clearMessage();
            ClientApp clientApp = parent.getParentApp();
            Client thisClient = clientApp.getClient();
            String user = thisClient.getName();
            String topic = clientApp.getSelectedTopic();

            ClientMessage clientMessage = clientApp.formMessage(message, user, topic);
            ClientTopicMessage clientTopicMessage = new ClientTopicMessage(clientMessage, thisClient);
            try {
                clientTopicMessage.clientAction(clientApp.getClientSideHandler());
            } catch (IOException e1) {
                e1.printStackTrace();
            }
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
}
