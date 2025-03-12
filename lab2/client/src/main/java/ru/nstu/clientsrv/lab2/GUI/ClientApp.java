package ru.nstu.clientsrv.lab2.GUI;

import java.awt.Dimension;
import java.util.Collection;
import java.util.LinkedList;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import ru.nstu.clientsrv.lab2.ClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.Topic;

public class ClientApp extends JFrame {
    private final ClientGUILeftPanel clientGUILeftPanel;
    private final ClientGUIRightPanel clientGUIRightPanel;
    private ClientSideHandler clientSideHandler;
    private LinkedList<ClientMessage> shownMessages; // implements queue
    private int maxMessagesAmount = 5;

    public ClientApp() {
        super("Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));
        clientGUILeftPanel = new ClientGUILeftPanel(this);
        mainPanel.add(clientGUILeftPanel);
        clientGUIRightPanel = new ClientGUIRightPanel(this);
        mainPanel.add(clientGUIRightPanel);
        add(mainPanel);
        setPreferredSize(new Dimension(800, 600));
        pack();

        shownMessages = new LinkedList<>();
    }

    public void showMessages() { // received from server?
        JPanel inboxPanel = clientGUIRightPanel.getInboxScrollPanel().getInboxPanel();
        inboxPanel.removeAll(); // probably not effective, but idc
        for (ClientMessage message : shownMessages) {
            TopicMessage topicMessage = new TopicMessage(message);
            inboxPanel.add(topicMessage);
        }
    }

    public void showTopics(Collection<Topic> topics) { // received from server once?
        TopicsScrollPanel topicsScrollPanel = clientGUILeftPanel.getTopicsScrollPanel();
        topicsScrollPanel.getTopicsPanel().removeAll();
        for (Topic topic : topics) {
            TopicRadioButton topicRadioButton = new TopicRadioButton(topic.toString());
            clientGUILeftPanel.getTopicsScrollPanel().addTopic(topicRadioButton);
        }
    }

    public ClientMessage formMessage(String message, String user, String topicName) { // send this to socket
        Topic topic = new Topic(topicName);
        ClientMessage clientMessage = new ClientMessage(message, user, topic);
        return clientMessage;
    }

    public void receiveMessage(ClientMessage clientMessage) {
        int currentSize = shownMessages.size();
        if (currentSize == maxMessagesAmount) {
            shownMessages.removeFirst();
        }
        shownMessages.addLast(clientMessage);
        showMessages(); // EXTREAM HYPE
    }

    public String getUsername() {
        String username = getClientGUILeftPanel().getUserNamePicker().getUsername();
        if (username.isEmpty())
            username = "Anonymous";
        return username;
    }

    public String getSelectedTopic() {
        String topic = getClientGUILeftPanel().getTopicsScrollPanel().getSelectedTopic();
        if (topic == null)
            topic = "General";
        return topic;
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
}