package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab2.ClientSideHandler;
import ru.nstu.clientsrv.lab2.GUI.ClientApp;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.Message;

public class ServerTopicMessage implements Message { // инициатор - сервер
    private final ClientMessage clientMessage; // новое сообщение от сервера, мб лучше слать коллекции, но пока так

    public ServerTopicMessage(ClientMessage clientMessage) {
        this.clientMessage = clientMessage;
    }

    @Override
    public void clientAction(ClientSideHandler clientSideHandler) throws IOException {
        ClientApp clientApp = clientSideHandler.getParent();
        clientApp.receiveMessage(clientMessage); // принимает одно сообщение, см. в глубь для изменения на коллекции
    }

    @Override
    public void serverAction(ServerSideHandler serverSideHandler) throws IOException { // сервер сделает свои вещи и
                                                                                       // отправит этот объект клиенту

    }
}
