package ru.nstu.clientsrv.lab4;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import ru.nstu.clientsrv.lab4.messages.entities.ObjectWrapper;
import spark.Request;
import spark.Response;

public class WrapperDeserializer {
    private ObjectWrapper object;
    private boolean isValid;

    public WrapperDeserializer(Request request, Response response) {
        try {
            Gson gson = new Gson();
            object = gson.fromJson(request.body(), ObjectWrapper.class);
            isValid = object != null;
        } catch (JsonSyntaxException ee) {
            ServerSideHandler.generateHTTPError(response, 400,
                    "Wrong json format for " + ObjectWrapper.class.getSimpleName());
        }
    }

    public boolean isValid() {
        return isValid;
    }

    public ObjectWrapper get() {
        return object;
    }
}