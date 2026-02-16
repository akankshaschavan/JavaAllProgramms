package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;

@SpringBootApplication
public class BookApplication {
	
	

	public static void main(String[] args) {
		SpringApplication.run(BookApplication.class, args);
	
		BookService bs = new BookService();
		bs.br.save(new Book(111,"Java","Akanksha",500f));
		
	}

}
