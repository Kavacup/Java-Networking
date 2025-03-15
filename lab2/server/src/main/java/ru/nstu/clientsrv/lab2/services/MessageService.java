package ru.nstu.clientsrv.lab2.services;

import ru.nstu.clientsrv.lab2.handlers.MessageHandler;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MessageService {
    private final StorageService storageService;
    private final Map<String, ServerSideHandler> clients;
    private volatile ClientMessage lastMessage;


    public MessageService(StorageService storageService) {
        this.storageService = storageService;
        this.clients = new HashMap<>();
        var messageHandler = new Thread(new MessageHandler(this));
        messageHandler.start();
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

    public void newMessage(ClientMessage message) {
        synchronized (this) {
            lastMessage = message;
            this.notify();
        }
    }

    public Set<String> getAllRecipients(Topic topic) {
        return storageService.getAllClientsOfTopic(topic);
    }

    public Map<String, ServerSideHandler> getClients() {
        synchronized (clients) {
            return clients;
        }
    }

    public ClientMessage getLastMessage() {
        return lastMessage;
    }

    public void resetLastMessage() {
        lastMessage = null;
    }
}
