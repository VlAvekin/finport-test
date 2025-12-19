package com.vladaviekin.finport.test.loader.svc.service.source;


import com.vladaviekin.finport.test.loader.svc.advice.ErrorDTOException;
import com.vladaviekin.finport.test.loader.svc.entity.SourceEntity;
import com.vladaviekin.finport.test.loader.svc.repo.SourceRepo;
import com.vladaviekin.finport.test.loader.svc.service.local.MessageLocaleLanguage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Service
@RequiredArgsConstructor
public class SourceService {

    private final MessageLocaleLanguage messageLocaleLanguage;
    private final SourceRepo sourceRepo;

    public SourceEntity geByName(String name) throws ErrorDTOException {
        return sourceRepo.findByName(name)
                .orElseThrow(() ->
                        new ErrorDTOException(messageLocaleLanguage
                                .massage("error.source.name.not.found"))
                        );
    }

}
