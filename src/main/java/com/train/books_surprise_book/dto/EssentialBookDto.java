package com.train.books_surprise_book.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EssentialBookDto {
    private String title;
    private String author;
}
