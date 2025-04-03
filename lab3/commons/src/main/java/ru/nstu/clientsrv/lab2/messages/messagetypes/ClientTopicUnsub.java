package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

/**
 * <h1>Client -> Server</h1>
 * <h3>Client writes:</h3>
 * <ul>
 * <li>ClientTopicUnsub</li>
 * <li>Topic</li>
 * </ul>
 */
public class ClientTopicUnsub implements IMessage {
    private final Topic topic;
    private final Client client;

    public ClientTopicUnsub(Topic topic, Client client) {
        this.topic = topic;
        this.client = client;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.isConnected();
        if (isConnected) {
            clientSideHandler.sendObject(this);
            clientSideHandler.sendObject(this.topic);
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        try {
            Topic topic = serverSideHandler.readTopic(); // Read object from input stream
            serverSideHandler.unsubTopic(topic, client); // Unsub topic
        } catch (ClassNotFoundException ex) {
            System.err.println("ClientTopicUnsub.serverAction(): Class Not Found Exception: " + ex.getMessage());
        }
    }
}
