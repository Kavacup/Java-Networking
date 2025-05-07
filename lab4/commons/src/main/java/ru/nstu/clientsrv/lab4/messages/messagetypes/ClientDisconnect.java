package ru.nstu.clientsrv.lab4.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab4.messages.entities.Client;
import ru.nstu.clientsrv.lab4.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab4.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab4.messages.interfaces.server.IServerSideHandler;

/**
 * <h1>Client -> Server</h1>
 * <h3>Client writes:</h3>
 * <ul>
 * <li>ClientDisconnect</li>
 * </ul>
 */
public class ClientDisconnect implements IMessage {
    private final Client client;

    public ClientDisconnect(Client client) {
        this.client = client;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        clientSideHandler.sendObject(this);
        clientSideHandler.setShouldRun(false);
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.disconnectClient(client); // Disconnect (delete) client
    }
}
