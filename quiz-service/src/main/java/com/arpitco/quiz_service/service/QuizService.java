package com.arpitco.quiz_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
    // Optional<Quiz> quiz = quizRepo.findById(id);
    List<QuestionWrapper> quizQuestions = new ArrayList<>();
    // for (Question q : quiz.get().getQuestions()) {
    // quizQuestions.add(new QuestionWrapper(q.getId(), q.getQuestion_title(),
    // q.getOption1(), q.getOption2(),
    // q.getOption3(), q.getOption4()));
    // }
    return new ResponseEntity<>(quizQuestions, HttpStatus.OK);
  }

  public ResponseEntity<String> calculateResult(Integer id, List<QuestionResponse> questionResponses) {
    Optional<Quiz> quiz = quizRepo.findById(id);
    int score = 0;
    int total = questionResponses.size();
    // for (Question q : quiz.get().getQuestions()) {
    // for (QuestionResponse qres : questionResponses) {
    // if (q.getId() == qres.getId()) {
    // if (q.getRight_answer().equals(qres.getResponse())) {
    // score++;
    // }
    // break;
    // }
    // }
    // }
    return new ResponseEntity<>("Correct ans: " + score + " out of Total Questions: " + total, HttpStatus.OK);
  }

}
