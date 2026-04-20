package org.skypro.examservice.service;

import org.skypro.examservice.model.question.Question;
import org.skypro.examservice.model.question.QuestionService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions;

    public JavaQuestionService(Set<Question> questions) {
        this.questions = questions;
        fillSet();
    }

    @Override
    public Question add(String question, String answer) {
        Question questionAdd = new Question(question, answer);
        if (!questions.contains(questionAdd)) {
            questions.add(questionAdd);
            return questionAdd;
        } else {
            return null;
        }
    }

    @Override
    public Question add(Question question) {
        if (!questions.contains(question)) {
            questions.add(question);
            return question;
        } else {
            return null;
        }
    }

    @Override
    public Question remove(Question question) {
        if (!questions.isEmpty()) {
            questions.remove(question);
            return question;
        } else {
            return null;
        }
    }

    @Override
    public Collection<Question> getAll() {
        if (!questions.isEmpty()) {
            return questions;
        } else {
            return null;
        }
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            System.out.println("Список вопросов пуст!");
            return null;
        } else {
            Random random = new Random();
            List<Question> list = new ArrayList<>(questions);
            return list.get(random.nextInt(questions.size()));
        }
    }

    private void fillSet() {
        Question question1 = new Question("Можно ли сравнивать массивы через ==?", "Нет.");
        Question question2 = new Question("Что такое примитивные типы?", "Базовые типы данных, которые дают возможность хранить и манипулировать простыми значениями.");
        Question question3 = new Question("Что хранят ссылочные типы?", "Ссылку на объект, который находится в определенной области памяти.");
        Question question4 = new Question("Что такое стек?", "Небольшой участок памяти, который хранит в себе примитивные типы данных, ссылки на объекты и методы.");
        Question question5 = new Question("Что такое куча?", "Область памяти, которая создается для хранения всех создаваемых объектов.");
        questions.add(question1);
        questions.add(question2);
        questions.add(question3);
        questions.add(question4);
        questions.add(question5);
    }
}
