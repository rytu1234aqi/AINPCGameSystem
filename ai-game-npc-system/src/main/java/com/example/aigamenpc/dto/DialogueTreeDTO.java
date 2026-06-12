package com.example.aigamenpc.dto;

import lombok.Data;

import java.awt.Choice;
import java.util.List;

@Data
public class DialogueTreeDTO {
    private String npcLine;
    private List<ChoiceDTO> choices;

    @Data
    public static class ChoiceDTO {
        private String choiceText;
        private String npcResponse;
    }
}
