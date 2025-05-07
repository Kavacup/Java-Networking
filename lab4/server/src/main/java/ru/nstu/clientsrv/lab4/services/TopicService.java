package ru.nstu.clientsrv.lab4.services;

import ru.nstu.clientsrv.lab4.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab4.handlers.TopicHandler;
import ru.nstu.clientsrv.lab4.messages.entities.Client;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TopicService {
    private final StorageService storageService;
    private final Map<Client, ServerSideHandler> clients;

    public TopicService(StorageService storageService) {
        this.storageService = storageService;
        this.clients = new HashMap<>();
        var topicHandler = new Thread(new TopicHandler(this));
        topicHandler.start();
    }

    public void registerClient(Client client, ServerSideHandler serverSideHandler) {
        synchronized (clients) {
            clients.put(client, serverSideHandler);
        }
    }

    public void removeClient(Client client) {
        synchronized (clients) {
            clients.remove(client);
        }
    }

    public void sendTopics() {
        synchronized (this) {
            this.notify();
        }
    }

    public Map<Client, ServerSideHandler> getClientsToOut() {
        synchronized (clients) {
            return clients;
        }
    }

    public Set<Client> getAllClients() {
        synchronized (clients) {
            return storageService.getAllClients();
        }
    }

    public Set<Topic> getTopics() {
        synchronized (clients) {
            return storageService.getTopics();
        }
    }
}
