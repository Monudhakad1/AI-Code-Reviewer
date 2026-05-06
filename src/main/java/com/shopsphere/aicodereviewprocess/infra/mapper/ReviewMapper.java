package com.shopsphere.aicodereviewprocess.infra.mapper;

import com.shopsphere.aicodereviewprocess.domain.DTO.ReviewDto;
import com.shopsphere.aicodereviewprocess.persistence.Entity.ReviewEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    ReviewDto toDto(ReviewEntity entity);
    ReviewEntity toEntity(ReviewDto dto);
}
