package ru.nstu.clientsrv.lab2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import ru.nstu.clientsrv.lab2.messages.Topic;

public class Storage {
    private final List<String> clientList; // Active clients
    private final List<Topic> topics; // Existing topics
    private final Map<String, List<Topic>> clientToTopicsMap; // Client -> Topics (All topics of given client)
    private final Map<Topic, List<String>> topicToClientsMap; // Topic -> Clients (All clients with given topic)

    public Map<Topic, List<String>> getTopicToClientsMap() {
        return topicToClientsMap;
    }

    public Storage() {
        this.clientList = new ArrayList<>();
        this.topics = new ArrayList<>();
        this.clientToTopicsMap = new HashMap<>();
        this.topicToClientsMap = new HashMap<>();
    }

    public boolean addClient(String client) {
        synchronized (clientList) {
            if (clientList.contains(client))
                return false;

            clientList.add(client);
        }

        return true;
    }

    public boolean removeClient(String client) {
        synchronized (clientList) {
            if (!clientList.contains(client))
                return false;

            clientList.remove(client);
        }

        return true;
    }

    public boolean subTopic(String client, Topic topic) {
        synchronized (topics) {
            if (!topics.contains(topic) || !clientList.contains(client))
                return false;

            clientToTopicsMap.get(client).add(topic);
            topicToClientsMap.get(topic).add(client);
        }

        return true;
    }

    public boolean unsubTopic(String client, Topic topic) {
        synchronized (topics) {
            if (!topics.contains(topic) || !clientList.contains(client))
                return false;

            clientToTopicsMap.get(client).remove(topic);
            topicToClientsMap.get(topic).remove(client);
        }

        return true;
    }

    public boolean createTopic(Topic topic) {
        synchronized (topics) {
            if (topics.contains(topic))
                return false;

            topics.add(topic);
            topicToClientsMap.put(topic, new ArrayList<>());
        }

        return true;
    }

    public boolean deleteTopic(Topic topic) {
        synchronized (topics) {
            if (!topics.contains(topic))
                return false;

            topics.remove(topic);

            for (var client : topicToClientsMap.get(topic)) {
                clientToTopicsMap.get(client).remove(topic);
            }
            topicToClientsMap.remove(topic);
        }

        return true;
    }

    public Set<String> getAllClientsOfTopic(Topic topic) {
        synchronized (topics) {
            return new HashSet<>(topicToClientsMap.get(topic));
        }
    }

    public List<Topic> getTopics() {
        synchronized (topics) {
            return new ArrayList<>(topics);
        }
    }
}
