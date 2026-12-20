package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ocmms.cmms.domain.ObservationStatus;
import com.ocmms.cmms.domain.ShortMessage;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.domain.WorkPermitApproval;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.enumeration.MessageType;
import com.ocmms.cmms.domain.enumeration.PermitApprovalStage;
import com.ocmms.cmms.domain.enumeration.PermitApprovalStatus;
import com.ocmms.cmms.repository.ShortMessageRepository;
import com.ocmms.cmms.repository.WorkPermitApprovalRepository;
import com.ocmms.cmms.repository.WorkTaskRepository;
import com.ocmms.cmms.service.customer.HomeDashboardService;
import com.ocmms.cmms.service.dto.HomeDashboardDTO;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class HomeDashboardServiceTest {

    @Mock
    private ShortMessageRepository shortMessageRepository;

    @Mock
    private WorkTaskRepository workTaskRepository;

    @Mock
    private WorkPermitApprovalRepository workPermitApprovalRepository;

    private HomeDashboardService homeDashboardService;

    @BeforeEach
    void setUp() {
        homeDashboardService = new HomeDashboardService(shortMessageRepository, workTaskRepository, workPermitApprovalRepository);
    }

    @Test
    void shouldReturnCurrentUsersNoticesTasksAndPendingApprovals() {
        ShortMessage notice = new ShortMessage();
        notice.setId(1L);
        notice.setMessage("Planned maintenance");
        notice.setMessageType(MessageType.NOTICE);
        notice.setCreatedDate(Instant.parse("2026-01-01T00:00:00Z"));

        WorkTask task = new WorkTask();
        task.setId(2L);
        task.setTaskNumber("WO-2");
        task.setDescription("Inspect pump");
        task.setObservationStatus(new ObservationStatus().code("NEW"));

        WorkPermit permit = new WorkPermit();
        permit.setPermitNumber("WP-3");
        permit.setTitle("Hot work");
        WorkPermitApproval approval = new WorkPermitApproval();
        approval.setId(3L);
        approval.setStepNumber(1);
        approval.setStage(PermitApprovalStage.SAFETY);
        approval.setAssignedAt(ZonedDateTime.ofInstant(Instant.parse("2026-01-02T00:00:00Z"), ZoneOffset.UTC));
        approval.setWorkPermit(permit);

        when(shortMessageRepository.findActivePublicMessages(eq(List.of(MessageType.NOTICE, MessageType.ALARM)), any(), any())).thenReturn(
            new PageImpl<>(List.of(notice))
        );
        when(
            workTaskRepository.findAllByOwner_User_LoginAndActualCompletionDateIsNullOrderByIdDesc(eq("alice"), any(Pageable.class))
        ).thenReturn(new PageImpl<>(List.of(task)));
        when(
            workPermitApprovalRepository.findAllByReviewer_User_LoginAndStatus(
                eq("alice"),
                eq(PermitApprovalStatus.PENDING),
                any(Pageable.class)
            )
        ).thenReturn(new PageImpl<>(List.of(approval)));

        HomeDashboardDTO dashboard = homeDashboardService.getDashboard("alice");

        assertThat(dashboard.notices()).extracting(HomeDashboardDTO.Notice::message).containsExactly("Planned maintenance");
        assertThat(dashboard.tasks()).extracting(HomeDashboardDTO.Task::taskNumber).containsExactly("WO-2");
        assertThat(dashboard.approvals()).extracting(HomeDashboardDTO.Approval::permitNumber).containsExactly("WP-3");
        verify(workTaskRepository).findAllByOwner_User_LoginAndActualCompletionDateIsNullOrderByIdDesc(eq("alice"), any(Pageable.class));
        verify(workPermitApprovalRepository).findAllByReviewer_User_LoginAndStatus(
            eq("alice"),
            eq(PermitApprovalStatus.PENDING),
            any(Pageable.class)
        );
    }
}
