package com.example.aigamenpc.dto;

import lombok.Data;

@Data
public class DialogueGenerateRequest {
    private Long npcId;
    private Long worldId;
    private Long questId;
}
