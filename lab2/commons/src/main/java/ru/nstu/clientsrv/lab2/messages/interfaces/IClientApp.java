package ru.nstu.clientsrv.lab2.messages.interfaces;

import ru.nstu.clientsrv.lab2.messages.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.Topic;

import java.util.Collection;

public interface IClientApp {
    public void receiveMessage(ClientMessage clientMessage);

    public void showTopics(Collection<Topic> topics);
}
