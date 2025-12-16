package com.Quiz.quizapp.Dao;

import com.Quiz.quizapp.entity.Question;
import com.Quiz.quizapp.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface QuestionDao extends JpaRepository<Question,Integer> {
    List<Question> findByCategory(String category);//jpa understands that we want to fetch data with the help of column category

    @Query(value="SELECT * from question q where q.category =:category ORDER BY RAND() LIMIT :noOfQuestions",nativeQuery=true)
    List<Question> findRandomQuestionsByCategory(@Param("category") String category, @Param("noOfQuestions")int noOfQuestions);

}
