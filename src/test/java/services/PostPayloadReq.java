package services;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import jdk.jfr.ContentType;
import utils.WebClientFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.LinkedHashMap;
import java.util.Map;

public class PostPayloadReq {
    private String URL;

    protected PostPayloadReq(String URL) {
        this.URL = URL;
    }

    protected HttpResponse<String> createObject(PayloadBuilder pldBuilder) {
        HttpClient client = WebClientFactory.create();

        JsonObject requestBodyObject = getJsonObject(pldBuilder);
        GsonBuilder requestBody = new GsonBuilder().setPrettyPrinting();


        System.out.println(requestBody.create().toString());
        HttpRequest request = HttpRequest
                .newBuilder(URI.create(URL))
                .setHeader("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody.create().toString()))
                .build();

        HttpResponse<String> response;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    private JsonObject getJsonObject(PayloadBuilder pldBuilder) {
        Map<String, Object> body = new LinkedHashMap<>();

        body.put("id", pldBuilder.id);
        body.put("record_name", pldBuilder.recordName);
        body.put("location", pldBuilder.location);
        body.put("songs", pldBuilder.songs);
        body.put("country", pldBuilder.country);
        body.put("regions", pldBuilder.regions);

        JsonObject payload = new Gson().toJsonTree(body).getAsJsonObject();
        return payload.getAsJsonObject();
    }
}
