package com.aceplus.config.response;

import java.time.LocalDateTime;
import java.time.ZoneId;

public record ApiResponse<T>(
        int statusCode,
        boolean success,
        String message,
        LocalDateTime time,
        T data
) {

    public static <T> ApiResponse<T> success(int statusCode, String message, T data, ZoneId timeZone) {
        return new ApiResponse<>(statusCode, true, message, LocalDateTime.now(timeZone), data);
    }
}
