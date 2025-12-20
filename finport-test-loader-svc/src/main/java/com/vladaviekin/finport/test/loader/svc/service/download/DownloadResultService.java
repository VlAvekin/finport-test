package com.vladaviekin.finport.test.loader.svc.service.download;


import com.vladaviekin.finport.test.loader.svc.advice.ErrorDTOException;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadResultEntity;
import com.vladaviekin.finport.test.loader.svc.entity.UserSourceEntity;
import com.vladaviekin.finport.test.loader.svc.repo.DownloadResultRepo;
import com.vladaviekin.finport.test.loader.svc.service.local.MessageLocaleLanguage;
import com.vladaviekin.finport.test.loader.svc.service.source.UserSourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Service
@RequiredArgsConstructor
public class DownloadResultService {

    private final MessageLocaleLanguage messageLocaleLanguage;
    private final DownloadResultRepo downloadResultRepo;
    private final UserSourceService userSourceService;

    public DownloadResultEntity getDownloadResult(
            UUID uuid,
            String username) throws ErrorDTOException {
        final DownloadResultEntity downloadResultEntity = downloadResultRepo.findByEvent_Uuid(uuid)
                .orElseThrow(() ->
                        new ErrorDTOException(messageLocaleLanguage.massage("error.download.result.not.found"))
                );

        if (!downloadResultEntity.getEvent().getUsername().equals(username)) {
            throw new ErrorDTOException(messageLocaleLanguage.massage("error.download.result.user.not.correct"));
        }

        final List<UserSourceEntity> all = userSourceService.findAll();
        downloadResultEntity.setUserSource(all);

        return downloadResultEntity;
    }
}
