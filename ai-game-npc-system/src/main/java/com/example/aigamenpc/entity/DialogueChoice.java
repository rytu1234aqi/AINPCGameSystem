package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DialogueChoice {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long nodeId;
    private String choiceText;
    private String npcResponse;
    private Long nextNodeId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
