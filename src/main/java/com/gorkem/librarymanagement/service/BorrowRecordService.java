package com.gorkem.librarymanagement.service;

import com.gorkem.librarymanagement.dto.request.BorrowRecordRequest;
import com.gorkem.librarymanagement.dto.response.BorrowRecordResponse;

import java.util.List;

public interface BorrowRecordService {

    BorrowRecordResponse borrow(BorrowRecordRequest request);

    BorrowRecordResponse returnBook(Long id);

    BorrowRecordResponse getById(Long id);

    List<BorrowRecordResponse> getAll();
}