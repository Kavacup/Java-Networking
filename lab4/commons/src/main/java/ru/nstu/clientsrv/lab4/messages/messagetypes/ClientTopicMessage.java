package ru.nstu.clientsrv.lab4.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab4.messages.entities.Client;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab4.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab4.messages.interfaces.server.IServerSideHandler;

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
        clientSideHandler.sendObject(this);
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
        serverSideHandler.registerNewMessage(clientMessage);
    }
}
