package ru.nstu.clientsrv.lab3.handlers;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Set;
import java.util.UUID;

import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab3.messages.entities.Topic;
import ru.nstu.clientsrv.lab3.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab3.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab3.messages.interfaces.server.IServerSideHandler;
import ru.nstu.clientsrv.lab3.messages.messagetypes.ServerTopics;
import ru.nstu.clientsrv.lab3.services.MessageService;
import ru.nstu.clientsrv.lab3.services.StorageService;
import ru.nstu.clientsrv.lab3.services.TopicService;

public class ServerSideHandler implements Runnable, IServerSideHandler {
    private final DatagramSocket socket;
    private final StorageService storageService;
    private final MessageService messageService;
    private final TopicService topicService;
    private boolean shouldStop = false;

    private final byte buffer[] = new byte[1024];
    private InetAddress lastAddress = null;
    private int lastPort = 0;

    public ServerSideHandler(
            DatagramSocket socket,
            StorageService storageService,
            MessageService messageService,
            TopicService topicService) {
        this.socket = socket;
        this.storageService = storageService;
        this.messageService = messageService;
        this.topicService = topicService;
    }

    @Override
    public void run() {
        try (socket) {
            while (!shouldStop) {
                IMessage message = (IMessage) receiveObject();
                message.serverAction(this);
            }
            disconnectAllClients();
        } catch (ClassNotFoundException e) {
            System.err.println("Failed to resolve class: " + e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void connectClient(String name, InetAddress clientAddress, int clientPort) {
        Client client = new Client(name, UUID.randomUUID(), clientAddress, clientPort);
        System.out.println("New client name: " + name + ". ID = " + client.getId());
        if (!storageService.addClient(client)) {
            System.err.println("Client connection failed");
        } else {
            messageService.registerClient(client, this);
            topicService.registerClient(client, this);
        }
    }

    @Override
    public void disconnectClient(Client client) throws IOException {
        Client targetClient = getClientByName(client.getName());
        if (targetClient == null)
            return;
        System.err.println("Client disconnected: " + targetClient.getName());
        storageService.removeClient(targetClient);
        messageService.removeClient(targetClient);
        topicService.removeClient(targetClient);
    }

    public void disconnectAllClients() {
        Set<Client> clients = storageService.getAllClients();
        for (var client : clients) {
            try {
                disconnectClient(client);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void sendMessage(IMessage type, Serializable message, Client client) throws IOException {
        Client targetClient = getClientByName(client.getName());
        sendObject(type, targetClient);
        sendObject(message, targetClient);
    }

    @Override
    public Client readClient() throws IOException, ClassNotFoundException {
        return (Client) receiveObject();
    }

    @Override
    public ClientMessage readClientMessage() throws IOException, ClassNotFoundException {
        return (ClientMessage) receiveObject();
    }

    @Override
    public Topic readTopic() throws IOException, ClassNotFoundException {
        return (Topic) receiveObject();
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
    public void subTopic(Topic topic, Client client) {
        if (topic.getLevel() == 0) {
            System.err.println("Received invalid topic!");
            return;
        }
        Client targetClient = getClientByName(client.getName());
        storageService.subTopic(targetClient, topic);
    }

    @Override
    public void unsubTopic(Topic topic, Client client) {
        if (topic.getLevel() == 0) {
            System.err.println("Received invalid topic!");
            return;
        }
        Client targetClient = getClientByName(client.getName());
        storageService.unsubTopic(targetClient, topic);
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

    @Override
    public Object receiveObject() throws IOException, ClassNotFoundException {
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        lastAddress = packet.getAddress();
        lastPort = packet.getPort();
        return readObject();
    }

    private Object readObject() throws IOException, ClassNotFoundException {
        Object object;
        try (ByteArrayInputStream byteStream = new ByteArrayInputStream(buffer);
                ObjectInputStream is = new ObjectInputStream(new BufferedInputStream(byteStream))) {
            object = is.readObject();
        }
        return object;
    }

    @Override
    public void sendObject(Object object, Client client) throws IOException {
        try (ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
                ObjectOutputStream os = new ObjectOutputStream(new BufferedOutputStream(byteStream))) {
            os.writeObject(object);
            os.flush();
            byte[] sendBuf = byteStream.toByteArray();
            SocketAddress address = new InetSocketAddress(client.getAddress(), client.getPort());
            DatagramPacket packet = new DatagramPacket(sendBuf, sendBuf.length, address);
            socket.send(packet);
        }
    }

    @Override
    public void registerNewClient() throws ClassNotFoundException, IOException {
        Client client = readClient();
        client.setAddress(lastAddress);
        client.setPort(lastPort);
        connectClient(client.getName(), client.getAddress(), client.getPort()); // Connect (register) new client
        new ServerTopics(getTopicSet(), client).serverAction(this);
    }

    @Override
    public Client getClientByName(String name) {
        return storageService.getClientByName(name);
    }
}
