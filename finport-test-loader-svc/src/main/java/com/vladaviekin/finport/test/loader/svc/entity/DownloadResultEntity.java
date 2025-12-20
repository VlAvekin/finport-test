package com.vladaviekin.finport.test.loader.svc.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonView;
import com.vladaviekin.finport.test.loader.svc.dto.download.event.DownloadEventJsonViews;
import com.vladaviekin.finport.test.loader.svc.dto.download.result.DownloadResultJsonViews;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Data
@Entity
@Table(name = "download_result")
public class DownloadResultEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @JsonView(DownloadResultJsonViews.Short.class)
    private Long id;

    @OneToOne
    @JoinColumn(name = "event_id")
    @JsonView(DownloadResultJsonViews.Short.class)
    private DownloadEventEntity event;

    @Transient
    @JsonView(DownloadResultJsonViews.Short.class)
    private List<UserSourceEntity> userSource;

    @Column(name = "created_at", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonView(DownloadResultJsonViews.Short.class)
    private LocalDateTime createdAt;

}
