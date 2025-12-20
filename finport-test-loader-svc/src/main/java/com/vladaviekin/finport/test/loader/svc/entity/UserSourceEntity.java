package com.vladaviekin.finport.test.loader.svc.entity;


import com.fasterxml.jackson.annotation.JsonView;
import com.vladaviekin.finport.test.loader.svc.dto.user.UserSourceJsonViews;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Data
@Entity
@Table(name = "user_source")
public class UserSourceEntity {

    @Id
    @Column(name = "id")
    @JsonView(UserSourceJsonViews.Short.class)
    private Long id;

    @Column(name = "first_name", nullable = false)
    @JsonView(UserSourceJsonViews.Short.class)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    @JsonView(UserSourceJsonViews.Short.class)
    private String lastName;

    @Column(name = "email", nullable = false)
    @JsonView(UserSourceJsonViews.Short.class)
    private String email;

    @Column(name = "age", nullable = false)
    @JsonView(UserSourceJsonViews.Short.class)
    private Integer age;

    @Column(name = "city", nullable = false)
    @JsonView(UserSourceJsonViews.Short.class)
    private String city;

    @Column(name = "occupation", nullable = false)
    @JsonView(UserSourceJsonViews.Short.class)
    private String occupation;

//    @JsonIgnore
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "download_result_id")
//    private DownloadResultEntity downloadResultEntity;
}
