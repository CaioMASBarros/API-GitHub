package com.example.demo.controller;

import com.example.demo.client.GitHubClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class GitHubController {

    private GitHubClient gitHubClient;

    public GitHubController(GitHubClient gitHubClient) {
        this.gitHubClient = gitHubClient;
    }

    @GetMapping("/repos")
    public ResponseEntity<List<RepositoryResponse>> listRepos(@RequestHeader("token") String token){

        var repos = gitHubClient.listRepos(
                "Bearer " + token, //pois é assim na
                null,
                "public"
        );

        return ResponseEntity.ok(repos);
    }
}
