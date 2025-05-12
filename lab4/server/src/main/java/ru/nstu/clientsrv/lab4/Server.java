package ru.nstu.clientsrv.lab4;

import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import spark.Spark;

public abstract class Server {
    private static Storage storage;
    private static StorageService storageService;

    public static void main(String[] args) {
        storage = new Storage();
        storageService = new StorageService(storage);
        fillTopics();
        ServerSideHandler.setStorageService(storageService);

        Spark.post("/connect/", ServerSideHandler::connect);
        Spark.get("/topics/get/", ServerSideHandler::getTopics);
        Spark.get("/topics/add/", ServerSideHandler::newTopic);
        // Spark.post("/messages/get/", ServerSideHandler::getMessagesOfTopic);
        Spark.post("/messages/add/", ServerSideHandler::newMessage);
        Spark.post("/disconnect/", ServerSideHandler::removeClient);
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