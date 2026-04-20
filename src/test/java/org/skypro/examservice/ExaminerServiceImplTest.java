package org.skypro.examservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.examservice.model.examiner.ExaminerService;
import org.skypro.examservice.model.question.Question;
import org.skypro.examservice.service.ExaminerServiceImpl;
import org.skypro.examservice.service.JavaQuestionService;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExaminerServiceImplTest {
    private JavaQuestionService javaQuestionService;
    private ExaminerServiceImpl examinerService;
    @BeforeEach
    void setUp() {
        Set<Question> questions = new HashSet<>();
        javaQuestionService = new JavaQuestionService(questions);
        examinerService = new ExaminerServiceImpl(javaQuestionService);
    }
    @Test
    void getQuestionsTest(){
        int amount = 4;
        Collection<Question> result = examinerService.getQuestions(amount);
        assertEquals(amount, result.size());
    }

    @Test
    void getQuestionsExceptionTest(){
        int amount = 6;
        assertThrows(RuntimeException.class, () -> examinerService.getQuestions(amount));
    }

    @Test
    void getZeroQuestionsTest(){
        int amount = 0;
        Collection<Question> result = examinerService.getQuestions(amount);
        assertEquals(amount, result.size());
    }
}
