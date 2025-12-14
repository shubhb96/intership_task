package com.shubhsachin.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shubhsachin.entity.ExamSession;
import com.shubhsachin.entity.Question;
import com.shubhsachin.repository.ExamSessionRepository;
import com.shubhsachin.repository.QuestionRepository;

@Service
public class ExamService {
	@Autowired private QuestionRepository qRepo;
    @Autowired private ExamSessionRepository sessionRepo;

    public List<Question> getQuestions() {
        return qRepo.findAll();
    }

    public ExamSession startExam(Long userId) {
        ExamSession s = new ExamSession();
        s.setUserId(userId);
        s.setStartTime(LocalDateTime.now());
        s.setSubmitted(false);
        return sessionRepo.save(s);
    }

    public void submitExam(Long sessionId) {
        ExamSession s = sessionRepo.findById(sessionId).orElseThrow();
        s.setSubmitted(true);
        sessionRepo.save(s);
    }

}
