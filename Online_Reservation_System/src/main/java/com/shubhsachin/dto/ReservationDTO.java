package com.shubhsachin.dto;

import java.time.LocalDate;

public record ReservationDTO(Long userId, Long trainId, String classType, LocalDate journeyDate) {
	
}
