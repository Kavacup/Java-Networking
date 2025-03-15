package ru.nstu.clientsrv.lab2.messages.entities;

import java.io.Serializable;

public class Client implements Serializable {
    private final String name;

    public Client(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
