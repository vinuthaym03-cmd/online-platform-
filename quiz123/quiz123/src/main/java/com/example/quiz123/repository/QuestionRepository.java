package com.example.quiz123.repository;
import com.example.quiz123.model.Question;

import org.springframework.data.jpa.repository.JpaRepository;
public interface QuestionRepository extends JpaRepository<Question, Long>{

}
