package ru.nstu.clientsrv.lab2.services;

import ru.nstu.clientsrv.lab2.handlers.MessageHandler;
import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MessageService {
    private final StorageService storageService;
    private final Map<Client, ServerSideHandler> clients;
    private volatile ClientMessage lastMessage;


    public MessageService(StorageService storageService) {
        this.storageService = storageService;
        this.clients = new HashMap<>();
        var messageHandler = new Thread(new MessageHandler(this));
        messageHandler.start();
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

    public void newMessage(ClientMessage message) {
        synchronized (this) {
            lastMessage = message;
            this.notify();
        }
    }

    public Set<Client> getAllRecipients(Topic topic) {
        return storageService.getAllClientsOfTopic(topic);
    }

    public Map<Client, ServerSideHandler> getClients() {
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
