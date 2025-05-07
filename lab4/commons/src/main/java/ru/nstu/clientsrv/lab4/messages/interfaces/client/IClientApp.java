package ru.nstu.clientsrv.lab4.messages.interfaces.client;

import java.util.Collection;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public interface IClientApp {
    public void receiveMessage(ClientMessage clientMessage);

    public void showTopics(Collection<Topic> topics);

    public String getSelectedTopic();

    public void setSelectedTopic(String topicName);
}
