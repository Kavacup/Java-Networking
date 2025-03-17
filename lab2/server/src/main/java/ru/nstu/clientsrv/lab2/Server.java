package ru.nstu.clientsrv.lab2;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import ru.nstu.clientsrv.lab2.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab2.messages.entities.Topic;
import ru.nstu.clientsrv.lab2.services.MessageService;
import ru.nstu.clientsrv.lab2.services.StorageService;
import ru.nstu.clientsrv.lab2.services.TopicService;

public abstract class Server {
    private static ServerSocket server;
    private static Storage storage;
    private static StorageService storageService;
    private static MessageService messageService;
    private static TopicService topicService;

    public static void main(String[] args) {
        System.out.println("Starting server");

        storage = new Storage();
        storageService = new StorageService(storage);
        messageService = new MessageService(storageService);
        topicService = new TopicService(storageService);

        fillTopics();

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
                            storageService,
                            messageService,
                            topicService)).start();
                }
            } finally {
                server.close();
            }
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void fillTopics() {
        storageService.addTopic(new Topic("General"));
        storageService.addTopic(new Topic("ru"));
        storageService.addTopic(new Topic("ru.nsmu"));
        storageService.addTopic(new Topic("ru.nsmu.vorobyova"));
        storageService.addTopic(new Topic("ru.nsmu.zhukovsky"));
        storageService.addTopic(new Topic("ru.nsmu.mashak"));
        storageService.addTopic(new Topic("ru.nstu"));
        storageService.addTopic(new Topic("ru.nstu.romanov"));
        storageService.addTopic(new Topic("ru.nstu.romanenko"));
    }
}