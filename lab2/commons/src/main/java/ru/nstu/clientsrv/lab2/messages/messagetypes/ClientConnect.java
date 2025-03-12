package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectOutputStream;

import ru.nstu.clientsrv.lab2.ClientSideHandler;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.Message;

public class ClientConnect implements Message { // Инициатор - клиент
    @Override
    public void clientAction(ClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect(); // попытка коннекта
        if (isConnected) {
            ObjectOutputStream objectOutputStream = clientSideHandler.getOutputStream();
            objectOutputStream.writeObject(this); // отправка себя, чтобы потом сервер вызывал serverAction() у себя
            objectOutputStream.flush();
        }
    }

    @Override
    public void serverAction(ServerSideHandler serverSideHandler) throws IOException { // сервер реагирует на нового,
                                                                                       // поток там делает хз

    }
}
