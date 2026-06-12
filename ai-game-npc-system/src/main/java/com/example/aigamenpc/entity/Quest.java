package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Quest {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String questType;
    private String background;
    private String objective;
    private String preconditionText;
    private String completionCondition;
    private String failureCondition;
    private String reward;
    private Long npcId;
    private Long worldId;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
