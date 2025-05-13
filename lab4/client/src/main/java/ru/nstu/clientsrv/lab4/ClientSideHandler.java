package ru.nstu.clientsrv.lab4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.nstu.clientsrv.lab4.GUI.ClientApp;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.MessageSet;
import ru.nstu.clientsrv.lab4.messages.entities.ObjectWrapper;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import ru.nstu.clientsrv.lab4.messages.entities.TopicSet;

public class ClientSideHandler implements Runnable {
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
                e.printStackTrace();
            } catch (IOException e) {
                while (!connect() && shouldRun) {
                    System.out.println("Waiting for server...");
                    try {
                        Thread.sleep(pollingTime);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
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
        try {
            Response<ObjectWrapper> response;
            if (uuid == null)
                response = clientRestAPIservice.connect(null).execute();
            else
                response = clientRestAPIservice.connect(uuid.toString()).execute(); // response with same uuid anyway
            ObjectWrapper responseObj = response.body();
            if (responseObj == null)
                return false;
            String uuidString = (String) responseObj.get();
            uuid = UUID.fromString(uuidString);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public void disconnect() {
        shouldRun = false;
        String token = uuid.toString();
        try {
            clientRestAPIservice.disconnect(token).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void subscribeTopic(String topic) {
        String token = uuid.toString();
        try {
            clientRestAPIservice.subscribe(token, topic).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void unsubscribeTopic(String topic) {
        String token = uuid.toString();
        try {
            clientRestAPIservice.unsubscribe(token, topic).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void pollTopics() throws IOException {
        String token = uuid.toString();
        Response<ObjectWrapper> response = clientRestAPIservice.getTopics(token).execute();
        ObjectWrapper responseObj = response.body();
        if (responseObj == null)
            return;
        TopicSet topics;
        try {
            topics = (TopicSet) responseObj.get();
        } catch (Exception e) {
            return;
        }
        Set<Topic> topicsSet = topics.getTopics();
        storage.setTopics(topicsSet);
        Set<Topic> prevTopics = parent.getSelectedTopics();
        Set<String> topicsToSet = getExistingTopics(topicsSet, prevTopics);

        List<Topic> list = new ArrayList<>(topicsSet);
        Collections.sort(list);
        parent.showTopics(list);
        parent.setSelectedTopics(topicsToSet);
    }

    public void sendNewTopic(Topic topic) {
        String token = uuid.toString();
        String topicName = topic.toString();
        try {
            clientRestAPIservice.newTopic(token, topicName).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void pollMessages() throws IOException {
        String token = uuid.toString();
        Response<ObjectWrapper> response = clientRestAPIservice.getMessages(token).execute();
        ObjectWrapper responseObj = response.body();
        if (responseObj == null)
            return;
        MessageSet messageSet;
        try {
            messageSet = (MessageSet) responseObj.get();
        } catch (Exception e) {
            return;
        }
        var messages = messageSet.getMessages();
        storage.addMessages(messages);
        parent.showMessages(storage.getMessages());
    }

    public void sendMessage(ClientMessage clientMessage) {
        String token = uuid.toString();
        ObjectWrapper wrapper = new ObjectWrapper(clientMessage);
        try {
            clientRestAPIservice.newMessage(token, wrapper).execute();
        } catch (IOException e) {
            e.printStackTrace();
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