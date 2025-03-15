package ru.nstu.clientsrv.lab2.messages.interfaces;

import java.io.IOException;
import java.io.Serializable;

public interface IMessage extends Serializable {
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException;

    public void serverAction(IServerSideHandler serverSideHandler) throws IOException;
}
