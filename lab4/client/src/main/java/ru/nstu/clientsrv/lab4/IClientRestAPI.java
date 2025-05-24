package ru.nstu.clientsrv.lab4;

import java.util.List;
import java.util.Map;
import java.util.Set;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import ru.nstu.clientsrv.lab4.messages.entities.ClientMessage;
import ru.nstu.clientsrv.lab4.messages.entities.Topic;

public interface IClientRestAPI {
    @POST("/login")
    Call<String> connect(@Header("SessionToken") String token); // previous token if provided

    @POST("/logout")
    Call<Object> disconnect(@Header("SessionToken") String token); // current token if got

    @GET("/topics")
    Call<Set<Topic>> getTopics(@Header("SessionToken") String token);

    @POST("/topics/add")
    Call<Object> newTopic(@Header("SessionToken") String token, @Body Topic topic);

    @POST("/topics/subscribe")
    Call<Object> subscribe(@Header("SessionToken") String token, @Body Topic topic);

    @POST("/topics/unsubscribe")
    Call<Object> unsubscribe(@Header("SessionToken") String token, @Body Topic topic);

    @GET("/messages")
    Call<Map<String, List<ClientMessage>>> getMessages(@Header("SessionToken") String token); // map key is Topic, but
                                                                                              // JSON doesn't support
                                                                                              // non-string keys

    @POST("/messages/add")
    Call<Object> newMessage(@Header("SessionToken") String token, @Body ClientMessage msg);
}