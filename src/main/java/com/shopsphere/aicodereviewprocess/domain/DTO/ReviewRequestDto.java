package com.shopsphere.aicodereviewprocess.domain.DTO;

import lombok.Builder;


public record ReviewRequestDto(
        String code,
        String language
) {
}
