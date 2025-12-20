package com.vladaviekin.finport.test.loader.svc.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonView;
import com.vladaviekin.finport.test.loader.svc.dto.download.Status;
import com.vladaviekin.finport.test.loader.svc.dto.download.event.DownloadEventJsonViews;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Data
@Entity
@Table(name = "download_event")
public class DownloadEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @JsonView(DownloadEventJsonViews.Short.class)
    private Long id;

    @Column(name = "uuid")
    @JsonView(DownloadEventJsonViews.Short.class)
    private UUID uuid;

    @Column(name = "username", nullable = false, length = 100)
    @JsonView(DownloadEventJsonViews.Short.class)
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @JsonView(DownloadEventJsonViews.Short.class)
    private Status status;

    @Column(name = "created_at", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonView(DownloadEventJsonViews.Short.class)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonView(DownloadEventJsonViews.Short.class)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "source_id")
    @JsonView(DownloadEventJsonViews.Short.class)
    private SourceEntity source;
}
