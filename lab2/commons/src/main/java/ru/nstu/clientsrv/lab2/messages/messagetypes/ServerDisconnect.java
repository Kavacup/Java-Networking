package ru.nstu.clientsrv.lab2.messages.messagetypes;

import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

import java.io.IOException;

/**
 * <h1> Server -> Client </h1>
 * <h3> Server writes: </h3>
 * <ul>
 *     <li>ServerDisconnect</li>
 * </ul>
 */
public class ServerDisconnect implements IMessage {
    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        // Повторный ввод имени?
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.send(this, null);
    }
}
