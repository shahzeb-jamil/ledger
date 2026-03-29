package com.example.secure.security.Entitites;

import lombok.*;

@Data
@AllArgsConstructor

public class ErrorResponse {
    private String message;
    private int status;
}
