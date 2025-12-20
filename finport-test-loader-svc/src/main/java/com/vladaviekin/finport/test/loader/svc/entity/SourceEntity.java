package com.vladaviekin.finport.test.loader.svc.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import com.vladaviekin.finport.test.loader.svc.dto.source.SourceJsonViews;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Data
@Entity
@Table(name = "sources")
public class SourceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @JsonView(SourceJsonViews.Short.class)
    private Long id;

    @Column(name = "name", nullable = false)
    @JsonView(SourceJsonViews.Short.class)
    private String name;

    @Column(name = "url", nullable = false, length = 2048)
    @JsonView(SourceJsonViews.Short.class)
    private String url;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "source")
    private List<DownloadEventEntity> downloadEventEntities;
}
