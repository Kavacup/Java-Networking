package ru.nstu.clientsrv.lab3.services;

import java.util.Set;

import ru.nstu.clientsrv.lab3.Storage;
import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.Topic;

public class StorageService {
    private final Storage storage;

    public StorageService(Storage storage) {
        this.storage = storage;
    }

    public boolean addClient(Client client) {
        return storage.addClient(client);
    }

    public boolean removeClient(Client client) {
        return storage.removeClient(client);
    }

    public Client getClientByName(String name) {
        return storage.getClientByName(name);
    }

    public boolean addTopic(Topic topic) {
        return storage.addTopic(topic);
    }

    public boolean removeTopic(Topic topic) {
        return storage.removeTopic(topic);
    }

    public boolean subTopic(Client client, Topic topic) {
        return storage.subTopic(client, topic);
    }

    public boolean unsubTopic(Client client, Topic topic) {
        return storage.unsubTopic(client, topic);
    }

    public Set<Client> getAllClientsOfTopic(Topic topic) {
        return storage.getAllClientsOfTopic(topic);
    }

    public Set<Topic> getTopics() {
        return storage.getTopics();
    }

    public Set<Client> getAllClients() {
        return storage.getAllClients();
    }
}
