package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AiGenerateRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String generateType;
    private String inputText;
    private String promptText;
    private String resultText;
    private Integer adopted;
    private Integer versionNo;
    private LocalDateTime createTime;
}
