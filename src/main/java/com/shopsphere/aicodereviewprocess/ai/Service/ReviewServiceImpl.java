package com.shopsphere.aicodereviewprocess.ai.Service;

import com.shopsphere.aicodereviewprocess.domain.DTO.ReviewDto;
import com.shopsphere.aicodereviewprocess.domain.DTO.ReviewRequestDto;
import com.shopsphere.aicodereviewprocess.domain.ServiceContract.ReviewServiceContract;
import com.shopsphere.aicodereviewprocess.infra.mapper.ReviewMapper;
import com.shopsphere.aicodereviewprocess.persistence.Entity.ReviewEntity;
import com.shopsphere.aicodereviewprocess.persistence.Repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ReviewServiceImpl implements ReviewServiceContract {

    private final ChatClient chatClient;
    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;
    public ReviewServiceImpl(ChatClient.Builder chatClient, ReviewRepository reviewRepository, ReviewMapper reviewMapper) {
        this.chatClient = chatClient.defaultSystem("You are a senior Java Architect.Review the code for bugs , LLD issues , and best practices.Provide concise feedback").build();
        this.reviewRepository = reviewRepository;
        this.reviewMapper = reviewMapper;
    }

    @Override
    @Transactional
    public ReviewDto processReview(ReviewRequestDto request) {
        String feedback= chatClient.prompt()
                .user("Review this code: " + request.code() + " in " + request.language())
                .call()
                .content();
        ReviewEntity entity=new ReviewEntity();
        entity.setCodeSnippet(request.code());
        entity.setAiFeedback(feedback);
        entity.setLanguage(request.language());
        entity.setCreatedAt(LocalDateTime.now());
        ReviewEntity savedEntity=reviewRepository.save(entity);


        return reviewMapper.toDto(savedEntity);
    }
}
