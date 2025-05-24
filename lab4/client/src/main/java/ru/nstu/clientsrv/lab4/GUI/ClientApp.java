package ru.nstu.clientsrv.lab4.GUI;

import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Collection;
import java.util.Set;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import ru.nstu.clientsrv.lab4.ClientSideHandler;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class ClientApp extends JFrame {
    private final ClientGUILeftPanel clientGUILeftPanel;
    private final ClientGUIRightPanel clientGUIRightPanel;
    private ClientSideHandler clientSideHandler;

    public ClientApp() {
        super("Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                clientSideHandler.disconnect();
            }
        });

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));
        clientGUILeftPanel = new ClientGUILeftPanel(this);
        mainPanel.add(clientGUILeftPanel);
        clientGUIRightPanel = new ClientGUIRightPanel(this);
        mainPanel.add(clientGUIRightPanel);
        add(mainPanel);
        setPreferredSize(new Dimension(1000, 600));
        pack();

        this.setVisible(true);
    }

    public void showMessages(Collection<ClientMessage> messages) {
        clientGUIRightPanel.getInboxScrollPanel().showMessages(messages);
    }

    public Set<Topic> getShowingTopics() {
        return clientGUILeftPanel.getTopicsScrollPanel().getShowingTopics();
    }

    public void showTopics(Collection<Topic> topics) {
        clientGUILeftPanel.getTopicsScrollPanel().showTopics(topics);
        clientGUIRightPanel.getMessageSenderField().addTopicsToComboBox(topics);
    }

    public ClientMessage formMessage(String message, String user, String topicName) { // send this to socket
        Topic topic = new Topic(topicName);
        ClientMessage clientMessage = new ClientMessage(message, user, topic);
        return clientMessage;
    }

    public String getUsername() {
        String username = getClientGUILeftPanel().getUserNamePicker().getUsername();
        if (username.isEmpty())
            username = "Anonymous";
        return username;
    }

    public void selectTopic(String topicName) {
        TopicsScrollPanel topicsScrollPanel = getClientGUILeftPanel().getTopicsScrollPanel();
        topicsScrollPanel.selectTopic(topicName);
    }

    public void setSelectedTopics(Set<String> topics) {
        for (String topic : topics) {
            selectTopic(topic);
        }
    }

    public Set<Topic> getSelectedTopics() {
        Set<Topic> topics = getClientGUILeftPanel().getTopicsScrollPanel().getSelectedTopics();
        // if (topics.isEmpty())
        // topics.add(new Topic("General"));
        return topics;
    }

    public ClientGUILeftPanel getClientGUILeftPanel() {
        return clientGUILeftPanel;
    }

    public ClientGUIRightPanel getClientGUIRightPanel() {
        return clientGUIRightPanel;
    }

    public void setClientHandler(ClientSideHandler clientSideHandler) {
        this.clientSideHandler = clientSideHandler;
    }

    public ClientSideHandler getClientSideHandler() {
        return clientSideHandler;
    }

    public void enableLowerCheckBoxes(String topic) {
        clientGUILeftPanel.getTopicsScrollPanel().enableLowerCheckBoxes(topic);
    }

    public void disableLowerCheckBoxes(String topic) {
        clientGUILeftPanel.getTopicsScrollPanel().disableLowerCheckBoxes(topic);
    }
}