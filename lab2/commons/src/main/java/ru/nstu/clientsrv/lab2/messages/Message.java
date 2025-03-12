package ru.nstu.clientsrv.lab2.messages;

import java.io.IOException;
import java.io.Serializable;

import ru.nstu.clientsrv.lab2.ClientSideHandler;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;

public interface Message extends Serializable {
    public void clientAction(ClientSideHandler clientSideHandler) throws IOException;

    public void serverAction(ServerSideHandler serverSideHandler) throws IOException;
}
