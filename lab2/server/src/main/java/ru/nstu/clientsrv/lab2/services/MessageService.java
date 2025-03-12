package ru.nstu.clientsrv.lab2.services;

import ru.nstu.clientsrv.lab2.Storage;
import ru.nstu.clientsrv.lab2.handlers.MessageHandler;
import ru.nstu.clientsrv.lab2.messages.Message;
import ru.nstu.clientsrv.lab2.messages.Topic;

import java.io.ObjectOutputStream;
import java.util.*;

public class MessageService {
    private final Storage storage;
    private final TopicService topicService;
    private final Map<String, ObjectOutputStream> clients;
    private volatile Message lastMessage = null;

    public MessageService(Storage storage,
                          TopicService topicService) {
        this.storage = storage;
        this.topicService = topicService;
        this.clients = new HashMap<>();
        var messageHandler = new Thread(new MessageHandler(this));
        messageHandler.start();
    }

    public void registerClient(String name, ObjectOutputStream out) {
        synchronized (clients) {
            clients.put(name, out);
        }
    }

    public void removeClient(String name) {
        synchronized (clients) {
            clients.remove(name);
        }
    }

    public void newMessage(Message message) {
        synchronized (this) {
            lastMessage = message;
            this.notify();
        }
    }

    public Set<String> getAllRecipients(Topic topic) {
        return storage.getAllClientsOfTopic(topic);
    }

    public Map<String, ObjectOutputStream> getClients() {
        synchronized (clients) {
            return clients;
        }
    }

    public Message getLastMessage() {
        return lastMessage;
    }

    public void resetLastMessage() {
        lastMessage = null;
    }
}
