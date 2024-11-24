package com.train.books_surprise_book.mapper;

import com.train.books_surprise_book.dto.EssentialBookDto;
import com.train.books_surprise_book.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring",
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface BookMapper {
    EssentialBookDto entityToEssentialBookDto(Book book);
}
