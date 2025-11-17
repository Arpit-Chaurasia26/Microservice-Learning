package com.arpitco.quiz_service.model;

import lombok.Data;

@Data
public class QuizDto {// Data Transfer Object
  private String category;
  private Integer noOfQuestions;
  private String title;
}
