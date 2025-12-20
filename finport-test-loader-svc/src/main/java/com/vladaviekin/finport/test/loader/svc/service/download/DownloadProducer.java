package com.vladaviekin.finport.test.loader.svc.service.download;


import com.vladaviekin.finport.test.loader.svc.dto.download.DownloadMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Component
@RequiredArgsConstructor
public class DownloadProducer {

    private final KafkaTemplate<String, DownloadMessage> kafka;

    public void send(DownloadMessage downloadMessage) {
        kafka.send("download-request", downloadMessage);
    }

}
