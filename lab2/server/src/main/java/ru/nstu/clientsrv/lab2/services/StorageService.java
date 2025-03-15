package ru.nstu.clientsrv.lab2.services;

import ru.nstu.clientsrv.lab2.Storage;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;

import java.util.Set;

public class StorageService {
    private final Storage storage;

    public StorageService(Storage storage) {
        this.storage = storage;
    }

    public boolean addClient(String client) {
        return storage.addClient(client);
    }

    public boolean removeClient(String client) {
        return storage.removeClient(client);
    }

    public boolean createTopic(Topic topic) {
        return storage.createTopic(topic);
    }

    public boolean deleteTopic(Topic topic) {
        return storage.deleteTopic(topic);
    }

    public boolean subTopic(String client, Topic topic) {
        return storage.subTopic(client, topic);
    }

    public boolean unsubTopic(String client, Topic topic) {
        return storage.unsubTopic(client, topic);
    }

    public Set<String> getAllClientsOfTopic(Topic topic) {
        return storage.getAllClientsOfTopic(topic);
    }

    public Set<Topic> getTopics() {
        return storage.getTopics();
    }
}
