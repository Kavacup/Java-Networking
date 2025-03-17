package ru.nstu.clientsrv.lab2.messages.interfaces.server;

import java.io.IOException;
import java.io.Serializable;

import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;

public interface IServerSideHandler {
    public void connectClient(String name);

    public void disconnectClient() throws IOException;

    public void send(IMessage type, Serializable message) throws IOException;

    public Client readClient() throws IOException, ClassNotFoundException;

    public ClientMessage readClientMessage() throws IOException, ClassNotFoundException;

    public Topic readTopic() throws IOException, ClassNotFoundException;

    public boolean addTopic(Topic topic);

    public void subTopic(Topic topic);

    public void unsubTopic(Topic topic);

    public void registerNewMessage(ClientMessage message);

    public void registerNewTopic(Topic topic);

    public TopicSet getTopicSet();
}
