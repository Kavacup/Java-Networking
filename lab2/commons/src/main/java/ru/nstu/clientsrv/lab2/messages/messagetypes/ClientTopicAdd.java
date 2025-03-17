package ru.nstu.clientsrv.lab2.messages.messagetypes;

import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

import java.io.IOException;

/**
 * <h1>Client -> Server</h1>
 * <h3>Client writes:</h3>
 * <ul>
 * <li>ClientTopicAdd</li>
 * <li>Topic</li>
 * </ul>
 */
public class ClientTopicAdd implements IMessage {
    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {

    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        try {
            Topic topic = serverSideHandler.readTopic(); // Read object from input stream
            if (serverSideHandler.addTopic(topic)) { // Add topic
                serverSideHandler.registerNewTopic(topic);
            }
        } catch (ClassNotFoundException ex) {
            System.err.println("ClientTopicAdd.serverAction(): Class Not Found Exception: " + ex.getMessage());
        }
    }
}
