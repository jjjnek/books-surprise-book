package com.train.books_surprise_book;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class BooksSurpriseBookApplicationTests {

	@Test
	void contextLoads() {
	}

}
