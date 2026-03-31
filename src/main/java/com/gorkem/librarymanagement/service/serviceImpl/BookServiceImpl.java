package com.gorkem.librarymanagement.service.serviceImpl;

import com.gorkem.librarymanagement.dto.request.BookRequest;
import com.gorkem.librarymanagement.dto.response.BookResponse;
import com.gorkem.librarymanagement.entity.Author;
import com.gorkem.librarymanagement.entity.Book;
import com.gorkem.librarymanagement.exception.AuthorNotFoundException;
import com.gorkem.librarymanagement.exception.BookNotFoundException;
import com.gorkem.librarymanagement.exception.IsbnAlreadyExistsException;
import com.gorkem.librarymanagement.mapper.BookMapper;
import com.gorkem.librarymanagement.repository.AuthorRepository;
import com.gorkem.librarymanagement.repository.BookRepository;
import com.gorkem.librarymanagement.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    @Override
    public BookResponse create(BookRequest request) {
        if (bookRepository.existsByIsbn(request.isbn())) {
            throw new IsbnAlreadyExistsException("ISBN already exists: " + request.isbn());
        }

        Author author = authorRepository.findById(request.authorId())
                .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + request.authorId()));

        Book book = bookMapper.toEntity(request);
        book.setAuthor(author);

        Book savedBook = bookRepository.save(book);
        return bookMapper.toResponse(savedBook);
    }

    @Override
    public BookResponse getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
        return bookMapper.toResponse(book);
    }

    @Override
    public List<BookResponse> getAll() {
        List<Book> books = bookRepository.findAll();
        return bookMapper.toResponseList(books);
    }

    @Override
    public BookResponse update(Long id, BookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));

        /*
        Kullanıcının gönderdiği yeni ISBN mevcut db'deki isteği gönderen kullanıcının kitabındaki ISBN'den farklı mı ?
        Kullanıcın gönderdiği yeni ISBN mevcut db'de başka kitapta var mı ?
         */
        if (!book.getIsbn().equals(request.isbn()) && bookRepository.existsByIsbn(request.isbn())) {
            throw new IsbnAlreadyExistsException("ISBN already exists: " + request.isbn());
        }

        Author author = authorRepository.findById(request.authorId())
                .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + request.authorId()));

        bookMapper.updateEntityFromRequest(request, book);
        book.setAuthor(author);

        Book updatedBook = bookRepository.save(book);
        return bookMapper.toResponse(updatedBook);
    }

    @Override
    public void delete(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
        bookRepository.delete(book);
    }
}
