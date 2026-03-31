package com.gorkem.librarymanagement.dto.response;

import java.time.LocalDate;

public record MemberResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        LocalDate membershipDate
) {
}