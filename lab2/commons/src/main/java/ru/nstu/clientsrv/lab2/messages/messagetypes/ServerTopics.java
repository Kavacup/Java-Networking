package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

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

    public ServerTopics(TopicSet topics) {
        this.topics = topics;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.isConnected();
        if (isConnected) {
            IClientApp clientApp = clientSideHandler.getParent();
            ObjectInputStream in = clientSideHandler.getInputStream();
            try {
                TopicSet set = (TopicSet) in.readObject();
                List<Topic> list = new ArrayList<>(set.getTopics());
                Collections.sort(list);
                clientApp.showTopics(list);
            } catch (ClassNotFoundException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.send(this, this.topics); // Send TopicSet object
    }
}
