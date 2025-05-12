package ru.nstu.clientsrv.lab4;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class Storage {
    private final Set<Topic> topics; // Existing topics
    private final Set<String> tokens; // Known clients

    private final Map<String, Boolean> topicsUTD; // token -> isTopicUpdated
    private final Map<Topic, Set<ClientMessage>> topicToMessagesMap; // Topic -> Messages (All messages of given topic)
    private final Map<String, Boolean> messagesUTD; // token -> isMessagesInTopicUpdated
    private final Map<Topic, Set<String>> topicToTokenMap; // topic -> tokens that polled this topic last time
    private final Map<String, Topic> tokenToTopicMap; // token -> last polled topic

    public Storage() {
        this.topics = new HashSet<>();
        this.tokens = new HashSet<>();

        this.topicsUTD = new HashMap<>();
        this.topicToMessagesMap = new HashMap<>();
        this.messagesUTD = new HashMap<>();
        this.topicToTokenMap = new HashMap<>();
        this.tokenToTopicMap = new HashMap<>();
    }

    public boolean addTopic(Topic topic) {
        synchronized (this) {
            if (topics.contains(topic)) {
                return false;
            }
            topics.add(topic);
            topicToMessagesMap.put(topic, new HashSet<>());
            topicToTokenMap.put(topic, new HashSet<>());
            invalidateAllTopics();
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
            topicToTokenMap.remove(topic);
            invalidateAllTopics();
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

    public Set<ClientMessage> getAllMessagesOfTopic(String token, Topic topic) {
        if (tokenToTopicMap.containsKey(token)) {
            Topic lastPolledTopic = tokenToTopicMap.get(token);
            if (!lastPolledTopic.equals(topic)) {
                tokenToTopicMap.put(token, topic);
                topicToTokenMap.get(lastPolledTopic).remove(token);
                topicToTokenMap.get(topic).add(token);
                messagesUTD.put(token, true);
                return getAllMessagesOfTopic(topic);
            } else {
                if (messagesUTD.containsKey(token)) {
                    boolean isUpdated = messagesUTD.get(token);
                    if (!isUpdated) {
                        messagesUTD.put(token, true);
                        return getAllMessagesOfTopic(topic);
                    } else {
                        return null;
                    }
                } else {
                    messagesUTD.put(token, true);
                    return getAllMessagesOfTopic(topic);
                }
            }
        } else {
            tokenToTopicMap.put(token, topic);
            topicToTokenMap.get(topic).add(token);
            messagesUTD.put(token, true);
            return getAllMessagesOfTopic(topic);
        }
    }

    public Set<Topic> getTopics() {
        synchronized (this) {
            return new HashSet<>(topics);
        }
    }

    public Set<Topic> getTopics(String token) {
        Set<Topic> result = null;
        synchronized (this) {
            if (topicsUTD.containsKey(token)) {
                boolean isUpdated = topicsUTD.get(token);
                if (!isUpdated) {
                    topicsUTD.put(token, true);
                    result = getTopics();
                }
            } else {
                topicsUTD.put(token, true);
                result = getTopics();
            }
        }
        return result;
    }

    public void newMessage(ClientMessage message) {
        Topic topic = message.getTopic();
        synchronized (this) {
            topicToMessagesMap.get(topic).add(message);
            invalidateAllTokensOfTopic(topic);
        }
    }

    private void invalidateTokenTopics(String token) {
        synchronized (this) {
            topicsUTD.put(token, false);
        }
    }

    private void invalidateAllTopics() {
        synchronized (this) {
            for (String token : topicsUTD.keySet()) {
                invalidateTokenTopics(token);
            }
        }
    }

    public boolean isTopicsUTD(String token) {
        synchronized (this) {
            if (topicsUTD.get(token) == null) {
                return false;
            }
            return topicsUTD.get(token);
        }
    }

    private void invalidateTokenMessages(String token) {
        synchronized (this) {
            messagesUTD.put(token, false);
        }
    }

    private void invalidateAllTokensOfTopic(Topic topic) {
        synchronized (this) {
            Set<Topic> subs = getAllSubtopics(topic);
            for (var sub : subs) {
                Set<String> tokens = topicToTokenMap.get(sub);
                for (var token : tokens) {
                    invalidateTokenMessages(token);
                }
            }
        }
    }

    public boolean isMessagesOfTopicUTD(String token, Topic topic) {
        synchronized (this) {
            if (messagesUTD.get(token) == null) {
                return false;
            }
            if (!tokenToTopicMap.get(token).equals(topic)) {
                return false;
            }
            return messagesUTD.get(token);
        }
    }

    public void addClient(String token) {
        synchronized (this) {
            tokens.add(token);
            topicsUTD.put(token, false);
            messagesUTD.put(token, false);
        }
    }

    public void removeClient(String token) {
        synchronized (this) {
            tokens.remove(token);
            topicsUTD.remove(token);
            messagesUTD.remove(token);
            tokenToTopicMap.remove(token);
            topicToTokenMap.values().forEach(set -> set.remove(token));
        }
    }

    public Set<Topic> getAllSubtopics(Topic topic) {
        Set<Topic> result = new HashSet<>();
        synchronized (this) {
            short level = topic.getLevel();
            Set<Topic> tmp = topics.stream().filter((t) -> {
                return t.getLevel() >= level && t.getLevelN(level).equals(topic.getLevelN(level));
            }).collect(Collectors.toSet());
            if (tmp != null) {
                result.addAll(tmp);
            }
        }
        return result;
    }
}
