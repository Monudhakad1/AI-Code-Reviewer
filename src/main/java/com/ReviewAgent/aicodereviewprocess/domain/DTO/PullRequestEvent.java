package com.ReviewAgent.aicodereviewprocess.domain.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PullRequestEvent {

    private String action;
    private String repository;
    private Integer prNumber;
    private String sha;
}