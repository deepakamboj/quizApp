package com.Quiz.quizapp.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Response {
    private Integer questionId;
    private String userResponse;
}