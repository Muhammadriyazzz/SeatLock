package com.Riyaz.seatlock.dto;


import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
        LocalDateTime timestamp,
        int Status,
        String error,
        String message,
        Map<String,String> fieldErrors
) {}
