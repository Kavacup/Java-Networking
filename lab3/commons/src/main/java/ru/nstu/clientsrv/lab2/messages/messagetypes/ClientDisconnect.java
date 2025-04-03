package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

/**
 * <h1>Client -> Server</h1>
 * <h3>Client writes:</h3>
 * <ul>
 * <li>ClientDisconnect</li>
 * </ul>
 */
public class ClientDisconnect implements IMessage {
    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.isConnected();
        if (isConnected) {
            clientSideHandler.sendObject(this);
        }
        clientSideHandler.setShouldRun(false);
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.disconnectClient(); // Disconnect (delete) client
    }
}
