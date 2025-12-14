package com.shubhsachin.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhsachin.entites.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
	
    Optional<Reservation> findByPnr(String pnr);
    
    void deleteByPnr(String pnr); 
}