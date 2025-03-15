package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectInputStream;

import ru.nstu.clientsrv.lab2.messages.entities.TopicList;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;

public class ServerTopics implements IMessage { // инициатор - сервер
    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        IClientApp clientApp = clientSideHandler.getParent();
        ObjectInputStream in = clientSideHandler.getInputStream();
        try {
            TopicList list = (TopicList) in.readObject(); // я трогал Topic, см. изменения
            clientApp.showTopics(list.getTopics());
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException { // сервер шлет этот объект

    }
}
