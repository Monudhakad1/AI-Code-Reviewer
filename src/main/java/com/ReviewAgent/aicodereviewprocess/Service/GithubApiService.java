package com.ReviewAgent.aicodereviewprocess.Service;

import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class GithubApiService {
    private final RestClient restClient;


    @Value("${github.token}")
    private String githubToken;

    public String fetchPrFiles(
            String repository,
            Integer prNumber
    ){

        String url=
                "https://api.github.com/repos/"
                        +repository
                        +"/pulls/"
                        +prNumber
                        +"/files";

        log.info("Fetching files for PR {}", prNumber);
        return restClient.get()

                .uri(url)

                .header(
                        "Authorization",
                        "Bearer " + githubToken
                )

                .retrieve()

                .body(String.class);
    }
}
