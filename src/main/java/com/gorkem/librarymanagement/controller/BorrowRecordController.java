package com.gorkem.librarymanagement.controller;

import com.gorkem.librarymanagement.dto.request.BorrowRecordRequest;
import com.gorkem.librarymanagement.dto.response.BorrowRecordResponse;
import com.gorkem.librarymanagement.service.BorrowRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrow-records")
@RequiredArgsConstructor
public class BorrowRecordController {

    private final BorrowRecordService borrowRecordService;

    @PostMapping("/borrow")
    public ResponseEntity<BorrowRecordResponse> createBorrowRecord(@Valid @RequestBody BorrowRecordRequest request){
        BorrowRecordResponse response = borrowRecordService.borrow(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/return/{id}")
    public ResponseEntity<BorrowRecordResponse> updateReturn(@PathVariable Long id){
        BorrowRecordResponse response = borrowRecordService.returnBook(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowRecordResponse> getBorrowRecordById(@PathVariable Long id) {
        BorrowRecordResponse response = borrowRecordService.getById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<BorrowRecordResponse>> getAllBorrowRecords() {
        List<BorrowRecordResponse> responses = borrowRecordService.getAll();
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

}
