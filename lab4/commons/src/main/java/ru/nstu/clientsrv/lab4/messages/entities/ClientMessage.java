package ru.nstu.clientsrv.lab4.messages.entities;

import java.io.Serializable;
import java.util.Date;

public class ClientMessage implements Serializable {
    private final String message;
    private final String user;
    private final Topic topic;
    private final Date date;

    public ClientMessage(String message, String user, Topic topic, Date date) {
        this.message = message;
        this.user = user;
        this.topic = topic;
        this.date = date;
    }

    public ClientMessage(String message, String user, Topic topic) {
        this.message = message;
        this.user = user;
        this.topic = topic;
        this.date = new Date();
    }

    public String getMessage() {
        return message;
    }

    public String getUser() {
        return user;
    }

    public Topic getTopic() {
        return topic;
    }

    public Date getDate() {
        return date;
    }
}