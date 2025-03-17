package ru.nstu.clientsrv.lab2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import ru.nstu.clientsrv.lab2.GUI.ClientApp;
import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.messagetypes.ClientConnect;

public class ClientSideHandler implements Runnable, IClientSideHandler {
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private final ClientApp parent;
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
        while (parent.getUsername().equals("Anonymous")) {
            synchronized (this) {
                try {
                    this.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        initConnection();

        while (shouldRun) {
            try {
                IMessage serverMessage = (IMessage) in.readObject();
                serverMessage.clientAction(this);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                isConnected = false;
                initConnection(); // server died
            }
        }
        disconnectFromServer();
    }

    private void initConnection() {
        while (!tryToConnect()) {
            synchronized (this) {
                try {
                    this.wait(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        ClientConnect initMessage = new ClientConnect(new Client(parent.getUsername()));
        try {
            initMessage.clientAction(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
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

    @Override
    public IClientApp getParent() {
        return parent;
    }

    @Override
    public ObjectOutputStream getOutputStream() {
        return out;
    }

    @Override
    public ObjectInputStream getInputStream() {
        return in;
    }

    public boolean isConnected() {
        return isConnected;
    }

    @Override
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

    @Override
    public boolean tryToConnect() {
        if (!isConnected)
            isConnected = connectToServer(getHost(), getPort());
        return isConnected;
    }
}