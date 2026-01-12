package com.example.jpa;

import com.example.jpa.model.Author;
import com.example.jpa.model.Book;
import com.example.jpa.repository.AuthorRepository;
import com.example.jpa.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class JpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }

    @Bean
    CommandLineRunner start(AuthorRepository authorRepository, BookRepository bookRepository) {
        return args -> {
            Author rowling = new Author("J.K. Rowling");
            authorRepository.save(rowling);

            Book hp1 = new Book("Harry Potter 1", rowling);
            Book hp2 = new Book("Harry Potter 2", rowling);
            bookRepository.saveAll(List.of(hp1, hp2));

            System.out.println("--- Data Loaded ---");
            System.out.println("Author: " + rowling.getName());
            bookRepository.findAll().forEach(b -> System.out.println("Book: " + b.getTitle()));
        };
    }
}
