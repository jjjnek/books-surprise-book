package com.train.books_surprise_book.utils;

import com.train.books_surprise_book.entity.Book;

public class BookUtil {

    public Book createBook() {
        return Book.builder()
                .title("Words")
                .author("Brad")
                .genre("fantasy")
                .build();
    }
}
