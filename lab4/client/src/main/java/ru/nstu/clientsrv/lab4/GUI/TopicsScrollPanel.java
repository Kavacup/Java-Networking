package ru.nstu.clientsrv.lab4.GUI;

import java.awt.BorderLayout;
import java.util.ArrayList;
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

    public Set<String> getSelectedTopics() {
        Set<String> selectedTopics = new HashSet<>();
        for (TopicCheckBox topicButton : topicButtons) {
            if (topicButton.getJCheckBox().isSelected())
                selectedTopics.add(topicButton.getTopic());
        }
        return selectedTopics;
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
        Topic targetTopic = new Topic(topicName);
        for (var topicButton : topicButtons) {
            String name = topicButton.getTopic();
            Topic topic = new Topic(name);
            short level = targetTopic.getLevel();
            if (topic.getLevel() > level
                    && topic.getLevelN(level).equals(targetTopic.getLevelN(level))) {
                topicButton.getJCheckBox().setEnabled(false);
                topicButton.getJCheckBox().setSelected(false);
            }
        }
    }

    public void enableLowerCheckBoxes(String topicName) {
        Topic targetTopic = new Topic(topicName);
        for (var topicButton : topicButtons) {
            String name = topicButton.getTopic();
            Topic topic = new Topic(name);
            short level = targetTopic.getLevel();
            if (topic.getLevel() > level
                    && topic.getLevelN(level).equals(targetTopic.getLevelN(level))) {
                topicButton.getJCheckBox().setEnabled(true);
            }
        }
    }
}
