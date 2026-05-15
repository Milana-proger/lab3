package com.example.lab3.controller;

import com.example.lab3.dto.MessageError;
import com.example.lab3.exception.MissionException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<MessageError> handleArgument(IllegalArgumentException argumentException) {
        MessageError error = new MessageError(argumentException.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MissionException.class)
    public ResponseEntity<MessageError> handleMissionException(MissionException missionException) {
        MessageError error = new MessageError(missionException.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageError> handleException(Exception exception) {
        MessageError error = new MessageError("Внутренняя ошибка: " + exception.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
