package com.ReviewAgent.aicodereviewprocess.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class GithubCommentService {
    private final RestClient  restClient;

    @Value("${github.token}")
    private String githubToken;
    public void comment(String repository,Integer prNUmber,String feedback){
        String url=
                "https://api.github.com/repos/"+repository+"/issues/"+prNUmber+"/comments";
        Map<String,String > body=Map.of(
                "body",feedback
        );
        ResponseEntity<Void> response=restClient.post()
                .uri(url)
                .header("Authorization","Bearer "+githubToken)
                .header("Accept","application/vnd.github+json")
                .body(body)
                .retrieve()
                .toBodilessEntity();

        log.info("Comment posted successfully");
        System.out.println(response.getStatusCode());

    }
}
