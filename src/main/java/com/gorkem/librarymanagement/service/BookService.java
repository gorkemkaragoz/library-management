package com.gorkem.librarymanagement.service;

import com.gorkem.librarymanagement.dto.request.BookRequest;
import com.gorkem.librarymanagement.dto.response.BookResponse;

import java.util.List;

public interface BookService {

    BookResponse create(BookRequest request);

    BookResponse getById(Long id);

    List<BookResponse> getAll();

    BookResponse update(Long id, BookRequest request);

    void delete(Long id);
}