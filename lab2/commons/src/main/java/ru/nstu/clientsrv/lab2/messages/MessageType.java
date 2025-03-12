package ru.nstu.clientsrv.lab2.messages;

import java.io.Serializable;

public enum MessageType implements Serializable {
    CLIENT,
    MESSAGE,
    TOPIC_LIST,
    TOPIC_SUB,
    TOPIC_UNSUB,
    TOPIC_ADD,
    TOPIC_REMOVE,
    DISCONNECT,
}
