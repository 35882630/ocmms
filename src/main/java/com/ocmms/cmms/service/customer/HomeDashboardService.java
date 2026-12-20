package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.ShortMessage;
import com.ocmms.cmms.domain.WorkPermitApproval;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.enumeration.MessageType;
import com.ocmms.cmms.domain.enumeration.PermitApprovalStatus;
import com.ocmms.cmms.repository.ShortMessageRepository;
import com.ocmms.cmms.repository.WorkPermitApprovalRepository;
import com.ocmms.cmms.repository.WorkTaskRepository;
import com.ocmms.cmms.service.dto.HomeDashboardDTO;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class HomeDashboardService {

    private static final int MAX_ITEMS_PER_SECTION = 5;
    private static final List<MessageType> PUBLIC_MESSAGE_TYPES = List.of(MessageType.NOTICE, MessageType.ALARM);

    private final ShortMessageRepository shortMessageRepository;
    private final WorkTaskRepository workTaskRepository;
    private final WorkPermitApprovalRepository workPermitApprovalRepository;

    public HomeDashboardService(
        ShortMessageRepository shortMessageRepository,
        WorkTaskRepository workTaskRepository,
        WorkPermitApprovalRepository workPermitApprovalRepository
    ) {
        this.shortMessageRepository = shortMessageRepository;
        this.workTaskRepository = workTaskRepository;
        this.workPermitApprovalRepository = workPermitApprovalRepository;
    }

    public List<HomeDashboardDTO.Notice> getActivePublicNotices() {
        ZonedDateTime now = ZonedDateTime.now(ZoneOffset.UTC);
        return shortMessageRepository.findActivePublicMessages(PUBLIC_MESSAGE_TYPES, now, noticePage()).map(this::toNotice).getContent();
    }

    public HomeDashboardDTO getDashboard(String login) {
        ZonedDateTime now = ZonedDateTime.now(ZoneOffset.UTC);
        List<HomeDashboardDTO.Notice> notices = shortMessageRepository
            .findActivePublicMessages(PUBLIC_MESSAGE_TYPES, now, noticePage())
            .map(this::toNotice)
            .getContent();

        List<HomeDashboardDTO.Task> tasks = workTaskRepository
            .findAllByOwner_User_LoginAndActualCompletionDateIsNullOrderByIdDesc(login, taskPage())
            .map(this::toTask)
            .getContent();

        List<HomeDashboardDTO.Approval> approvals = workPermitApprovalRepository
            .findAllByReviewer_User_LoginAndStatus(login, PermitApprovalStatus.PENDING, approvalPage())
            .map(this::toApproval)
            .getContent();

        return new HomeDashboardDTO(notices, tasks, approvals);
    }

    private HomeDashboardDTO.Notice toNotice(ShortMessage message) {
        return new HomeDashboardDTO.Notice(message.getId(), message.getMessage(), message.getMessageType(), message.getCreatedDate());
    }

    private HomeDashboardDTO.Task toTask(WorkTask task) {
        String statusCode = task.getObservationStatus() == null ? null : task.getObservationStatus().getCode();
        return new HomeDashboardDTO.Task(
            task.getId(),
            task.getTaskNumber(),
            task.getDescription(),
            task.getPlannedCompletionDate(),
            statusCode
        );
    }

    private HomeDashboardDTO.Approval toApproval(WorkPermitApproval approval) {
        return new HomeDashboardDTO.Approval(
            approval.getId(),
            approval.getStepNumber(),
            approval.getStage(),
            approval.getAssignedAt(),
            approval.getWorkPermit().getPermitNumber(),
            approval.getWorkPermit().getTitle()
        );
    }

    private Pageable noticePage() {
        return PageRequest.of(0, MAX_ITEMS_PER_SECTION, Sort.by(Sort.Order.desc("createdDate"), Sort.Order.desc("id")));
    }

    private Pageable taskPage() {
        return PageRequest.of(0, MAX_ITEMS_PER_SECTION, Sort.by(Sort.Order.asc("plannedCompletionDate").nullsLast(), Sort.Order.asc("id")));
    }

    private Pageable approvalPage() {
        return PageRequest.of(0, MAX_ITEMS_PER_SECTION, Sort.by(Sort.Order.asc("assignedAt"), Sort.Order.asc("id")));
    }
}
