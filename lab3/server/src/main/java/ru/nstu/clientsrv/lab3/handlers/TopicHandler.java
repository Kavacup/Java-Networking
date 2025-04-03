package ru.nstu.clientsrv.lab3.handlers;

import java.io.IOException;

import ru.nstu.clientsrv.lab3.messages.entities.TopicSet;
import ru.nstu.clientsrv.lab3.messages.messagetypes.ServerTopics;
import ru.nstu.clientsrv.lab3.services.TopicService;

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
        var topicSet = new TopicSet(topicService.getTopics());

        synchronized (clientsToOut) {
            for (var client : clients) {
                var out = clientsToOut.get(client);
                if (out == null) {
                    continue;
                }
                synchronized (out) {
                    try {
                        new ServerTopics(topicSet, client).serverAction(out);
                    } catch (IOException e) {
                        System.err.println("Failed to send topics to client: " + client);
                    }
                }
            }
        }
    }
}
