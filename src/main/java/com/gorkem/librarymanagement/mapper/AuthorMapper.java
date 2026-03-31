package com.gorkem.librarymanagement.mapper;

import com.gorkem.librarymanagement.dto.request.AuthorRequest;
import com.gorkem.librarymanagement.dto.response.AuthorResponse;
import com.gorkem.librarymanagement.entity.Author;
import com.gorkem.librarymanagement.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    Author toEntity(AuthorRequest request);

    @Mapping(target = "bookTitles", source = "books", qualifiedByName = "booksToTitles")
    AuthorResponse toResponse(Author author);

    List<AuthorResponse> toResponseList(List<Author> authors);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    void updateEntityFromRequest(AuthorRequest request, @MappingTarget Author author);

    @Named("booksToTitles")
    default List<String> booksToTitles(List<Book> books) {
        if (books == null) {
            return List.of();
        }
        return books.stream()
                .map(book -> book.getTitle())
                .toList();
    }
}