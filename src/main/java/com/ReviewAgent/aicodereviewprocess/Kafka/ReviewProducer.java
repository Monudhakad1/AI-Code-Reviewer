package com.ReviewAgent.aicodereviewprocess.Kafka;

import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ReviewProducer {

    private final KafkaTemplate<String, ReviewRequestDto> kafkaTemplate;

    public void send(ReviewRequestDto dto) {
        kafkaTemplate.send("code-review-requests", dto);
    }
}
