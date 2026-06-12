package com.example.aigamenpc.enums;

public enum QuestStatus {
    NOT_STARTED("未触发"),
    TRIGGERED("已触发"),
    IN_PROGRESS("进行中"),
    READY_SUBMIT("可提交"),
    COMPLETED("已完成"),
    FAILED("已失败");

    private final String desc;

    QuestStatus(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }
}
