package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.MessageType;
import com.ocmms.cmms.domain.enumeration.PermitApprovalStage;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.List;

public record HomeDashboardDTO(List<Notice> notices, List<Task> tasks, List<Approval> approvals) {
    public record Notice(Long id, String message, MessageType messageType, Instant createdDate) {}

    public record Task(Long id, String taskNumber, String description, ZonedDateTime plannedCompletionDate, String observationStatusCode) {}

    public record Approval(
        Long id,
        Integer stepNumber,
        PermitApprovalStage stage,
        ZonedDateTime assignedAt,
        String permitNumber,
        String permitTitle
    ) {}
}
