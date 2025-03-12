package ru.nstu.clientsrv.lab2.handlers;

import ru.nstu.clientsrv.lab2.messages.*;
import ru.nstu.clientsrv.lab2.services.ClientService;
import ru.nstu.clientsrv.lab2.services.MessageService;
import ru.nstu.clientsrv.lab2.services.TopicService;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ServerSideHandler implements Runnable {
    private final Socket clientSocket;
    private final ClientService clientService;
    private final TopicService topicService;
    private final MessageService messageService;
    private ObjectInputStream in;
    private ObjectOutputStream out;
    private Client client;
    private boolean shouldExit = false;

    public ServerSideHandler(Socket clientSocket,
            ClientService clientService,
            TopicService topicService,
            MessageService messageService) {
        this.clientSocket = clientSocket;
        this.clientService = clientService;
        this.topicService = topicService;
        this.messageService = messageService;
    }

    @Override
    public void run() {
        try {
            try {
                in = new ObjectInputStream(clientSocket.getInputStream());
                out = new ObjectOutputStream(clientSocket.getOutputStream());

                this.performHandshake();

                if (!shouldExit) {
                    messageService.registerClient(client.getName(), out);
                }

                while (!shouldExit) {
                    MessageType type = (MessageType) in.readObject();

                    switch (type) {
                        case MESSAGE:
                            Message message = (Message) in.readObject();
                            messageService.newMessage(message);
                            break;
                        case TOPIC_SUB:
                            Topic topicToSub = (Topic) in.readObject();
                            topicService.subTopic(client.getName(), topicToSub);
                            break;
                        case TOPIC_UNSUB:
                            Topic topicToUnsub = (Topic) in.readObject();
                            topicService.unsubTopic(client.getName(), topicToUnsub);
                            break;
                        case DISCONNECT:
                            shouldExit = true;
                            break;
                        default:
                            System.err.println("Message type not allowed: " + type);
                            shouldExit = true;
                    }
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
                    clientService.removeClient(client);
                    messageService.removeClient(client.getName());
                } else {
                    System.err.println(
                            "Client disconnected: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());
                }
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void performHandshake() throws IOException, ClassNotFoundException {
        MessageType type = (MessageType) in.readObject();

        if (type != MessageType.CLIENT) {
            System.err.println("Expected " + MessageType.CLIENT + " message type, got: " + type);
            throw new RuntimeException();
        }

        client = (Client) in.readObject();

        if (!clientService.addClient(client)) {
            System.err.println("Client with name \"" + client.getName() + "\" already exists");
            out.writeObject(MessageType.DISCONNECT);
            shouldExit = true;
            return;
        }
        System.out.println("New client connected: " + client.getName());

        out.writeObject(MessageType.TOPIC_LIST);
        out.writeObject(new TopicList(topicService.getTopics()));
    }
}
