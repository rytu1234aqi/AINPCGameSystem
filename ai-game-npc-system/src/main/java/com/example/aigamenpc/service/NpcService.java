package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.Npc;
import java.util.List;

public interface NpcService {
    List<Npc> listAll();
    Npc getById(Long id);
    void add(Npc npc);
    void update(Npc npc);
    void deleteById(Long id);
}
