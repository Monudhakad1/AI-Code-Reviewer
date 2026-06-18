package com.ReviewAgent.aicodereviewprocess;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class AiCodeReviewProcessApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiCodeReviewProcessApplication.class, args);
    }

}
