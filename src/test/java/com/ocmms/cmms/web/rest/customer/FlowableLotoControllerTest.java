package com.ocmms.cmms.web.rest.customer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ocmms.cmms.domain.enumeration.LotoStatus;
import com.ocmms.cmms.service.LotoLabelInformationService;
import com.ocmms.cmms.service.OrganizationMemberService;
import com.ocmms.cmms.service.UserService;
import com.ocmms.cmms.service.dto.LotoHazardousPointDTO;
import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.ProcessEngineConfiguration;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.engine.runtime.ProcessInstanceQuery;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskQuery;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class FlowableLotoControllerTest {

    @Mock
    private RuntimeService runtimeService;

    @Mock
    private LotoLabelInformationService lotoLabelInformationService;

    @Mock
    private TaskService taskService;

    private FlowableLotoController flowableLotoController;

    @BeforeEach
    void setUp() {
        flowableLotoController = new FlowableLotoController(
            runtimeService,
            taskService,
            lotoLabelInformationService,
            mock(UserService.class),
            mock(OrganizationMemberService.class),
            mock(RepositoryService.class)
        );
    }

    @AfterEach
    void clearAuthentication() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void shouldRejectWorkflowStartWithoutBusinessId() {
        ResponseEntity<String> response = flowableLotoController.start(new ProcessData());

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        verify(runtimeService, never()).createProcessInstanceQuery();
        verify(lotoLabelInformationService, never()).findOne(null);
    }

    @Test
    void shouldPreventStartingAnotherActiveWorkflowForTheSameRecord() {
        ProcessInstanceQuery query = mock(ProcessInstanceQuery.class);
        ProcessData processData = new ProcessData();
        processData.setBusinessId(123L);
        when(runtimeService.createProcessInstanceQuery()).thenReturn(query);
        when(query.processDefinitionKey("lotoApprovalProcess")).thenReturn(query);
        when(query.processInstanceBusinessKey("123")).thenReturn(query);
        when(query.active()).thenReturn(query);
        when(query.count()).thenReturn(1L);

        ResponseEntity<String> response = flowableLotoController.start(processData);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        verify(lotoLabelInformationService, never()).findOne(123L);
    }

    @Test
    void dashboardTasksIncludeUserAndRoleTasksOnlyOnceWithAssociatedPoints() {
        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken("alice", "password", List.of(new SimpleGrantedAuthority("LotoReviewGroup")))
        );
        TaskQuery userQuery = mock(TaskQuery.class);
        TaskQuery roleQuery = mock(TaskQuery.class);
        Task task = mock(Task.class);
        Task otherUsersTask = mock(Task.class);
        ProcessInstanceQuery processQuery = mock(ProcessInstanceQuery.class);
        ProcessInstance process = mock(ProcessInstance.class);
        LotoLabelInformationDTO label = new LotoLabelInformationDTO();
        label.setLotoTag("TAG-123");
        LotoHazardousPointDTO point = new LotoHazardousPointDTO();
        point.setId(42L);
        label.setLotoHazardousPoints(Set.of(point));

        when(taskService.createTaskQuery()).thenReturn(userQuery, roleQuery);
        when(userQuery.processDefinitionKey("lotoApprovalProcess")).thenReturn(userQuery);
        when(userQuery.taskCandidateOrAssigned("alice")).thenReturn(userQuery);
        when(userQuery.list()).thenReturn(List.of(task));
        when(roleQuery.processDefinitionKey("lotoApprovalProcess")).thenReturn(roleQuery);
        when(roleQuery.taskCandidateGroupIn(List.of("LotoReviewGroup"))).thenReturn(roleQuery);
        when(roleQuery.list()).thenReturn(List.of(task, otherUsersTask));
        when(otherUsersTask.getAssignee()).thenReturn("bob");
        when(task.getId()).thenReturn("task-1");
        when(task.getName()).thenReturn("Review");
        when(task.getProcessInstanceId()).thenReturn("process-1");
        when(runtimeService.createProcessInstanceQuery()).thenReturn(processQuery);
        when(processQuery.processInstanceId("process-1")).thenReturn(processQuery);
        when(processQuery.singleResult()).thenReturn(process);
        when(process.getBusinessKey()).thenReturn("123");
        when(lotoLabelInformationService.findOne(123L)).thenReturn(Optional.of(label));

        assertThat(flowableLotoController.getDashboardTasks())
            .singleElement()
            .satisfies(result -> {
                assertThat(result.id()).isEqualTo("task-1");
                assertThat(result.labelId()).isEqualTo(123L);
                assertThat(result.labelTag()).isEqualTo("TAG-123");
                assertThat(result.hazardousPointIds()).containsExactly(42L);
            });
    }

    @Test
    void dashboardTasksDoNotQueryAnEmptyRoleList() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("alice", "password", List.of()));
        TaskQuery query = mock(TaskQuery.class);
        when(taskService.createTaskQuery()).thenReturn(query);
        when(query.processDefinitionKey("lotoApprovalProcess")).thenReturn(query);
        when(query.taskCandidateOrAssigned("alice")).thenReturn(query);
        when(query.list()).thenReturn(List.of());

        assertThat(flowableLotoController.getDashboardTasks()).isEmpty();
        verify(query, never()).taskCandidateGroupIn(List.of());
    }

    @ParameterizedTest
    @EnumSource(value = ApprovalAction.class, names = { "APPROVE", "REJECT" })
    void completesEligibleRoleTaskWithAStringGatewayDecision(ApprovalAction action) {
        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken("alice", "password", List.of(new SimpleGrantedAuthority("LotoReviewGroup")))
        );
        TaskQuery query = mock(TaskQuery.class);
        Task task = mock(Task.class);
        when(taskService.createTaskQuery()).thenReturn(query);
        when(query.processDefinitionKey("lotoApprovalProcess")).thenReturn(query);
        when(query.taskId("task-1")).thenReturn(query);
        when(query.taskCandidateUser("alice")).thenReturn(query);
        when(query.taskCandidateGroupIn(List.of("LotoReviewGroup"))).thenReturn(query);
        when(query.singleResult()).thenReturn(task, null, task);
        when(task.getId()).thenReturn("task-1");
        when(task.getProcessInstanceId()).thenReturn("process-1");
        when(task.getTaskDefinitionKey()).thenReturn("reviewTask");
        ProcessInstanceQuery processQuery = mock(ProcessInstanceQuery.class);
        ProcessInstance process = mock(ProcessInstance.class);
        when(runtimeService.createProcessInstanceQuery()).thenReturn(processQuery);
        when(processQuery.processInstanceId("process-1")).thenReturn(processQuery);
        when(processQuery.singleResult()).thenReturn(process);
        when(process.getBusinessKey()).thenReturn("123");
        LotoLabelInformationDTO label = new LotoLabelInformationDTO();
        when(lotoLabelInformationService.findOne(123L)).thenReturn(Optional.of(label));
        ProcessData data = new ProcessData();
        data.setTaskId("task-1");
        data.setBusinessId(123L);
        data.setApprovalAction(action);

        flowableLotoController.complete(data);

        assertThat(label.getStatus()).isEqualTo(action == ApprovalAction.APPROVE ? LotoStatus.APPROVING : LotoStatus.REJECTED);
        assertThat(label.getProcessComment()).isEmpty();
        verify(taskService).claim("task-1", "alice");
        verify(taskService).complete("task-1", Map.of("approvalResult", action.name(), "comment", ""));
        verify(lotoLabelInformationService).update(label);
    }

    @Test
    void completesAssignedFinalApprovalWithoutManuallyChangingTheOptimisticLockVersion() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("alice", "password", List.of()));
        TaskQuery query = mock(TaskQuery.class);
        Task task = mock(Task.class);
        when(taskService.createTaskQuery()).thenReturn(query);
        when(query.processDefinitionKey("lotoApprovalProcess")).thenReturn(query);
        when(query.taskId("task-1")).thenReturn(query);
        when(query.singleResult()).thenReturn(task);
        when(task.getAssignee()).thenReturn("alice");
        when(task.getProcessInstanceId()).thenReturn("process-1");
        when(task.getTaskDefinitionKey()).thenReturn("approvalTask");
        when(task.getId()).thenReturn("task-1");
        ProcessInstanceQuery processQuery = mock(ProcessInstanceQuery.class);
        ProcessInstance process = mock(ProcessInstance.class);
        when(runtimeService.createProcessInstanceQuery()).thenReturn(processQuery);
        when(processQuery.processInstanceId("process-1")).thenReturn(processQuery);
        when(processQuery.singleResult()).thenReturn(process);
        when(process.getBusinessKey()).thenReturn("123");
        LotoLabelInformationDTO label = new LotoLabelInformationDTO();
        label.setVersion(7L);
        when(lotoLabelInformationService.findOne(123L)).thenReturn(Optional.of(label));
        ProcessData data = new ProcessData();
        data.setTaskId("task-1");
        data.setBusinessId(123L);
        data.setApprovalAction(ApprovalAction.APPROVE);
        data.setComment("Approved");

        flowableLotoController.complete(data);

        assertThat(label.getStatus()).isEqualTo(LotoStatus.COMPLETED);
        assertThat(label.getVersion()).isEqualTo(7L);
        verify(taskService, never()).claim(anyString(), anyString());
        verify(taskService).complete("task-1", Map.of("approvalResult", "APPROVE", "comment", "Approved"));
    }

    @Test
    void rejectsAnotherUsersTaskWithoutChangingTheLabel() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("alice", "password", List.of()));
        TaskQuery query = mock(TaskQuery.class);
        Task task = mock(Task.class);
        when(taskService.createTaskQuery()).thenReturn(query);
        when(query.processDefinitionKey("lotoApprovalProcess")).thenReturn(query);
        when(query.taskId("task-1")).thenReturn(query);
        when(query.singleResult()).thenReturn(task);
        when(task.getAssignee()).thenReturn("bob");
        ProcessData data = new ProcessData();
        data.setTaskId("task-1");
        data.setBusinessId(123L);
        data.setApprovalAction(ApprovalAction.APPROVE);

        assertThatThrownBy(() -> flowableLotoController.complete(data)).isInstanceOf(AccessDeniedException.class);
        verify(lotoLabelInformationService, never()).update(any());
        verify(taskService, never()).complete(anyString(), anyMap());
    }

    @Test
    void rejectsMismatchedBusinessIdsAndDeveloperRejections() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("alice", "password", List.of()));
        TaskQuery query = mock(TaskQuery.class);
        Task task = mock(Task.class);
        when(taskService.createTaskQuery()).thenReturn(query);
        when(query.processDefinitionKey("lotoApprovalProcess")).thenReturn(query);
        when(query.taskId("task-1")).thenReturn(query);
        when(query.singleResult()).thenReturn(task);
        when(task.getAssignee()).thenReturn("alice");
        when(task.getProcessInstanceId()).thenReturn("process-1");
        ProcessInstanceQuery processQuery = mock(ProcessInstanceQuery.class);
        ProcessInstance process = mock(ProcessInstance.class);
        when(runtimeService.createProcessInstanceQuery()).thenReturn(processQuery);
        when(processQuery.processInstanceId("process-1")).thenReturn(processQuery);
        when(processQuery.singleResult()).thenReturn(process);
        when(process.getBusinessKey()).thenReturn("999", "123");
        ProcessData data = new ProcessData();
        data.setTaskId("task-1");
        data.setBusinessId(123L);
        data.setApprovalAction(ApprovalAction.REJECT);

        assertThatThrownBy(() -> flowableLotoController.complete(data)).isInstanceOf(ResponseStatusException.class);
        when(task.getTaskDefinitionKey()).thenReturn("devSubmit");
        assertThatThrownBy(() -> flowableLotoController.complete(data)).isInstanceOf(ResponseStatusException.class);
        verify(lotoLabelInformationService, never()).update(any());
        verify(taskService, never()).complete(anyString(), anyMap());
    }

    @Test
    void completesAndRejectsTasksThroughTheActualFlowableProcess() {
        ProcessEngine engine = ProcessEngineConfiguration.createStandaloneInMemProcessEngineConfiguration()
            .setJdbcUrl("jdbc:h2:mem:loto-" + UUID.randomUUID() + ";DB_CLOSE_DELAY=0")
            .setDatabaseSchemaUpdate(ProcessEngineConfiguration.DB_SCHEMA_UPDATE_TRUE)
            .buildProcessEngine();
        try {
            engine.getRepositoryService().createDeployment().addClasspathResource("processes/loto-approval-process.bpmn20.xml").deploy();
            ProcessInstance instance = engine
                .getRuntimeService()
                .startProcessInstanceByKey("lotoApprovalProcess", "123", Map.of("initiator", "alice"));
            LotoLabelInformationDTO label = new LotoLabelInformationDTO();
            when(lotoLabelInformationService.findOne(123L)).thenReturn(Optional.of(label));
            FlowableLotoController controller = new FlowableLotoController(
                engine.getRuntimeService(),
                engine.getTaskService(),
                lotoLabelInformationService,
                mock(UserService.class),
                mock(OrganizationMemberService.class),
                engine.getRepositoryService()
            );
            SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("alice", "password", List.of()));
            completeCurrentTask(controller, engine, instance, ApprovalAction.APPROVE);
            assertThat(label.getStatus()).isEqualTo(LotoStatus.REVIEWING);

            SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("reviewer", "password", List.of(new SimpleGrantedAuthority("LotoReviewGroup")))
            );
            assertThat(controller.getDashboardTasks()).hasSize(1);
            completeCurrentTask(controller, engine, instance, ApprovalAction.REJECT);
            assertThat(label.getStatus()).isEqualTo(LotoStatus.REJECTED);
            assertThat(
                engine.getTaskService().createTaskQuery().processInstanceId(instance.getId()).singleResult().getTaskDefinitionKey()
            ).isEqualTo("devSubmit");

            SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("alice", "password", List.of()));
            completeCurrentTask(controller, engine, instance, ApprovalAction.APPROVE);
            SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("reviewer", "password", List.of(new SimpleGrantedAuthority("LotoReviewGroup")))
            );
            completeCurrentTask(controller, engine, instance, ApprovalAction.APPROVE);
            assertThat(label.getStatus()).isEqualTo(LotoStatus.APPROVING);
            assertThat(
                engine.getTaskService().createTaskQuery().processInstanceId(instance.getId()).singleResult().getTaskDefinitionKey()
            ).isEqualTo("approvalTask");

            SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("approver", "password", List.of(new SimpleGrantedAuthority("LotoApprovalGroup")))
            );
            completeCurrentTask(controller, engine, instance, ApprovalAction.APPROVE);
            assertThat(label.getStatus()).isEqualTo(LotoStatus.COMPLETED);
            assertThat(engine.getRuntimeService().createProcessInstanceQuery().processInstanceId(instance.getId()).singleResult()).isNull();
        } finally {
            engine.close();
        }
    }

    private void completeCurrentTask(
        FlowableLotoController controller,
        ProcessEngine engine,
        ProcessInstance instance,
        ApprovalAction action
    ) {
        Task task = engine.getTaskService().createTaskQuery().processInstanceId(instance.getId()).singleResult();
        ProcessData data = new ProcessData();
        data.setTaskId(task.getId());
        data.setBusinessId(123L);
        data.setApprovalAction(action);
        data.setComment("Checked");
        controller.complete(data);
    }
}
