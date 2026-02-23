package org.example.service;

import org.example.model.GitHubEvent;
import org.example.util.EventParser;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class GitHubClient {
    EventParser eventParser = new EventParser();

    public void fetchUserActivity(String username) {
        HttpClient httpClient = HttpClient.newHttpClient();
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://api.github.com/users/" + username +"/events"))
                .header("accept", "application/json")
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            List<GitHubEvent> events = eventParser.jsonEventParser(response.body());
            for (GitHubEvent event : events) {
                System.out.println(event.getDisplayMessage());
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
