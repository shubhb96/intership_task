package com.shubhsachin.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shubhsachin.entites.Train;
import com.shubhsachin.repository.TrainRepository;

@RestController
@RequestMapping("/trains")
public class TrainController {
    @Autowired private TrainRepository trainRepository;

    @GetMapping
    public List<Train> listTrains() {
        return trainRepository.findAll();
    }
}
