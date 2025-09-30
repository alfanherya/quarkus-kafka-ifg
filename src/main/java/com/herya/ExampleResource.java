package com.herya;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@Path("/kafka")
public class ExampleResource {

    @Inject
    @Channel("my-producer")
    Emitter<String> emitter;

    @Incoming("my-consumer")
    public void consume(String message) {
        System.out.println("✅ KAFKA CONSUMER: " + message);
    }

    @GET
    @Path("/test")
    @Produces(MediaType.TEXT_PLAIN)
    public String testKafka() {
        String message = "Hello Kafka from Quarkus Docker!";
        emitter.send(message);
        return "Message sent: " + message;
    }

    @GET
    @Path("/send/{msg}")
    @Produces(MediaType.TEXT_PLAIN)
    public String sendMessage(String msg) {
        emitter.send(msg);
        return "Sent: " + msg;
    }
}
