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
 * <li>ClientTopicAdd</li>
 * <li>Topic</li>
 * </ul>
 */
public class ClientTopicAdd implements IMessage {
    private final Topic messageTopic;
    private final Client client;

    public ClientTopicAdd(Topic messageTopic, Client client) {
        this.messageTopic = messageTopic;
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
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        if (serverSideHandler.addTopic(messageTopic)) {
            serverSideHandler.registerNewTopic(messageTopic);
        }
    }
}
