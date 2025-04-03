package ru.nstu.clientsrv.lab3.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab3.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab3.messages.interfaces.server.IServerSideHandler;

/**
 * <h1>Client -> Server</h1>
 * <h3>Client writes:</h3>
 * <ul>
 * <li>ClientTopicMessage</li>
 * <li>ClientMessage</li>
 * </ul>
 */
public class ClientTopicMessage implements IMessage {
    private final ClientMessage clientMessage;
    private final Client client;

    public ClientTopicMessage(ClientMessage clientMessage, Client client) {
        this.clientMessage = clientMessage;
        this.client = client;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.isConnected();
        if (isConnected) {
            clientSideHandler.sendObject(this);
            clientSideHandler.sendObject(this.clientMessage);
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
            ClientMessage message = serverSideHandler.readClientMessage(); // Read object from input stream
            serverSideHandler.registerNewMessage(message); // Register (publish) new message
        } catch (ClassNotFoundException ex) {
            System.err.println("ClientTopicMessage.serverAction(): Class Not Found Exception: " + ex.getMessage());
        }
    }

    private void skipServerRead(IServerSideHandler serverSideHandler) {
        try {
            serverSideHandler.readClientMessage();
        } catch (Exception ignored) {}
    }
}
