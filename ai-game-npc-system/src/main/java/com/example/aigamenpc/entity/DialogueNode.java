package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DialogueNode {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long npcId;
    private Long questId;
    private String nodeTitle;
    private String npcLine;
    private Integer isStart;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
