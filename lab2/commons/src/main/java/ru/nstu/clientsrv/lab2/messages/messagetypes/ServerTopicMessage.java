package ru.nstu.clientsrv.lab2.messages.messagetypes;

import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

import java.io.IOException;

/**
 * <h1> Server -> Client </h1>
 * <h3> Server writes: </h3>
 * <ul>
 *     <li>ServerTopicMessage</li>
 *     <li>ClientMessage</li>
 * </ul>
 */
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
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        serverSideHandler.send(this, this.clientMessage); // Send new message
    }
}
