package org.example.model;

public class GitHubEvent {
    private String action;
    private String repo;
    private String type;
    private int commitCount;
    private String refType;

    public GitHubEvent() {}

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getRepo() {
        return repo;
    }

    public void setRepo(String repo) {
        this.repo = repo;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getCommitCount() {
        return commitCount;
    }

    public void setCommitCount(int commitCount) {
        this.commitCount = commitCount;
    }

    public String getRefType() {
        return refType;
    }

    public void setRefType(String refType) {
        this.refType = refType;
    }

    public String getDisplayMessage() {
        return switch (type) {
            case "PushEvent" ->
                    String.format("Pushed %d commit(s) to %s", commitCount, repo);
            case "CreateEvent" ->
                    String.format("Created a %s in %s", refType, repo);
            case "MemberEvent" ->
                    String.format("Member %s to %s", action, repo);
            default ->
                    String.format("%s in %s", type, repo);
        };
    }
}
