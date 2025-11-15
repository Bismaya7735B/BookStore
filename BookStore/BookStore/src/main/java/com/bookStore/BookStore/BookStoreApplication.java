package com.bookStore.BookStore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication(scanBasePackages = "com.bookStore.BookStore")
@ComponentScan(basePackages = "com.bookStore.BookStore")//do this Action: Consider defining a bean of type 'com.bookstore.BookStore.service.BookService' error
public class BookStoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookStoreApplication.class, args);
	}

}
