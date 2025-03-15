package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectOutputStream;

import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;

public class ClientDisconnect implements IMessage { // инициатор - клиент
    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect();
        if (isConnected) {
            ObjectOutputStream objectOutputStream = clientSideHandler.getOutputStream();
            objectOutputStream.writeObject(this);
            objectOutputStream.flush();
        }
        clientSideHandler.setShouldRun(false); // флаг цикла в ClientSideHandler::run()
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException { // сервер убивает поток, хз

    }
}
