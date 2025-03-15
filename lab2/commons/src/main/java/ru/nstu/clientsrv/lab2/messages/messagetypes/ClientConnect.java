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
    private final Client client;

    public ClientConnect(Client client) {
        this.client = client;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect(); // попытка коннекта
        if (isConnected) {
            ObjectOutputStream out = clientSideHandler.getOutputStream();
            out.writeObject(this); // отправка себя, чтобы потом сервер вызывал serverAction() у себя
            out.writeObject(this.client);
            out.flush();
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        try {
            Client client = serverSideHandler.readClient(); // Read object from input stream
            serverSideHandler.connectClient(client.getName()); // Connect (register) new client
            new ServerTopics(serverSideHandler.getTopicSet()).serverAction(serverSideHandler); // Send all currently available topics
        } catch (ClassNotFoundException ex) {
            System.err.println("ClientConnect.serverAction(): Class Not Found Exception: " + ex.getMessage());
        }
    }
}
