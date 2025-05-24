package ru.nstu.clientsrv.lab4;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class StorageService {
    private static final Logger log = LogManager.getLogger(StorageService.class);
    private final Storage storage;

    public StorageService(Storage storage) {
        this.storage = storage;
    }

    public boolean isValidToken(String token) {
        return storage.isValidToken(token);
    }

    public void addClient(String token) {
        storage.addClient(token);
        log.debug("new client with token: {}", token);
    }

    public void removeClient(String token) {
        storage.removeClient(token);
        log.debug("removed client with token: {}", token);
    }

    public void addTopic(Topic topic) {
        storage.addTopic(topic);
        log.debug("new topic: {}", topic.toString());
    }

    public void subTopic(String token, Topic topic) {
        storage.subTopic(token, topic);
        log.debug("client with token {} subscribed to topic {}", token, topic.toString());
    }

    public void unsubTopic(String token, Topic topic) {
        storage.unsubTopic(token, topic);
        log.debug("client with token {} unsubscribed topic {}", token, topic.toString());
    }

    public Set<Topic> getTopics(String token) {
        return storage.getTopics(token);
    }

    public void newMessage(ClientMessage msg) {
        storage.newMessage(msg);
        log.debug("new message from {} in topic {}: {}", msg.getUser(), msg.getTopic().toString(), msg.getMessage());
    }

    public Map<Topic, List<ClientMessage>> getMessages(String token) {
        return storage.getMessages(token);
    }
}
