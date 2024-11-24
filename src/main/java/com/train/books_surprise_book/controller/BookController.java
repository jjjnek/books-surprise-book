package com.train.books_surprise_book.controller;

import com.train.books_surprise_book.dto.EssentialBookDto;
import com.train.books_surprise_book.entity.Book;
import com.train.books_surprise_book.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping("/add_book")
    public Book addBook(Book book) {
        return bookService.addBook(book);
    }

    @GetMapping("/find_books")
    public List<Book> findAllBooks(){
        return bookService.findAllBook();
    }

    @GetMapping("find_book/{id}")
    public Book findBookById(@PathVariable("id") Long id){
        return bookService.findBookById(id);
    }

    @PostMapping("/update_book")
    public Book updateBook(Book book) {
        return bookService.updateBook(book);
    }

    @GetMapping("/delete_book/{id}")
    public void deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBookById(id);
    }

    @GetMapping("/get_book_info/{id}")
    public EssentialBookDto getEssentialInfo(@PathVariable("id") Long id) {
        return bookService.essentialBookDto(id);
    }
}
