package com.arpitco.QuizApp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.arpitco.QuizApp.model.Question;
import com.arpitco.QuizApp.repository.QuestionRepo;

@Service
public class QuestionService {

  @Autowired
  QuestionRepo questionRepo;

  public ResponseEntity<List<Question>> getAllQuestions() {
    try {
      return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
    } catch (Exception e) {
      e.printStackTrace();
    }
    return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
  }

  public List<Question> getQuestionsByCategory(String category) {
    return questionRepo.findByCategory(category);
  }

  public ResponseEntity<Question> addQuestion(Question q) {
    return new ResponseEntity<>(questionRepo.save(q), HttpStatus.CREATED);
  }

  public void deleteQuestion(Integer id) {
    questionRepo.deleteById(id);
  }

  public void updateQuestion(Question q) {
    if (questionRepo.existsById(q.getId())) {
      questionRepo.save(q);
      // q.id exists in the DB → JPA performs an UPDATE instead of an INSERT.
    }
  }

}
