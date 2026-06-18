package com.ReviewAgent.aicodereviewprocess.Service.IMPL;

import com.ReviewAgent.aicodereviewprocess.Service.GithubCommentService;
import com.ReviewAgent.aicodereviewprocess.Service.ReviewService;
import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewDto;
import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewRequestDto;
import com.ReviewAgent.aicodereviewprocess.mapper.ReviewMapper;
import com.ReviewAgent.aicodereviewprocess.domain.Entity.ReviewEntity;
import com.ReviewAgent.aicodereviewprocess.Repository.ReviewRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ChatClient chatClient;
    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;
    private final GithubCommentService githubCommentService;

    public ReviewServiceImpl(ChatClient.Builder chatClient, ReviewRepository reviewRepository, ReviewMapper reviewMapper, GithubCommentService githubCommentService) {
        this.chatClient = chatClient
                .defaultSystem("""
                        Review pull request changes.
                        Each section starts with FILE:.
                        Review only:
                        - bugs
                        - security issues
                        - performance issues
                        - design issues
                        Mention file names.
                        Ignore formatting.
                        Maximum 5 bullet points.
                        Keep the response concise.
                        """)
                .build();
        this.reviewRepository = reviewRepository;
        this.reviewMapper = reviewMapper;
        this.githubCommentService = githubCommentService;
    }

    @Override
    @Transactional
    public ReviewDto processReview(ReviewRequestDto request) {
        String optimizedCode = optimizeCode(request.code());
        if (optimizedCode.length() > 4500) {
            optimizedCode = optimizedCode.substring(0, 5000);
        }
        String feedback = chatClient.prompt()
                .user(optimizedCode)
                .call()
                .content();


        ReviewEntity entity = new ReviewEntity();
        entity.setCodeSnippet(request.code());
        entity.setAiFeedback(feedback);
        entity.setLanguage(request.language());
        entity.setCreatedAt(LocalDateTime.now());
        ReviewEntity savedEntity = reviewRepository.save(entity);

        githubCommentService.comment(request.repository(), request.prNumber(), entity.getAiFeedback());
        System.out.println("Feedback sent to GitHub for PR #" + request.prNumber() + " in repository " + request.repository() + feedback);
        return reviewMapper.toDto(savedEntity);
    }

    private String optimizeCode(String code) {

        return code

                .replaceAll("@@.*\\n", "")

                .replaceAll("^\\+\\+\\+.*$", "")

                .replaceAll("^---.*$", "")

                .replaceAll("^diff.*$", "")

                .replaceAll("^index.*$", "")

                .trim();
    }
}
