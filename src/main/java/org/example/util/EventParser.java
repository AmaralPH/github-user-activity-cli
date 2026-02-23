package org.example.util;

import org.example.model.GitHubEvent;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class EventParser {
    public List<GitHubEvent> jsonEventParser(String responseBody) {
        JSONArray events = new JSONArray(responseBody);
        List<GitHubEvent> filteredEvents = new ArrayList<>();

        for (int i = 0; i < events.length(); i++) {
            JSONObject json = events.getJSONObject(i);
            filteredEvents.add(eventFromJson(json));
        }
        return filteredEvents;
    }

    private GitHubEvent eventFromJson(JSONObject json) {
        GitHubEvent event = new GitHubEvent();
        event.setType(json.getString("type"));
        event.setRepo(json.getJSONObject("repo").getString("name"));

        JSONObject payload = json.getJSONObject("payload");

        if (event.getType().equals("PushEvent")) {
            int commits = payload.has("commits") ? payload.getJSONArray("commits").length() : 1;
            event.setCommitCount(commits);
        } else if (event.getType().equals("CreateEvent")) {
            event.setRefType(payload.optString("ref_type", "repository"));
        } else if (event.getType().equals("MemberEvent")) {
            event.setAction(payload.optString("action", "added"));
        }

        return event;
    }
}
