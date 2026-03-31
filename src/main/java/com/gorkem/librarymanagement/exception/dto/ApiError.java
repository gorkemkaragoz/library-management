package com.gorkem.librarymanagement.exception.dto;

import java.time.LocalDateTime;

public record ApiError(
        LocalDateTime timestamp,
        int status,
        String message,
        String path
) {
}
