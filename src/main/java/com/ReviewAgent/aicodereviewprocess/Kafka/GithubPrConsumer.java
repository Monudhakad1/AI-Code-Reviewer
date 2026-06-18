package com.ReviewAgent.aicodereviewprocess.Kafka;
import com.ReviewAgent.aicodereviewprocess.Service.GithubApiService;
import com.ReviewAgent.aicodereviewprocess.domain.DTO.PullRequestEvent;
import com.ReviewAgent.aicodereviewprocess.domain.DTO.ReviewRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@RequiredArgsConstructor
@Component
@Slf4j
public class GithubPrConsumer {

    private final GithubApiService githubApiService;
    private final ReviewProducer reviewProducer;

    @KafkaListener(
            topics = "github-pr-events",
            groupId = "github-review-group"
    )
    public void consume(PullRequestEvent event) {

        try {

            if (!"opened".equals(event.getAction())
                    && !"synchronize".equals(event.getAction())) {

                return;
            }

            String files =
                    githubApiService.fetchPrFiles(

                            event.getRepository(),

                            event.getPrNumber()

                    );

            ObjectMapper mapper = new ObjectMapper();

            JsonNode root = mapper.readTree(files);

            StringBuilder allPatches = new StringBuilder();

            int maxFiles = 3;

            int fileCount = 0;

            for (JsonNode file : root) {

                if (fileCount >= maxFiles) {

                    break;
                }

                if (!file.has("patch")) {

                    continue;
                }

                String fileName = file.get("filename").asText();

                String patch = file.get("patch").asText();

                if (patch.length() > 1500) {

                    patch = patch.substring(0, 1500);
                }

                allPatches

                        .append("FILE: ")

                        .append(fileName)

                        .append("\n")

                        .append(patch)

                        .append("\n\n");

                fileCount++;

                if (allPatches.length() > 4000) {

                    break;
                }
            }

            if (allPatches.isEmpty()) {

                return;
            }

            ReviewRequestDto dto =

                    new ReviewRequestDto(

                            allPatches.toString(),

                            "java",

                            event.getRepository(),

                            event.getPrNumber()

                    );

            reviewProducer.send(dto);

        } catch (Exception e) {

            log.info("Received PR #{}", event.getPrNumber());

            log.info("Review request sent");

            log.error("PR processing failed", e);
        }
    }
}
