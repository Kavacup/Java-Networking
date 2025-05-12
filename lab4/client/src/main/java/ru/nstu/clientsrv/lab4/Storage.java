package ru.nstu.clientsrv.lab4;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class Storage {
    private final Set<Topic> topics = new HashSet<>();
    private final Map<Topic, Set<ClientMessage>> messageStorage = new HashMap<>();

    public void addMessage(Topic topic, ClientMessage message) {
        synchronized (this) {
            Set<ClientMessage> messages = messageStorage.get(topic);
            messages.add(message);
        }
    }

    public Set<ClientMessage> getMessages(Topic topic) {
        synchronized (this) {
            return messageStorage.get(topic);
        }
    }

    public void clearMessages() {
        synchronized (this) {
            messageStorage.clear();
        }
    }

    public void clearMessages(Topic topic) {
        synchronized (this) {
            messageStorage.remove(topic);
        }
    }

    public void addTopic(Topic topic) {
        synchronized (this) {
            topics.add(topic);
            messageStorage.put(topic, new HashSet<>());
        }
    }

    public void removeTopic(Topic topic) {
        synchronized (this) {
            topics.remove(topic);
            messageStorage.remove(topic);
        }
    }

    public Set<Topic> getTopics() {
        return topics;
    }

    public void setTopics(Set<Topic> topics) {
        synchronized (this) {
            this.topics.clear();
            this.topics.addAll(topics);
            messageStorage.keySet().removeIf(topic -> !topics.contains(topic));
        }
    }

    public void addMessages(Map<Topic, Set<ClientMessage>> messages) {
        synchronized (this) {
            for (var topic : messageStorage.keySet()) {
                messageStorage.get(topic).addAll(messages.get(topic));
            }
        }
    }
}