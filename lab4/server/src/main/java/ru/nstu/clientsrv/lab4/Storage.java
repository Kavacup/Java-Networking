package ru.nstu.clientsrv.lab4;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class Storage {
    private final Set<Topic> topics; // Existing topics
    private final Map<Topic, Set<ClientMessage>> topicToMessagesMap; // Topic -> Messages (All messages of given topic)

    public Storage() {
        this.topics = new HashSet<>();
        this.topicToMessagesMap = new HashMap<>();
    }

    public boolean addTopic(Topic topic) {
        synchronized (this) {
            if (topics.contains(topic)) {
                return false;
            }
            topics.add(topic);
            topicToMessagesMap.put(topic, new HashSet<>());
        }
        return true;
    }

    public boolean removeTopic(Topic topic) {
        synchronized (this) {
            if (!topics.contains(topic)) {
                return false;
            }
            topics.remove(topic);
            topicToMessagesMap.remove(topic);
        }
        return true;
    }

    public Set<ClientMessage> getAllMessagesOfTopic(Topic topic) {
        if (topic.equals(new Topic("General"))) {
            return getAllMessages();
        }

        if (!topics.contains(topic)) {
            return new HashSet<>();
        }

        Set<ClientMessage> result = new HashSet<>();
        synchronized (this) {
            for (short i = 0; i < topic.getLevel(); i++) {
                var set = topicToMessagesMap.get(new Topic(topic.getLevelN((short) (i + 1))));
                if (set != null) {
                    result.addAll(set);
                }
            }
            return result;
        }
    }

    public Set<ClientMessage> getAllMessages() {
        synchronized (this) {
            return new HashSet<>(topicToMessagesMap.values().stream().flatMap(Set::stream).toList());
        }
    }

    public Set<Topic> getTopics() {
        synchronized (this) {
            return new HashSet<>(topics);
        }
    }

    public void newMessage(ClientMessage message) {
        Topic topic = message.getTopic();
        synchronized (this) {
            topicToMessagesMap.get(topic).add(message);
        }
    }
}
