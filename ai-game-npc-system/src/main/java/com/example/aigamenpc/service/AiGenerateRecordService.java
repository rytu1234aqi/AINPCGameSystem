package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.AiGenerateRecord;
import java.util.List;

public interface AiGenerateRecordService {
    List<AiGenerateRecord> listAll();

    AiGenerateRecord getById(Long id);
}
