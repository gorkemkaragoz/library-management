package com.gorkem.librarymanagement.dto.response;

import java.time.LocalDate;

public record BorrowRecordResponse(
        Long id,
        String bookTitle,
        String memberFullName,
        LocalDate borrowDate,
        LocalDate returnDate,
        Boolean returned
) {
}