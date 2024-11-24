package com.train.books_surprise_book.mapper;

import com.train.books_surprise_book.BaseTest;
import com.train.books_surprise_book.dto.EssentialBookDto;
import com.train.books_surprise_book.entity.Book;
import com.train.books_surprise_book.utils.BookUtil;
import org.junit.Before;
import org.junit.Test;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.Assert.assertEquals;

@Transactional
public class BookMapperTest extends BaseTest {

    private BookUtil bookUtil = new BookUtil();

    @Before
    public void before() {
        bookUtil = new BookUtil();
    }

    @Test
    public void EssentialBookDtoTest(){
        //given
        Book book = bookService.addBook(bookUtil.createBook());
        //when
        EssentialBookDto bookDto =  bookMapper.entityToEssentialBookDto(book);
        //then
        assertEquals(bookDto.getAuthor(), book.getAuthor());
        assertEquals(bookDto.getTitle(), book.getTitle());
    }
}
