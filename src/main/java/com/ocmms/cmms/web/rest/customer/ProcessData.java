package com.ocmms.cmms.web.rest.customer;

public class ProcessData {

    private String comment;
    private ApprovalAction approvalAction;
    private String content;
    private String taskId;
    private Long businessId;

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public ApprovalAction getApprovalAction() {
        return approvalAction;
    }

    public void setApprovalAction(ApprovalAction approvalAction) {
        this.approvalAction = approvalAction;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public Long getBusinessId() {
        return businessId;
    }

    public void setBusinessId(Long businessId) {
        this.businessId = businessId;
    }
}
