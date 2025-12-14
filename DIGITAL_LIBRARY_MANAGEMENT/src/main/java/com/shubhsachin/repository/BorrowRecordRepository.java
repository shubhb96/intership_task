package com.shubhsachin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhsachin.entity.BorrowRecord;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long>{
	 List<BorrowRecord> findByUserId(Long userId);

}
