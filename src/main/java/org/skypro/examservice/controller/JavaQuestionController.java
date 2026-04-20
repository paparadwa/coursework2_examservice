package org.skypro.examservice.controller;

import org.skypro.examservice.model.question.Question;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.skypro.examservice.service.JavaQuestionService;

import java.util.Collection;

@RestController
public class JavaQuestionController {
    private final JavaQuestionService javaQuestionService;

    public JavaQuestionController(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @GetMapping("/exam/java/add")
    public Question addQuestion(@RequestParam("question") String question, @RequestParam("answer") String answer) {
        return javaQuestionService.add(question, answer);
    }

    @GetMapping("/exam/java/remove")
    public Question removeQuestion(@RequestParam("question") String question, @RequestParam("answer") String answer) {
        Question questionForRemove = new Question(question, answer);
        return javaQuestionService.remove(questionForRemove);
    }

    @GetMapping("/exam/java")
    public Collection<Question> getQuestions() {
        return javaQuestionService.getAll();
    }
}
