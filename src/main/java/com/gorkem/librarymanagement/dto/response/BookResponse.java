package com.gorkem.librarymanagement.dto.response;

public record BookResponse(
        Long id,
        String title,
        String isbn,
        Integer pageCount,
        Integer publishedYear,
        String genre,
        String authorFullName
) {
}