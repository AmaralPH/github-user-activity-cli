package org.example;

import org.example.model.GitHubEvent;
import org.example.service.GitHubClient;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GitHubClient gitHubClient = new GitHubClient();

        while(true) {
            System.out.print("github-activity > ");
            String username = scanner.nextLine();
            gitHubClient.fetchUserActivity(username);
            //List<GitHubEvent> activity = gitHubClient.fetchUserActivity(username);

            //activity.forEach(ac -> System.out.println(ac));
        }
    }
}