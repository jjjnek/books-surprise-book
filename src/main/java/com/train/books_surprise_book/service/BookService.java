package com.train.books_surprise_book.service;

import com.train.books_surprise_book.dto.EssentialBookDto;
import com.train.books_surprise_book.entity.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookService {

    Book addBook(Book book);
    List<Book> findAllBook();
    Book findBookById(Long id);
    Book updateBook(Book book);
    void deleteBookById(Long id);
    EssentialBookDto essentialBookDto(Long id);

}