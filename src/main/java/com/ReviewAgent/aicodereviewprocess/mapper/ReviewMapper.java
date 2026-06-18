package com.ReviewAgent.aicodereviewprocess.mapper;

import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewDto;
import com.ReviewAgent.aicodereviewprocess.domain.Entity.ReviewEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    ReviewDto toDto(ReviewEntity entity);
    ReviewEntity toEntity(ReviewDto dto);
}
