package com.vladaviekin.finport.test.auth.svc.repo;


import com.vladaviekin.finport.test.auth.svc.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Repository
public interface UserRepo extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String username);

}
