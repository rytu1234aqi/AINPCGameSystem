package com.example.aigamenpc.controller;

import com.example.aigamenpc.dto.QuestGenerateRequest;
import com.example.aigamenpc.dto.QuestGenerateResultDTO;
import com.example.aigamenpc.dto.DialogueGenerateRequest;
import com.example.aigamenpc.dto.DialogueTreeDTO;
import com.example.aigamenpc.entity.AiGenerateRecord;
import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.service.AiGenerateService;
import com.example.aigamenpc.service.NpcService;
import com.example.aigamenpc.service.QuestService;
import com.example.aigamenpc.service.WorldSettingService;
import com.example.aigamenpc.service.AiGenerateRecordService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("ai")
public class AiGenerateController {
    private final AiGenerateService aiGenerateService;
    private final NpcService npcService;
    private final WorldSettingService worldSettingService;
    private final AiGenerateRecordService aiGenerateRecordService;

    @Autowired
    private QuestService questService;

    public AiGenerateController(AiGenerateService aiGenerateService,
            NpcService npcService,
            WorldSettingService worldSettingService,
            AiGenerateRecordService aiGenerateRecordService) {
        this.aiGenerateService = aiGenerateService;
        this.npcService = npcService;
        this.worldSettingService = worldSettingService;
        this.aiGenerateRecordService = aiGenerateRecordService;
    }

    // 任务生成页面
    @GetMapping("/quest-generate")
    public String questGeneratePage(Model model) {
        List<Npc> npcList = npcService.listAll();
        List<WorldSetting> worldList = worldSettingService.listAll();
        model.addAttribute("npcList", npcList);
        model.addAttribute("worldList", worldList);
        return "ai/quest-generate";
    }

    // 生成任务
    @PostMapping("/generate-quest")
    public String generateQuest(@RequestParam Long npcId,
            @RequestParam Long worldId,
            Model model) {
        QuestGenerateRequest request = new QuestGenerateRequest();
        request.setNpcId(npcId);
        request.setWorldId(worldId);

        QuestGenerateResultDTO result = aiGenerateService.generateQuest(request);
        model.addAttribute("result", result);
        return "ai/quest-result";
    }

    // 对话树生成页面
    @GetMapping("/dialogue-generate")
    public String dialogueGeneratePage(Model model) {
        List<Npc> npcList = npcService.listAll();
        List<WorldSetting> worldList = worldSettingService.listAll();
        List<Quest> questList = questService.listAll();
        model.addAttribute("npcList", npcList);
        model.addAttribute("worldList", worldList);
        model.addAttribute("questList", questList);
        return "ai/dialogue-generate";
    }

    // 生成对话树
    @PostMapping("/generate-dialogue")
    public String generateDialogue(@RequestParam Long npcId,
            @RequestParam Long worldId,
            @RequestParam Long questId,
            Model model) {
        DialogueGenerateRequest request = new DialogueGenerateRequest();
        request.setNpcId(npcId);
        request.setWorldId(worldId);
        request.setQuestId(questId);

        DialogueTreeDTO result = aiGenerateService.generateDialogueTree(request);
        model.addAttribute("result", result);
        return "ai/dialogue-result";
    }

    // 生成记录列表
    @GetMapping("/record/list")
    public String recordList(Model model) {
        List<AiGenerateRecord> records = aiGenerateRecordService.listAll();
        model.addAttribute("records", records);
        return "ai/record-list";
    }

    // 生成记录详情
    @GetMapping("/record/{id}")
    public String recordDetail(@PathVariable Long id, Model model) {
        AiGenerateRecord record = aiGenerateRecordService.getById(id);
        model.addAttribute("record", record);
        return "ai/record-detail";
    }
}
