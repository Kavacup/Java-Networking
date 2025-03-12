package ru.nstu.clientsrv.lab2;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.Topic;
import ru.nstu.clientsrv.lab2.services.ClientService;
import ru.nstu.clientsrv.lab2.services.MessageService;
import ru.nstu.clientsrv.lab2.services.TopicService;

public class Server {
    private static ServerSocket server;
    private static Storage storage;
    private static ClientService clientService;
    private static TopicService topicService;
    private static MessageService messageService;

    public static void main(String[] args) {

        System.out.println("Starting server");

        storage = new Storage();
        clientService = new ClientService(storage);
        topicService = new TopicService(storage);
        messageService = new MessageService(storage, topicService);

        topicService.createTopic(new Topic("1", "2", "3"));
        topicService.createTopic(new Topic("1", "2", "4"));

        System.out.println(topicService.getTopics());
        System.out.println(storage.getTopicToClientsMap().get(new Topic("1", "2", "3")));

        try {
            try {
                server = new ServerSocket(3232);
                System.out.println("Server is ready to handle connections");

                while (true) {
                    Socket clientSocket = server.accept();
                    System.out
                            .println("New connection: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());

                    new Thread(new ServerSideHandler(
                            clientSocket,
                            clientService,
                            topicService,
                            messageService)).start();
                }
            } finally {
                server.close();
            }
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
            System.exit(1);
        }
    }
}