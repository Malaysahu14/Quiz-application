package com.Quizapp.demo.controller;

import com.Quizapp.demo.Service.QuestionService;
import com.Quizapp.demo.entity.Question;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;




@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class QuestionController {
    private final QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Question> getQuestions() {
        return service.getAllQuestions();
    }

    @PostMapping
    public List<Question> addQuestions(@RequestBody List<Question> questions) {
        return service.saveQuestions(questions);
    }
}
