package org.skypro.examservice.service;

import org.skypro.examservice.model.examiner.ExaminerService;
import org.skypro.examservice.service.JavaQuestionService;
import org.skypro.examservice.model.question.Question;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final JavaQuestionService javaQuestionService;

    public ExaminerServiceImpl(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount > javaQuestionService.getAll().size()) {
            throw new RuntimeException("BAD_REQUEST");
        }
        Set<Question> questionList = new HashSet<>();
        while (amount > 0) {
            Question temp = javaQuestionService.getRandomQuestion();
            if (!questionList.contains(temp)) {
                questionList.add(temp);
                amount--;
            }
        }
        return questionList;
    }
}
