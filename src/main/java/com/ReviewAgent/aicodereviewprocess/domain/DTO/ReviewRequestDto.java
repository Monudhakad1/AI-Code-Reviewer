package com.ReviewAgent.aicodereviewprocess.domain.DTO;

import lombok.Builder;


public record ReviewRequestDto(

        String code,
        String language,
        String repository,
        Integer prNumber
) {
}
