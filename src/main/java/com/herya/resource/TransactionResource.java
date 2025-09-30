package com.herya.resource;

import com.herya.entity.UserTransaction;
import com.herya.service.EventProducer;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {
    @Inject
    EventProducer eventProducer;

    @POST
    @Path("/generate-samples")
    public Response generateSampleEvents() {
        eventProducer.generateSampleEvents();
        return Response.ok("✅ Sample events generated").build();
    }

    @POST
    @Path("/send-event")
    public Response sendCustomEvent(
            @QueryParam("userId") String userId,
            @QueryParam("eventType") String eventType,
            @QueryParam("amount") Double amount,
            @QueryParam("item") String item) {

        eventProducer.sendCustomEvent(userId, eventType, amount, item);
        return Response.ok("✅ Custom event sent").build();
    }

    @GET
    public List<UserTransaction> getAllTransactions() {
        return UserTransaction.listAll();
    }

    @GET
    @Path("/user/{userId}")
    public List<UserTransaction> getTransactionsByUser(@PathParam("userId") String userId) {
        return UserTransaction.list("userId", userId);
    }

    @GET
    @Path("/stats")
    public Response getStatistics() {
        long totalTransactions = UserTransaction.count();
        long successfulTransactions = UserTransaction.count("status", "SUCCESS");
        long failedTransactions = UserTransaction.count("status", "FAILED");

        String stats = String.format(
                "📊 Statistics: Total: %d, Success: %d, Failed: %d",
                totalTransactions, successfulTransactions, failedTransactions
        );

        return Response.ok(stats).build();
    }
}
