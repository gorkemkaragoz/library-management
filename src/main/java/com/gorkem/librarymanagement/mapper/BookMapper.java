package com.gorkem.librarymanagement.mapper;

import com.gorkem.librarymanagement.dto.request.BookRequest;
import com.gorkem.librarymanagement.dto.response.BookResponse;
import com.gorkem.librarymanagement.entity.Author;
import com.gorkem.librarymanagement.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "borrowRecords", ignore = true)
    Book toEntity(BookRequest request);

    @Mapping(target = "authorFullName", source = "author", qualifiedByName = "authorToFullName")
    BookResponse toResponse(Book book);

    List<BookResponse> toResponseList(List<Book> books);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "borrowRecords", ignore = true)
    void updateEntityFromRequest(BookRequest request, @MappingTarget Book book);

    @Named("authorToFullName")
    default String authorToFullName(Author author) {
        if (author == null) {
            return null;
        }
        return author.getFirstName() + " " + author.getLastName();
    }
}