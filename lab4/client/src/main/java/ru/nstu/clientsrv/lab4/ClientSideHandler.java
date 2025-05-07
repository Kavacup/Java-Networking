package ru.nstu.clientsrv.lab4;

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
import java.net.SocketException;

import ru.nstu.clientsrv.lab4.GUI.ClientApp;
import ru.nstu.clientsrv.lab4.messages.entities.Client;
import ru.nstu.clientsrv.lab4.messages.interfaces.IMessage;
import ru.nstu.clientsrv.lab4.messages.interfaces.client.IClientApp;
import ru.nstu.clientsrv.lab4.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab4.messages.messagetypes.ClientConnect;

public class ClientSideHandler implements Runnable, IClientSideHandler {
    private DatagramSocket socket;
    private final byte buffer[] = new byte[4096];
    private final ClientApp parent;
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
        initConnection();
        while (shouldRun) {
            try {
                IMessage serverMessage = (IMessage) receiveObject();
                serverMessage.clientAction(this);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
                initConnection(); // server is dead
            }
        }
        closeSocket();
    }

    @Override
    public Object receiveObject() throws IOException, ClassNotFoundException {
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, socketAddress);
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
        openSocket();
        Client client = parent.getClient();
        ClientConnect initMessage = new ClientConnect(client);
        try {
            initMessage.clientAction(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void openSocket() {
        while (!tryOpenSocket()) {
            synchronized (this) {
                try {
                    this.wait(500);
                } catch (InterruptedException e) {
                }
            }
        }
    }

    private boolean tryOpenSocket() {
        try {
            socket = new DatagramSocket();
        } catch (SocketException e) {
            return false;
        }
        return true;
    }

    private void closeSocket() {
        socket.close();
    }

    @Override
    public IClientApp getParent() {
        return parent;
    }

    @Override
    public byte[] getBuffer() {
        return buffer;
    }

    @Override
    public void setShouldRun(boolean shouldRun) {
        this.shouldRun = shouldRun;
    }
}