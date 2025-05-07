package ru.nstu.clientsrv.lab4.GUI;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.Enumeration;

import javax.swing.AbstractButton;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class TopicsScrollPanel extends JPanel {
    private final ClientGUILeftPanel parent;
    private final JScrollPane jScrollPane;
    private final JPanel topicsPanel;
    private final ButtonGroup buttonGroup;
    private final ArrayList<TopicRadioButton> topicRadioButtons;

    public TopicsScrollPanel(ClientGUILeftPanel parent) {
        this.parent = parent;
        setLayout(new BorderLayout());

        topicsPanel = new JPanel();
        topicsPanel.setLayout(new BoxLayout(topicsPanel, BoxLayout.Y_AXIS));

        jScrollPane = new JScrollPane(topicsPanel);
        jScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        topicsPanel.setLayout(new BoxLayout(topicsPanel, BoxLayout.Y_AXIS));
        buttonGroup = new ButtonGroup();

        add(jScrollPane, BorderLayout.CENTER);
        topicRadioButtons = new ArrayList<>();
    }

    public String getSelectedTopic() {
        String selectedTopic = null;
        int index = 0;
        for (Enumeration<AbstractButton> buttons = buttonGroup.getElements(); selectedTopic == null
                && buttons.hasMoreElements(); index++) {
            AbstractButton button = buttons.nextElement();
            if (button.isSelected())
                selectedTopic = topicRadioButtons.get(index).getTopic();
        }
        return selectedTopic;
    }

    protected void setSelectedTopic(String topic) {
        for (TopicRadioButton topicRadioButton : topicRadioButtons) {
            if (topicRadioButton.getTopic().equals(topic))
                topicRadioButton.getJRadioButton().setSelected(true);
        }
    }

    public void addTopic(TopicRadioButton topicRadioButton) {
        topicsPanel.add(topicRadioButton);
        buttonGroup.add(topicRadioButton.getJRadioButton());
        topicRadioButtons.add(topicRadioButton);
    }

    public ButtonGroup getButtonGroup() {
        return buttonGroup;
    }

    public ClientGUILeftPanel getParentPanel() {
        return parent;
    }

    public JPanel getTopicsPanel() {
        return topicsPanel;
    }
}
