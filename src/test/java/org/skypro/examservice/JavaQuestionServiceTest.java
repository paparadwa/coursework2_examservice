package org.skypro.examservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.examservice.model.question.Question;
import org.skypro.examservice.service.JavaQuestionService;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {
    private JavaQuestionService javaQuestionService;

    @BeforeEach
    void setUp() {
        Set<Question> questions = new HashSet<>();
        javaQuestionService = new JavaQuestionService(questions);
    }

    @Test
    void addAnswerQuestionTest() {
        String question = "Тестовый вопрос?";
        String answer = "Тестовый ответ.";
        Question result = javaQuestionService.add(question, answer);
        assertNotNull(result);
        assertEquals(question, result.getQuestion());
        assertEquals(answer, result.getAnswer());
    }

    @Test
    void addOnlyQuestionTest() {
        Question question = new Question("Тестовый вопрос?", "Тестовый ответ.");
        Question result = javaQuestionService.add(question);
        assertNotNull(result);
        assertEquals(question, result);
        assertTrue(javaQuestionService.getAll().contains(question));
    }

    @Test
    void removeQuestionTest() {
        Question question = new Question("Можно ли сравнивать массивы через ==?", "Нет.");
        assertTrue(javaQuestionService.getAll().contains(question));
        javaQuestionService.remove(question);
        assertFalse(javaQuestionService.getAll().contains(question));
    }

    @Test
    void getAllTest() {
        assertNotNull(javaQuestionService.getAll());
        assertFalse(javaQuestionService.getAll().isEmpty());
        assertEquals(5, javaQuestionService.getAll().size());
    }

    @Test
    void getRandomQuestionTest() {
        Question result = javaQuestionService.getRandomQuestion();
        assertNotNull(result);
        assertTrue(javaQuestionService.getAll().contains(result));
    }

    @Test
    void getQuestionsFromEmptyCollectionTest(){
        javaQuestionService.getAll().clear();
        assertNull(javaQuestionService.getAll());
    }

    @Test
    void removeQuestionsFromEmptyCollectionTest(){
        javaQuestionService.getAll().clear();
        Question question = new Question("Тестовый вопрос?", "Тестовый ответ.");
        assertNull(javaQuestionService.remove(question));
    }

    @Test
    void addTwoSimilarQuestionsTest(){
        Question question1 = new Question("Тестовый вопрос?", "Тестовый ответ.");
        Question question2 = new Question("Тестовый вопрос?", "Тестовый ответ.");
        assertNotNull(javaQuestionService.add(question1));
        assertNull(javaQuestionService.add(question2));
    }
}
