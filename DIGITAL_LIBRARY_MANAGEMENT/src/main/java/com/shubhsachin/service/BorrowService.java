package com.shubhsachin.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.shubhsachin.entity.Book;
import com.shubhsachin.entity.BorrowRecord;
import com.shubhsachin.entity.User;
import com.shubhsachin.repository.BookRepository;
import com.shubhsachin.repository.BorrowRecordRepository;
import com.shubhsachin.repository.UserRepository;

@Service
public class BorrowService {
	private final BorrowRecordRepository borrowRepo;
    private final UserRepository userRepo;
    private final BookRepository bookRepo;

    public BorrowService(BorrowRecordRepository borrowRepo, UserRepository userRepo, BookRepository bookRepo) {
        this.borrowRepo = borrowRepo;
        this.userRepo = userRepo;
        this.bookRepo = bookRepo;
    }

    public BorrowRecord issueBook(Long userId, Long bookId) {
        User user = userRepo.findById(userId).orElseThrow();
        Book book = bookRepo.findById(bookId).orElseThrow();
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepo.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setUser(user);
        record.setBook(book);
        record.setIssueDate(LocalDate.now());
        return borrowRepo.save(record);
    }

    public BorrowRecord returnBook(Long recordId) {
        BorrowRecord record = borrowRepo.findById(recordId).orElseThrow();
        record.setReturnDate(LocalDate.now());
        return borrowRepo.save(record);
    }

}
