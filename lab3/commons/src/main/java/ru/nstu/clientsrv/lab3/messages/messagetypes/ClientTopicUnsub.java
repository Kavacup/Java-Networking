package ru.nstu.clientsrv.lab3.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.Topic;
import ru.nstu.clientsrv.lab3.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab3.messages.interfaces.server.IServerSideHandler;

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
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        Client targetClient = serverSideHandler.getClientByUUID(client.getId());
        if (targetClient == null) {
            try {
                serverSideHandler.registerNewClient(client);
            } catch (ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        }
        serverSideHandler.unsubTopic(topic, targetClient); // Unsub topic
    }
}
