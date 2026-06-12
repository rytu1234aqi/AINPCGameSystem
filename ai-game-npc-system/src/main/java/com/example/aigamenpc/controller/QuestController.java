package com.example.aigamenpc.controller;

import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.service.NpcService;
import com.example.aigamenpc.service.QuestService;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/quest")
public class QuestController {

    private final QuestService questService;
    private final NpcService npcService;
    private final WorldSettingService worldSettingService;

    public QuestController(QuestService questService, NpcService npcService, WorldSettingService worldSettingService) {
        this.questService = questService;
        this.npcService = npcService;
        this.worldSettingService = worldSettingService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<Quest> questList = questService.listAll();
        model.addAttribute("questList", questList);
        return "quest/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        List<Npc> npcList = npcService.listAll();
        List<WorldSetting> worldList = worldSettingService.listAll();
        model.addAttribute("npcList", npcList);
        model.addAttribute("worldList", worldList);
        return "quest/add";
    }

    @PostMapping("/add")
    public String add(Quest quest) {
        questService.add(quest);
        return "redirect:/quest/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Quest quest = questService.getById(id);
        List<Npc> npcList = npcService.listAll();
        List<WorldSetting> worldList = worldSettingService.listAll();
        model.addAttribute("quest", quest);
        model.addAttribute("npcList", npcList);
        model.addAttribute("worldList", worldList);
        return "quest/edit";
    }

    @PostMapping("/update")
    public String update(Quest quest) {
        questService.update(quest);
        return "redirect:/quest/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        questService.deleteById(id);
        return "redirect:/quest/list";
    }

    @PostMapping("/{id}/trigger")
    public String trigger(@PathVariable Long id) {
        questService.changeStatus(id, "TRIGGERED");
        return "redirect:/quest/list";
    }

    @PostMapping("/{id}/start")
    public String start(@PathVariable Long id) {
        questService.changeStatus(id, "IN_PROGRESS");
        return "redirect:/quest/list";
    }

    @PostMapping("/{id}/ready")
    public String ready(@PathVariable Long id) {
        questService.changeStatus(id, "READY_SUBMIT");
        return "redirect:/quest/list";
    }

    @PostMapping("/{id}/complete")
    public String complete(@PathVariable Long id) {
        questService.changeStatus(id, "COMPLETED");
        return "redirect:/quest/list";
    }

    @PostMapping("/{id}/fail")
    public String fail(@PathVariable Long id) {
        questService.changeStatus(id, "FAILED");
        return "redirect:/quest/list";
    }
}
