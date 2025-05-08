package ru.nstu.clientsrv.lab4.messages.entities;

import com.google.gson.Gson;

public class ObjectWrapper {
    private String className;
    private String jsonObject;

    public ObjectWrapper(String className, String jsonObject) {
        this.className = className;
        this.jsonObject = jsonObject;
    }

    public ObjectWrapper(Object obj) {
        put(obj);
    }

    private void put(Object obj) {
        className = obj.getClass().getName();
        jsonObject = new Gson().toJson(obj);
    }

    public Object get() throws Exception {
        Class cc = Class.forName(className);
        if (cc == null)
            throw new Exception("Unknown class " + className);
        Object ent = new Gson().fromJson(jsonObject, cc);
        return ent;
    }
}