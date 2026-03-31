package com.gorkem.librarymanagement.dto.response;

import java.util.List;

public record AuthorResponse(
        Long id,
        String firstName,
        String lastName,
        Integer birthYear,
        List<String> bookTitles
) {
}