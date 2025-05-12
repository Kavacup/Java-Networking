package ru.nstu.clientsrv.lab4;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ru.nstu.clientsrv.lab4.messages.entities.ObjectWrapper;

public interface IClientRestAPI {
    @POST("/connect/")
    Call<ObjectWrapper> connect(@Header("SessionToken") String token); // previous token if provided

    @POST("/disconnect/")
    Call<Object> disconnect(@Header("SessionToken") String token); // current token if got

    @GET("/topics/sub/")
    Call<Object> subscribe(@Header("SessionToken") String token, @Query("topic") String topic);

    @GET("/topics/unsub/")
    Call<Object> unsubscribe(@Header("SessionToken") String token, @Query("topic") String topic);

    @GET("/topics/get/")
    Call<ObjectWrapper> getTopics(@Header("SessionToken") String token);

    @GET("/topics/add/")
    Call<Object> newTopic(@Header("SessionToken") String token, @Query("topic") String topic);

    @POST("/messages/get/")
    Call<ObjectWrapper> getMessages(@Header("SessionToken") String token); // map Topic -> Collection<ClientMessage>

    @POST("/messages/send/")
    Call<Object> newMessage(@Header("SessionToken") String token, @Body ObjectWrapper msg);

}