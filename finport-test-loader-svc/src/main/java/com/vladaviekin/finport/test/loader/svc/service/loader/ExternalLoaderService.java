package com.vladaviekin.finport.test.loader.svc.service.loader;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadEventEntity;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadResultEntity;
import com.vladaviekin.finport.test.loader.svc.entity.UserSourceEntity;
import com.vladaviekin.finport.test.loader.svc.repo.DownloadResultRepo;
import com.vladaviekin.finport.test.loader.svc.repo.SourceRepo;
import com.vladaviekin.finport.test.loader.svc.repo.UserSourceRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Service
@RequiredArgsConstructor
public class ExternalLoaderService {

    private final WebClient webClient;
    private final DownloadResultRepo downloadResultRepo;
    private final UserSourceRepo userSourceRepo;
    private final ObjectMapper objectMapper;

    @Transactional
    @SneakyThrows
    public void load(DownloadEventEntity event) {

        final String url = event.getSource().getUrl();

        final String response = webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        final DownloadResultEntity result = new DownloadResultEntity();
        result.setEvent(event);
        result.setCreatedAt(LocalDateTime.now());

        List<UserSourceEntity> userSource = objectMapper
                .readValue(response, new TypeReference<List<UserSourceEntity>>() {});

        userSource = userSourceRepo.saveAll(userSource);

        result.setUserSource(userSource);

        downloadResultRepo.save(result);
    }

}
