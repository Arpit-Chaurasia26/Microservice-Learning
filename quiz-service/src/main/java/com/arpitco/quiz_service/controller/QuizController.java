package com.arpitco.quiz_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.arpitco.quiz_service.model.QuestionResponse;
import com.arpitco.quiz_service.model.QuestionWrapper;
import com.arpitco.quiz_service.model.QuizDto;
import com.arpitco.quiz_service.service.QuizService;

@Controller
@RequestMapping("/quiz")
public class QuizController {

  @Autowired
  QuizService quizService;

  @ResponseBody
  @PostMapping("/create")
  public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto) {

    return quizService.createQuiz(quizDto.getCategory(), quizDto.getNoOfQuestions(), quizDto.getTitle());
  }

  @ResponseBody
  @GetMapping("/get/{id}")
  public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id) {
    return quizService.getQuizQuestions(id);
  }

  @ResponseBody
  @PostMapping("/submit/{id}")
  public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id,
      @RequestBody List<QuestionResponse> questionResponses) {
    return quizService.calculateResult(id, questionResponses);
  }

}
