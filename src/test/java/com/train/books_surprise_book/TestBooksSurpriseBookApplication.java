package com.train.books_surprise_book;

import org.springframework.boot.SpringApplication;

public class TestBooksSurpriseBookApplication {

	public static void main(String[] args) {
		SpringApplication.from(BooksSurpriseBookApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
