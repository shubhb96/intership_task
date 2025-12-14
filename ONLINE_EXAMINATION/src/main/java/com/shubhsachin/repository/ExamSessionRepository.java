package com.shubhsachin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhsachin.entity.ExamSession;

public interface ExamSessionRepository extends JpaRepository<ExamSession, Long> {

}
