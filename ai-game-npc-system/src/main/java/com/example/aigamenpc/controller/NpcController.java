package com.example.aigamenpc.controller;

import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.service.NpcService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/npc")
public class NpcController {
    private final NpcService npcService;

    public NpcController(NpcService npcService) {
        this.npcService = npcService;
    }

    // NPC列表
    @GetMapping("/list")
    public String list(Model model) {
        List<Npc> npcList = npcService.listAll();
        model.addAttribute("npcList", npcList);
        return "npc/list";
    }

    // 新增页面
    @GetMapping("/add")
    public String addPage() {
        return "npc/add";
    }

    // 提交新增
    @PostMapping("/add")
    public String add(Npc npc) {
        npcService.add(npc);
        return "redirect:/npc/list";
    }

    // 编辑页面
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Npc npc = npcService.getById(id);
        model.addAttribute("npc", npc);
        return "npc/edit";
    }

    // 提交编辑
    @PostMapping("/update")
    public String update(Npc npc) {
        npcService.update(npc);
        return "redirect:/npc/list";
    }

    // 删除
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        npcService.deleteById(id);
        return "redirect:/npc/list";
    }
}
