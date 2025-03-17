package ru.nstu.clientsrv.lab2.messages.interfaces.client;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public interface IClientSideHandler {
    public boolean tryToConnect();

    public boolean isConnected();

    public ObjectInputStream getInputStream();

    public ObjectOutputStream getOutputStream();

    public void setShouldRun(boolean shouldRun);

    public IClientApp getParent();
}
