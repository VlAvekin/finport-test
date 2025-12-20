package com.vladaviekin.finport.test.loader.svc.controller;


import com.fasterxml.jackson.annotation.JsonView;
import com.vladaviekin.finport.test.loader.svc.dto.download.RequestDownload;
import com.vladaviekin.finport.test.loader.svc.dto.download.ResponseDownloadId;
import com.vladaviekin.finport.test.loader.svc.dto.download.event.DownloadEventJsonViews;
import com.vladaviekin.finport.test.loader.svc.dto.download.result.DownloadResultJsonViews;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadEventEntity;
import com.vladaviekin.finport.test.loader.svc.entity.DownloadResultEntity;
import com.vladaviekin.finport.test.loader.svc.service.download.DownloadEventService;
import com.vladaviekin.finport.test.loader.svc.service.download.DownloadResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@RestController
@RequestMapping("${api.prefix}/download")
@RequiredArgsConstructor
public class DownloadController {

    private final DownloadEventService downloadEventService;
    private final DownloadResultService downloadResultService;

    @SneakyThrows
    @PostMapping
    public ResponseEntity<ResponseDownloadId> download(
            @Valid @RequestBody RequestDownload requestDownload,
            @RequestHeader("X-Username") String username) {
        final ResponseDownloadId download = downloadEventService.download(requestDownload, username);
        return new ResponseEntity<>(download, HttpStatus.OK);
    }

    @SneakyThrows
    @GetMapping("/{uuid}")
    @JsonView(DownloadEventJsonViews.Short.class)
    public ResponseEntity<DownloadEventEntity> download(
            @PathVariable UUID uuid,
            @RequestHeader("X-Username") String username) {
        final DownloadEventEntity download = downloadEventService
                .getDownloadEvent(uuid, username);
        return new ResponseEntity<>(download, HttpStatus.OK);
    }

    @SneakyThrows
    @GetMapping("/{uuid}/result")
    @JsonView(DownloadResultJsonViews.Short.class)
    public ResponseEntity<DownloadResultEntity> downloadResult(
            @PathVariable UUID uuid,
            @RequestHeader("X-Username") String username) {
        final DownloadResultEntity download = downloadResultService
                .getDownloadResult(uuid, username);
        return new ResponseEntity<>(download, HttpStatus.OK);
    }

}