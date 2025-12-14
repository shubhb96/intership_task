package com.shubhsachin.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shubhsachin.entity.Book;
import com.shubhsachin.repository.BookRepository;

@Service
public class BookService {
	private final BookRepository bookRepo;

    public BookService(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public Book saveBook(Book book) {
        return bookRepo.save(book);
    }

}
