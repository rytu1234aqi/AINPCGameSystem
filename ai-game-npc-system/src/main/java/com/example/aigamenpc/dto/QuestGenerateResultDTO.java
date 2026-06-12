package com.example.aigamenpc.dto;

import lombok.Data;

@Data
public class QuestGenerateResultDTO {
    private String title;
    private String questType;
    private String background;
    private String objective;
    private String precondition;
    private String completionCondition;
    private String failureCondition;
    private String reward;
}
