package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectOutputStream;

import ru.nstu.clientsrv.lab2.ClientSideHandler;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.Message;

public class ClientDisconnect implements Message { // инициатор - клиент
    @Override
    public void clientAction(ClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect();
        if (isConnected) {
            ObjectOutputStream objectOutputStream = clientSideHandler.getOutputStream();
            objectOutputStream.writeObject(this);
            objectOutputStream.flush();
        }
        clientSideHandler.setShouldRun(false); // флаг цикла в ClientSideHandler::run()
    }

    @Override
    public void serverAction(ServerSideHandler serverSideHandler) throws IOException { // сервер убивает поток, хз

    }
}
