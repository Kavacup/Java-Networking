package ru.nstu.clientsrv.lab2.messages.entities;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class Client implements Serializable {
    private final String name;
    private UUID uuid;

    public Client(String name) {
        this.name = name;
    }

    public Client(String name, UUID uuid) {
        this.name = name;
        this.uuid = uuid;
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return uuid;
    }

    public void setId(UUID uuid) {
        this.uuid = uuid;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, uuid);
    }
}
