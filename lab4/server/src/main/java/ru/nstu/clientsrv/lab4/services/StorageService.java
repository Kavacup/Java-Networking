package ru.nstu.clientsrv.lab4.services;

import java.util.Set;
import java.util.UUID;

import ru.nstu.clientsrv.lab4.Storage;
import ru.nstu.clientsrv.lab4.messages.entities.Client;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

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

    public Client getClientByUUID(UUID uuid) {
        return storage.getClientByUUID(uuid);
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
