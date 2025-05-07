package ru.nstu.clientsrv.lab4.messages.entities;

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

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }

    @Override
    public boolean equals(Object obj) {
        if (getClass() != obj.getClass())
            return false;
        Client client = (Client) obj;
        return Objects.equals(uuid, client.uuid);
    }
}
