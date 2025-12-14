package com.shubhsachin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhsachin.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long>{

}
