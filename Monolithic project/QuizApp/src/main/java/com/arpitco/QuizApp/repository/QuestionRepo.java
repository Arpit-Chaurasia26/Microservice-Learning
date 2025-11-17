package com.arpitco.QuizApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.arpitco.QuizApp.model.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

  List<Question> findByCategory(String category);

  @Query(value = "SELECT * FROM Question q WHERE q.category= :category ORDER BY RANDOM() LIMIT :noOfQuestions", nativeQuery = true)
  List<Question> findRandomQuestionsByCategory(String category, Long noOfQuestions);

}
