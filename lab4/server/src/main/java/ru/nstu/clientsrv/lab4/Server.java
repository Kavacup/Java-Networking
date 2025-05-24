package ru.nstu.clientsrv.lab4;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;

import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import spark.Spark;

public abstract class Server {
    private static final Logger log = LogManager.getLogger(Server.class);
    private static final Storage storage;
    private static final StorageService storageService;

    static {
        storage = new Storage();
        storageService = new StorageService(storage);
    }

    public static void main(String[] args) {
        fillTopics();
        Spark.initExceptionHandler(log::error);
        registerAPI(new ServerSideHandler(storageService));
    }

    private static void fillTopics() {
        // storageService.addTopic(new Topic("General"));
        storageService.addTopic(new Topic("ru"));
        storageService.addTopic(new Topic("ru.nsmu"));
        storageService.addTopic(new Topic("ru.nsmu.vorobyova"));
        storageService.addTopic(new Topic("ru.nsmu.zhukovsky"));
        storageService.addTopic(new Topic("ru.nsmu.mashak"));
        storageService.addTopic(new Topic("ru.nstu"));
        storageService.addTopic(new Topic("ru.nstu.romanov"));
        storageService.addTopic(new Topic("ru.nstu.romanenko"));
    }

    private static void registerAPI(ServerSideHandler handler) {
        var gson = new Gson();
        Spark.post("/login", handler::login, gson::toJson);
        Spark.post("/logout", handler::logout, gson::toJson);
        Spark.get("/topics", handler::getTopics, gson::toJson);
        Spark.post("/topics/add", handler::createTopic, gson::toJson);
        Spark.post("/topics/subscribe", handler::subTopic, gson::toJson);
        Spark.post("/topics/unsubscribe", handler::unsubTopic, gson::toJson);
        Spark.get("/messages", handler::getMessages, gson::toJson);
        Spark.post("/messages/add", handler::postMessage, gson::toJson);
    }
}