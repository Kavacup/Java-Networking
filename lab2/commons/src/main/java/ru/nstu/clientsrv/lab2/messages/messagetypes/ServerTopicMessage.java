package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;

import ru.nstu.clientsrv.lab2.ClientSideHandler;
import ru.nstu.clientsrv.lab2.GUI.ClientApp;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.Message;

public class ServerTopicMessage implements Message {
    private final ClientMessage clientMessage;

    public ServerTopicMessage(ClientMessage clientMessage) {
        this.clientMessage = clientMessage;
    }

    public void clientAction(ClientSideHandler clientSideHandler) throws IOException {
        ClientApp clientApp = clientSideHandler.getParent();
        clientApp.receiveMessage(clientMessage);
    }

    public void serverAction(ServerSideHandler serverSideHandler) throws IOException {

    }
}
