package ru.nstu.clientsrv.lab4.messages.entities;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class TopicSet implements Serializable {
    private final Set<Topic> topics;

    public TopicSet() {
        this.topics = new HashSet<>();
    }

    public TopicSet(Set<Topic> topics) {
        this.topics = topics;
    }

    public void addTopic(Topic topic) {
        this.topics.add(topic);
    }

    public void removeTopic(Topic topic) {
        this.topics.remove(topic);
    }

    public Set<Topic> getTopics() {
        return topics;
    }
}
