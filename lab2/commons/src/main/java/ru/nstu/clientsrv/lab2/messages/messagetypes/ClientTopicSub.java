package ru.nstu.clientsrv.lab2.messages.messagetypes;

import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

import java.io.IOException;

/**
 * <h1> Client -> Server </h1>
 * <h3> Client writes: </h3>
 * <ul>
 *     <li>ClientTopicSub</li>
 *     <li>Topic</li>
 * </ul>
 */
public class ClientTopicSub implements IMessage {
    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {

    }

    @Override
    public void serverAction(IServerSideHandler serverSideHandler) throws IOException {
        try {
            Topic topic = serverSideHandler.readTopic(); // Read object from input stream
            serverSideHandler.subTopic(topic); // Sub to topic
        } catch (ClassNotFoundException ignored) {
        }
    }
}
