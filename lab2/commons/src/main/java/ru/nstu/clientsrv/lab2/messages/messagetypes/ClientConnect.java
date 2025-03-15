package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectOutputStream;

import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;

public class ClientConnect implements IMessage { // Инициатор - клиент
    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect(); // попытка коннекта
        if (isConnected) {
            ObjectOutputStream objectOutputStream = clientSideHandler.getOutputStream();
            objectOutputStream.writeObject(this); // отправка себя, чтобы потом сервер вызывал serverAction() у себя
            objectOutputStream.flush();
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException { // сервер реагирует на нового,
                                                                                       // поток там делает хз

    }
}
