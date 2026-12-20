package com.ocmms.cmms.web.rest.customer;

import com.ocmms.cmms.domain.User;
import com.ocmms.cmms.domain.enumeration.LotoStatus;
import com.ocmms.cmms.security.SecurityUtils;
import com.ocmms.cmms.service.LotoLabelInformationService;
import com.ocmms.cmms.service.OrganizationMemberService;
import com.ocmms.cmms.service.UserService;
import com.ocmms.cmms.service.customer.TaskDTO;
import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import jakarta.validation.Valid;
import java.time.ZonedDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/loto")
public class FlowableLotoController {

    private static final Logger LOG = LoggerFactory.getLogger(FlowableLotoController.class);
    private final RuntimeService runtimeService;
    private final TaskService taskService;
    private final LotoLabelInformationService lotoLabelInformationService;
    private final UserService userService;
    private final OrganizationMemberService organizationMemberService;
    private final RepositoryService repositoryService;

    public FlowableLotoController(
        RuntimeService runtimeService,
        TaskService taskService,
        LotoLabelInformationService lotoLabelInformationService,
        UserService userService,
        OrganizationMemberService organizationMemberService,
        RepositoryService repositoryService
    ) {
        this.runtimeService = runtimeService;
        this.taskService = taskService;
        this.lotoLabelInformationService = lotoLabelInformationService;
        this.userService = userService;
        this.organizationMemberService = organizationMemberService;
        this.repositoryService = repositoryService;
    }

    @PostMapping("/init")
    public String init() {
        //repositoryService.deleteDeployment(repositoryService.createDeploymentQuery().deploymentKey("lotoApprovalProcess").singleResult().getParentDeploymentId(),true);
        repositoryService.createDeployment().key("lotoApprovalProcess").deploy();
        return "success";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        repositoryService.deleteDeployment(id, true);
        //repositoryService.createDeployment().key("lotoApprovalProcess").deploy();
        return "success";
    }

    @PostMapping("/start")
    public ResponseEntity<String> start(@Valid @RequestBody ProcessData processData) {
        Long businessId = processData.getBusinessId();
        if (businessId == null) {
            return ResponseEntity.badRequest().body("业务ID不能为空");
        }

        String businessKey = String.valueOf(businessId);
        long activeInstanceCount = runtimeService
            .createProcessInstanceQuery()
            .processDefinitionKey("lotoApprovalProcess")
            .processInstanceBusinessKey(businessKey)
            .active()
            .count();
        if (activeInstanceCount > 0) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("该记录已有正在进行的审批流程");
        }

        Optional<LotoLabelInformationDTO> lotoLabelInformationDTOOptional = lotoLabelInformationService.findOne(businessId);

        if (lotoLabelInformationDTOOptional.isPresent()) {
            LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationDTOOptional.orElse(null);
            lotoLabelInformationDTO.setProcessComment(processData.getComment());
            lotoLabelInformationDTO.setStatus(LotoStatus.DRAFT);
            // 2. 启动流程，businessKey 关联业务 ID
            ProcessInstance instance = runtimeService.startProcessInstanceByKey(
                "lotoApprovalProcess",
                String.valueOf(lotoLabelInformationDTO.getId()), // businessKey
                Map.of("initiator", getUsername())
            );
            lotoLabelInformationDTO.setDevelopedBy(getOrganizationMemberDTO());
            lotoLabelInformationDTO.setReviewedBy(null);
            lotoLabelInformationDTO.setReleasedBy(null);
            //lotoLabelInformationDTO.setProcessInstanceId(instance.getId());
            lotoLabelInformationService.update(lotoLabelInformationDTO);
            return ResponseEntity.ok("流程已启动，业务ID=" + lotoLabelInformationDTO.getId());
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "没有业务ID=" + businessId + "数据");
        }
    }

    public OrganizationMemberDTO getOrganizationMemberDTO() {
        Optional<User> userOptional = userService.getUserWithAuthoritiesByLogin(getUsername());
        return userOptional.map(user -> organizationMemberService.findOne(user.getId()).orElse(null)).orElse(null);
    }

    @PostMapping("/complete")
    @Transactional
    public String complete(@Valid @RequestBody ProcessData processData) {
        String username = SecurityUtils.getCurrentUserLogin().orElseThrow(() ->
            new AccessDeniedException("Authenticated user is required.")
        );
        if (
            processData.getTaskId() == null ||
            processData.getTaskId().isBlank() ||
            processData.getBusinessId() == null ||
            (processData.getApprovalAction() != ApprovalAction.APPROVE && processData.getApprovalAction() != ApprovalAction.REJECT)
        ) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Task, business ID and approval action are required.");
        }

        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey("lotoApprovalProcess")
            .taskId(processData.getTaskId())
            .singleResult();
        if (task == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "LOTO task not found.");
        }
        boolean eligible = username.equals(task.getAssignee());
        if (task.getAssignee() == null) {
            eligible = taskService.createTaskQuery().taskId(task.getId()).taskCandidateUser(username).singleResult() != null;
            List<String> roles = getRoles();
            if (!eligible && !roles.isEmpty()) {
                eligible = taskService.createTaskQuery().taskId(task.getId()).taskCandidateGroupIn(roles).singleResult() != null;
            }
        }
        if (!eligible) {
            throw new AccessDeniedException("User is not eligible to complete this task.");
        }

        ProcessInstance instance = runtimeService
            .createProcessInstanceQuery()
            .processInstanceId(task.getProcessInstanceId())
            .singleResult();
        if (instance == null || !String.valueOf(processData.getBusinessId()).equals(instance.getBusinessKey())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Task does not match the business ID.");
        }
        String taskKey = task.getTaskDefinitionKey();
        if (!List.of("devSubmit", "reviewTask", "approvalTask").contains(taskKey)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported LOTO task.");
        }
        if ("devSubmit".equals(taskKey) && processData.getApprovalAction() != ApprovalAction.APPROVE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The submission task cannot be rejected.");
        }
        LotoLabelInformationDTO label = lotoLabelInformationService
            .findOne(processData.getBusinessId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "LOTO label not found."));
        if (task.getAssignee() == null) {
            taskService.claim(task.getId(), username);
        }
        String comment = processData.getComment() == null ? "" : processData.getComment();
        label.setProcessComment(comment);
        if ("devSubmit".equals(taskKey)) {
            label.setDevelopedBy(getOrganizationMemberDTO());
            label.setDevelopedDate(ZonedDateTime.now());
            label.setStatus(LotoStatus.REVIEWING);
        } else if ("reviewTask".equals(taskKey)) {
            label.setReviewedDate(ZonedDateTime.now());
            label.setReviewedBy(getOrganizationMemberDTO());
            label.setStatus(processData.getApprovalAction() == ApprovalAction.APPROVE ? LotoStatus.APPROVING : LotoStatus.REJECTED);
        } else {
            label.setReleasedDate(ZonedDateTime.now());
            label.setReleasedBy(getOrganizationMemberDTO());
            if (processData.getApprovalAction() == ApprovalAction.APPROVE) {
                label.setStatus(LotoStatus.COMPLETED);
            } else {
                label.setStatus(LotoStatus.REJECTED);
                label.setReviewedBy(null);
            }
        }
        lotoLabelInformationService.update(label);
        taskService.complete(task.getId(), Map.of("approvalResult", processData.getApprovalAction().name(), "comment", comment));
        return "task id" + processData.getTaskId();
    }

    @PostMapping("/claim/{taskId}")
    public ResponseEntity<List<TaskDTO>> claim(
        @PathVariable String taskId,
        @RequestParam String result,
        @RequestParam(required = false) Long businessId
    ) {
        taskService.claim(taskId, getUsername());
        return getTasks();
    }

    @PostMapping("/tasks")
    public ResponseEntity<List<TaskDTO>> getTasks() {
        List<String> userRoles = getRoles();
        List<Task> tasks = taskService.createTaskQuery().taskCandidateGroupIn(userRoles).list();

        List<TaskDTO> candidateTasks = tasks
            .stream()
            .map(task -> {
                TaskDTO dto = new TaskDTO();
                dto.setId(task.getId());
                dto.setName(task.getName());
                dto.setAssignee(task.getAssignee());
                dto.setCreateTime(task.getCreateTime());
                // 不要调用 task.getIdentityLinks() 等懒加载方法，除非你确定在命令上下文内
                return dto;
            })
            .collect(Collectors.toList());

        LOG.info(candidateTasks.toString());

        List<Task> userTasks = taskService.createTaskQuery().taskCandidateOrAssigned(getUsername()).list();

        List<TaskDTO> userNameTasks = userTasks
            .stream()
            .map(task -> {
                TaskDTO dto = new TaskDTO();
                dto.setId(task.getId());
                dto.setName(task.getName());
                dto.setAssignee(task.getAssignee());
                dto.setCreateTime(task.getCreateTime());
                // 不要调用 task.getIdentityLinks() 等懒加载方法，除非你确定在命令上下文内
                return dto;
            })
            .toList();
        LOG.info(userNameTasks.toString());

        candidateTasks.addAll(userNameTasks);
        return ResponseEntity.ok().body(candidateTasks);
    }

    @GetMapping("/dashboard-tasks")
    public List<DashboardTask> getDashboardTasks() {
        String username = SecurityUtils.getCurrentUserLogin().orElseThrow(() ->
            new AccessDeniedException("Authenticated user is required.")
        );
        List<String> roles = getRoles();
        Map<String, Task> tasks = new LinkedHashMap<>();
        taskService
            .createTaskQuery()
            .processDefinitionKey("lotoApprovalProcess")
            .taskCandidateOrAssigned(username)
            .list()
            .forEach(task -> tasks.put(task.getId(), task));
        if (!roles.isEmpty()) {
            taskService
                .createTaskQuery()
                .processDefinitionKey("lotoApprovalProcess")
                .taskCandidateGroupIn(roles)
                .list()
                .stream()
                .filter(task -> task.getAssignee() == null || username.equals(task.getAssignee()))
                .forEach(task -> tasks.put(task.getId(), task));
        }

        return tasks
            .values()
            .stream()
            .map(task -> {
                ProcessInstance instance = runtimeService
                    .createProcessInstanceQuery()
                    .processInstanceId(task.getProcessInstanceId())
                    .singleResult();
                if (instance == null || instance.getBusinessKey() == null) {
                    throw new IllegalStateException("LOTO task has no process business key: " + task.getId());
                }
                Long labelId = Long.valueOf(instance.getBusinessKey());
                LotoLabelInformationDTO label = lotoLabelInformationService
                    .findOne(labelId)
                    .orElseThrow(() -> new IllegalStateException("LOTO task references a missing label: " + labelId));
                List<Long> pointIds = label
                    .getLotoHazardousPoints()
                    .stream()
                    .map(point -> point.getId())
                    .sorted()
                    .toList();
                return new DashboardTask(
                    task.getId(),
                    task.getName(),
                    task.getTaskDefinitionKey(),
                    task.getCreateTime(),
                    labelId,
                    label.getLotoTag(),
                    pointIds
                );
            })
            .toList();
    }

    public record DashboardTask(
        String id,
        String name,
        String taskDefinitionKey,
        java.util.Date createTime,
        Long labelId,
        String labelTag,
        List<Long> hazardousPointIds
    ) {}

    public List<String> getRoles() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            return auth.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());
        } else {
            return null;
        }
    }

    public String getUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            return auth.getName();
        } else {
            return null;
        }
    }

    public OrganizationMemberDTO getOrganizationMemberDTO(Optional<User> userOptional) {
        return userOptional.map(user -> organizationMemberService.findOne(user.getId()).orElse(null)).orElse(null);
    }
}
