package ru.nstu.clientsrv.lab4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.nstu.clientsrv.lab4.GUI.ClientApp;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.MessageSet;
import ru.nstu.clientsrv.lab4.messages.entities.ObjectWrapper;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import ru.nstu.clientsrv.lab4.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab4.messages.interfaces.client.IClientRestAPI;
import ru.nstu.clientsrv.lab4.messages.interfaces.client.IClientSideHandler;

public class ClientSideHandler implements Runnable, IClientSideHandler {
    private final ClientApp parent;
    private boolean shouldRun;

    private final String host = "localhost";
    private final int port = 4567;

    private Retrofit retrofit;
    private IClientRestAPI clientRestAPIservice;
    private final int pollingTime = 1000;

    public ClientSideHandler(ClientApp parent) {
        assert parent != null;
        this.parent = parent;
        shouldRun = true;
    }

    public void bindWithParent() {
        parent.setClientHandler(this);
    }

    @Override
    public void run() {
        initConnection();
        while (shouldRun) {
            try {
                pollTopics();
                pollMessages();
                Thread.sleep(pollingTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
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

    private void pollTopics() {
        try {
            String token = parent.getClient().getId().toString();
            Response<ObjectWrapper> response = clientRestAPIservice.getTopics(token).execute();
            ObjectWrapper responseObj = response.body();
            if (responseObj == null)
                return;
            TopicSet topics = (TopicSet) responseObj.get();
            Set<Topic> topicsSet = topics.getTopics();
            String prevTopicName = parent.getSelectedTopic();
            List<Topic> list = new ArrayList<>(topicsSet);
            Collections.sort(list);
            boolean hasPreviousTopic = hasPreviousTopic(list, prevTopicName);
            parent.showTopics(list);
            if (hasPreviousTopic)
                parent.setSelectedTopic(prevTopicName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void pollMessages() {
        try {
            String token = parent.getClient().getId().toString();
            String topicName = parent.getSelectedTopic();
            Response<ObjectWrapper> response = clientRestAPIservice.getMessagesOfTopic(token, topicName).execute();
            ObjectWrapper responseObj = response.body();
            if (responseObj == null)
                return;
            MessageSet messageSet = (MessageSet) responseObj.get();
            Set<ClientMessage> messages = messageSet.getMessages();
            List<ClientMessage> list = new ArrayList<>(messages);
            Collections.sort(list);
            parent.receiveMessages(messages);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void setShouldRun(boolean shouldRun) {
        this.shouldRun = shouldRun;
    }

    @Override
    public IClientRestAPI getClientRestAPIservice() {
        return clientRestAPIservice;
    }

    private boolean hasPreviousTopic(Collection<Topic> topics, String prev) {
        for (Topic topic : topics) {
            if (topic.toString().equals(prev)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void sendTopic(Topic topic) {
        String token = parent.getClient().getId().toString();
        String topicName = topic.toString();
        try {
            clientRestAPIservice.newTopic(token, topicName).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendMessage(ClientMessage clientMessage) {
        String token = parent.getClient().getId().toString();
        ObjectWrapper wrapper = new ObjectWrapper(clientMessage);
        try {
            clientRestAPIservice.newMessage(token, wrapper).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void disconnect() {
        shouldRun = false;
        String token = parent.getClient().getId().toString();
        try {
            clientRestAPIservice.disconnect(token).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}