 package com.shubhsachin.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shubhsachin.dto.ReservationDTO;
import com.shubhsachin.entites.Reservation;
import com.shubhsachin.entites.Train;
import com.shubhsachin.entites.User;
import com.shubhsachin.exception.ResourceNotFoundException;
import com.shubhsachin.repository.ReservationRepository;
import com.shubhsachin.repository.TrainRepository;
import com.shubhsachin.repository.UserRepository;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    @Autowired private ReservationRepository reservationRepository;
    @Autowired private TrainRepository trainRepository;
    @Autowired private UserRepository userRepository;

    @PostMapping
    public Reservation reserve(@RequestBody ReservationDTO dto) {
        Train train = trainRepository.findById(dto.getTrainId())
                .orElseThrow(() -> new ResourceNotFoundException("Train not found with id " + dto.getTrainId()));
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + dto.getUserId()));

        Reservation reservation = new Reservation();
        reservation.setTrain(train);
        reservation.setUser(user);
        reservation.setPnr("PNR" + System.currentTimeMillis());
        reservation.setClassType(dto.getClassType());
        reservation.setJourneyDate(dto.getJourneyDate());

        return reservationRepository.save(reservation);
    }

    @GetMapping("/{pnr}")
    public Reservation getByPnr(@PathVariable String pnr) {
        return reservationRepository.findByPnr(pnr)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with PNR " + pnr));
    }

    @DeleteMapping("/{pnr}")
    public String cancel(@PathVariable String pnr) {
        Reservation reservation = reservationRepository.findByPnr(pnr)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with PNR " + pnr));
        reservationRepository.delete(reservation);
        return "Cancelled";
    }
}

