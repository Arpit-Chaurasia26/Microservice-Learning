package com.arpitco.quiz_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.arpitco.quiz_service.feign.QuizInterface;
import com.arpitco.quiz_service.model.QuestionResponse;
import com.arpitco.quiz_service.model.QuestionWrapper;
import com.arpitco.quiz_service.model.Quiz;
import com.arpitco.quiz_service.repository.QuizRepo;

@Service
public class QuizService {

  @Autowired
  QuizRepo quizRepo;

  @Autowired
  QuizInterface quizInterface;

  public ResponseEntity<String> createQuiz(String category, Integer noOfQuestions, String title) {

    List<Integer> questions = quizInterface.getQuestionsForQuiz(category, noOfQuestions).getBody();

    Quiz quiz = new Quiz();
    quiz.setTitle(title);
    quiz.setQuestionIds(questions);

    quizRepo.save(quiz);

    return new ResponseEntity<>("success", HttpStatus.CREATED);
  }

  public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
    Quiz quiz = quizRepo.findById(id).get();
    return quizInterface.getQuestionsFromId(quiz.getQuestionIds());
  }

  public ResponseEntity<Integer> calculateResult(Integer id, List<QuestionResponse> questionResponses) {
    return quizInterface.getScore(questionResponses);
  }

}
