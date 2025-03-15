package ru.nstu.clientsrv.lab2.messages.messagetypes;

import ru.nstu.clientsrv.lab2.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

import java.io.IOException;
import java.io.ObjectInputStream;

/**
 * <h1> Server -> Client </h1>
 * <h3> Server writes: </h3>
 * <ul>
 *     <li>ServerTopics</li>
 *     <li>TopicList</li>
 * </ul>
 */
public class ServerTopics implements IMessage {
    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        IClientApp clientApp = clientSideHandler.getParent();
        ObjectInputStream in = clientSideHandler.getInputStream();
        try {
            TopicSet list = (TopicSet) in.readObject(); // я трогал Topic, см. изменения
            clientApp.showTopics(list.getTopics());
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.send(this, serverSideHandler.getTopicSet()); // Send TopicSet object
    }
}
