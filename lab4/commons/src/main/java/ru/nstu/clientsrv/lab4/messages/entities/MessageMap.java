package ru.nstu.clientsrv.lab4.messages.entities;

import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MessageMap implements Serializable {
    private final Map<Topic, Set<ClientMessage>> messageMap;

    public MessageMap() {
        this.messageMap = new HashMap<>();
    }

    public MessageMap(Map<Topic, Set<ClientMessage>> messageMap) {
        this.messageMap = messageMap;
    }

    public void addMessage(Topic topic, ClientMessage message) {
        Set<ClientMessage> messages = messageMap.getOrDefault(topic, new HashSet<>());
        messages.add(message);
        messageMap.put(topic, messages);
    }

    public Map<Topic, Set<ClientMessage>> getMessages() {
        return messageMap;
    }

    public Set<ClientMessage> getMessages(Topic topic) {
        return messageMap.getOrDefault(topic, new HashSet<>());
    }
}
