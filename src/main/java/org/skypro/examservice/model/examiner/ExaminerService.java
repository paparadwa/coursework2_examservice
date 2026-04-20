package org.skypro.examservice.model.examiner;

import org.skypro.examservice.model.question.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}
