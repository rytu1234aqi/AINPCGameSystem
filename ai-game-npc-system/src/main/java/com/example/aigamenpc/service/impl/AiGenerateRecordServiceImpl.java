package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.AiGenerateRecord;
import com.example.aigamenpc.mapper.AiGenerateRecordMapper;
import com.example.aigamenpc.service.AiGenerateRecordService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AiGenerateRecordServiceImpl implements AiGenerateRecordService {
    private final AiGenerateRecordMapper aiGenerateRecordMapper;

    public AiGenerateRecordServiceImpl(AiGenerateRecordMapper aiGenerateRecordMapper) {
        this.aiGenerateRecordMapper = aiGenerateRecordMapper;
    }

    @Override
    public List<AiGenerateRecord> listAll() {
        return aiGenerateRecordMapper.selectList(null);
    }

    @Override
    public AiGenerateRecord getById(Long id) {
        return aiGenerateRecordMapper.selectById(id);
    }
}
