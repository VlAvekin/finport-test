package com.vladaviekin.finport.test.loader.svc.repo;


import com.vladaviekin.finport.test.loader.svc.dto.download.Status;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadEventEntity;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Repository
public interface DownloadEventRepo extends JpaRepository<DownloadEventEntity, Long> {

    @EntityGraph(attributePaths = {"source"})
    Optional<DownloadEventEntity> findByUuid(UUID id);

    List<DownloadEventEntity> findByStatus(Status status, Limit limit);

}
