package ru.nstu.clientsrv.lab2.handlers;

import ru.nstu.clientsrv.lab2.messages.Message;
import ru.nstu.clientsrv.lab2.messages.MessageType;
import ru.nstu.clientsrv.lab2.services.MessageService;

import java.io.IOException;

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
        System.out.println("Message received: " + message);

        synchronized (clients) {
            for (var client : messageService.getAllRecipients(message.getTopic())) {
                System.out.println("Sending to: " + client);
                var out = clients.get(client);
                synchronized (out) {
                    try {
                        out.writeObject(MessageType.MESSAGE);
                        out.writeObject(message);
                    } catch (IOException e) {
                        System.err.println("Failed to send message to client: " + client);
                    }
                }
            }
        }

        messageService.resetLastMessage();
    }
}
