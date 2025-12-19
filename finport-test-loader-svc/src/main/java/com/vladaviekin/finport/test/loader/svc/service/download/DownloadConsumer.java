package com.vladaviekin.finport.test.loader.svc.service.download;


import com.vladaviekin.finport.test.loader.svc.dto.download.DownloadMessage;
import com.vladaviekin.finport.test.loader.svc.dto.download.Status;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadEventEntity;
import com.vladaviekin.finport.test.loader.svc.repo.DownloadEventRepo;
import com.vladaviekin.finport.test.loader.svc.service.loader.ExternalLoaderService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Component
@RequiredArgsConstructor
public class DownloadConsumer {

    private final ExternalLoaderService loader;
    private final DownloadEventRepo downloadEventRepo;

    @KafkaListener(topics = "download-request",groupId = "group_id")
    public void consume(DownloadMessage msg) {

        DownloadEventEntity event = downloadEventRepo.findById(msg.id())
                .orElse(null);

        if(event == null) return;

        event.setUpdatedAt(LocalDateTime.now());
        event.setStatus(Status.PROCESSING);
        event = downloadEventRepo.save(event);

        try {
            event.setUpdatedAt(LocalDateTime.now());
            event.setStatus(Status.SUCCESS);
            loader.load(event);
        } catch (Exception e) {
            event.setUpdatedAt(LocalDateTime.now());
            event.setStatus(Status.FAILED);
            downloadEventRepo.save(event);
        }
    }

}
