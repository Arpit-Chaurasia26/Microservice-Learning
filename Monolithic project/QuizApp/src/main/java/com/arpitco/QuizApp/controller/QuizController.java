package com.arpitco.QuizApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.arpitco.QuizApp.model.QuestionResponse;
import com.arpitco.QuizApp.model.QuestionWrapper;
import com.arpitco.QuizApp.model.Quiz;
import com.arpitco.QuizApp.repository.QuestionRepo;
import com.arpitco.QuizApp.service.QuizService;

@Controller
@RequestMapping("/quiz")
public class QuizController {

  @Autowired
  QuizService quizService;

  @ResponseBody
  @PostMapping("/create")
  public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam Long noOfQuestions,
      @RequestParam String title) {

    return quizService.createQuiz(category, noOfQuestions, title);
  }

  @ResponseBody
  @GetMapping("/get/{id}")
  public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id) {
    return quizService.getQuizQuestions(id);
  }

  @ResponseBody
  @PostMapping("/submit/{id}")
  public ResponseEntity<String> submitQuiz(@PathVariable Integer id,
      @RequestBody List<QuestionResponse> questionResponses) {
    return quizService.calculateResult(id, questionResponses);
  }

}
