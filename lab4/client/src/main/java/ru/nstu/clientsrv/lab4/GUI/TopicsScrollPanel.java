package ru.nstu.clientsrv.lab4.GUI;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public class TopicsScrollPanel extends JPanel {
    private final ClientGUILeftPanel parent;
    private final JScrollPane jScrollPane;
    private final JPanel topicsPanel;
    private final ArrayList<TopicCheckBox> topicButtons;

    public TopicsScrollPanel(ClientGUILeftPanel parent) {
        this.parent = parent;
        setLayout(new BorderLayout());

        topicsPanel = new JPanel();
        topicsPanel.setLayout(new BoxLayout(topicsPanel, BoxLayout.Y_AXIS));

        jScrollPane = new JScrollPane(topicsPanel);
        jScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        topicsPanel.setLayout(new BoxLayout(topicsPanel, BoxLayout.Y_AXIS));

        add(jScrollPane, BorderLayout.CENTER);
        topicButtons = new ArrayList<>();
    }

    public Set<Topic> getSelectedTopics() {
        Set<Topic> selectedTopics = new HashSet<>();
        for (TopicCheckBox topicButton : topicButtons) {
            if (topicButton.getJCheckBox().isSelected())
                selectedTopics.add(new Topic(topicButton.getTopic()));
        }
        return selectedTopics;
    }

    public Set<Topic> getShowingTopics() {
        Set<Topic> showingTopics = new HashSet<>();
        for (TopicCheckBox topicButton : topicButtons) {
            Topic topic = new Topic(topicButton.getTopic());
            if (!topicButton.getTopicButton().isSelected()) {
                for (TopicCheckBox topicButton1 : topicButtons) {
                    if (topicButton == topicButton1 || !topicButton1.getTopicButton().isSelected())
                        continue;
                    Topic topic1 = new Topic(topicButton1.getTopic());
                    if (topic1.isParentOf(topic)) {
                        showingTopics.add(topic);
                    }
                }
            } else {
                showingTopics.add(topic);
            }
        }
        return showingTopics;
    }

    protected void selectTopic(String topicName) {
        for (TopicCheckBox topicRadioButton : topicButtons) {
            if (topicRadioButton.getTopic().equals(topicName))
                topicRadioButton.getJCheckBox().setSelected(true);
        }
    }

    public void addTopic(TopicCheckBox topicRadioButton) {
        topicsPanel.add(topicRadioButton);
        topicButtons.add(topicRadioButton);
    }

    public ClientGUILeftPanel getParentPanel() {
        return parent;
    }

    public JPanel getTopicsPanel() {
        return topicsPanel;
    }

    public void disableLowerCheckBoxes(String topicName) {
        // if (topicName.equals("General")) {
        // for (var topicButton : topicButtons) {
        // if (topicButton.getTopic().equals("General"))
        // continue;
        // topicButton.getJCheckBox().setEnabled(false);
        // topicButton.getJCheckBox().setSelected(false);
        // }
        // } else {
        Topic targetTopic = new Topic(topicName);
        for (var topicButton : topicButtons) {
            String name = topicButton.getTopic();
            Topic topic = new Topic(name);
            if (targetTopic.isParentOf(topic)) {
                topicButton.getJCheckBox().setEnabled(false);
                topicButton.getJCheckBox().setSelected(false);
            }
        }
        // }
    }

    public void enableLowerCheckBoxes(String topicName) {
        // if (topicName.equals("General")) {
        // for (var topicButton : topicButtons) {
        // if (topicButton.getTopic().equals("General"))
        // continue;
        // topicButton.getJCheckBox().setEnabled(true);
        // }
        // } else {
        Topic targetTopic = new Topic(topicName);
        for (var topicButton : topicButtons) {
            String name = topicButton.getTopic();
            Topic topic = new Topic(name);
            if (targetTopic.isParentOf(topic)) {
                topicButton.getJCheckBox().setEnabled(true);
            }
        }
        // }
    }

    public void showTopics(Collection<Topic> topics) {
        topicsPanel.removeAll();
        for (Topic topic : topics) {
            TopicCheckBox topicRadioButton = new TopicCheckBox(topic.toString(), this);
            addTopic(topicRadioButton);
        }
        revalidate();
        repaint();
    }
}
