package com.shubhsachin.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shubhsachin.entity.BorrowRecord;
import com.shubhsachin.service.BorrowService;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {
	 private final BorrowService borrowService;

	    public BorrowController(BorrowService borrowService) {
	        this.borrowService = borrowService;
	    }

	    @PostMapping("/issue/{userId}/{bookId}")
	    public BorrowRecord issue(@PathVariable Long userId, @PathVariable Long bookId) {
	        return borrowService.issueBook(userId, bookId);
	    }

	    @PutMapping("/return/{recordId}")
	    public BorrowRecord returnBook(@PathVariable Long recordId) {
	        return borrowService.returnBook(recordId);
	    }

}
