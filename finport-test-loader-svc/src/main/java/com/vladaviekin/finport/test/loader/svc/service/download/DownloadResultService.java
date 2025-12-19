package com.vladaviekin.finport.test.loader.svc.service.download;


import com.vladaviekin.finport.test.loader.svc.advice.ErrorDTOException;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadResultEntity;
import com.vladaviekin.finport.test.loader.svc.repo.DownloadResultRepo;
import com.vladaviekin.finport.test.loader.svc.service.local.MessageLocaleLanguage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Service
@RequiredArgsConstructor
public class DownloadResultService {

    private final MessageLocaleLanguage messageLocaleLanguage;
    private final DownloadResultRepo downloadResultRepo;

    public DownloadResultEntity getDownloadResult(Long id) throws ErrorDTOException {
        return downloadResultRepo.findById(id)
                .orElseThrow(() ->
                        new ErrorDTOException(messageLocaleLanguage.massage("error.download.result.not.found"))
                );
    }
}
