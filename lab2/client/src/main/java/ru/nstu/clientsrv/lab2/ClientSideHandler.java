package ru.nstu.clientsrv.lab2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import ru.nstu.clientsrv.lab2.GUI.ClientApp;
import ru.nstu.clientsrv.lab2.messages.Message;
import ru.nstu.clientsrv.lab2.messages.messagetypes.ClientConnect;

public class ClientSideHandler implements Runnable {
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private ClientApp parent;
    private boolean isConnected;
    private boolean shouldRun;

    private final String host = "127.0.0.1";
    private final int port = 3232;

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
        ClientConnect initMessage = new ClientConnect();
        try {
            initMessage.clientAction(this);
        } catch (IOException e) {
            e.printStackTrace();
        }

        while (shouldRun) {
            try {
                Message serverMessage = (Message) in.readObject();
                serverMessage.clientAction(this);
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        disconnectFromServer();
    }

    private boolean connectToServer(String host, int port) {
        try {
            socket = new Socket(host, port);
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException ignored) {
            return false;
        }
        return true;
    }

    private void disconnectFromServer() {
        if (isConnected) {
            try {
                out.close();
                in.close();
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                isConnected = false;
            }
        }
    }

    public ClientApp getParent() {
        return parent;
    }

    public ObjectOutputStream getOutputStream() {
        return out;
    }

    public ObjectInputStream getInputStream() {
        return in;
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

    private String getHost() {
        return host;
    }

    private int getPort() {
        return port;
    }

    public boolean tryToConnect() {
        if (!isConnected)
            isConnected = connectToServer(getHost(), getPort());
        return isConnected;
    }
}