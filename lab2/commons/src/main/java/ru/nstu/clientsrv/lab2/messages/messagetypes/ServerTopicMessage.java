package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectInputStream;

import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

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

    public ServerTopicMessage(ClientMessage clientMessage) {
        this.clientMessage = clientMessage;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.isConnected();
        if (isConnected) {
            IClientApp clientApp = clientSideHandler.getParent();
            ObjectInputStream in = clientSideHandler.getInputStream();
            try {
                ClientMessage message = (ClientMessage) in.readObject();
                clientApp.receiveMessage(message);
            } catch (ClassNotFoundException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.send(this, this.clientMessage);
    }
}
