package ru.nstu.clientsrv.lab4.GUI;

import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Set;
import java.util.UUID;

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
    private final LinkedList<ClientMessage> shownMessages; // implements queue
    private final UUID uuid;

    public ClientApp() {
        super("Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                // clientSideHandler.disconnect();
            }
        });

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));
        clientGUILeftPanel = new ClientGUILeftPanel(this);
        mainPanel.add(clientGUILeftPanel);
        clientGUIRightPanel = new ClientGUIRightPanel(this);
        mainPanel.add(clientGUIRightPanel);
        add(mainPanel);
        setPreferredSize(new Dimension(800, 600));
        pack();

        this.setVisible(true);

        shownMessages = new LinkedList<>();
        uuid = UUID.randomUUID();
    }

    public UUID getUuid() {
        return uuid;
    }

    public void showMessages() {
        JPanel inboxPanel = clientGUIRightPanel.getInboxScrollPanel().getInboxPanel();
        inboxPanel.removeAll(); // probably not effective, but idc
        for (ClientMessage message : shownMessages) {
            TopicMessage topicMessage = new TopicMessage(message);
            inboxPanel.add(topicMessage);
        }
        inboxPanel.revalidate();
        inboxPanel.repaint();
    }

    public void showTopics(Collection<Topic> topics) { // received from server once?
        TopicsScrollPanel topicsScrollPanel = clientGUILeftPanel.getTopicsScrollPanel();
        topicsScrollPanel.getTopicsPanel().removeAll();
        for (Topic topic : topics) {
            TopicCheckBox topicRadioButton = new TopicCheckBox(topic.toString(), this);
            topicsScrollPanel.addTopic(topicRadioButton);
        }
        topicsScrollPanel.revalidate();
        topicsScrollPanel.repaint();
    }

    public ClientMessage formMessage(String message, String user, String topicName) { // send this to socket
        Topic topic = new Topic(topicName);
        ClientMessage clientMessage = new ClientMessage(message, user, topic);
        return clientMessage;
    }

    public void receiveMessages(Collection<ClientMessage> clientMessages) {
        shownMessages.removeAll(shownMessages);
        shownMessages.addAll(clientMessages);
        showMessages(); // EXTREAM HYPE
    }

    public String getUsername() {
        String username = getClientGUILeftPanel().getUserNamePicker().getUsername();
        if (username.isEmpty())
            username = "Anonymous";
        return username;
    }

    public void setSelectedTopic(String topicName) {
        TopicsScrollPanel topicsScrollPanel = getClientGUILeftPanel().getTopicsScrollPanel();
        topicsScrollPanel.selectTopic(topicName);
    }

    public Set<String> getSelectedTopics() {
        Set<String> topics = getClientGUILeftPanel().getTopicsScrollPanel().getSelectedTopics();
        if (topics.isEmpty())
            topics.add("General");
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