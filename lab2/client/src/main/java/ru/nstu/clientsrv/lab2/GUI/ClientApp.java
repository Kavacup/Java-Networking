package ru.nstu.clientsrv.lab2.GUI;

import java.awt.Dimension;
import java.util.Collection;
import java.util.Date;
import java.util.Vector;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class ClientApp extends JFrame {
    private final ClientGUILeftPanel clientGUILeftPanel;
    private final ClientGUIRightPanel clientGUIRightPanel;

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

        // REMOVE BELOW LATER
        Vector<String> topics = new Vector<>();
        for (int i = 1; i <= 8; i++) topics.add("Topic " + i);
        showTopics(topics);

        Vector<TopicMessage> messages = new Vector<>();
        for (int i = 1; i <= 8; i++) {
            TopicMessage message = new TopicMessage(new Date(), "Topic " + i, "User " + i,
                    "Message " + i);
            messages.add(message);
        }
        showMessages(messages);
    }
    public void showMessages(Collection<TopicMessage> messages) { // received from server?
        JPanel inboxPanel = clientGUIRightPanel.getInboxScrollPanel().getInboxPanel();
        inboxPanel.removeAll();
        for (TopicMessage message : messages) inboxPanel.add(message);
    }
    public void showTopics(Collection<String> topics) { // received from server once?
        TopicsScrollPanel topicsScrollPanel = clientGUILeftPanel.getTopicsScrollPanel();
        topicsScrollPanel.getTopicsPanel().removeAll();
        for (String topic : topics) {
            TopicRadioButton topicRadioButton = new TopicRadioButton(topic);
            clientGUILeftPanel.getTopicsScrollPanel().addTopic(topicRadioButton);
        }
    }
    public void sendMessage(String message, String user, String topic) { // send to socket here
        Date date = new Date();
        System.out.println("Send at " + date + " by " + user + " to " + topic + ": " + message);
    }
    public String getUsername() {
        String username = getClientGUILeftPanel().getUserNamePicker().getUsername();
        if (username.isEmpty()) username = "Anonymous";
        return username;
    }
    public String getSelectedTopic() {
        String topic = getClientGUILeftPanel().getTopicsScrollPanel().getSelectedTopic();
        if (topic == null) topic = "General";
        return topic;
    }

    public ClientGUILeftPanel getClientGUILeftPanel() {
        return clientGUILeftPanel;
    }
    public ClientGUIRightPanel getClientGUIRightPanel() {
        return clientGUIRightPanel;
    }
}