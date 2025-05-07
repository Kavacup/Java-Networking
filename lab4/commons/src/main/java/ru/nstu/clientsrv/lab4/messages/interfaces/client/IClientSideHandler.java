package ru.nstu.clientsrv.lab4.messages.interfaces.client;

import java.io.IOException;

public interface IClientSideHandler {
    public byte[] getBuffer();

    public void sendObject(Object object) throws IOException;

    public Object receiveObject() throws IOException, ClassNotFoundException;

    public void setShouldRun(boolean shouldRun);

    public IClientApp getParent();
}
