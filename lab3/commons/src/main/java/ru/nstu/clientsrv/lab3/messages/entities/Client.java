package ru.nstu.clientsrv.lab3.messages.entities;

import java.io.Serializable;
import java.net.InetAddress;
import java.util.Objects;
import java.util.UUID;

public class Client implements Serializable {
    private final String name;
    private InetAddress clInetAddress;
    private int port;
    private UUID uuid;

    public Client(String name) {
        this.name = name;
    }

    public Client(String name, UUID uuid) {
        this.name = name;
        this.uuid = uuid;
    }

    public Client(String name, UUID uuid, InetAddress clInetAddress, int port) {
        this.name = name;
        this.uuid = uuid;
        this.clInetAddress = clInetAddress;
        this.port = port;
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return uuid;
    }

    public InetAddress getAddress() {
        return clInetAddress;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setAddress(InetAddress clInetAddress) {
        this.clInetAddress = clInetAddress;
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }
}
