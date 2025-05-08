package ru.nstu.clientsrv.lab4.messages.interfaces.client;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public interface IClientSideHandler {
    public void setShouldRun(boolean shouldRun);

    public IClientRestAPI getClientRestAPIservice();

    public void sendTopic(Topic topic);

    public void sendMessage(ClientMessage clientMessage);

    public void disconnect();
}
