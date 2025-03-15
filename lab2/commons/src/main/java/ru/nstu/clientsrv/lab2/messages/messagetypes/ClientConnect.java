package ru.nstu.clientsrv.lab2.messages.messagetypes;

import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 * <h1> Client -> Server </h1>
 * <h3> Client writes: </h3>
 * <ul>
 *     <li>ClientConnect</li>
 *     <li>Client</li>
 * </ul>
 */
public class ClientConnect implements IMessage {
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
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        try {
            Client client = serverSideHandler.readClient(); // Read object from input stream
            serverSideHandler.connectClient(client.getName()); // Connect (register) new client
            new ServerTopics().serverAction(serverSideHandler); // Send all currently available topics
        } catch (ClassNotFoundException ignored) {
        }
    }
}
