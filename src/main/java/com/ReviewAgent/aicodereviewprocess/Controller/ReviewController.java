package com.ReviewAgent.aicodereviewprocess.Controller;

import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewDto;
import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewRequestDto;
import com.ReviewAgent.aicodereviewprocess.Service.ReviewService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @PostMapping("/process")
    public ReviewDto processReview(@RequestBody ReviewRequestDto request) {
        return reviewService.processReview(request);
    }
}
