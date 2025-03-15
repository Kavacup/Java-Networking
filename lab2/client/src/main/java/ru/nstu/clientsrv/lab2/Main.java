package ru.nstu.clientsrv.lab2;

import java.io.IOException;

import ru.nstu.clientsrv.lab2.GUI.ClientApp;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
        ClientApp clientApp = new ClientApp();
        ClientSideHandler clientSideHandler = new ClientSideHandler(clientApp);
        clientSideHandler.bindWithParent();
        Thread thread = new Thread(clientSideHandler);
        thread.start();
    }
}