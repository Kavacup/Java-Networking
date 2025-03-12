package ru.nstu.clientsrv.lab2;

import ru.nstu.clientsrv.lab2.messages.*;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
        System.out.println("Connecting to server...");

        Socket socket = new Socket("127.0.0.1", 3232);

        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

        out.writeObject(MessageType.CLIENT);
        out.writeObject(new Client("test1"));

        var type = (MessageType) in.readObject();
        var list = (TopicList) in.readObject();

        System.out.println("Received topic list!");

        try {
            var count = 1;
            while (true) {
                System.out.println("Sending message " + count++);
                out.writeObject(MessageType.MESSAGE);
                out.writeObject(new Message("test1", new Topic("1", "2", "3"), "test message"));
                Thread.sleep(3000);
            }
        } catch (InterruptedException e) {
            socket.close();
        }
        socket.close();
    }
}