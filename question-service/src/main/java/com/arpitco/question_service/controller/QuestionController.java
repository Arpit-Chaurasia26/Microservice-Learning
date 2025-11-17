package com.arpitco.question_service.controller;

import java.util.List;

import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.arpitco.question_service.model.Question;
import com.arpitco.question_service.model.QuestionResponse;
import com.arpitco.question_service.model.QuestionWrapper;
import com.arpitco.question_service.service.QuestionService;

@Controller
@RequestMapping("/question")
public class QuestionController {

  @Autowired
  QuestionService questionService;

  @Autowired
  Environment environment;

  @ResponseBody
  @GetMapping("/allQuestions")
  public ResponseEntity<List<Question>> getAllQuestions() {
    return questionService.getAllQuestions();
  }

  @ResponseBody
  @GetMapping("/category/{category}")
  public List<Question> getQuestionsByCategory(@PathVariable String category) {
    return questionService.getQuestionsByCategory(category);
  }

  @ResponseBody
  @PostMapping("/addQuestion")
  public ResponseEntity<Question> addQuestion(Question q) {
    return questionService.addQuestion(q);
  }

  @DeleteMapping("/deleteQuestion")
  public String deleteQuestion(Integer id) {
    questionService.deleteQuestion(id);
    return "redirect:/question/allQuestions";
  }

  @PutMapping("/updateQuestion")
  public String updateQuestion(Question q) {
    questionService.updateQuestion(q);
    return "redirect:/question/allQuestions";
  }

  // generate quiz
  // getQuestions (questionId)
  // getScore

  @ResponseBody
  @GetMapping("/generate")
  public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName,
      @RequestParam Integer noOfQuestions) {
    return questionService.getQuestionsForQuiz(categoryName, noOfQuestions);
  }

  @ResponseBody
  @PostMapping("/getQuestions")
  public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {
    System.out.println(environment.getProperty("local.server.port"));
    return questionService.getQuestionsFromId(questionIds);
  }

  @ResponseBody
  @PostMapping("/getScore")
  public ResponseEntity<Integer> getScore(@RequestBody List<QuestionResponse> responses) {
    return questionService.getScore(responses);
  }

}
