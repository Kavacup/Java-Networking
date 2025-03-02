package ru.nstu.clientsrv.lab2;

import ru.nstu.clientsrv.lab2.GUI.ClientApp;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from client!");
//        SeriousClass seriousClass = new SeriousClass();
//        System.out.println(seriousClass.seriousData);

        ClientApp clientApp = new ClientApp();
        clientApp.setVisible(true);
    }
}