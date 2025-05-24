package ru.nstu.clientsrv.lab4;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

import java.util.*;
import java.util.stream.Collectors;

public class Storage {
    private final Set<Topic> topics; // Existing topics
    private final Set<String> tokens; // Known clients

    private final Map<String, Set<Topic>> tokenToTopics; // All topics of given client
    private final Map<Topic, Set<String>> topicToTokens; // All clients of given topic
    private final Map<String, Long> tokenToLastTopicPoll; // Last topic poll time of given client
    private final Map<String, Map<Topic, List<ClientMessage>>> unreadMessages; // Unread messages by topics of given
                                                                               // client

    private long lastTopicsUpdate; // Time of the last topic add/remove

    public Storage() {
        topics = new HashSet<>();
        tokens = new HashSet<>();

        tokenToTopics = new HashMap<>();
        topicToTokens = new HashMap<>();
        tokenToLastTopicPoll = new HashMap<>();
        unreadMessages = new HashMap<>();

        lastTopicsUpdate = System.currentTimeMillis();
    }

    public synchronized boolean isValidToken(String token) {
        return tokens.contains(token);
    }

    public synchronized void addClient(String token) {
        if (!tokens.add(token)) {
            return;
        }
        tokenToTopics.put(token, new HashSet<>());
        tokenToLastTopicPoll.put(token, 0L);
        unreadMessages.put(token, new HashMap<>());
    }

    public synchronized void removeClient(String token) {
        if (!tokens.remove(token)) {
            return;
        }
        for (var topic : tokenToTopics.remove(token)) {
            topicToTokens.get(topic).remove(token);
        }
        tokenToLastTopicPoll.remove(token);
        unreadMessages.remove(token);
    }

    public synchronized void addTopic(Topic topic) {
        if (!topics.add(topic)) {
            return;
        }
        topicToTokens.put(topic, new HashSet<>());

        lastTopicsUpdate = System.currentTimeMillis();
    }

    public synchronized void subTopic(String token, Topic topic) {
        if (!tokens.contains(token) || !topics.contains(topic)) {
            return;
        }

        tokenToTopics.get(token).add(topic);
        topicToTokens.get(topic).add(token);
        unreadMessages.get(token).put(topic, new LinkedList<>());
    }

    public synchronized void unsubTopic(String token, Topic topic) {
        if (!tokens.contains(token) || !topics.contains(topic)) {
            return;
        }

        tokenToTopics.get(token).remove(topic);
        topicToTokens.get(topic).remove(token);
        unreadMessages.get(token).remove(topic);
    }

    public synchronized Set<Topic> getTopics(String token) {
        if (!tokens.contains(token)) {
            return null;
        }

        if (tokenToLastTopicPoll.get(token) > lastTopicsUpdate) {
            return null;
        }

        tokenToLastTopicPoll.put(token, System.currentTimeMillis());
        return Set.copyOf(topics);
    }

    public synchronized void newMessage(ClientMessage msg) {
        var topicsToNotify = findAllUptopics(msg.getTopic());
        var clientsToNotify = findAllClientsOfTopics(topicsToNotify);

        for (var client : clientsToNotify) {
            var messages = unreadMessages.get(client);
            for (var topic : topicsToNotify) {
                if (tokenToTopics.get(client).contains(topic)) {
                    messages.get(topic).add(msg);
                }
            }
        }
    }

    public synchronized Map<Topic, List<ClientMessage>> getMessages(String token) {
        if (!tokens.contains(token)) {
            return null;
        }

        // not using Map.copyOf() because it doesn't copy lists
        Map<Topic, List<ClientMessage>> result = new HashMap<>();
        for (var topic : tokenToTopics.get(token)) {
            var messages = unreadMessages.get(token).get(topic);
            result.put(topic, List.copyOf(messages));
            messages.clear();
        }
        return result;
    }

    private Set<Topic> findAllSubtopics(Topic topic) {
        return topics.stream()
                .filter((t) -> t.isChildOf(topic) || t.equals(topic))
                .collect(Collectors.toSet());
    }

    private Set<Topic> findAllUptopics(Topic topic) {
        return topics.stream()
                .filter((t) -> t.isParentOf(topic) || t.equals(topic))
                .collect(Collectors.toSet());
    }

    private Set<String> findAllClientsOfTopics(Set<Topic> topics) {
        Set<String> result = new HashSet<>();
        topics.forEach((t) -> result.addAll(topicToTokens.get(t)));
        return result;
    }
}
