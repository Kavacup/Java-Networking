package ru.nstu.clientsrv.lab2.handlers;

import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.server.IServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.messagetypes.ServerDisconnect;
import ru.nstu.clientsrv.lab2.services.MessageService;
import ru.nstu.clientsrv.lab2.services.StorageService;
import ru.nstu.clientsrv.lab2.services.TopicService;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

public class ServerSideHandler implements Runnable, IServerSideHandler {
    private final Socket clientSocket;
    private final StorageService storageService;
    private final MessageService messageService;
    private final TopicService topicService;
    private ObjectInputStream in;
    private ObjectOutputStream out;
    private Client client;
    private boolean shouldExit = false;

    public ServerSideHandler(
            Socket clientSocket,
            StorageService storageService,
            MessageService messageService,
            TopicService topicService) {
        this.clientSocket = clientSocket;
        this.storageService = storageService;
        this.messageService = messageService;
        this.topicService = topicService;
    }

    @Override
    public void run() {
        try {
            try {
                in = new ObjectInputStream(clientSocket.getInputStream());
                out = new ObjectOutputStream(clientSocket.getOutputStream());

                while (!shouldExit) {
                    IMessage message = (IMessage) in.readObject();
                    // System.out.println("New message! Type = " + message.getClass());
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
                    System.err.println("Client disconnected: " + client.getName());
                    storageService.removeClient(client);
                    messageService.removeClient(client);
                    topicService.removeClient(client);
                } else {
                    System.err.println(
                            "Client disconnected: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());
                }
                clientSocket.close();
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void connectClient(String name) {
        client = new Client(name, UIDGenerator.getUID());
        System.out.println("New client name: " + name + ". ID = " + client.getId());
        if (!storageService.addClient(client)) {
            System.err.println("Client connection failed");
            shouldExit = true;
        } else {
            messageService.registerClient(client, this);
            topicService.registerClient(client, this);
        }
    }

    @Override
    public void disconnectClient() throws IOException {
        shouldExit = true;
        new ServerDisconnect().serverAction(this);
    }

    @Override
    public void send(IMessage type, Serializable message) throws IOException {
        synchronized (out) {
            out.writeObject(type);
            if (message != null) {
                out.writeObject(message);
            }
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
    public boolean addTopic(Topic topic) {
        if (topic.getLevel() == 0) {
            System.err.println("Received invalid topic!");
            return false;
        }
        return storageService.addTopic(topic);
    }

    @Override
    public void subTopic(Topic topic) {
        if (topic.getLevel() == 0) {
            System.err.println("Received invalid topic!");
            return;
        }
        storageService.subTopic(client, topic);
    }

    @Override
    public void unsubTopic(Topic topic) {
        if (topic.getLevel() == 0) {
            System.err.println("Received invalid topic!");
            return;
        }
        storageService.unsubTopic(client, topic);
    }

    @Override
    public void registerNewMessage(ClientMessage message) {
        if (message.getTopic() == null ||
                message.getMessage() == null ||
                message.getUser() == null ||
                message.getDate() == null) {
            System.err.println("Received invalid message!");
            return;
        }
        messageService.newMessage(message);
    }

    @Override
    public void registerNewTopic(Topic topic) {
        if (topic.getLevel() == 0) {
            System.err.println("Received invalid topic!");
            return;
        }
        topicService.sendTopics();
    }

    @Override
    public TopicSet getTopicSet() {
        return new TopicSet(storageService.getTopics());
    }

    private abstract class UIDGenerator {
        private static int uid = 0;

        public static int getUID() {
            return uid++;
        }
    }
}
