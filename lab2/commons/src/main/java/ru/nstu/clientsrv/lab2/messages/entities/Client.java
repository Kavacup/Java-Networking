package ru.nstu.clientsrv.lab2.messages.entities;

import java.io.Serializable;
import java.util.Objects;

public class Client implements Serializable {
    private final String name;
    private int id;

    public Client(String name) {
        this.name = name;
    }

    public Client(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }
}
