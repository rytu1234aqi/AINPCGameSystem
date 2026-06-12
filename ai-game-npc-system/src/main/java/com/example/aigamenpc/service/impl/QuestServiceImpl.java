package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.mapper.QuestMapper;
import com.example.aigamenpc.service.QuestService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class QuestServiceImpl implements QuestService {

    private final QuestMapper questMapper;

    public QuestServiceImpl(QuestMapper questMapper) {
        this.questMapper = questMapper;
    }

    @Override
    public List<Quest> listAll() {
        return questMapper.selectList(null);
    }

    @Override
    public Quest getById(Long id) {
        return questMapper.selectById(id);
    }

    @Override
    public void add(Quest quest) {
        if (quest.getStatus() == null || quest.getStatus().isEmpty()) {
            quest.setStatus("NOT_STARTED");
        }
        questMapper.insert(quest);
    }

    @Override
    public void update(Quest quest) {
        questMapper.updateById(quest);
    }

    @Override
    public void deleteById(Long id) {
        questMapper.deleteById(id);
    }

    @Override
    public void changeStatus(Long questId, String targetStatus) {
        Quest quest = questMapper.selectById(questId);
        if (quest == null) {
            throw new RuntimeException("任务不存在");
        }

        String currentStatus = quest.getStatus();

        boolean canChange = canTransition(currentStatus, targetStatus);
        if (!canChange) {
            throw new RuntimeException("非法的状态流转: " + currentStatus + " -> " + targetStatus);
        }

        quest.setStatus(targetStatus);
        quest.setUpdateTime(LocalDateTime.now());
        questMapper.updateById(quest);
    }

    private boolean canTransition(String current, String target) {
        if ("NOT_STARTED".equals(current) && "TRIGGERED".equals(target))
            return true;
        if ("TRIGGERED".equals(current) && "IN_PROGRESS".equals(target))
            return true;
        if ("IN_PROGRESS".equals(current) && "READY_SUBMIT".equals(target))
            return true;
        if ("READY_SUBMIT".equals(current) && "COMPLETED".equals(target))
            return true;
        if ("IN_PROGRESS".equals(current) && "FAILED".equals(target))
            return true;
        return false;
    }
}
