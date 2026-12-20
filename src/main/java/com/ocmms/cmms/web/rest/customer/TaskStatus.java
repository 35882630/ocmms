package com.ocmms.cmms.web.rest.customer;

public enum TaskStatus {
    PENDING("pending", "待办"), // 未签收，在候选组池中
    CLAIMED("claimed", "已签收"), // 已 claim，assignee 有值，未完成
    COMPLETED("completed", "已完成"), // HistoricTaskInstance 存在，endTime 有值
    DELEGATED("delegated", "已委派"), // DelegationState = PENDING
    CANCELED("canceled", "已取消"); // 流程被终止，任务随之结束

    private final String code;
    private final String desc;

    TaskStatus(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
