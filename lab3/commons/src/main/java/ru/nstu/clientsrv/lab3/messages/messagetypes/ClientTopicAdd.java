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
            clientSideHandler.sendObject(this.messageTopic);
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        Client targetClient = serverSideHandler.getClientByName(client.getName());
        if (targetClient == null) {
            skipServerRead(serverSideHandler);
            return;
        }

        try {
            Topic topic = serverSideHandler.readTopic(); // Read object from input stream
            if (serverSideHandler.addTopic(topic)) { // Add topic
                serverSideHandler.registerNewTopic(topic);
            }
        } catch (ClassNotFoundException ex) {
            System.err.println("ClientTopicAdd.serverAction(): Class Not Found Exception: " + ex.getMessage());
        }
    }

    private void skipServerRead(IServerSideHandler serverSideHandler) {
        try {
            serverSideHandler.readTopic();
        } catch (Exception ignored) {
        }
    }
}
