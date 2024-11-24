package com.train.books_surprise_book.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(schema = "shop")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "books_id_seq")
    @SequenceGenerator(name = "books_id_seq", schema = "shop", allocationSize = 1)
    private Long id;

    @Column
    private String title;

    @Column
    private String author;

    @Column
    private String genre;

}