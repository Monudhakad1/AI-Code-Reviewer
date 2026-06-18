package com.ReviewAgent.aicodereviewprocess.Kafka;

import com.ReviewAgent.aicodereviewprocess.domain.DTO.PullRequestEvent;
import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewRequestDto;
import com.ReviewAgent.aicodereviewprocess.Service.ReviewService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ReviewConsumer {

    private final ReviewService reviewService;
    public ReviewConsumer(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @KafkaListener(topics = "code-review-requests", groupId = "review-group")
    public void  consume(ReviewRequestDto request){
        try {
            System.out.println("Received review request for language: " + request.language());
            reviewService.processReview(request);
        } catch (Exception e) {
            throw new RuntimeException("Review processing failed :", e);
        }
    }

}
