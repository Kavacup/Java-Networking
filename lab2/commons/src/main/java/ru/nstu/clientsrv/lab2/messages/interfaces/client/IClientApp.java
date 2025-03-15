package ru.nstu.clientsrv.lab2.messages.interfaces.client;

import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;

import java.util.Collection;

public interface IClientApp {
    public void receiveMessage(ClientMessage clientMessage);

    public void showTopics(Collection<Topic> topics);
}
