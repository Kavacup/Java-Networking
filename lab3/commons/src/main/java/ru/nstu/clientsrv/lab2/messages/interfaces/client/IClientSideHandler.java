package ru.nstu.clientsrv.lab2.messages.interfaces.client;

import java.io.IOException;

public interface IClientSideHandler {
    public boolean tryToConnect();

    public boolean isConnected();

    public byte[] getBuffer();

    public void sendObject(Object object) throws IOException;

    public Object recieveObject() throws IOException, ClassNotFoundException;

    public void setShouldRun(boolean shouldRun);

    public IClientApp getParent();
}
