package com.shubhsachin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhsachin.entites.Train;

public interface TrainRepository extends JpaRepository<Train, Long> {
	
}
