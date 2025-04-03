package ru.nstu.clientsrv.lab3;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.SocketException;

import ru.nstu.clientsrv.lab3.handlers.ServerSideHandler;
import ru.nstu.clientsrv.lab3.messages.entities.Topic;
import ru.nstu.clientsrv.lab3.services.MessageService;
import ru.nstu.clientsrv.lab3.services.StorageService;
import ru.nstu.clientsrv.lab3.services.TopicService;

public abstract class Server {
    private static DatagramSocket serverSocket;
    private static Storage storage;
    private static StorageService storageService;
    private static MessageService messageService;
    private static TopicService topicService;

    private static final int PORT = 3232;

    public static void main(String[] args) {
        System.out.println("Starting server");

        storage = new Storage();
        storageService = new StorageService(storage);
        messageService = new MessageService(storageService);
        topicService = new TopicService(storageService);

        fillTopics();

        try {
            serverSocket = new DatagramSocket(PORT);
            System.out.println("Server is ready to handle connections");
            ServerSideHandler handler = new ServerSideHandler(serverSocket, storageService, messageService, topicService, PORT);
            new Thread(handler).start();
        } catch (SocketException e) {
            e.printStackTrace();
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