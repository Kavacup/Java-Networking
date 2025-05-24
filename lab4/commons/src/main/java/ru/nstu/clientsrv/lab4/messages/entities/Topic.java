package ru.nstu.clientsrv.lab4.messages.entities;

import java.io.Serializable;
import java.util.Objects;

public class Topic implements Serializable, Comparable<Topic> {
    private short level;
    private final String level1;
    private final String level2;
    private final String level3;

    public Topic(String level1, String level2, String level3) {
        this.level1 = level1;
        this.level2 = level2;
        this.level3 = level3;
        level = 0;
        if (level1 != null)
            level += 1;
        if (level2 != null)
            level += 1;
        if (level3 != null)
            level += 1;
    }

    public Topic(String topic) {
        String[] levels = topic.split("[.]");
        if (levels.length > 0)
            level1 = levels[0];
        else
            level1 = null;
        if (levels.length > 1)
            level2 = levels[1];
        else
            level2 = null;
        if (levels.length > 2)
            level3 = levels[2];
        else
            level3 = null;
        level = 0;
        if (level1 != null)
            level += 1;
        if (level2 != null)
            level += 1;
        if (level3 != null)
            level += 1;
    }

    public String getLevelN(short level) {
        String topicString = new String();
        if (level >= 1)
            topicString += level1;
        if (level >= 2)
            topicString += "." + level2;
        if (level == 3)
            topicString += "." + level3;
        return topicString;
    }

    @Override
    public String toString() {
        return getLevelN(level);
    }

    @Override
    public boolean equals(Object obj) {
        if (getClass() != obj.getClass())
            return false;
        Topic topic = (Topic) obj;
        return Objects.equals(level1, topic.level1) &&
                Objects.equals(level2, topic.level2) &&
                Objects.equals(level3, topic.level3);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, level1, level2, level3);
    }

    @Override
    public int compareTo(Topic arg0) {
        return toString().compareTo(arg0.toString());
    }

    public short getLevel() {
        return level;
    }

    public boolean isParentOf(Topic topic) {
        return topic.getLevel() > level && topic.getLevelN(level).equals(getLevelN(level));
    }

    public boolean isChildOf(Topic topic) {
        return topic.getLevel() < level && topic.getLevelN(level).equals(getLevelN(level));
    }
}
