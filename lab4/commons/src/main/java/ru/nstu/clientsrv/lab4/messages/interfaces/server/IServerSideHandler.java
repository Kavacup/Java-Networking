package ru.nstu.clientsrv.lab4.messages.interfaces.server;

import java.io.IOException;
import java.util.UUID;

import ru.nstu.clientsrv.lab4.messages.entities.Client;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import ru.nstu.clientsrv.lab4.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab4.messages.interfaces.IMessage;

public interface IServerSideHandler {
    public void connectClient(Client client);

    public void disconnectClient(Client client) throws IOException;

    public void sendMessage(IMessage type, Client client) throws IOException;

    public boolean addTopic(Topic topic);

    public void subTopic(Topic topic, Client client);

    public void unsubTopic(Topic topic, Client client);

    public void registerNewMessage(ClientMessage message);

    public void registerNewTopic(Topic topic);

    public TopicSet getTopicSet();

    public Object receiveObject() throws IOException, ClassNotFoundException;

    public void sendObject(Object object, Client client) throws IOException;

    public void registerNewClient(Client client) throws ClassNotFoundException, IOException;

    public Client getClientByUUID(UUID uuid);
}
