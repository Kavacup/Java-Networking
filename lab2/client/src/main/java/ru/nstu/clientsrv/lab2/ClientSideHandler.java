package ru.nstu.clientsrv.lab2;

import ru.nstu.clientsrv.lab2.messages.*;
import ru.nstu.clientsrv.lab2.GUI.ClientApp;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientSideHandler implements Runnable{
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private ClientApp parent;
    private boolean isConnected;
    private boolean shouldRun;

    public ClientSideHandler(ClientApp parent) {
        assert parent != null;
        this.parent = parent;
        isConnected = connectToServer("127.0.0.1", 3232);
        // if (isConnected) {
        //     try {
        //         Client client = new Client(parent.getUsername());
        //         sendClient(client);
        //         receiveTopicList();
        //     } catch (IOException | ClassNotFoundException e) {
        //         e.printStackTrace();
        //     }
        // }
    }

    @Override
    public void run() {
        while (shouldRun) {
            try {
                ServerMessage serverMessage = in.readObject();
                serverMessage.react();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean connectToServer(String host, int port) {
        try {
            socket = new Socket(host, port);
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (Exception ignored){
            return false;
        }
        return true;
    }

    public void disconnectFromServer() {
        try {
            socket.close();
        } catch (IOException ignored) {}
    }

    public void sendClient(Client client) throws IOException {
        out.writeObject(MessageType.CLIENT);
        out.writeObject(client);
    }

    public void receiveTopicList() throws IOException, ClassNotFoundException {
        MessageType ignoredType = (MessageType) in.readObject();
        TopicList list = (TopicList) in.readObject();
        parent.showTopics(list.getTopics());
    }

    public ClientApp getParent() {
        return parent;
    }

    public boolean isConnected() {
        return isConnected;
    }

    public void setShouldRun(boolean shouldRun) {
        this.shouldRun = shouldRun;
    }

    public boolean isShouldRun() {
        return shouldRun;
    }
}