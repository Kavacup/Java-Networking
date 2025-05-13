package ru.nstu.clientsrv.lab4;

import java.util.HashSet;
import java.util.Set;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class Storage {
    private final Set<Topic> topics = new HashSet<>();
    private final Set<ClientMessage> messages = new HashSet<>();
    private static final Storage instance = new Storage();

    private Storage() {
    }

    public static Storage getInstance() {
        return instance;
    }

    public void addMessage(ClientMessage message) {
        synchronized (this) {
            messages.add(message);
        }
    }

    public Set<ClientMessage> getMessages() {
        synchronized (this) {
            return messages;
        }
    }

    public void clearMessages() {
        synchronized (this) {
            messages.clear();
        }
    }

    public void addTopic(Topic topic) {
        synchronized (this) {
            topics.add(topic);
        }
    }

    public void removeTopic(Topic topic) {
        synchronized (this) {
            topics.remove(topic);
        }
    }

    public Set<Topic> getTopics() {
        return topics;
    }

    public void setTopics(Set<Topic> topics) {
        synchronized (this) {
            this.topics.clear();
            this.topics.addAll(topics);
        }
    }

    public void addMessages(Set<ClientMessage> messages) {
        synchronized (this) {
            this.messages.addAll(messages);
        }
    }
}