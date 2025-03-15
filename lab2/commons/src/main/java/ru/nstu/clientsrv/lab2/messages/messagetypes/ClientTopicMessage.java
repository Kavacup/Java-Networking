package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectOutputStream;

import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;

public class ClientTopicMessage implements IMessage {
    private final ClientMessage clientMessage; // класс сообщения в мессенджере, формируется по нажатию кнопки в
                                               // MessageSenderField

    public ClientTopicMessage(ClientMessage clientMessage) {
        this.clientMessage = clientMessage;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect();
        if (isConnected) {
            ObjectOutputStream objectOutputStream = clientSideHandler.getOutputStream();
            objectOutputStream.writeObject(this);
            objectOutputStream.flush();
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException { // сервер принимает сообщение и
                                                                                       // как-то рассылает его другим

    }
}
