package ru.nstu.clientsrv.lab2;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

import ru.nstu.clientsrv.lab2.GUI.ClientApp;
import ru.nstu.clientsrv.lab2.messages.entities.Client;
import ru.nstu.clientsrv.lab2.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab2.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab2.messages.messagetypes.ClientConnect;

public class ClientSideHandler implements Runnable, IClientSideHandler {
    private DatagramSocket socket;
    private final byte buffer[] = new byte[1024];
    private final ClientApp parent;
    private boolean isConnected;
    private boolean shouldRun;

    private final String host = "127.0.0.1";
    private final int port = 3232;
    private final SocketAddress socketAddress = new InetSocketAddress(host, port);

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
                IMessage serverMessage = (IMessage) recieveObject();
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

    @Override
    public Object recieveObject() throws IOException, ClassNotFoundException {
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        return readObject();
    }

    private Object readObject() throws IOException, ClassNotFoundException {
        Object object;
        try (ByteArrayInputStream byteStream = new ByteArrayInputStream(buffer);
                ObjectInputStream is = new ObjectInputStream(new BufferedInputStream(byteStream))) {
            object = is.readObject();
        }
        return object;
    }

    @Override
    public void sendObject(Object object) throws IOException {
        try (ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
                ObjectOutputStream os = new ObjectOutputStream(new BufferedOutputStream(byteStream))) {
            os.writeObject(object);
            os.flush();
            byte[] sendBuf = byteStream.toByteArray();
            DatagramPacket packet = new DatagramPacket(
                    sendBuf, sendBuf.length, socketAddress);
            socket.send(packet);
        }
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
            socket = new DatagramSocket(socketAddress);
        } catch (IOException ignored) {
            return false;
        }
        return true;
    }

    private void disconnectFromServer() {
        if (isConnected) {
            socket.close();
            isConnected = false;
        }
    }

    @Override
    public IClientApp getParent() {
        return parent;
    }

    public byte[] getBuffer() {
        return buffer;
    }

    @Override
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