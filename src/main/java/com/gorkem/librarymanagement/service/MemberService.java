package com.gorkem.librarymanagement.service;

import com.gorkem.librarymanagement.dto.request.MemberRequest;
import com.gorkem.librarymanagement.dto.response.MemberResponse;

import java.util.List;

public interface MemberService {

    MemberResponse create(MemberRequest request);

    MemberResponse getById(Long id);

    List<MemberResponse> getAll();

    MemberResponse update(Long id, MemberRequest request);

    void delete(Long id);
}