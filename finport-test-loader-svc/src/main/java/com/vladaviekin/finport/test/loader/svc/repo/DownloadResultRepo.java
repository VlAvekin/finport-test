package com.vladaviekin.finport.test.loader.svc.repo;


import com.vladaviekin.finport.test.loader.svc.entity.DownloadResultEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Repository
public interface DownloadResultRepo extends JpaRepository<DownloadResultEntity, Long> {

    @EntityGraph(attributePaths = {"event"})
    Optional<DownloadResultEntity> findByEvent_Uuid(UUID id);
}
