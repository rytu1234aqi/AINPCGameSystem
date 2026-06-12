package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.mapper.WorldSettingMapper;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorldSettingServiceImpl implements WorldSettingService {
    private final WorldSettingMapper worldSettingMapper;

    public WorldSettingServiceImpl(WorldSettingMapper worldSettingMapper) {
        this.worldSettingMapper = worldSettingMapper;
    }

    @Override
    public List<WorldSetting> listAll() {
        return worldSettingMapper.selectList(null);
    }

    @Override
    public WorldSetting getById(Long id) {
        return worldSettingMapper.selectById(id);
    }

    @Override
    public void add(WorldSetting worldSetting) {
        worldSettingMapper.insert(worldSetting);
    }

    @Override
    public void update(WorldSetting worldSetting) {
        worldSettingMapper.updateById(worldSetting);
    }

    @Override
    public void deleteById(Long id) {
        worldSettingMapper.deleteById(id);
    }
}
