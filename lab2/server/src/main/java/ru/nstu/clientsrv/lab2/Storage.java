package ru.nstu.clientsrv.lab2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import ru.nstu.clientsrv.lab2.messages.entities.Topic;

public class Storage {
    private final Set<String> clients; // Active clients
    private final Set<Topic> topics; // Existing topics
    private final Map<String, Set<Topic>> clientToTopicsMap; // Client -> Topics (All topics of given client)
    private final Map<Topic, Set<String>> topicToClientsMap; // Topic -> Clients (All clients with given topic)

    public Storage() {
        this.clients = new HashSet<>();
        this.topics = new HashSet<>();
        this.clientToTopicsMap = new HashMap<>();
        this.topicToClientsMap = new HashMap<>();
    }

    public boolean addClient(String client) {
        synchronized (this) {
            if (clients.contains(client)) {
                return false;
            }

            clients.add(client);
            clientToTopicsMap.put(client, new HashSet<>());
        }

        return true;
    }

    public boolean removeClient(String client) {
        synchronized (this) {
            if (!clients.contains(client)) {
                return false;
            }

            clients.remove(client);

            for (var topic : clientToTopicsMap.get(client)) {
                topicToClientsMap.get(topic).remove(client);
            }
            clientToTopicsMap.remove(client);
        }

        return true;
    }

    public boolean addTopic(Topic topic) {
        synchronized (this) {
            if (topics.contains(topic)) {
                return false;
            }

            topics.add(topic);
            topicToClientsMap.put(topic, new HashSet<>());
        }

        return true;
    }

    public boolean removeTopic(Topic topic) {
        synchronized (this) {
            if (!topics.contains(topic)) {
                return false;
            }

            topics.remove(topic);

            for (var client : topicToClientsMap.get(topic)) {
                clientToTopicsMap.get(client).remove(topic);
            }
            topicToClientsMap.remove(topic);
        }

        return true;
    }

    public boolean subTopic(String client, Topic topic) {
        synchronized (this) {
            if (!topics.contains(topic) || !clients.contains(client)) {
                return false;
            }

            clientToTopicsMap.get(client).add(topic);
            topicToClientsMap.get(topic).add(client);
        }

        return true;
    }

    public boolean unsubTopic(String client, Topic topic) {
        synchronized (this) {
            if (!topics.contains(topic) || !clients.contains(client)) {
                return false;
            }

            clientToTopicsMap.get(client).remove(topic);
            topicToClientsMap.get(topic).remove(client);
        }

        return true;
    }

    public Set<String> getAllClientsOfTopic(Topic topic) {
        if (topic.equals(new Topic("General"))) {
            return new HashSet<>(clients);
        }

        if (!topics.contains(topic)) {
            return new HashSet<>();
        }

        Set<String> result = new HashSet<>();
        synchronized (this) {
            for (short i = 0; i < topic.getLevel(); i++) {
                var set = topicToClientsMap.get(new Topic(topic.getLevelN((short) (i + 1))));
                if (set != null) {
                    result.addAll(set);
                }
            }
            return result;
        }
    }

    public Set<Topic> getTopics() {
        synchronized (this) {
            return new HashSet<>(topics);
        }
    }

    public Set<String> getAllClients() {
        synchronized (this) {
            return new HashSet<>(clients);
        }
    }
}
