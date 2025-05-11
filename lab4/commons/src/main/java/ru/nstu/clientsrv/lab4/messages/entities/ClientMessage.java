package ru.nstu.clientsrv.lab4.messages.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class ClientMessage implements Serializable, Comparable<ClientMessage> {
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

    @Override
    public int hashCode() {
        return Objects.hash(message, user, topic, date);
    }

    @Override
    public boolean equals(Object obj) {
        if (getClass() != obj.getClass())
            return false;
        ClientMessage msg = (ClientMessage) obj;
        return Objects.equals(message, msg.message) &&
                Objects.equals(user, msg.user) &&
                Objects.equals(topic, msg.topic) &&
                Objects.equals(date, msg.date);
    }

    @Override
    public int compareTo(ClientMessage o) {
        return date.compareTo(o.date);
    }

    @Override
    public String toString() {
        return date + "/" + user + "/" + message;
    }
}