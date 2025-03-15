package ru.nstu.clientsrv.lab2.messages.messagetypes;

import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 * <h1> Client -> Server </h1>
 * <h3> Client writes: </h3>
 * <ul>
 *     <li>ClientTopicMessage</li>
 *     <li>ClientMessage</li>
 * </ul>
 */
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
            ObjectOutputStream out = clientSideHandler.getOutputStream();
            out.writeObject(this);
            out.writeObject(this.clientMessage);
            out.flush();
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        try {
            ClientMessage message = serverSideHandler.readClientMessage(); // Read object from input stream
            serverSideHandler.registerNewMessage(message); // Register (publish) new message
        } catch (ClassNotFoundException ex) {
            System.err.println("ClientTopicMessage.serverAction(): Class Not Found Exception: " + ex.getMessage());
        }
    }
}
