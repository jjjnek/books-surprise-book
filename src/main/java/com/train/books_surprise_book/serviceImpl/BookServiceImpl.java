package com.train.books_surprise_book.serviceImpl;

import com.train.books_surprise_book.BookNotFoundException;
import com.train.books_surprise_book.dto.EssentialBookDto;
import com.train.books_surprise_book.entity.Book;
import com.train.books_surprise_book.mapper.BookMapper;
import com.train.books_surprise_book.repository.BookRepository;
import com.train.books_surprise_book.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private final BookMapper bookMapper;

    private static final Logger logger = Logger.getLogger(BookServiceImpl.class.getName());


    @Override
    public Book addBook(Book book) {
        Book foundBook = bookRepository.save(book);
        logger.info("Book with id " + foundBook.getId() + " is added");
        return foundBook;
    }

    @Override
    public List<Book> findAllBook() {
        List<Book> foundBooks = bookRepository.findAll();
        logger.info("Found " + foundBooks.size() + " books");
        return foundBooks;
    }

    @Override
    public Book findBookById(Long id) {
        logger.info("Found book by id " + id);
        return bookRepository.findBookById(id).orElseThrow(() -> {
            try {throw new BookNotFoundException("Book with id " + id + " not found.");
            } catch (BookNotFoundException e) {throw new RuntimeException(e);
            }
        });
    }

    @Override
    public Book updateBook(Book book) {
        Book updatedBook = bookRepository.save(book);
        logger.info("Book with id " + updatedBook.getId() + " is updated");
        return updatedBook;
    }

    @Override
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
        logger.info("Book with id " + id + " is successfully deleted");
    }

    @Override
    public EssentialBookDto essentialBookDto(Long id) {
        return bookMapper.entityToEssentialBookDto(findBookById(id));
    }
}