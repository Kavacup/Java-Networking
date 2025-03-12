package ru.nstu.clientsrv.lab2.services;

import ru.nstu.clientsrv.lab2.Storage;
import ru.nstu.clientsrv.lab2.messages.Client;

public class ClientService {
    private final Storage storage;

    public ClientService(Storage storage) {
        this.storage = storage;
    }

    public boolean addClient(Client client) {
        return storage.addClient(client.getName());
    }

    public boolean removeClient(Client client) {
        return storage.removeClient(client.getName());
    }
}
