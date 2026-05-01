package com.Quizapp.demo.Service;


import com.Quizapp.demo.entity.Question;
import com.Quizapp.demo.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    private final QuestionRepository repository;

    public QuestionService(QuestionRepository repository) {
        this.repository = repository;
    }

    public List<Question> getAllQuestions() {
        return repository.findAll();
    }

    public Question saveQuestion(Question question) {
        return repository.save(question);
    }

    public List<Question> saveQuestions(List<Question> questions) {
        return repository.saveAll(questions);
    }
}
