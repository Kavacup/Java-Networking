package ru.nstu.clientsrv.lab4;

import java.util.UUID;

import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;

import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import spark.Request;
import spark.Response;

public class ServerSideHandler {
    private static final Logger log = LogManager.getLogger(ServerSideHandler.class);
    private final StorageService storageService;

    public ServerSideHandler(StorageService storageService) {
        this.storageService = storageService;
    }

    public Object login(Request request, Response response) {
        log.debug("new login request from {}:{}", request.raw().getRemoteAddr(), request.raw().getRemotePort());

        String token = request.headers("SessionToken");
        if (token == null) {
            token = UUID.randomUUID().toString();
        }
        storageService.addClient(token);
        response.status(HttpServletResponse.SC_CREATED);
        return token;
    }

    public Object logout(Request request, Response response) {
        log.debug("new logout request from {}:{}", request.raw().getRemoteAddr(), request.raw().getRemotePort());
        if (!checkAuth(request, response)) {
            return new Object();
        }

        String token = request.headers("SessionToken");
        storageService.removeClient(token);
        response.status(HttpServletResponse.SC_CREATED);
        return new Object();
    }

    public Object getTopics(Request request, Response response) {
        log.debug("new get topics request from {}:{}", request.raw().getRemoteAddr(), request.raw().getRemotePort());
        if (!checkAuth(request, response)) {
            return new Object();
        }

        String token = request.headers("SessionToken");
        return storageService.getTopics(token);
    }

    public Object createTopic(Request request, Response response) {
        log.debug("new create topic request from {}:{}", request.raw().getRemoteAddr(), request.raw().getRemotePort());
        if (!checkAuth(request, response)) {
            return new Object();
        }

        try {
            Topic topic = new Gson().fromJson(request.body(), Topic.class);
            storageService.addTopic(topic);
            response.status(HttpServletResponse.SC_CREATED);
        } catch (Exception e) {
            log.error("failed to create topic", e);
            errorResponse(response, HttpServletResponse.SC_BAD_REQUEST, "");
        }
        return new Object();
    }

    public Object subTopic(Request request, Response response) {
        log.debug("new subscribe to topic request from {}:{}", request.raw().getRemoteAddr(),
                request.raw().getRemotePort());
        if (!checkAuth(request, response)) {
            return new Object();
        }

        String token = request.headers("SessionToken");
        try {
            Topic topic = new Gson().fromJson(request.body(), Topic.class);
            storageService.subTopic(token, topic);
            response.status(HttpServletResponse.SC_CREATED);
        } catch (Exception e) {
            log.error("failed to subscribe to topic", e);
            errorResponse(response, HttpServletResponse.SC_BAD_REQUEST, "");
        }
        return new Object();
    }

    public Object unsubTopic(Request request, Response response) {
        log.debug("new unsubscribe topic request from {}:{}", request.raw().getRemoteAddr(),
                request.raw().getRemotePort());
        if (!checkAuth(request, response)) {
            return new Object();
        }

        String token = request.headers("SessionToken");
        try {
            Topic topic = new Gson().fromJson(request.body(), Topic.class);
            storageService.unsubTopic(token, topic);
            response.status(HttpServletResponse.SC_CREATED);
        } catch (Exception e) {
            log.error("failed to unsubscribe topic", e);
            errorResponse(response, HttpServletResponse.SC_BAD_REQUEST, "");
        }
        return new Object();
    }

    public Object getMessages(Request request, Response response) {
        log.debug("new get messages request from {}:{}", request.raw().getRemoteAddr(), request.raw().getRemotePort());
        if (!checkAuth(request, response)) {
            return new Object();
        }

        String token = request.headers("SessionToken");
        return storageService.getMessages(token);
    }

    public Object postMessage(Request request, Response response) {
        log.debug("new post message request from {}:{}", request.raw().getRemoteAddr(), request.raw().getRemotePort());
        if (!checkAuth(request, response)) {
            return null;
        }

        try {
            ClientMessage msg = new Gson().fromJson(request.body(), ClientMessage.class);
            storageService.newMessage(msg);
            response.status(HttpServletResponse.SC_CREATED);
        } catch (Exception e) {
            log.error("failed to post message", e);
            errorResponse(response, HttpServletResponse.SC_BAD_REQUEST, "");
        }
        return new Object();
    }

    private boolean checkAuth(Request request, Response response) {
        String token = request.headers("SessionToken");
        if (token == null || !storageService.isValidToken(token)) {
            log.warn("client not authorized: {}:{}", request.raw().getRemoteAddr(), request.raw().getRemotePort());
            errorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "not authorized");
            return false;
        }
        return true;
    }

    private void errorResponse(Response response, int code, String message) {
        response.status(code);
        response.raw().setCharacterEncoding("utf-8");
        response.body(message);
    }
}
