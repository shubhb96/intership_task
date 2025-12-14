package com.shubhsachin.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Train {
	
	 @Id 
	 @GeneratedValue
	    private Long id;
	    private String trainNumber;
	    private String trainName;
	    private String source;
	    private String destination;

}
