package com.shubhsachin.entites;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Reservation {
	
	 @Id
	 @GeneratedValue
	    private Long id;
	    private String pnr;
	    private String classType;
	    private LocalDate journeyDate;

	    @ManyToOne
	    private User user;

	    @ManyToOne
	    private Train train;
	

}
