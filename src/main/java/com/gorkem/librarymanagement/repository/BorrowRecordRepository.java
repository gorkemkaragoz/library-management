package com.gorkem.librarymanagement.repository;

import com.gorkem.librarymanagement.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    boolean existsByBookIdAndReturnedFalse(Long bookId);
}