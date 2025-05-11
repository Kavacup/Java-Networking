package ru.nstu.clientsrv.lab4;

import java.util.Set;

import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.MessageSet;
import ru.nstu.clientsrv.lab4.messages.entities.ObjectWrapper;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import ru.nstu.clientsrv.lab4.messages.entities.TopicSet;
import spark.Request;
import spark.Response;

public class ServerSideHandler {
    private static StorageService storageService;

    static Object getTopics(Request request, Response response) {
        String token = request.headers("SessionToken");
        if (token == null)
            return null;
        if (storageService.isTopicsUTD(token))
            return null;
        Set<Topic> topics = storageService.getTopics(token);
        TopicSet topicsSet = new TopicSet(topics);
        return new Gson().toJson(new ObjectWrapper(topicsSet));
    }

    static Object newTopic(Request request, Response response) {
        TopicWrapper topicWrapper = new TopicWrapper(request, response, "topic");
        if (!topicWrapper.isValid())
            return null;
        Topic topic = topicWrapper.get();
        storageService.addTopic(topic);
        return new Gson().toJson(new Object());
    }

    static Object getMessagesOfTopic(Request request, Response response) {
        String token = request.headers("SessionToken");
        if (token == null)
            return null;
        TopicWrapper topicWrapper = new TopicWrapper(request, response, "topic");
        if (!topicWrapper.isValid())
            return null;
        Topic topic = topicWrapper.get();
        if (storageService.isMessagesOfTopicUTD(token, topic)) {
            System.out.println(token + " is UTD");
            return null;
        }
        Set<ClientMessage> messages = storageService.getAllMessagesOfTopic(token, topic);
        System.out.println("Set: " + messages);
        MessageSet messageSet = new MessageSet(messages);
        return new Gson().toJson(new ObjectWrapper(messageSet));
    }

    static Object newMessage(Request request, Response response) {
        try {
            WrapperDeserializer objDes = new WrapperDeserializer(request, response);
            if (!objDes.isValid())
                return null;
            ObjectWrapper objSer = (ObjectWrapper) objDes.get();
            ClientMessage msg = (ClientMessage) objSer.get();
            storageService.newMessage(msg);
        } catch (Exception e) {
            ServerSideHandler.generateHTTPError(response, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
        return new Gson().toJson(new Object());
    }

    static void generateHTTPError(Response response, int code, String message) {
        response.status(code);
        response.raw().setCharacterEncoding("utf-8");
        response.body(message);
    }

    public static StorageService getStorageService() {
        return storageService;
    }

    public static void setStorageService(StorageService storageService) {
        ServerSideHandler.storageService = storageService;
    }

    static Object removeClient(Request request, Response response) {
        String token = request.headers("SessionToken");
        if (token == null)
            return null;
        storageService.removeClient(token);
        return new Gson().toJson(new Object());
    }
}
