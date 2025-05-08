package ru.nstu.clientsrv.lab4.GUI;

import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowListener;
import java.util.Collection;
import java.util.LinkedList;
import java.util.UUID;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import ru.nstu.clientsrv.lab4.messages.entities.Client;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import ru.nstu.clientsrv.lab4.messages.interfaces.client.IClientSideHandler;

public class ClientApp extends JFrame {
    private final ClientGUILeftPanel clientGUILeftPanel;
    private final ClientGUIRightPanel clientGUIRightPanel;
    private IClientSideHandler clientSideHandler;
    private final LinkedList<ClientMessage> shownMessages; // implements queue
    private final UUID uuid;

    public ClientApp() {
        super("Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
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
        setPreferredSize(new Dimension(800, 600));
        pack();

        this.setVisible(true);

        shownMessages = new LinkedList<>();
        uuid = UUID.randomUUID();
    }

    public UUID getUuid() {
        return uuid;
    }

    public Client getClient() {
        return new Client(getUsername(), getUuid());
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
            TopicRadioButton topicRadioButton = new TopicRadioButton(topic.toString(), this);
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
        topicsScrollPanel.setSelectedTopic(topicName);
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

    public void setClientHandler(IClientSideHandler clientSideHandler) {
        this.clientSideHandler = clientSideHandler;
    }

    public IClientSideHandler getClientSideHandler() {
        return clientSideHandler;
    }
}