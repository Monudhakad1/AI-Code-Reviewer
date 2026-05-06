package com.shopsphere.aicodereviewprocess.api.Controller;

import com.shopsphere.aicodereviewprocess.domain.DTO.ReviewDto;
import com.shopsphere.aicodereviewprocess.domain.DTO.ReviewRequestDto;
import com.shopsphere.aicodereviewprocess.domain.ServiceContract.ReviewServiceContract;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {

    private final ReviewServiceContract reviewService;
    public ReviewController(ReviewServiceContract reviewService) {
        this.reviewService = reviewService;
    }
    @PostMapping("/process")
    public ReviewDto processReview(@RequestBody ReviewRequestDto request) {
        return reviewService.processReview(request);
    }
}
