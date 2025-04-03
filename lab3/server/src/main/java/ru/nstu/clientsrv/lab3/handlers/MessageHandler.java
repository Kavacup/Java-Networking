package ru.nstu.clientsrv.lab3.handlers;

import java.io.IOException;

import ru.nstu.clientsrv.lab3.messages.messagetypes.ServerTopicMessage;
import ru.nstu.clientsrv.lab3.services.MessageService;

public class MessageHandler implements Runnable {
    private final MessageService messageService;

    public MessageHandler(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (messageService) {
                while (messageService.getLastMessage() == null) {
                    try {
                        messageService.wait();
                    } catch (InterruptedException ignored) {
                    }
                }

                this.sendMessages();
            }
        }
    }

    private void sendMessages() {
        var clients = messageService.getClients();
        var message = messageService.getLastMessage();
        System.out.println(
                "Message received in topic \"" + message.getTopic().toString() + "\": " + message.getMessage());

        synchronized (clients) {
            for (var client : messageService.getAllRecipients(message.getTopic())) {
                var out = clients.get(client);
                synchronized (out) {
                    try {
                        new ServerTopicMessage(message, client).serverAction(out);
                    } catch (IOException e) {
                        System.err.println("Failed to send message to client: " + client.getName());
                    }
                }
            }
        }

        messageService.resetLastMessage();
    }
}
