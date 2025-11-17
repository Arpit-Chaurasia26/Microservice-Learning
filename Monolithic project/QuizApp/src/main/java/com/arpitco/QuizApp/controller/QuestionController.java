package com.arpitco.QuizApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.arpitco.QuizApp.model.Question;
import com.arpitco.QuizApp.service.QuestionService;

@Controller
@RequestMapping("/question")
public class QuestionController {

  @Autowired
  QuestionService questionService;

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

  @GetMapping("/getQuestionForm")
  public String getQuestionForm() {
    return "questionForm";
  }

  @ResponseBody
  @PostMapping("/addQuestion")
  public ResponseEntity<Question> addQuestion(Question q) {
    return questionService.addQuestion(q);
  }

  // it should be @DeleteMapping but html forms only work with get & post
  @PostMapping("/deleteQuestion")
  public String deleteQuestion(Integer id) {
    questionService.deleteQuestion(id);
    return "redirect:/question/allQuestions";
  }

  @PostMapping("/updateQuestion")
  public String updateQuestion(Question q) {
    questionService.updateQuestion(q);
    return "redirect:/question/allQuestions";
  }

}
