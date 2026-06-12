package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.Quest;
import java.util.List;

public interface QuestService {
    List<Quest> listAll();

    Quest getById(Long id);

    void add(Quest quest);

    void update(Quest quest);

    void deleteById(Long id);

    void changeStatus(Long questId, String targetStatus);
}
