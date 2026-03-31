package com.gorkem.librarymanagement.service.serviceImpl;

import com.gorkem.librarymanagement.dto.request.BorrowRecordRequest;
import com.gorkem.librarymanagement.dto.response.BorrowRecordResponse;
import com.gorkem.librarymanagement.entity.BorrowRecord;
import com.gorkem.librarymanagement.entity.Member;
import com.gorkem.librarymanagement.exception.BookAlreadyBorrowedException;
import com.gorkem.librarymanagement.exception.BorrowRecordNotFoundException;
import com.gorkem.librarymanagement.exception.BookNotFoundException;
import com.gorkem.librarymanagement.exception.MemberNotFoundException;
import com.gorkem.librarymanagement.mapper.BorrowRecordMapper;
import com.gorkem.librarymanagement.repository.BookRepository;
import com.gorkem.librarymanagement.entity.Book;
import com.gorkem.librarymanagement.repository.BorrowRecordRepository;
import com.gorkem.librarymanagement.repository.MemberRepository;
import com.gorkem.librarymanagement.service.BorrowRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowRecordServiceImpl implements BorrowRecordService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowRecordMapper borrowRecordMapper;

    @Override
    public BorrowRecordResponse borrow(BorrowRecordRequest request) {

        Book book = bookRepository.findById(request.bookId())
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + request.bookId()));

        Member member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new MemberNotFoundException("Member not found with id: " + request.memberId()));

        if (borrowRecordRepository.existsByBookIdAndReturnedFalse(request.bookId())) {
            throw new BookAlreadyBorrowedException("Book is already borrowed with id: " + request.bookId());
        }

        BorrowRecord borrowRecord = BorrowRecord.builder()
                .book(book)
                .member(member)
                .borrowDate(LocalDate.now())
                .returnDate(null)
                .returned(false)
                .build();

        BorrowRecord savedRecord = borrowRecordRepository.save(borrowRecord);
        return borrowRecordMapper.toResponse(savedRecord);
    }

    @Override
    public BorrowRecordResponse returnBook(Long id) {
        BorrowRecord borrowRecord = borrowRecordRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Borrow record not found with id: " + id));

        if (borrowRecord.getReturned()) {
            throw new BorrowRecordNotFoundException("Book is already returned for borrow record id: " + id);
        }

        borrowRecord.setReturned(true);
        borrowRecord.setReturnDate(LocalDate.now());

        BorrowRecord updatedRecord = borrowRecordRepository.save(borrowRecord);
        return borrowRecordMapper.toResponse(updatedRecord);
    }

    @Override
    public BorrowRecordResponse getById(Long id) {
        BorrowRecord borrowRecord = borrowRecordRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Borrow record not found with id: " + id));
        return borrowRecordMapper.toResponse(borrowRecord);
    }

    @Override
    public List<BorrowRecordResponse> getAll() {
        List<BorrowRecord> borrowRecords = borrowRecordRepository.findAll();
        return borrowRecordMapper.toResponseList(borrowRecords);
    }
}