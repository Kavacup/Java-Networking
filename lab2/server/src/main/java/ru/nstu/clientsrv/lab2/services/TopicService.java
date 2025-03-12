package ru.nstu.clientsrv.lab2.services;

import ru.nstu.clientsrv.lab2.Storage;
import ru.nstu.clientsrv.lab2.messages.Topic;

import java.util.List;

public class TopicService {
    private final Storage storage;

    public TopicService(Storage storage) {
        this.storage = storage;
    }

    public boolean subTopic(String client, Topic topic) {
        return storage.subTopic(client, topic);
    }

    public boolean unsubTopic(String client, Topic topic) {
        return storage.unsubTopic(client, topic);
    }

    public boolean createTopic(Topic topic) {
        return storage.createTopic(topic);
    }

    public boolean deleteTopic(Topic topic) {
        return storage.deleteTopic(topic);
    }

    public List<Topic> getTopics() {
        return storage.getTopics();
    }
}
