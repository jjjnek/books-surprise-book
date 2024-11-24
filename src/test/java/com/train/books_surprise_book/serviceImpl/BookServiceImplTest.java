package com.train.books_surprise_book.serviceImpl;

import com.train.books_surprise_book.BaseTest;
import com.train.books_surprise_book.entity.Book;
import com.train.books_surprise_book.utils.BookUtil;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Transactional
public class BookServiceImplTest extends BaseTest {

    private BookUtil bookUtil = new BookUtil();

    @Before
    public void before() {
        bookUtil = new BookUtil();
    }

    @Test
    public void findAllBookTest() {
        //given
        Book book = bookService.addBook(bookUtil.createBook());
        Book book1 = bookService.addBook(bookUtil.createBook());
        Book book2 = bookService.addBook(bookUtil.createBook());
        Book book3 = bookService.addBook(bookUtil.createBook());

        int repositorySize = bookRepository.findAll().size();

        // when
        int serviceSize = bookService.findAllBook().size();

        // then
        assertEquals(repositorySize, serviceSize);
    }

    @Test
    public void addBookTest() {
        // given
        Book createdBook = bookUtil.createBook();

        // when
        Book savedBook = bookService.addBook(createdBook);

        // then
        assertNotNull(savedBook.getId());
        assertNotNull(bookService.findBookById(savedBook.getId()));
        assertEquals(savedBook.getAuthor(), createdBook.getAuthor());
        assertEquals(savedBook.getGenre(), createdBook.getGenre());
        assertEquals(savedBook.getTitle(), createdBook.getTitle());
    }

    @Test
    public void findBookByIdTest() {
        // given
        Book savedBook = bookService.addBook(bookUtil.createBook());
        //when
        Book foundedBook = bookService.findBookById(savedBook.getId());
        //then
        assertEquals(savedBook.getId(), foundedBook.getId());
    }

    @Test
    public void updatedBookTest() {
        //given
        Book newBook = bookService.addBook(bookUtil.createBook());
        newBook.setAuthor("Carol");
        //when
        Book updatedBook = bookService.updateBook(newBook);
        //then
        assertEquals(newBook.getId(), updatedBook.getId());
    }

    @Test
    public void deleteBookByIdTest() {
        //given
        Book book = bookService.addBook(bookUtil.createBook());
        //when
        bookService.deleteBookById(book.getId());
        //then
        Assertions.assertThrows(RuntimeException.class, () -> bookService.findBookById(book.getId()));
    }
}
