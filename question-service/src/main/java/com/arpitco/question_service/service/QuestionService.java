package com.arpitco.question_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.arpitco.question_service.model.Question;
import com.arpitco.question_service.model.QuestionResponse;
import com.arpitco.question_service.model.QuestionWrapper;
import com.arpitco.question_service.repository.QuestionRepo;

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

  public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer noOfQuestions) {
    List<Integer> questions = questionRepo.findRandomQuestionsByCategory(categoryName, noOfQuestions);
    return new ResponseEntity<>(questions, HttpStatus.OK);
  }

  public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
    List<QuestionWrapper> questions = new ArrayList<>();
    for (Integer id : questionIds) {
      Question q = questionRepo.findById(id).get();
      questions.add(new QuestionWrapper(id, q.getQuestion_title(), q.getOption1(), q.getOption2(), q.getOption3(),
          q.getOption4()));
    }
    return new ResponseEntity<>(questions, HttpStatus.OK);
  }

  public ResponseEntity<Integer> getScore(List<QuestionResponse> responses) {
    int score = 0;
    for (QuestionResponse res : responses) {
      if (res.getResponse().equals(questionRepo.findById(res.getId()).get().getRight_answer())) {
        score++;
      }
    }
    return new ResponseEntity<>(score, HttpStatus.OK);
  }

}
