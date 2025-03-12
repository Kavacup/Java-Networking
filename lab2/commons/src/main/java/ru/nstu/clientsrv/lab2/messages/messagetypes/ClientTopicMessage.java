package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectOutputStream;

import ru.nstu.clientsrv.lab2.ClientSideHandler;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.Message;

public class ClientTopicMessage implements Message {
    private final ClientMessage clientMessage; // класс сообщения в мессенджере, формируется по нажатию кнопки в
                                               // MessageSenderField

    public ClientTopicMessage(ClientMessage clientMessage) {
        this.clientMessage = clientMessage;
    }

    @Override
    public void clientAction(ClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect();
        if (isConnected) {
            ObjectOutputStream objectOutputStream = clientSideHandler.getOutputStream();
            objectOutputStream.writeObject(this);
            objectOutputStream.flush();
        }
    }

    @Override
    public void serverAction(ServerSideHandler serverSideHandler) throws IOException { // сервер принимает сообщение и
                                                                                       // как-то рассылает его другим

    }
}
