package ru.nstu.clientsrv.lab2.messages.messagetypes;

import java.io.IOException;
import java.io.ObjectOutputStream;

import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;

/**
 * <h1>Client -> Server</h1>
 * <h3>Client writes:</h3>
 * <ul>
 * <li>ClientTopicAdd</li>
 * <li>Topic</li>
 * </ul>
 */
public class ClientTopicAdd implements IMessage {
    private final Topic messageTopic;

    public ClientTopicAdd(Topic messageTopic) {
        this.messageTopic = messageTopic;
    }

    @Override
    public void clientAction(IClientSideHandler clientSideHandler) throws IOException {
        boolean isConnected = clientSideHandler.tryToConnect();
        if (isConnected) {
            ObjectOutputStream out = clientSideHandler.getOutputStream();
            out.writeObject(this);
            out.writeObject(this.messageTopic);
            out.flush();
        }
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

    public Topic getMessageTopic() {
        return messageTopic;
    }
}
