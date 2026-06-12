package com.example.aigamenpc.service;

import com.example.aigamenpc.dto.DialogueGenerateRequest;
import com.example.aigamenpc.dto.DialogueTreeDTO;
import com.example.aigamenpc.dto.QuestGenerateRequest;
import com.example.aigamenpc.dto.QuestGenerateResultDTO;

public interface AiGenerateService {
    QuestGenerateResultDTO generateQuest(QuestGenerateRequest request);

    DialogueTreeDTO generateDialogueTree(DialogueGenerateRequest request);
}
