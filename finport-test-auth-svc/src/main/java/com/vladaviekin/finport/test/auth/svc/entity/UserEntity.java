package com.vladaviekin.finport.test.auth.svc.entity;


import com.vladaviekin.finport.test.auth.svc.dto.user.UserRole;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Data
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "username", nullable = false, length = 100)
    private String username;

    @Column(name = "password", nullable = false, length = 512)
    private String password;

    @ElementCollection(targetClass = UserRole.class, fetch = FetchType.EAGER)
    @CollectionTable(name = "user_role", joinColumns = @JoinColumn(name = "user_id"))
    @Enumerated(EnumType.STRING)
    private Set<UserRole> roles;
}
