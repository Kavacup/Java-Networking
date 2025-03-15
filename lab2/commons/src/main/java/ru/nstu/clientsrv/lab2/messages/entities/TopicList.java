package ru.nstu.clientsrv.lab2.messages.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TopicList implements Serializable {
    private final List<Topic> topics;

    public TopicList() {
        this.topics = new ArrayList<>();
    }

    public TopicList(List<Topic> topics) {
        this.topics = topics;
    }

    public void addTopic(Topic topic) {
        this.topics.add(topic);
    }

    public void removeTopic(Topic topic) {
        this.topics.remove(topic);
    }

    public List<Topic> getTopics() {
        return topics;
    }
}
