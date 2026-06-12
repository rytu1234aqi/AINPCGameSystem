package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Npc {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String identity;
    private String personality;
    private String faction;
    private String background;
    private String speechStyle;
    private String location;
    private String relationWithPlayer;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
