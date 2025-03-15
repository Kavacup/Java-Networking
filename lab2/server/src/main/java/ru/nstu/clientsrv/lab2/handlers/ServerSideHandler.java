package ru.nstu.clientsrv.lab2.handlers;

import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;
import ru.nstu.clientsrv.lab2.services.MessageService;
import ru.nstu.clientsrv.lab2.services.StorageService;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

public class ServerSideHandler implements Runnable, IServerSideHandler {
    private final Socket clientSocket;
    private final StorageService storageService;
    private final MessageService messageService;
    private ObjectInputStream in;
    private ObjectOutputStream out;
    private String client;
    private boolean shouldExit = false;

    public ServerSideHandler(
            Socket clientSocket,
            StorageService storageService,
            MessageService messageService) {
        this.clientSocket = clientSocket;
        this.storageService = storageService;
        this.messageService = messageService;
    }

    @Override
    public void run() {
        try {
            try {
                in = new ObjectInputStream(clientSocket.getInputStream());
                out = new ObjectOutputStream(clientSocket.getOutputStream());

                while (!shouldExit) {
                    IMessage message = (IMessage) in.readObject();
                    message.serverAction(this);
                }
            } catch (ClassNotFoundException e) {
                System.err.println("Failed to resolve class: " + e.getMessage());
            } finally {
                if (in != null)
                    in.close();
                if (out != null)
                    out.close();
                if (client != null) {
                    System.err.println("Client disconnected: " + client);
                    storageService.removeClient(client);
                    messageService.removeClient(client);
                } else {
                    System.err.println(
                            "Client disconnected: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());
                }
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void connectClient(String name) {
        client = name;
        storageService.addClient(client);
        messageService.registerClient(client, this);
    }

    @Override
    public void disconnectClient() {
        shouldExit = true;
    }

    @Override
    public void send(IMessage type, Serializable message) throws IOException {
        synchronized (out) {
            out.writeObject(type);
            out.writeObject(message);
            out.flush();
        }
    }

    @Override
    public Client readClient() throws IOException, ClassNotFoundException {
        return (Client) in.readObject();
    }

    @Override
    public ClientMessage readClientMessage() throws IOException, ClassNotFoundException {
        return (ClientMessage) in.readObject();
    }

    @Override
    public Topic readTopic() throws IOException, ClassNotFoundException {
        return (Topic) in.readObject();
    }

    @Override
    public void subTopic(Topic topic) {
        storageService.subTopic(client, topic);
    }

    @Override
    public void unsubTopic(Topic topic) {
        storageService.unsubTopic(client, topic);
    }

    @Override
    public void registerNewMessage(ClientMessage message) {
        messageService.newMessage(message);
    }

    @Override
    public TopicSet getTopicSet() {
        return new TopicSet(storageService.getTopics());
    }
}
