package com.vladaviekin.finport.test.loader.svc.service.source;


import com.vladaviekin.finport.test.loader.svc.entity.UserSourceEntity;
import com.vladaviekin.finport.test.loader.svc.repo.UserSourceRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Vlad Aviekin
 * date 20.12.2025
 */

@Service
@RequiredArgsConstructor
public class UserSourceService {

    private final UserSourceRepo userSourceRepo;

    public List<UserSourceEntity> findAll() {
        return userSourceRepo.findAll();
    }

    @Transactional
    public List<UserSourceEntity> saveAll(List<UserSourceEntity> userSource) {
        return userSourceRepo.saveAll(userSource);
    }
}
