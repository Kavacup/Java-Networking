package ru.nstu.clientsrv.lab2.messages;

import java.io.Serializable;

public class Message implements Serializable {
    private final String user;
    private final Topic topic;
    private final String message;

    public Message(String user, Topic topic, String message) {
        this.user = user;
        this.topic = topic;
        this.message = message;
    }

    public Topic getTopic() {
        return topic;
    }

    public String toString() {
        return "[" + topic + "]: " + user + " - " + message;
    }
}
