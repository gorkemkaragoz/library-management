package com.gorkem.librarymanagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookRequest(

        @NotBlank(message = "Title cannot be blank")
        String title,

        @NotBlank(message = "ISBN cannot be blank")
        String isbn,

        @Positive(message = "Page count must be positive")
        Integer pageCount,

        @Positive(message = "Published year must be positive")
        Integer publishedYear,

        @NotBlank(message = "Genre cannot be blank")
        String genre,

        @NotNull(message = "Author ID cannot be null")
        Long authorId
) {
}