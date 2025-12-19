package com.vladaviekin.finport.test.auth.svc.dto.user;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class RequestUserLogin {

    @Size(message = "validation.username", min = 2, max = 100)
    @NotNull(message = "validation.username.empty")
    private String username;

    @Size(message = "validation.password", min = 8, max = 100)
    @NotNull(message = "validation.password.empty")
    private String password;

}
