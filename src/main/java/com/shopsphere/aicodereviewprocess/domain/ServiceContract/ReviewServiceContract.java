package com.shopsphere.aicodereviewprocess.domain.ServiceContract;

import com.shopsphere.aicodereviewprocess.domain.DTO.ReviewDto;
import com.shopsphere.aicodereviewprocess.domain.DTO.ReviewRequestDto;

public interface ReviewServiceContract{
    ReviewDto processReview(ReviewRequestDto request);
}
