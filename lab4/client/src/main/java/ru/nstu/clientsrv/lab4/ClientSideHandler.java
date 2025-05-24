package ru.nstu.clientsrv.lab4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.nstu.clientsrv.lab4.GUI.ClientApp;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class ClientSideHandler implements Runnable {
    private static final Logger log = LogManager.getLogger(ClientSideHandler.class);
    private final ClientApp parent;
    private boolean shouldRun;

    private final String host = "localhost";
    private final int port = 4567;
    private UUID uuid;

    private Retrofit retrofit;
    private IClientRestAPI clientRestAPIservice;
    private final int pollingTime = 1000;

    private final Storage storage;

    public ClientSideHandler(ClientApp parent) {
        assert parent != null;
        this.parent = parent;
        shouldRun = true;
        storage = Storage.getInstance();
    }

    public void bindWithParent() {
        parent.setClientHandler(this);
    }

    @Override
    public void run() {
        initConnection();
        while (shouldRun) {
            try {
                if (uuid == null)
                    throw new IOException();
                pollTopics();
                pollMessages();
                Thread.sleep(pollingTime);
            } catch (InterruptedException e) {
                log.warn("interrupted", e);
            } catch (IOException e) {
                while (!connect() && shouldRun) {
                    log.info("waiting for server...");
                    try {
                        Thread.sleep(pollingTime);
                    } catch (InterruptedException e2) {
                        log.warn("interrupted", e2);
                    }
                }
            }
        }
    }

    private void initConnection() {
        retrofit = new Retrofit.Builder()
                .baseUrl("http://" + host + ":" + port)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        clientRestAPIservice = retrofit.create(IClientRestAPI.class);
    }

    public boolean connect() {
        log.debug("connecting");
        try {
            var response = clientRestAPIservice
                    .connect(uuid == null ? null : uuid.toString())
                    .execute();

            var token = response.body();
            if (token == null) {
                log.error("response is empty");
                return false;
            }
            uuid = UUID.fromString(token);
        } catch (Exception e) {
            log.error("failed to connect", e);
            return false;
        }
        log.info("connected with uuid = {}", uuid.toString());
        return true;
    }

    public void disconnect() {
        log.debug("disconnecting");
        shouldRun = false;
        String token = uuid.toString();
        try {
            clientRestAPIservice.disconnect(token).execute();
        } catch (Exception e) {
            log.error("failed to disconnect", e);
        }
    }

    public void subscribeTopic(String topic) {
        String token = uuid.toString();
        try {
            clientRestAPIservice.subscribe(token, new Topic(topic)).execute();
        } catch (Exception e) {
            log.error("failed to subscribe to topic", e);
        }
    }

    public void unsubscribeTopic(String topic) {
        String token = uuid.toString();
        try {
            clientRestAPIservice.unsubscribe(token, new Topic(topic)).execute();
        } catch (Exception e) {
            log.error("failed to unsubscribe to topic", e);
        }
    }

    private void pollTopics() throws IOException {
        log.debug("polling topics");
        String token = uuid.toString();
        Response<Set<Topic>> response = clientRestAPIservice.getTopics(token).execute();

        var topics = response.body();
        if (topics == null)
            return;

        log.debug("updating topics");

        storage.setTopics(topics);
        Set<Topic> prevTopics = parent.getSelectedTopics();
        Set<String> topicsToSet = getExistingTopics(topics, prevTopics);

        List<Topic> list = new ArrayList<>(topics);
        Collections.sort(list);
        parent.showTopics(list);
        parent.setSelectedTopics(topicsToSet);
    }

    public void sendNewTopic(Topic topic) {
        String token = uuid.toString();
        try {
            clientRestAPIservice.newTopic(token, topic).execute();
        } catch (Exception e) {
            log.error("failed to send new topic", e);
        }
    }

    private void pollMessages() throws IOException {
        log.debug("polling messages");
        String token = uuid.toString();
        Response<Map<String, List<ClientMessage>>> response = clientRestAPIservice.getMessages(token).execute();
        var newMessages = response.body();
        if (newMessages == null)
            return;

        // TODO: с сервера приходит мапа топиков на сообщения в топике, но тут это не
        // используется
        Set<ClientMessage> messageSet = new HashSet<>();
        newMessages.forEach((k, v) -> {
            messageSet.addAll(v);
        });
        for (ClientMessage message : messageSet) {
            log.debug("new message: {}", message);
        }

        storage.addMessages(messageSet);
        ArrayList<ClientMessage> messages = new ArrayList<>(storage.getMessages());
        Collections.sort(messages);
        parent.showMessages(messages);
    }

    public void sendMessage(ClientMessage clientMessage) {
        String token = uuid.toString();
        try {
            clientRestAPIservice.newMessage(token, clientMessage).execute();
        } catch (Exception e) {
            log.error("failed to send new message", e);
        }
    }

    private Set<String> getExistingTopics(Set<Topic> currentTopics, Set<Topic> prevTopics) {
        Set<String> topics = new HashSet<>();
        for (Topic topic : prevTopics) {
            if (currentTopics.contains(topic))
                topics.add(topic.toString());
        }
        return topics;
    }

    public UUID getUUID() {
        return uuid;
    }

    public void setUUID(UUID uuid) {
        this.uuid = uuid;
    }

    public void setShouldRun(boolean shouldRun) {
        this.shouldRun = shouldRun;
    }

    public IClientRestAPI getClientRestAPIservice() {
        return clientRestAPIservice;
    }
}