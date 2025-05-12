package ru.nstu.clientsrv.lab4;

import java.util.Set;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class StorageService {
    private final Storage storage;

    public StorageService(Storage storage) {
        this.storage = storage;
    }

    public boolean addTopic(Topic topic) {
        return storage.addTopic(topic);
    }

    public boolean removeTopic(Topic topic) {
        return storage.removeTopic(topic);
    }

    public Set<ClientMessage> getAllMessagesOfTopic(Topic topic) {
        return storage.getAllMessagesOfTopic(topic);
    }

    public Set<ClientMessage> getAllMessagesOfTopic(String token, Topic topic) {
        return storage.getAllMessagesOfTopic(token, topic);
    }

    public Set<Topic> getTopics() {
        return storage.getTopics();
    }

    public Set<Topic> getTopics(String token) {
        return storage.getTopics(token);
    }

    public void newMessage(ClientMessage message) {
        storage.newMessage(message);
    }

    public boolean isTopicsUTD(String token) {
        return storage.isTopicsUTD(token);
    }

    public boolean isMessagesOfTopicUTD(String token, Topic topic) {
        return storage.isMessagesOfTopicUTD(token, topic);
    }

    public void removeClient(String token) {
        storage.removeClient(token);
    }

    public void addClient(String token) {
        storage.addClient(token);
    }
}
