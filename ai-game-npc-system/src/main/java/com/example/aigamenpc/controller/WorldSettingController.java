package com.example.aigamenpc.controller;

import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/world")
public class WorldSettingController {

    private final WorldSettingService worldSettingService;

    public WorldSettingController(WorldSettingService worldSettingService) {
        this.worldSettingService = worldSettingService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<WorldSetting> list = worldSettingService.listAll();
        model.addAttribute("worldList", list);
        return "world/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "world/add";
    }

    @PostMapping("/add")
    public String add(WorldSetting worldSetting) {
        worldSettingService.add(worldSetting);
        return "redirect:/world/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        WorldSetting worldSetting = worldSettingService.getById(id);
        model.addAttribute("world", worldSetting);
        return "world/edit";
    }

    @PostMapping("/update")
    public String update(WorldSetting worldSetting) {
        worldSettingService.update(worldSetting);
        return "redirect:/world/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        worldSettingService.deleteById(id);
        return "redirect:/world/list";
    }
}
