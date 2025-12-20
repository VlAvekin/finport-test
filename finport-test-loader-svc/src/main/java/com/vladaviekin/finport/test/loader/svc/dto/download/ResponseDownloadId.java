package com.vladaviekin.finport.test.loader.svc.dto.download;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 19.12.2025
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseDownloadId {

    private UUID id;

}
