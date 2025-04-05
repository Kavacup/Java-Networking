package ru.nstu.clientsrv.lab3.GUI;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.IOException;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ru.nstu.clientsrv.lab3.messages.entities.Client;
import ru.nstu.clientsrv.lab3.messages.entities.Topic;
import ru.nstu.clientsrv.lab3.messages.interfaces.client.IClientSideHandler;
import ru.nstu.clientsrv.lab3.messages.messagetypes.ClientTopicAdd;

public class TopicAdder extends JPanel {
    private final ClientGUILeftPanel parent;
    private final JTextField aaa;
    private final JTextField bbb;
    private final JTextField ccc;
    private final JButton submitButton;

    public TopicAdder(ClientGUILeftPanel parent) {
        this.parent = parent;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JLabel label = new JLabel("Add new topic: ", JLabel.LEFT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT); // for the boxlayout, as it is a crap
        add(label);

        aaa = new JTextField(10);
        bbb = new JTextField(10);
        ccc = new JTextField(10);
        submitButton = new JButton("Add");

        JPanel topicNamePanel = getTopicNamePanel();
        topicNamePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(topicNamePanel);
    }

    private JPanel getTopicNamePanel() {
        JPanel topicNamePanel = new JPanel();
        topicNamePanel.setLayout(new BoxLayout(topicNamePanel, BoxLayout.X_AXIS));
        formatTextField(aaa);
        formatTextField(bbb);
        formatTextField(ccc);
        formatSubmitButton();
        topicNamePanel.add(aaa);
        topicNamePanel.add(bbb);
        topicNamePanel.add(ccc);
        topicNamePanel.add(submitButton);
        return topicNamePanel;
    }

    private void formatTextField(JTextField field) {
        field.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {

            }

            @Override
            public void keyReleased(KeyEvent e) {

            }

            @Override
            public void keyTyped(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_PERIOD)
                    e.consume();
            }
        });

        field.setMinimumSize(new Dimension(50, 30));
        field.setPreferredSize(new Dimension(65, 30));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void formatSubmitButton() {
        submitButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
        submitButton.addActionListener(e -> {
            acceptTopicName();
        });
    }

    public void acceptTopicName() {
        String topicA = aaa.getText();
        String topicB = bbb.getText();
        String topicC = ccc.getText();
        if (topicA.isEmpty())
            return;
        if (topicB.isEmpty()) {
            topicB = null;
            topicC = null;
        }
        if (topicC != null && topicC.isEmpty())
            topicC = null;
        Topic topic = new Topic(topicA, topicB, topicC);

        ClientApp parentApp = parent.getParentFrame();
        IClientSideHandler clientSideHandler = parentApp.getClientSideHandler();
        Client thisClient = new Client(parentApp.getUsername());
        ClientTopicAdd clientTopicAdd = new ClientTopicAdd(topic, thisClient);
        try {
            clientTopicAdd.clientAction(clientSideHandler);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ClientGUILeftPanel getParentPanel() {
        return parent;
    }
}
