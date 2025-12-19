package com.vladaviekin.finport.test.loader.svc.service.download;


import com.vladaviekin.finport.test.loader.svc.advice.ErrorDTOException;
import com.vladaviekin.finport.test.loader.svc.dto.download.RequestDownload;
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

    public DownloadEventEntity getDownloadEvent(Long id) throws ErrorDTOException {
        return downloadEventRepo.findById(id)
                .orElseThrow(() ->
                        new ErrorDTOException(messageLocaleLanguage.massage("error.download.event.not.found"))
                );
    }

    public DownloadEventEntity download(@Valid RequestDownload requestDownload) throws ErrorDTOException {

        final SourceEntity sourceEntity = sourceService.geByName(requestDownload.getSource());

        final DownloadEventEntity event = new DownloadEventEntity();
        event.setSource(sourceEntity);
        event.setStatus(Status.NEW);
        event.setCreatedAt(LocalDateTime.now());

        final DownloadEventEntity save = downloadEventRepo.save(event);

        producer.send(save.getId());

        return save;
    }

}
