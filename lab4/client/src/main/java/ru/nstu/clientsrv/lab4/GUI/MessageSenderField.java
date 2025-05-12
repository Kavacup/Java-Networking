package ru.nstu.clientsrv.lab4.GUI;

import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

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
            String user = clientApp.getName();
            // String topic = clientApp.getOpenedTopic();
            // ClientMessage clientMessage = clientApp.formMessage(message, user, topic);
            // ClientSideHandler clientSideHandler = clientApp.getClientSideHandler();
            // clientSideHandler.sendMessage(clientMessage);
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
