package ru.nstu.clientsrv.lab2.messages.messagetypes;

import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 * <h1> Client -> Server </h1>
 * <h3> Client writes: </h3>
 * <ul>
 *     <li>ClientTopicUnsub</li>
 *     <li>Topic</li>
 * </ul>
 */
public class ClientTopicUnsub implements IMessage {
    private final Topic topic;

    public ClientTopicUnsub(Topic topic) {
        this.topic = topic;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect();
        if (isConnected) {
            ObjectOutputStream out = clientSideHandler.getOutputStream();
            out.writeObject(this);
            out.writeObject(this.topic);
            out.flush();
        }
    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        try {
            Topic topic = serverSideHandler.readTopic(); // Read object from input stream
            serverSideHandler.unsubTopic(topic); // Unsub topic
        } catch (ClassNotFoundException ex) {
            System.err.println("ClientTopicUnsub.serverAction(): Class Not Found Exception: " + ex.getMessage());
        }
    }
}
