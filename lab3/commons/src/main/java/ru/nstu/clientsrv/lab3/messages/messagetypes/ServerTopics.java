package ru.nstu.clientsrv.lab3.messages.messagetypes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.Topic;
import ru.nstu.clientsrv.lab3.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab3.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab3.messages.interfaces.server.IServerSideHandler;

/**
 * <h1>Server -> Client</h1>
 * <h3>Server writes:</h3>
 * <ul>
 * <li>ServerTopics</li>
 * <li>TopicList</li>
 * </ul>
 */
public class ServerTopics implements IMessage {
    private final TopicSet topics;
    private final Client client;

    public ServerTopics(TopicSet topics, Client client) {
        this.topics = topics;
        this.client = client;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.isConnected();
        if (isConnected) {
            IClientApp clientApp = clientSideHandler.getParent();
            String prevTopicName = clientApp.getSelectedTopic();
            List<Topic> list = new ArrayList<>(topics.getTopics());
            Collections.sort(list);
            boolean hasPreviousTopic = hasPreviousTopic(prevTopicName);
            clientApp.showTopics(list);
            if (hasPreviousTopic)
                clientApp.setSelectedTopic(prevTopicName);
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.sendMessage(this, client);
    }

    private boolean hasPreviousTopic(String prev) {
        for (Topic topic : topics.getTopics()) {
            if (topic.toString().equals(prev)) {
                return true;
            }
        }
        return false;
    }
}
