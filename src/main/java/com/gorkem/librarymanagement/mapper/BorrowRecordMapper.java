package com.gorkem.librarymanagement.mapper;

import com.gorkem.librarymanagement.dto.response.BorrowRecordResponse;
import com.gorkem.librarymanagement.entity.BorrowRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BorrowRecordMapper {

    @Mapping(target = "bookTitle", source = "book.title")
    @Mapping(target = "memberFullName", source = "member.fullName")
    BorrowRecordResponse toResponse(BorrowRecord borrowRecord);

    List<BorrowRecordResponse> toResponseList(List<BorrowRecord> borrowRecords);
}