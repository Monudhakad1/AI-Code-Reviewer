package com.ReviewAgent.aicodereviewprocess.domain.DTO;

import java.time.LocalDateTime;

public record ReviewDto(
        Long id ,
        String codeSnippet,
        String aiFeedback,
        String language,
        LocalDateTime createdAt
) { }
