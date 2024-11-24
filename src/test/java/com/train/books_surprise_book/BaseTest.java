package com.train.books_surprise_book;


import com.train.books_surprise_book.mapper.BookMapper;
import com.train.books_surprise_book.repository.BookRepository;
import com.train.books_surprise_book.service.BookService;
import com.train.books_surprise_book.serviceImpl.BookServiceImpl;
import org.junit.Ignore;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.junit4.SpringRunner;

@SpringBootTest
@RunWith(SpringRunner.class)
@Ignore
public class BaseTest {
    @Autowired
    protected BookService bookService;
    @Autowired
    protected BookRepository bookRepository;
    @Autowired
    protected BookServiceImpl bookServiceImpl;
    @Autowired
    protected BookMapper bookMapper;
}