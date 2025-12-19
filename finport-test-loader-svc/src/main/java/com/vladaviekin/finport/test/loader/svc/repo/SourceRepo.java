package com.vladaviekin.finport.test.loader.svc.repo;


import com.vladaviekin.finport.test.loader.svc.entity.SourceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Repository
public interface SourceRepo extends JpaRepository<SourceEntity, Long> {

    Optional<SourceEntity> findByName(String name);

}
