package com.gorkem.librarymanagement.dto.request;

import jakarta.validation.constraints.NotNull;

public record BorrowRecordRequest(

        @NotNull(message = "Book ID cannot be null")
        Long bookId,

        @NotNull(message = "Member ID cannot be null")
        Long memberId
) {
}