package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.WorldSetting;
import java.util.List;

public interface WorldSettingService {
    List<WorldSetting> listAll();

    WorldSetting getById(Long id);

    void add(WorldSetting worldSetting);

    void update(WorldSetting worldSetting);

    void deleteById(Long id);
}
