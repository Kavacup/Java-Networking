package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectInputStream;

import ru.nstu.clientsrv.lab2.ClientSideHandler;
import ru.nstu.clientsrv.lab2.GUI.ClientApp;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.Message;
import ru.nstu.clientsrv.lab2.messages.TopicList;

public class ServerTopics implements Message { // инициатор - сервер
    @Override
    public void clientAction(ClientSideHandler clientSideHandler) throws IOException {
        ClientApp clientApp = clientSideHandler.getParent();
        ObjectInputStream in = clientSideHandler.getInputStream();
        try {
            TopicList list = (TopicList) in.readObject(); // я трогал Topic, см. изменения
            clientApp.showTopics(list.getTopics());
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void serverAction(ServerSideHandler serverSideHandler) throws IOException { // сервер шлет этот объект

    }
}
