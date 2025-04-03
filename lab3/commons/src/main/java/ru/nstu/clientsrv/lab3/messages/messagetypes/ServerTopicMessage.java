package ru.nstu.clientsrv.lab3.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab3.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab3.messages.interfaces.server.IServerSideHandler;

/**
 * <h1>Server -> Client</h1>
 * <h3>Server writes:</h3>
 * <ul>
 * <li>ServerTopicMessage</li>
 * <li>ClientMessage</li>
 * </ul>
 */
public class ServerTopicMessage implements IMessage {
    private final ClientMessage clientMessage;
    private final Client client;

    public ServerTopicMessage(ClientMessage clientMessage, Client client) {
        this.clientMessage = clientMessage;
        this.client = client;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.isConnected();
        if (isConnected) {
            IClientApp clientApp = clientSideHandler.getParent();
            try {
                ClientMessage message = (ClientMessage) clientSideHandler.receiveObject();
                clientApp.receiveMessage(message);
            } catch (ClassNotFoundException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.sendMessage(this, this.clientMessage, client);
    }
}
