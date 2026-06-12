package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.client.AiClient;
import com.example.aigamenpc.dto.QuestGenerateRequest;
import com.example.aigamenpc.dto.QuestGenerateResultDTO;
import com.example.aigamenpc.dto.DialogueGenerateRequest;
import com.example.aigamenpc.dto.DialogueTreeDTO;
import com.example.aigamenpc.entity.AiGenerateRecord;
import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.mapper.AiGenerateRecordMapper;
import com.example.aigamenpc.mapper.NpcMapper;
import com.example.aigamenpc.mapper.QuestMapper;
import com.example.aigamenpc.mapper.WorldSettingMapper;
import com.example.aigamenpc.service.AiGenerateService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import com.example.aigamenpc.entity.DialogueChoice;
import com.example.aigamenpc.entity.DialogueNode;
import com.example.aigamenpc.mapper.DialogueChoiceMapper;
import com.example.aigamenpc.mapper.DialogueNodeMapper;

@Service
public class AiGenerateServiceImpl implements AiGenerateService {
    private final AiClient aiClient;
    private final NpcMapper npcMapper;
    private final WorldSettingMapper worldSettingMapper;
    private final QuestMapper questMapper;
    private final AiGenerateRecordMapper aiGenerateRecordMapper;
    private final ObjectMapper objectMapper;
    private final DialogueNodeMapper dialogueNodeMapper;
    private final DialogueChoiceMapper dialogueChoiceMapper;

    public AiGenerateServiceImpl(AiClient aiClient, NpcMapper npcMapper,
            WorldSettingMapper worldSettingMapper, QuestMapper questMapper,
            AiGenerateRecordMapper aiGenerateRecordMapper,
            DialogueNodeMapper dialogueNodeMapper,
            DialogueChoiceMapper dialogueChoiceMapper) {
        this.aiClient = aiClient;
        this.npcMapper = npcMapper;
        this.worldSettingMapper = worldSettingMapper;
        this.questMapper = questMapper;
        this.aiGenerateRecordMapper = aiGenerateRecordMapper;
        this.dialogueNodeMapper = dialogueNodeMapper;
        this.dialogueChoiceMapper = dialogueChoiceMapper;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public QuestGenerateResultDTO generateQuest(QuestGenerateRequest request) {
        // 1. 查询 NPC 和世界观
        Npc npc = npcMapper.selectById(request.getNpcId());
        WorldSetting world = worldSettingMapper.selectById(request.getWorldId());

        // 2. 拼接 Prompt
        String prompt = buildQuestPrompt(npc, world);

        // 3. 调用 AI
        String aiResponse = aiClient.chat(prompt);

        // 4. 解析 JSON
        QuestGenerateResultDTO result;
        try {
            result = objectMapper.readValue(aiResponse, QuestGenerateResultDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("AI 返回格式错误: " + e.getMessage());
        }

        // 5. 保存任务到数据库
        Quest quest = new Quest();
        quest.setTitle(result.getTitle());
        quest.setQuestType(result.getQuestType());
        quest.setBackground(result.getBackground());
        quest.setObjective(result.getObjective());
        quest.setPreconditionText(result.getPrecondition());
        quest.setCompletionCondition(result.getCompletionCondition());
        quest.setFailureCondition(result.getFailureCondition());
        quest.setReward(result.getReward());
        quest.setNpcId(request.getNpcId());
        quest.setWorldId(request.getWorldId());
        quest.setStatus("NOT_STARTED");
        questMapper.insert(quest);

        // 6. 保存 AI 生成记录
        AiGenerateRecord record = new AiGenerateRecord();
        record.setGenerateType("QUEST_STORY");
        record.setInputText("NPC:" + npc.getName() + ", 世界观:" + world.getName());
        record.setPromptText(prompt);
        record.setResultText(aiResponse);
        record.setAdopted(1);
        aiGenerateRecordMapper.insert(record);

        return result;
    }

    private String buildQuestPrompt(Npc npc, WorldSetting world) {
        return """
                你是一个 RPG 游戏任务策划助手，请根据世界观和 NPC 设定生成一个游戏任务。

                要求：
                1. 任务必须符合世界观；
                2. 任务必须和 NPC 背景有关；
                3. 任务目标必须清晰；
                4. 任务奖励必须合理；
                5. 任务类型只能从：主线任务、支线任务、探索任务、收集任务、对话任务、战斗任务 中选择；
                6. 不要输出解释文字；
                7. 只输出 JSON；
                8. JSON 字段名必须严格符合要求。

                世界观：
                """ + world.getName() + " - " + world.getEraBackground() + "\n" + world.getCoreConflict() + """

                NPC 设定：
                """ + npc.getName() + " - " + npc.getIdentity() + "\n" + npc.getBackground() + """

                请严格按照以下 JSON 格式输出：
                {
                  "title": "任务名称",
                  "questType": "任务类型",
                  "background": "任务背景",
                  "objective": "任务目标",
                  "precondition": "前置条件",
                  "completionCondition": "完成条件",
                  "failureCondition": "失败条件",
                  "reward": "任务奖励"
                }
                """;
    }

    @Override
    public DialogueTreeDTO generateDialogueTree(DialogueGenerateRequest request) {
        // 1. 查询数据
        Npc npc = npcMapper.selectById(request.getNpcId());
        WorldSetting world = worldSettingMapper.selectById(request.getWorldId());
        Quest quest = questMapper.selectById(request.getQuestId());

        // 2. 拼接 Prompt
        String prompt = buildDialoguePrompt(npc, world, quest);

        // 3. 调用 AI
        String aiResponse = aiClient.chat(prompt);

        // 4. 解析 JSON
        DialogueTreeDTO result;
        try {
            result = objectMapper.readValue(aiResponse, DialogueTreeDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("AI 返回格式错误: " + e.getMessage());
        }

        // 5. 保存对话节点
        DialogueNode node = new DialogueNode();
        node.setNpcId(request.getNpcId());
        node.setQuestId(request.getQuestId());
        node.setNodeTitle("开场对话");
        node.setNpcLine(result.getNpcLine());
        node.setIsStart(1);
        dialogueNodeMapper.insert(node);

        // 6. 保存玩家选项
        for (DialogueTreeDTO.ChoiceDTO choiceDTO : result.getChoices()) {
            DialogueChoice choice = new DialogueChoice();
            choice.setNodeId(node.getId());
            choice.setChoiceText(choiceDTO.getChoiceText());
            choice.setNpcResponse(choiceDTO.getNpcResponse());
            dialogueChoiceMapper.insert(choice);
        }

        // 7. 保存 AI 生成记录
        AiGenerateRecord record = new AiGenerateRecord();
        record.setGenerateType("DIALOGUE_TREE");
        record.setInputText("NPC:" + npc.getName() + ", 任务:" + quest.getTitle());
        record.setPromptText(prompt);
        record.setResultText(aiResponse);
        record.setAdopted(1);
        aiGenerateRecordMapper.insert(record);

        return result;
    }

    private String buildDialoguePrompt(Npc npc, WorldSetting world, Quest quest) {
        return """
                你是一个游戏剧情策划助手，请根据以下游戏世界观、NPC 设定和任务信息，生成一段 NPC 对话树。

                要求：
                1. 必须符合世界观设定；
                2. 必须符合 NPC 性格和说话风格；
                3. 生成 1 句 NPC 开场白；
                4. 生成 3 个玩家选项；
                5. 每个玩家选项都要有对应 NPC 回应；
                6. 不要输出解释文字；
                7. 只输出 JSON；
                8. JSON 字段名必须严格符合要求。

                世界观：
                """ + world.getName() + " - " + world.getStyle() + """

                NPC 设定：
                """ + npc.getName() + " - " + npc.getSpeechStyle() + "\n" + npc.getPersonality() + """

                任务信息：
                """ + quest.getTitle() + " - " + quest.getBackground() + """

                请严格按照以下 JSON 格式输出：
                {
                  "npcLine": "NPC 开场白",
                  "choices": [
                    {
                      "choiceText": "玩家选项1",
                      "npcResponse": "NPC回应1"
                    },
                    {
                      "choiceText": "玩家选项2",
                      "npcResponse": "NPC回应2"
                    },
                    {
                      "choiceText": "玩家选项3",
                      "npcResponse": "NPC回应3"
                    }
                  ]
                }
                """;
    }
}
