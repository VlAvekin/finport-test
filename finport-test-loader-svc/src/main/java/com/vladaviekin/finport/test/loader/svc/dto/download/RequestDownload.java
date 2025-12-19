package com.vladaviekin.finport.test.loader.svc.dto.download;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestDownload {

    @NotNull(message = "validation.source.empty")
    private String source;

}
