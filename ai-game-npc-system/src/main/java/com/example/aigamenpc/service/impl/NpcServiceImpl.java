package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.mapper.NpcMapper;
import com.example.aigamenpc.service.NpcService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NpcServiceImpl implements NpcService {
    private final NpcMapper npcMapper;

    public NpcServiceImpl(NpcMapper npcMapper) {
        this.npcMapper = npcMapper;
    }

    @Override
    public List<Npc> listAll() {
        return npcMapper.selectList(null);
    }

    @Override
    public Npc getById(Long id) {
        return npcMapper.selectById(id);
    }

    @Override
    public void add(Npc npc) {
        npcMapper.insert(npc);
    }

    @Override
    public void update(Npc npc) {
        npcMapper.updateById(npc);
    }

    @Override
    public void deleteById(Long id) {
        npcMapper.deleteById(id);
    }
}
