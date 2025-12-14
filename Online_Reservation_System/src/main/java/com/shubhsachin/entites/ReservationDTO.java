package com.shubhsachin.entites;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class ReservationDTO {

	private Long userId;
    private Long trainId;
    private String classType;
    private LocalDate journeyDate;

}
