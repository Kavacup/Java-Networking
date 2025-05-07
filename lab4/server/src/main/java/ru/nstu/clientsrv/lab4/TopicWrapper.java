package ru.nstu.clientsrv.lab4;

import ru.nstu.clientsrv.lab4.messages.entities.Topic;
import spark.Request;
import spark.Response;

public class TopicWrapper {
    private boolean isValid = false;
    private Topic topic;

    public TopicWrapper(Request request, Response response, String name) {
        String topicName = request.raw().getParameter(name);
        if (topicName == null) {
            ServerSideHandler.generateHTTPError(response, 400, "No parameter provided for " + name);
            return;
        }
        topic = new Topic(topicName);
        isValid = true;
    }

    public Topic get() {
        return topic;
    }

    public boolean isValid() {
        return isValid;
    }
}