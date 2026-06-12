package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class WorldSetting {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String eraBackground;
    private String mainFactions;
    private String coreConflict;
    private String importantLocations;
    private String historyEvents;
    private String forbiddenRules;
    private String style;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
