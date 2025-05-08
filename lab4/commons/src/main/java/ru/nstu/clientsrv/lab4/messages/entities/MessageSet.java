package ru.nstu.clientsrv.lab4.messages.entities;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class MessageSet implements Serializable {
    private final Set<ClientMessage> messages;

    public MessageSet() {
        this.messages = new HashSet<>();
    }

    public MessageSet(Set<ClientMessage> messages) {
        this.messages = messages;
    }

    public void addMessage(ClientMessage message) {
        this.messages.add(message);
    }

    public void removeMessage(ClientMessage message) {
        this.messages.remove(message);
    }

    public Set<ClientMessage> getMessages() {
        return messages;
    }
}
