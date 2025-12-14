package com.shubhsachin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shubhsachin.entity.ExamSession;
import com.shubhsachin.entity.Question;
import com.shubhsachin.service.ExamService;

@RestController
@RequestMapping("/exam")
public class ExamController {
	@Autowired private ExamService examService;

    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return examService.getQuestions();
    }

    @PostMapping("/start")
    public ExamSession start(@RequestParam Long userId) {
        return examService.startExam(userId);
    }

    @PostMapping("/submit")
    public void submit(@RequestParam Long sessionId) {
        examService.submitExam(sessionId);
    }


}
