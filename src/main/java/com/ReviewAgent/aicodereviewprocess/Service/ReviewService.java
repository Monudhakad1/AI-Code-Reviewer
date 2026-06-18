package com.ReviewAgent.aicodereviewprocess.Service;

import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewDto;
import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewRequestDto;

public interface ReviewService {
    ReviewDto processReview(ReviewRequestDto request);
}
