package com.vladaviekin.finport.test.loader.svc.repo;


import com.vladaviekin.finport.test.loader.svc.entity.UserSourceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Repository
public interface UserSourceRepo extends JpaRepository<UserSourceEntity, Long> {

}