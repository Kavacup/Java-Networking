package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;

public class ServerTopicMessage implements IMessage { // инициатор - сервер
    private final ClientMessage clientMessage; // новое сообщение от сервера, мб лучше слать коллекции, но пока так

    public ServerTopicMessage(ClientMessage clientMessage) {
        this.clientMessage = clientMessage;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        IClientApp clientApp = clientSideHandler.getParent();
        clientApp.receiveMessage(clientMessage); // принимает одно сообщение, см. в глубь для изменения на коллекции
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException { // сервер сделает свои вещи и
                                                                                       // отправит этот объект клиенту

    }
}
