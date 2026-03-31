package com.gorkem.librarymanagement.service;

import com.gorkem.librarymanagement.dto.request.AuthorRequest;
import com.gorkem.librarymanagement.dto.response.AuthorResponse;

import java.util.List;

public interface AuthorService {

    AuthorResponse create(AuthorRequest request);

    AuthorResponse getById(Long id);

    List<AuthorResponse> getAll();

    AuthorResponse update(Long id, AuthorRequest request);

    void delete(Long id);
}