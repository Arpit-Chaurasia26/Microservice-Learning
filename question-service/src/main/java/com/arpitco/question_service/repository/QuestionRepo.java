package com.arpitco.question_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.arpitco.question_service.model.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

  List<Question> findByCategory(String category);

  @Query(value = "SELECT q.id FROM Question q WHERE q.category= :category ORDER BY RANDOM() LIMIT :noOfQuestions", nativeQuery = true)
  List<Integer> findRandomQuestionsByCategory(String category, Integer noOfQuestions);

}
