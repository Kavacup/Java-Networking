package ru.nstu.clientsrv.lab3.messages.interfaces;

import java.io.IOException;
import java.io.Serializable;

import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab3.messages.interfaces.server.IServerSideHandler;

public interface IMessage extends Serializable {
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException;

    public void serverAction(IServerSideHandler serverSideHandler) throws IOException;
}
