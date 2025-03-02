package ru.nstu.clientsrv.lab2.GUI;

import javax.swing.*;

public class ClientApp extends JFrame {

    public ClientApp() {
        super("Client");
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));

        ClientGUILeftPanel clientGUILeftPanel = new ClientGUILeftPanel(mainPanel);
        mainPanel.add(clientGUILeftPanel);

        ClientGUIRightPanel clientGUIRightPanel = new ClientGUIRightPanel(mainPanel);
        mainPanel.add(clientGUIRightPanel);

        add(mainPanel);

        setPreferredSize(new java.awt.Dimension(800, 600));
        pack();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}