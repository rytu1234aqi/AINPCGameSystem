package com.example.aigamenpc.controller;

import com.example.aigamenpc.service.AiGenerateRecordService;
import com.example.aigamenpc.service.NpcService;
import com.example.aigamenpc.service.QuestService;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    private final NpcService npcService;
    private final WorldSettingService worldSettingService;
    private final QuestService questService;
    private final AiGenerateRecordService aiGenerateRecordService;

    public IndexController(NpcService npcService, WorldSettingService worldSettingService,
            QuestService questService, AiGenerateRecordService aiGenerateRecordService) {
        this.npcService = npcService;
        this.worldSettingService = worldSettingService;
        this.questService = questService;
        this.aiGenerateRecordService = aiGenerateRecordService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("npcCount", npcService.listAll().size());
        model.addAttribute("worldCount", worldSettingService.listAll().size());
        model.addAttribute("questCount", questService.listAll().size());
        model.addAttribute("aiCount", aiGenerateRecordService.listAll().size());
        return "index";
    }
}
