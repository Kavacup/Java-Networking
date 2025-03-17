package ru.nstu.clientsrv.lab2.services;

import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.handlers.TopicHandler;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TopicService {
    private final StorageService storageService;
    private final Map<String, ServerSideHandler> clients;

    public TopicService(StorageService storageService) {
        this.storageService = storageService;
        this.clients = new HashMap<>();
        var topicHandler = new Thread(new TopicHandler(this));
        topicHandler.start();
    }

    public void registerClient(String name, ServerSideHandler serverSideHandler) {
        synchronized (clients) {
            clients.put(name, serverSideHandler);
        }
    }

    public void removeClient(String name) {
        synchronized (clients) {
            clients.remove(name);
        }
    }

    public void sendTopics() {
        synchronized (this) {
            this.notify();
        }
    }

    public Map<String, ServerSideHandler> getClientsToOut() {
        synchronized (clients) {
            return clients;
        }
    }

    public Set<String> getAllClients() {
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
