package ru.nstu.clientsrv.lab2.handlers;

import ru.nstu.clientsrv.lab2.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab2.messages.messagetypes.ServerTopics;
import ru.nstu.clientsrv.lab2.services.TopicService;

import java.io.IOException;

public class TopicHandler implements Runnable {
    private final TopicService topicService;

    public TopicHandler(TopicService topicService) {
        this.topicService = topicService;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (topicService) {
                try {
                    topicService.wait();
                } catch (InterruptedException ignored) {
                }

                this.sendTopics();
            }
        }
    }

    public void sendTopics() {
        var clientsToOut = topicService.getClientsToOut();
        var clients = topicService.getAllClients();
        var message = new TopicSet(topicService.getTopics());

        synchronized (clientsToOut) {
            for (var client : clients) {
                var out = clientsToOut.get(client);
                synchronized (out) {
                    try {
                        new ServerTopics(message).serverAction(out);
                    } catch (IOException e) {
                        System.err.println("Failed to send topics to client: " + client);
                    }
                }
            }
        }
    }
}
