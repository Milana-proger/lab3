package com.example.lab3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class MessageError {
    private String message;
    private LocalDateTime timestamp;
}
