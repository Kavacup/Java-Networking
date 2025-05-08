package ru.nstu.clientsrv.lab4.messages.interfaces.client;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ru.nstu.clientsrv.lab4.messages.entities.JEmpty;
import ru.nstu.clientsrv.lab4.messages.entities.ObjectWrapper;

public interface IClientRestAPI {
    @GET("/topics/get/")
    Call<ObjectWrapper> getTopics(@Header("SessionToken") String token);

    @GET("/topics/add/")
    Call<JEmpty> newTopic(@Header("SessionToken") String token, @Query("topic") String topic);

    @POST("/messages/get/")
    Call<ObjectWrapper> getMessagesOfTopic(@Header("SessionToken") String token, @Query("topic") String topic);

    @POST("/messages/add/")
    Call<JEmpty> newMessage(@Header("SessionToken") String token, @Body ObjectWrapper msg);

    @POST("/disconnect/")
    Call<JEmpty> disconnect(@Header("SessionToken") String token);
}