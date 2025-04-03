package ru.nstu.clientsrv.lab3.messages.interfaces.server;

import java.io.IOException;
import java.io.Serializable;
import java.net.InetAddress;

import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab3.messages.entities.Topic;
import ru.nstu.clientsrv.lab3.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab3.messages.interfaces.IMessage;

public interface IServerSideHandler {
    public void connectClient(String name, InetAddress clientAddress, int clientPort);

    public void disconnectClient(Client client) throws IOException;

    public void sendMessage(IMessage type, Serializable message, Client client) throws IOException;

    public Client readClient() throws IOException, ClassNotFoundException;

    public ClientMessage readClientMessage() throws IOException, ClassNotFoundException;

    public Topic readTopic() throws IOException, ClassNotFoundException;

    public boolean addTopic(Topic topic);

    public void subTopic(Topic topic, Client client);

    public void unsubTopic(Topic topic, Client client);

    public void registerNewMessage(ClientMessage message);

    public void registerNewTopic(Topic topic);

    public TopicSet getTopicSet();

    public Object receiveObject() throws IOException, ClassNotFoundException;

    public void sendObject(Object object, Client client) throws IOException;

    public void registerNewClient() throws ClassNotFoundException, IOException;

    public Client getClientByName(String name);
}
