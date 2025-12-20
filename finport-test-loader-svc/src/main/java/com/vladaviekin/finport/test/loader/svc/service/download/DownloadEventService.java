package com.vladaviekin.finport.test.loader.svc.service.download;


import com.vladaviekin.finport.test.loader.svc.advice.ErrorDTOException;
import com.vladaviekin.finport.test.loader.svc.dto.download.DownloadMessage;
import com.vladaviekin.finport.test.loader.svc.dto.download.RequestDownload;
import com.vladaviekin.finport.test.loader.svc.dto.download.ResponseDownloadId;
import com.vladaviekin.finport.test.loader.svc.dto.download.Status;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadEventEntity;
import com.vladaviekin.finport.test.loader.svc.entity.SourceEntity;
import com.vladaviekin.finport.test.loader.svc.repo.DownloadEventRepo;
import com.vladaviekin.finport.test.loader.svc.service.local.MessageLocaleLanguage;
import com.vladaviekin.finport.test.loader.svc.service.source.SourceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Service
@RequiredArgsConstructor
public class DownloadEventService {

    private final MessageLocaleLanguage messageLocaleLanguage;
    private final SourceService sourceService;
    private final DownloadEventRepo downloadEventRepo;
    private final DownloadProducer producer;

    public DownloadEventEntity getDownloadEvent(
            UUID uuid,
            String username)
            throws ErrorDTOException {
        final DownloadEventEntity downloadEventEntity = downloadEventRepo.findByUuid(uuid)
                .orElseThrow(() ->
                        new ErrorDTOException(messageLocaleLanguage.massage("error.download.event.not.found"))
                );

        if (!downloadEventEntity.getUsername().equals(username)) {
            throw new ErrorDTOException(messageLocaleLanguage.massage("error.download.event.user.not.correct"));
        }

        return downloadEventEntity;
    }

    public ResponseDownloadId download(
            RequestDownload requestDownload,
            String username)
            throws ErrorDTOException {

        final UUID uuid = UUID.randomUUID();

        final SourceEntity sourceEntity = sourceService.getByName(requestDownload.getSource());

        final DownloadEventEntity event = new DownloadEventEntity();
        event.setUuid(uuid);
        event.setUsername(username);
        event.setSource(sourceEntity);
        event.setStatus(Status.NEW);
        event.setCreatedAt(LocalDateTime.now());

        downloadEventRepo.save(event);

        producer.send(new DownloadMessage(uuid));

        return ResponseDownloadId.builder()
                .id(uuid)
                .build();
    }

}
