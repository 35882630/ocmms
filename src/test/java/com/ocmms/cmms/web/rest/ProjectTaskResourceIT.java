package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProjectTaskAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectPlan;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import com.ocmms.cmms.domain.enumeration.ProjectTaskStatus;
import com.ocmms.cmms.domain.enumeration.ProjectTaskType;
import com.ocmms.cmms.repository.ProjectTaskRepository;
import com.ocmms.cmms.service.ProjectTaskService;
import com.ocmms.cmms.service.dto.ProjectTaskDTO;
import com.ocmms.cmms.service.mapper.ProjectTaskMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link ProjectTaskResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProjectTaskResourceIT {

    private static final String DEFAULT_TASK_CODE = "AAAAAAAAAA";
    private static final String UPDATED_TASK_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_WBS_CODE = "AAAAAAAAAA";
    private static final String UPDATED_WBS_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final ProjectTaskType DEFAULT_TASK_TYPE = ProjectTaskType.TASK;
    private static final ProjectTaskType UPDATED_TASK_TYPE = ProjectTaskType.MILESTONE;

    private static final ProjectTaskStatus DEFAULT_STATUS = ProjectTaskStatus.NOT_STARTED;
    private static final ProjectTaskStatus UPDATED_STATUS = ProjectTaskStatus.IN_PROGRESS;

    private static final ProjectPriority DEFAULT_PRIORITY = ProjectPriority.LOW;
    private static final ProjectPriority UPDATED_PRIORITY = ProjectPriority.MEDIUM;

    private static final Integer DEFAULT_SORT_ORDER = 1;
    private static final Integer UPDATED_SORT_ORDER = 2;
    private static final Integer SMALLER_SORT_ORDER = 1 - 1;

    private static final LocalDate DEFAULT_PLANNED_START = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PLANNED_START = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PLANNED_START = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_PLANNED_FINISH = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PLANNED_FINISH = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PLANNED_FINISH = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_BASELINE_START = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_BASELINE_START = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_BASELINE_START = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_BASELINE_FINISH = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_BASELINE_FINISH = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_BASELINE_FINISH = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_ACTUAL_START = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ACTUAL_START = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_ACTUAL_START = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_ACTUAL_FINISH = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ACTUAL_FINISH = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_ACTUAL_FINISH = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_PROGRESS_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_PROGRESS_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_PROGRESS_PCT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ESTIMATED_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_ESTIMATED_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_ESTIMATED_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ACTUAL_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_ACTUAL_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_ACTUAL_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_PLANNED_COST = new BigDecimal(1);
    private static final BigDecimal UPDATED_PLANNED_COST = new BigDecimal(2);
    private static final BigDecimal SMALLER_PLANNED_COST = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ACTUAL_COST = new BigDecimal(1);
    private static final BigDecimal UPDATED_ACTUAL_COST = new BigDecimal(2);
    private static final BigDecimal SMALLER_ACTUAL_COST = new BigDecimal(1 - 1);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/project-tasks";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProjectTaskRepository projectTaskRepository;

    @Mock
    private ProjectTaskRepository projectTaskRepositoryMock;

    @Autowired
    private ProjectTaskMapper projectTaskMapper;

    @Mock
    private ProjectTaskService projectTaskServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProjectTaskMockMvc;

    private ProjectTask projectTask;

    private ProjectTask insertedProjectTask;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectTask createEntity(EntityManager em) {
        ProjectTask projectTask = new ProjectTask()
            .taskCode(DEFAULT_TASK_CODE)
            .wbsCode(DEFAULT_WBS_CODE)
            .name(DEFAULT_NAME)
            .description(DEFAULT_DESCRIPTION)
            .taskType(DEFAULT_TASK_TYPE)
            .status(DEFAULT_STATUS)
            .priority(DEFAULT_PRIORITY)
            .sortOrder(DEFAULT_SORT_ORDER)
            .plannedStart(DEFAULT_PLANNED_START)
            .plannedFinish(DEFAULT_PLANNED_FINISH)
            .baselineStart(DEFAULT_BASELINE_START)
            .baselineFinish(DEFAULT_BASELINE_FINISH)
            .actualStart(DEFAULT_ACTUAL_START)
            .actualFinish(DEFAULT_ACTUAL_FINISH)
            .progressPct(DEFAULT_PROGRESS_PCT)
            .estimatedHours(DEFAULT_ESTIMATED_HOURS)
            .actualHours(DEFAULT_ACTUAL_HOURS)
            .plannedCost(DEFAULT_PLANNED_COST)
            .actualCost(DEFAULT_ACTUAL_COST)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            project = ProjectResourceIT.createEntity(em);
            em.persist(project);
            em.flush();
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        projectTask.setProject(project);
        // Add required entity
        ProjectPlan projectPlan;
        if (TestUtil.findAll(em, ProjectPlan.class).isEmpty()) {
            projectPlan = ProjectPlanResourceIT.createEntity(em);
            em.persist(projectPlan);
            em.flush();
        } else {
            projectPlan = TestUtil.findAll(em, ProjectPlan.class).getFirst();
        }
        projectTask.setPlan(projectPlan);
        return projectTask;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectTask createUpdatedEntity(EntityManager em) {
        ProjectTask updatedProjectTask = new ProjectTask()
            .taskCode(UPDATED_TASK_CODE)
            .wbsCode(UPDATED_WBS_CODE)
            .name(UPDATED_NAME)
            .description(UPDATED_DESCRIPTION)
            .taskType(UPDATED_TASK_TYPE)
            .status(UPDATED_STATUS)
            .priority(UPDATED_PRIORITY)
            .sortOrder(UPDATED_SORT_ORDER)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .baselineStart(UPDATED_BASELINE_START)
            .baselineFinish(UPDATED_BASELINE_FINISH)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .progressPct(UPDATED_PROGRESS_PCT)
            .estimatedHours(UPDATED_ESTIMATED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .plannedCost(UPDATED_PLANNED_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            project = ProjectResourceIT.createUpdatedEntity(em);
            em.persist(project);
            em.flush();
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        updatedProjectTask.setProject(project);
        // Add required entity
        ProjectPlan projectPlan;
        if (TestUtil.findAll(em, ProjectPlan.class).isEmpty()) {
            projectPlan = ProjectPlanResourceIT.createUpdatedEntity(em);
            em.persist(projectPlan);
            em.flush();
        } else {
            projectPlan = TestUtil.findAll(em, ProjectPlan.class).getFirst();
        }
        updatedProjectTask.setPlan(projectPlan);
        return updatedProjectTask;
    }

    @BeforeEach
    void initTest() {
        projectTask = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProjectTask != null) {
            projectTaskRepository.delete(insertedProjectTask);
            insertedProjectTask = null;
        }
    }

    @Test
    @Transactional
    void createProjectTask() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProjectTask
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);
        var returnedProjectTaskDTO = om.readValue(
            restProjectTaskMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProjectTaskDTO.class
        );

        // Validate the ProjectTask in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProjectTask = projectTaskMapper.toEntity(returnedProjectTaskDTO);
        assertProjectTaskUpdatableFieldsEquals(returnedProjectTask, getPersistedProjectTask(returnedProjectTask));

        insertedProjectTask = returnedProjectTask;
    }

    @Test
    @Transactional
    void createProjectTaskWithExistingId() throws Exception {
        // Create the ProjectTask with an existing ID
        projectTask.setId(1L);
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProjectTaskMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProjectTask in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTaskCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectTask.setTaskCode(null);

        // Create the ProjectTask, which fails.
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        restProjectTaskMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkWbsCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectTask.setWbsCode(null);

        // Create the ProjectTask, which fails.
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        restProjectTaskMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectTask.setName(null);

        // Create the ProjectTask, which fails.
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        restProjectTaskMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTaskTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectTask.setTaskType(null);

        // Create the ProjectTask, which fails.
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        restProjectTaskMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectTask.setStatus(null);

        // Create the ProjectTask, which fails.
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        restProjectTaskMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPriorityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectTask.setPriority(null);

        // Create the ProjectTask, which fails.
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        restProjectTaskMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProjectTasks() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList
        restProjectTaskMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectTask.getId().intValue())))
            .andExpect(jsonPath("$.[*].taskCode").value(hasItem(DEFAULT_TASK_CODE)))
            .andExpect(jsonPath("$.[*].wbsCode").value(hasItem(DEFAULT_WBS_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].taskType").value(hasItem(DEFAULT_TASK_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY.toString())))
            .andExpect(jsonPath("$.[*].sortOrder").value(hasItem(DEFAULT_SORT_ORDER)))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(DEFAULT_PLANNED_START.toString())))
            .andExpect(jsonPath("$.[*].plannedFinish").value(hasItem(DEFAULT_PLANNED_FINISH.toString())))
            .andExpect(jsonPath("$.[*].baselineStart").value(hasItem(DEFAULT_BASELINE_START.toString())))
            .andExpect(jsonPath("$.[*].baselineFinish").value(hasItem(DEFAULT_BASELINE_FINISH.toString())))
            .andExpect(jsonPath("$.[*].actualStart").value(hasItem(DEFAULT_ACTUAL_START.toString())))
            .andExpect(jsonPath("$.[*].actualFinish").value(hasItem(DEFAULT_ACTUAL_FINISH.toString())))
            .andExpect(jsonPath("$.[*].progressPct").value(hasItem(sameNumber(DEFAULT_PROGRESS_PCT))))
            .andExpect(jsonPath("$.[*].estimatedHours").value(hasItem(sameNumber(DEFAULT_ESTIMATED_HOURS))))
            .andExpect(jsonPath("$.[*].actualHours").value(hasItem(sameNumber(DEFAULT_ACTUAL_HOURS))))
            .andExpect(jsonPath("$.[*].plannedCost").value(hasItem(sameNumber(DEFAULT_PLANNED_COST))))
            .andExpect(jsonPath("$.[*].actualCost").value(hasItem(sameNumber(DEFAULT_ACTUAL_COST))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectTasksWithEagerRelationshipsIsEnabled() throws Exception {
        when(projectTaskServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectTaskMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(projectTaskServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectTasksWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(projectTaskServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectTaskMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(projectTaskRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProjectTask() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get the projectTask
        restProjectTaskMockMvc
            .perform(get(ENTITY_API_URL_ID, projectTask.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(projectTask.getId().intValue()))
            .andExpect(jsonPath("$.taskCode").value(DEFAULT_TASK_CODE))
            .andExpect(jsonPath("$.wbsCode").value(DEFAULT_WBS_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.taskType").value(DEFAULT_TASK_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.priority").value(DEFAULT_PRIORITY.toString()))
            .andExpect(jsonPath("$.sortOrder").value(DEFAULT_SORT_ORDER))
            .andExpect(jsonPath("$.plannedStart").value(DEFAULT_PLANNED_START.toString()))
            .andExpect(jsonPath("$.plannedFinish").value(DEFAULT_PLANNED_FINISH.toString()))
            .andExpect(jsonPath("$.baselineStart").value(DEFAULT_BASELINE_START.toString()))
            .andExpect(jsonPath("$.baselineFinish").value(DEFAULT_BASELINE_FINISH.toString()))
            .andExpect(jsonPath("$.actualStart").value(DEFAULT_ACTUAL_START.toString()))
            .andExpect(jsonPath("$.actualFinish").value(DEFAULT_ACTUAL_FINISH.toString()))
            .andExpect(jsonPath("$.progressPct").value(sameNumber(DEFAULT_PROGRESS_PCT)))
            .andExpect(jsonPath("$.estimatedHours").value(sameNumber(DEFAULT_ESTIMATED_HOURS)))
            .andExpect(jsonPath("$.actualHours").value(sameNumber(DEFAULT_ACTUAL_HOURS)))
            .andExpect(jsonPath("$.plannedCost").value(sameNumber(DEFAULT_PLANNED_COST)))
            .andExpect(jsonPath("$.actualCost").value(sameNumber(DEFAULT_ACTUAL_COST)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProjectTasksByIdFiltering() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        Long id = projectTask.getId();

        defaultProjectTaskFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProjectTaskFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProjectTaskFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProjectTasksByTaskCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where taskCode equals to
        defaultProjectTaskFiltering("taskCode.equals=" + DEFAULT_TASK_CODE, "taskCode.equals=" + UPDATED_TASK_CODE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByTaskCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where taskCode in
        defaultProjectTaskFiltering("taskCode.in=" + DEFAULT_TASK_CODE + "," + UPDATED_TASK_CODE, "taskCode.in=" + UPDATED_TASK_CODE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByTaskCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where taskCode is not null
        defaultProjectTaskFiltering("taskCode.specified=true", "taskCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByTaskCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where taskCode contains
        defaultProjectTaskFiltering("taskCode.contains=" + DEFAULT_TASK_CODE, "taskCode.contains=" + UPDATED_TASK_CODE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByTaskCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where taskCode does not contain
        defaultProjectTaskFiltering("taskCode.doesNotContain=" + UPDATED_TASK_CODE, "taskCode.doesNotContain=" + DEFAULT_TASK_CODE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByWbsCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where wbsCode equals to
        defaultProjectTaskFiltering("wbsCode.equals=" + DEFAULT_WBS_CODE, "wbsCode.equals=" + UPDATED_WBS_CODE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByWbsCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where wbsCode in
        defaultProjectTaskFiltering("wbsCode.in=" + DEFAULT_WBS_CODE + "," + UPDATED_WBS_CODE, "wbsCode.in=" + UPDATED_WBS_CODE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByWbsCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where wbsCode is not null
        defaultProjectTaskFiltering("wbsCode.specified=true", "wbsCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByWbsCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where wbsCode contains
        defaultProjectTaskFiltering("wbsCode.contains=" + DEFAULT_WBS_CODE, "wbsCode.contains=" + UPDATED_WBS_CODE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByWbsCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where wbsCode does not contain
        defaultProjectTaskFiltering("wbsCode.doesNotContain=" + UPDATED_WBS_CODE, "wbsCode.doesNotContain=" + DEFAULT_WBS_CODE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where name equals to
        defaultProjectTaskFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllProjectTasksByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where name in
        defaultProjectTaskFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllProjectTasksByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where name is not null
        defaultProjectTaskFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where name contains
        defaultProjectTaskFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllProjectTasksByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where name does not contain
        defaultProjectTaskFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllProjectTasksByTaskTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where taskType equals to
        defaultProjectTaskFiltering("taskType.equals=" + DEFAULT_TASK_TYPE, "taskType.equals=" + UPDATED_TASK_TYPE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByTaskTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where taskType in
        defaultProjectTaskFiltering("taskType.in=" + DEFAULT_TASK_TYPE + "," + UPDATED_TASK_TYPE, "taskType.in=" + UPDATED_TASK_TYPE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByTaskTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where taskType is not null
        defaultProjectTaskFiltering("taskType.specified=true", "taskType.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where status equals to
        defaultProjectTaskFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectTasksByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where status in
        defaultProjectTaskFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectTasksByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where status is not null
        defaultProjectTaskFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByPriorityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where priority equals to
        defaultProjectTaskFiltering("priority.equals=" + DEFAULT_PRIORITY, "priority.equals=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPriorityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where priority in
        defaultProjectTaskFiltering("priority.in=" + DEFAULT_PRIORITY + "," + UPDATED_PRIORITY, "priority.in=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPriorityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where priority is not null
        defaultProjectTaskFiltering("priority.specified=true", "priority.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksBySortOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where sortOrder equals to
        defaultProjectTaskFiltering("sortOrder.equals=" + DEFAULT_SORT_ORDER, "sortOrder.equals=" + UPDATED_SORT_ORDER);
    }

    @Test
    @Transactional
    void getAllProjectTasksBySortOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where sortOrder in
        defaultProjectTaskFiltering("sortOrder.in=" + DEFAULT_SORT_ORDER + "," + UPDATED_SORT_ORDER, "sortOrder.in=" + UPDATED_SORT_ORDER);
    }

    @Test
    @Transactional
    void getAllProjectTasksBySortOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where sortOrder is not null
        defaultProjectTaskFiltering("sortOrder.specified=true", "sortOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksBySortOrderIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where sortOrder is greater than or equal to
        defaultProjectTaskFiltering(
            "sortOrder.greaterThanOrEqual=" + DEFAULT_SORT_ORDER,
            "sortOrder.greaterThanOrEqual=" + UPDATED_SORT_ORDER
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksBySortOrderIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where sortOrder is less than or equal to
        defaultProjectTaskFiltering("sortOrder.lessThanOrEqual=" + DEFAULT_SORT_ORDER, "sortOrder.lessThanOrEqual=" + SMALLER_SORT_ORDER);
    }

    @Test
    @Transactional
    void getAllProjectTasksBySortOrderIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where sortOrder is less than
        defaultProjectTaskFiltering("sortOrder.lessThan=" + UPDATED_SORT_ORDER, "sortOrder.lessThan=" + DEFAULT_SORT_ORDER);
    }

    @Test
    @Transactional
    void getAllProjectTasksBySortOrderIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where sortOrder is greater than
        defaultProjectTaskFiltering("sortOrder.greaterThan=" + SMALLER_SORT_ORDER, "sortOrder.greaterThan=" + DEFAULT_SORT_ORDER);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedStart equals to
        defaultProjectTaskFiltering("plannedStart.equals=" + DEFAULT_PLANNED_START, "plannedStart.equals=" + UPDATED_PLANNED_START);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedStart in
        defaultProjectTaskFiltering(
            "plannedStart.in=" + DEFAULT_PLANNED_START + "," + UPDATED_PLANNED_START,
            "plannedStart.in=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedStart is not null
        defaultProjectTaskFiltering("plannedStart.specified=true", "plannedStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedStart is greater than or equal to
        defaultProjectTaskFiltering(
            "plannedStart.greaterThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.greaterThanOrEqual=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedStart is less than or equal to
        defaultProjectTaskFiltering(
            "plannedStart.lessThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.lessThanOrEqual=" + SMALLER_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedStart is less than
        defaultProjectTaskFiltering("plannedStart.lessThan=" + UPDATED_PLANNED_START, "plannedStart.lessThan=" + DEFAULT_PLANNED_START);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedStart is greater than
        defaultProjectTaskFiltering(
            "plannedStart.greaterThan=" + SMALLER_PLANNED_START,
            "plannedStart.greaterThan=" + DEFAULT_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedFinish equals to
        defaultProjectTaskFiltering("plannedFinish.equals=" + DEFAULT_PLANNED_FINISH, "plannedFinish.equals=" + UPDATED_PLANNED_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedFinish in
        defaultProjectTaskFiltering(
            "plannedFinish.in=" + DEFAULT_PLANNED_FINISH + "," + UPDATED_PLANNED_FINISH,
            "plannedFinish.in=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedFinish is not null
        defaultProjectTaskFiltering("plannedFinish.specified=true", "plannedFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedFinish is greater than or equal to
        defaultProjectTaskFiltering(
            "plannedFinish.greaterThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.greaterThanOrEqual=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedFinish is less than or equal to
        defaultProjectTaskFiltering(
            "plannedFinish.lessThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.lessThanOrEqual=" + SMALLER_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedFinish is less than
        defaultProjectTaskFiltering("plannedFinish.lessThan=" + UPDATED_PLANNED_FINISH, "plannedFinish.lessThan=" + DEFAULT_PLANNED_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedFinish is greater than
        defaultProjectTaskFiltering(
            "plannedFinish.greaterThan=" + SMALLER_PLANNED_FINISH,
            "plannedFinish.greaterThan=" + DEFAULT_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineStart equals to
        defaultProjectTaskFiltering("baselineStart.equals=" + DEFAULT_BASELINE_START, "baselineStart.equals=" + UPDATED_BASELINE_START);
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineStart in
        defaultProjectTaskFiltering(
            "baselineStart.in=" + DEFAULT_BASELINE_START + "," + UPDATED_BASELINE_START,
            "baselineStart.in=" + UPDATED_BASELINE_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineStart is not null
        defaultProjectTaskFiltering("baselineStart.specified=true", "baselineStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineStart is greater than or equal to
        defaultProjectTaskFiltering(
            "baselineStart.greaterThanOrEqual=" + DEFAULT_BASELINE_START,
            "baselineStart.greaterThanOrEqual=" + UPDATED_BASELINE_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineStart is less than or equal to
        defaultProjectTaskFiltering(
            "baselineStart.lessThanOrEqual=" + DEFAULT_BASELINE_START,
            "baselineStart.lessThanOrEqual=" + SMALLER_BASELINE_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineStart is less than
        defaultProjectTaskFiltering("baselineStart.lessThan=" + UPDATED_BASELINE_START, "baselineStart.lessThan=" + DEFAULT_BASELINE_START);
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineStart is greater than
        defaultProjectTaskFiltering(
            "baselineStart.greaterThan=" + SMALLER_BASELINE_START,
            "baselineStart.greaterThan=" + DEFAULT_BASELINE_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineFinish equals to
        defaultProjectTaskFiltering("baselineFinish.equals=" + DEFAULT_BASELINE_FINISH, "baselineFinish.equals=" + UPDATED_BASELINE_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineFinish in
        defaultProjectTaskFiltering(
            "baselineFinish.in=" + DEFAULT_BASELINE_FINISH + "," + UPDATED_BASELINE_FINISH,
            "baselineFinish.in=" + UPDATED_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineFinish is not null
        defaultProjectTaskFiltering("baselineFinish.specified=true", "baselineFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineFinish is greater than or equal to
        defaultProjectTaskFiltering(
            "baselineFinish.greaterThanOrEqual=" + DEFAULT_BASELINE_FINISH,
            "baselineFinish.greaterThanOrEqual=" + UPDATED_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineFinish is less than or equal to
        defaultProjectTaskFiltering(
            "baselineFinish.lessThanOrEqual=" + DEFAULT_BASELINE_FINISH,
            "baselineFinish.lessThanOrEqual=" + SMALLER_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineFinish is less than
        defaultProjectTaskFiltering(
            "baselineFinish.lessThan=" + UPDATED_BASELINE_FINISH,
            "baselineFinish.lessThan=" + DEFAULT_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByBaselineFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where baselineFinish is greater than
        defaultProjectTaskFiltering(
            "baselineFinish.greaterThan=" + SMALLER_BASELINE_FINISH,
            "baselineFinish.greaterThan=" + DEFAULT_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualStart equals to
        defaultProjectTaskFiltering("actualStart.equals=" + DEFAULT_ACTUAL_START, "actualStart.equals=" + UPDATED_ACTUAL_START);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualStart in
        defaultProjectTaskFiltering(
            "actualStart.in=" + DEFAULT_ACTUAL_START + "," + UPDATED_ACTUAL_START,
            "actualStart.in=" + UPDATED_ACTUAL_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualStart is not null
        defaultProjectTaskFiltering("actualStart.specified=true", "actualStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualStart is greater than or equal to
        defaultProjectTaskFiltering(
            "actualStart.greaterThanOrEqual=" + DEFAULT_ACTUAL_START,
            "actualStart.greaterThanOrEqual=" + UPDATED_ACTUAL_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualStart is less than or equal to
        defaultProjectTaskFiltering(
            "actualStart.lessThanOrEqual=" + DEFAULT_ACTUAL_START,
            "actualStart.lessThanOrEqual=" + SMALLER_ACTUAL_START
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualStart is less than
        defaultProjectTaskFiltering("actualStart.lessThan=" + UPDATED_ACTUAL_START, "actualStart.lessThan=" + DEFAULT_ACTUAL_START);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualStart is greater than
        defaultProjectTaskFiltering("actualStart.greaterThan=" + SMALLER_ACTUAL_START, "actualStart.greaterThan=" + DEFAULT_ACTUAL_START);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualFinish equals to
        defaultProjectTaskFiltering("actualFinish.equals=" + DEFAULT_ACTUAL_FINISH, "actualFinish.equals=" + UPDATED_ACTUAL_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualFinish in
        defaultProjectTaskFiltering(
            "actualFinish.in=" + DEFAULT_ACTUAL_FINISH + "," + UPDATED_ACTUAL_FINISH,
            "actualFinish.in=" + UPDATED_ACTUAL_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualFinish is not null
        defaultProjectTaskFiltering("actualFinish.specified=true", "actualFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualFinish is greater than or equal to
        defaultProjectTaskFiltering(
            "actualFinish.greaterThanOrEqual=" + DEFAULT_ACTUAL_FINISH,
            "actualFinish.greaterThanOrEqual=" + UPDATED_ACTUAL_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualFinish is less than or equal to
        defaultProjectTaskFiltering(
            "actualFinish.lessThanOrEqual=" + DEFAULT_ACTUAL_FINISH,
            "actualFinish.lessThanOrEqual=" + SMALLER_ACTUAL_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualFinish is less than
        defaultProjectTaskFiltering("actualFinish.lessThan=" + UPDATED_ACTUAL_FINISH, "actualFinish.lessThan=" + DEFAULT_ACTUAL_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualFinish is greater than
        defaultProjectTaskFiltering(
            "actualFinish.greaterThan=" + SMALLER_ACTUAL_FINISH,
            "actualFinish.greaterThan=" + DEFAULT_ACTUAL_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByProgressPctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where progressPct equals to
        defaultProjectTaskFiltering("progressPct.equals=" + DEFAULT_PROGRESS_PCT, "progressPct.equals=" + UPDATED_PROGRESS_PCT);
    }

    @Test
    @Transactional
    void getAllProjectTasksByProgressPctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where progressPct in
        defaultProjectTaskFiltering(
            "progressPct.in=" + DEFAULT_PROGRESS_PCT + "," + UPDATED_PROGRESS_PCT,
            "progressPct.in=" + UPDATED_PROGRESS_PCT
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByProgressPctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where progressPct is not null
        defaultProjectTaskFiltering("progressPct.specified=true", "progressPct.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByProgressPctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where progressPct is greater than or equal to
        defaultProjectTaskFiltering(
            "progressPct.greaterThanOrEqual=" + DEFAULT_PROGRESS_PCT,
            "progressPct.greaterThanOrEqual=" + UPDATED_PROGRESS_PCT
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByProgressPctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where progressPct is less than or equal to
        defaultProjectTaskFiltering(
            "progressPct.lessThanOrEqual=" + DEFAULT_PROGRESS_PCT,
            "progressPct.lessThanOrEqual=" + SMALLER_PROGRESS_PCT
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByProgressPctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where progressPct is less than
        defaultProjectTaskFiltering("progressPct.lessThan=" + UPDATED_PROGRESS_PCT, "progressPct.lessThan=" + DEFAULT_PROGRESS_PCT);
    }

    @Test
    @Transactional
    void getAllProjectTasksByProgressPctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where progressPct is greater than
        defaultProjectTaskFiltering("progressPct.greaterThan=" + SMALLER_PROGRESS_PCT, "progressPct.greaterThan=" + DEFAULT_PROGRESS_PCT);
    }

    @Test
    @Transactional
    void getAllProjectTasksByEstimatedHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where estimatedHours equals to
        defaultProjectTaskFiltering("estimatedHours.equals=" + DEFAULT_ESTIMATED_HOURS, "estimatedHours.equals=" + UPDATED_ESTIMATED_HOURS);
    }

    @Test
    @Transactional
    void getAllProjectTasksByEstimatedHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where estimatedHours in
        defaultProjectTaskFiltering(
            "estimatedHours.in=" + DEFAULT_ESTIMATED_HOURS + "," + UPDATED_ESTIMATED_HOURS,
            "estimatedHours.in=" + UPDATED_ESTIMATED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByEstimatedHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where estimatedHours is not null
        defaultProjectTaskFiltering("estimatedHours.specified=true", "estimatedHours.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByEstimatedHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where estimatedHours is greater than or equal to
        defaultProjectTaskFiltering(
            "estimatedHours.greaterThanOrEqual=" + DEFAULT_ESTIMATED_HOURS,
            "estimatedHours.greaterThanOrEqual=" + UPDATED_ESTIMATED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByEstimatedHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where estimatedHours is less than or equal to
        defaultProjectTaskFiltering(
            "estimatedHours.lessThanOrEqual=" + DEFAULT_ESTIMATED_HOURS,
            "estimatedHours.lessThanOrEqual=" + SMALLER_ESTIMATED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByEstimatedHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where estimatedHours is less than
        defaultProjectTaskFiltering(
            "estimatedHours.lessThan=" + UPDATED_ESTIMATED_HOURS,
            "estimatedHours.lessThan=" + DEFAULT_ESTIMATED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByEstimatedHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where estimatedHours is greater than
        defaultProjectTaskFiltering(
            "estimatedHours.greaterThan=" + SMALLER_ESTIMATED_HOURS,
            "estimatedHours.greaterThan=" + DEFAULT_ESTIMATED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualHours equals to
        defaultProjectTaskFiltering("actualHours.equals=" + DEFAULT_ACTUAL_HOURS, "actualHours.equals=" + UPDATED_ACTUAL_HOURS);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualHours in
        defaultProjectTaskFiltering(
            "actualHours.in=" + DEFAULT_ACTUAL_HOURS + "," + UPDATED_ACTUAL_HOURS,
            "actualHours.in=" + UPDATED_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualHours is not null
        defaultProjectTaskFiltering("actualHours.specified=true", "actualHours.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualHours is greater than or equal to
        defaultProjectTaskFiltering(
            "actualHours.greaterThanOrEqual=" + DEFAULT_ACTUAL_HOURS,
            "actualHours.greaterThanOrEqual=" + UPDATED_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualHours is less than or equal to
        defaultProjectTaskFiltering(
            "actualHours.lessThanOrEqual=" + DEFAULT_ACTUAL_HOURS,
            "actualHours.lessThanOrEqual=" + SMALLER_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualHours is less than
        defaultProjectTaskFiltering("actualHours.lessThan=" + UPDATED_ACTUAL_HOURS, "actualHours.lessThan=" + DEFAULT_ACTUAL_HOURS);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualHours is greater than
        defaultProjectTaskFiltering("actualHours.greaterThan=" + SMALLER_ACTUAL_HOURS, "actualHours.greaterThan=" + DEFAULT_ACTUAL_HOURS);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedCostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedCost equals to
        defaultProjectTaskFiltering("plannedCost.equals=" + DEFAULT_PLANNED_COST, "plannedCost.equals=" + UPDATED_PLANNED_COST);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedCostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedCost in
        defaultProjectTaskFiltering(
            "plannedCost.in=" + DEFAULT_PLANNED_COST + "," + UPDATED_PLANNED_COST,
            "plannedCost.in=" + UPDATED_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedCostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedCost is not null
        defaultProjectTaskFiltering("plannedCost.specified=true", "plannedCost.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedCostIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedCost is greater than or equal to
        defaultProjectTaskFiltering(
            "plannedCost.greaterThanOrEqual=" + DEFAULT_PLANNED_COST,
            "plannedCost.greaterThanOrEqual=" + UPDATED_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedCostIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedCost is less than or equal to
        defaultProjectTaskFiltering(
            "plannedCost.lessThanOrEqual=" + DEFAULT_PLANNED_COST,
            "plannedCost.lessThanOrEqual=" + SMALLER_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedCostIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedCost is less than
        defaultProjectTaskFiltering("plannedCost.lessThan=" + UPDATED_PLANNED_COST, "plannedCost.lessThan=" + DEFAULT_PLANNED_COST);
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlannedCostIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where plannedCost is greater than
        defaultProjectTaskFiltering("plannedCost.greaterThan=" + SMALLER_PLANNED_COST, "plannedCost.greaterThan=" + DEFAULT_PLANNED_COST);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualCostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualCost equals to
        defaultProjectTaskFiltering("actualCost.equals=" + DEFAULT_ACTUAL_COST, "actualCost.equals=" + UPDATED_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualCostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualCost in
        defaultProjectTaskFiltering(
            "actualCost.in=" + DEFAULT_ACTUAL_COST + "," + UPDATED_ACTUAL_COST,
            "actualCost.in=" + UPDATED_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualCostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualCost is not null
        defaultProjectTaskFiltering("actualCost.specified=true", "actualCost.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualCostIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualCost is greater than or equal to
        defaultProjectTaskFiltering(
            "actualCost.greaterThanOrEqual=" + DEFAULT_ACTUAL_COST,
            "actualCost.greaterThanOrEqual=" + UPDATED_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualCostIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualCost is less than or equal to
        defaultProjectTaskFiltering(
            "actualCost.lessThanOrEqual=" + DEFAULT_ACTUAL_COST,
            "actualCost.lessThanOrEqual=" + SMALLER_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualCostIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualCost is less than
        defaultProjectTaskFiltering("actualCost.lessThan=" + UPDATED_ACTUAL_COST, "actualCost.lessThan=" + DEFAULT_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectTasksByActualCostIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where actualCost is greater than
        defaultProjectTaskFiltering("actualCost.greaterThan=" + SMALLER_ACTUAL_COST, "actualCost.greaterThan=" + DEFAULT_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectTasksByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where createdBy equals to
        defaultProjectTaskFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectTasksByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where createdBy in
        defaultProjectTaskFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectTasksByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where createdBy is not null
        defaultProjectTaskFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where createdBy contains
        defaultProjectTaskFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectTasksByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where createdBy does not contain
        defaultProjectTaskFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectTasksByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where createdDate equals to
        defaultProjectTaskFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProjectTasksByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where createdDate in
        defaultProjectTaskFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where createdDate is not null
        defaultProjectTaskFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where lastModifiedBy equals to
        defaultProjectTaskFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where lastModifiedBy in
        defaultProjectTaskFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where lastModifiedBy is not null
        defaultProjectTaskFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where lastModifiedBy contains
        defaultProjectTaskFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where lastModifiedBy does not contain
        defaultProjectTaskFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where lastModifiedDate equals to
        defaultProjectTaskFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where lastModifiedDate in
        defaultProjectTaskFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectTasksByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        // Get all the projectTaskList where lastModifiedDate is not null
        defaultProjectTaskFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectTasksByProjectIsEqualToSomething() throws Exception {
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            projectTaskRepository.saveAndFlush(projectTask);
            project = ProjectResourceIT.createEntity(em);
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        em.persist(project);
        em.flush();
        projectTask.setProject(project);
        projectTaskRepository.saveAndFlush(projectTask);
        Long projectId = project.getId();
        // Get all the projectTaskList where project equals to projectId
        defaultProjectTaskShouldBeFound("projectId.equals=" + projectId);

        // Get all the projectTaskList where project equals to (projectId + 1)
        defaultProjectTaskShouldNotBeFound("projectId.equals=" + (projectId + 1));
    }

    @Test
    @Transactional
    void getAllProjectTasksByPlanIsEqualToSomething() throws Exception {
        ProjectPlan plan;
        if (TestUtil.findAll(em, ProjectPlan.class).isEmpty()) {
            projectTaskRepository.saveAndFlush(projectTask);
            plan = ProjectPlanResourceIT.createEntity(em);
        } else {
            plan = TestUtil.findAll(em, ProjectPlan.class).getFirst();
        }
        em.persist(plan);
        em.flush();
        projectTask.setPlan(plan);
        projectTaskRepository.saveAndFlush(projectTask);
        Long planId = plan.getId();
        // Get all the projectTaskList where plan equals to planId
        defaultProjectTaskShouldBeFound("planId.equals=" + planId);

        // Get all the projectTaskList where plan equals to (planId + 1)
        defaultProjectTaskShouldNotBeFound("planId.equals=" + (planId + 1));
    }

    @Test
    @Transactional
    void getAllProjectTasksByParentIsEqualToSomething() throws Exception {
        ProjectTask parent;
        if (TestUtil.findAll(em, ProjectTask.class).isEmpty()) {
            projectTaskRepository.saveAndFlush(projectTask);
            parent = ProjectTaskResourceIT.createEntity(em);
        } else {
            parent = TestUtil.findAll(em, ProjectTask.class).getFirst();
        }
        em.persist(parent);
        em.flush();
        projectTask.setParent(parent);
        projectTaskRepository.saveAndFlush(projectTask);
        Long parentId = parent.getId();
        // Get all the projectTaskList where parent equals to parentId
        defaultProjectTaskShouldBeFound("parentId.equals=" + parentId);

        // Get all the projectTaskList where parent equals to (parentId + 1)
        defaultProjectTaskShouldNotBeFound("parentId.equals=" + (parentId + 1));
    }

    @Test
    @Transactional
    void getAllProjectTasksByAssigneeIsEqualToSomething() throws Exception {
        OrganizationMember assignee;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            projectTaskRepository.saveAndFlush(projectTask);
            assignee = OrganizationMemberResourceIT.createEntity();
        } else {
            assignee = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(assignee);
        em.flush();
        projectTask.setAssignee(assignee);
        projectTaskRepository.saveAndFlush(projectTask);
        Long assigneeId = assignee.getId();
        // Get all the projectTaskList where assignee equals to assigneeId
        defaultProjectTaskShouldBeFound("assigneeId.equals=" + assigneeId);

        // Get all the projectTaskList where assignee equals to (assigneeId + 1)
        defaultProjectTaskShouldNotBeFound("assigneeId.equals=" + (assigneeId + 1));
    }

    private void defaultProjectTaskFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProjectTaskShouldBeFound(shouldBeFound);
        defaultProjectTaskShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProjectTaskShouldBeFound(String filter) throws Exception {
        restProjectTaskMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectTask.getId().intValue())))
            .andExpect(jsonPath("$.[*].taskCode").value(hasItem(DEFAULT_TASK_CODE)))
            .andExpect(jsonPath("$.[*].wbsCode").value(hasItem(DEFAULT_WBS_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].taskType").value(hasItem(DEFAULT_TASK_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY.toString())))
            .andExpect(jsonPath("$.[*].sortOrder").value(hasItem(DEFAULT_SORT_ORDER)))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(DEFAULT_PLANNED_START.toString())))
            .andExpect(jsonPath("$.[*].plannedFinish").value(hasItem(DEFAULT_PLANNED_FINISH.toString())))
            .andExpect(jsonPath("$.[*].baselineStart").value(hasItem(DEFAULT_BASELINE_START.toString())))
            .andExpect(jsonPath("$.[*].baselineFinish").value(hasItem(DEFAULT_BASELINE_FINISH.toString())))
            .andExpect(jsonPath("$.[*].actualStart").value(hasItem(DEFAULT_ACTUAL_START.toString())))
            .andExpect(jsonPath("$.[*].actualFinish").value(hasItem(DEFAULT_ACTUAL_FINISH.toString())))
            .andExpect(jsonPath("$.[*].progressPct").value(hasItem(sameNumber(DEFAULT_PROGRESS_PCT))))
            .andExpect(jsonPath("$.[*].estimatedHours").value(hasItem(sameNumber(DEFAULT_ESTIMATED_HOURS))))
            .andExpect(jsonPath("$.[*].actualHours").value(hasItem(sameNumber(DEFAULT_ACTUAL_HOURS))))
            .andExpect(jsonPath("$.[*].plannedCost").value(hasItem(sameNumber(DEFAULT_PLANNED_COST))))
            .andExpect(jsonPath("$.[*].actualCost").value(hasItem(sameNumber(DEFAULT_ACTUAL_COST))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProjectTaskMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProjectTaskShouldNotBeFound(String filter) throws Exception {
        restProjectTaskMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProjectTaskMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProjectTask() throws Exception {
        // Get the projectTask
        restProjectTaskMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProjectTask() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectTask
        ProjectTask updatedProjectTask = projectTaskRepository.findById(projectTask.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProjectTask are not directly saved in db
        em.detach(updatedProjectTask);
        updatedProjectTask
            .taskCode(UPDATED_TASK_CODE)
            .wbsCode(UPDATED_WBS_CODE)
            .name(UPDATED_NAME)
            .description(UPDATED_DESCRIPTION)
            .taskType(UPDATED_TASK_TYPE)
            .status(UPDATED_STATUS)
            .priority(UPDATED_PRIORITY)
            .sortOrder(UPDATED_SORT_ORDER)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .baselineStart(UPDATED_BASELINE_START)
            .baselineFinish(UPDATED_BASELINE_FINISH)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .progressPct(UPDATED_PROGRESS_PCT)
            .estimatedHours(UPDATED_ESTIMATED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .plannedCost(UPDATED_PLANNED_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(updatedProjectTask);

        restProjectTaskMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectTaskDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectTaskDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProjectTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProjectTaskToMatchAllProperties(updatedProjectTask);
    }

    @Test
    @Transactional
    void putNonExistingProjectTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectTask.setId(longCount.incrementAndGet());

        // Create the ProjectTask
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectTaskMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectTaskDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectTaskDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProjectTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectTask.setId(longCount.incrementAndGet());

        // Create the ProjectTask
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectTaskMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectTaskDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProjectTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectTask.setId(longCount.incrementAndGet());

        // Create the ProjectTask
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectTaskMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProjectTaskWithPatch() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectTask using partial update
        ProjectTask partialUpdatedProjectTask = new ProjectTask();
        partialUpdatedProjectTask.setId(projectTask.getId());

        partialUpdatedProjectTask
            .name(UPDATED_NAME)
            .taskType(UPDATED_TASK_TYPE)
            .status(UPDATED_STATUS)
            .sortOrder(UPDATED_SORT_ORDER)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .baselineStart(UPDATED_BASELINE_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .estimatedHours(UPDATED_ESTIMATED_HOURS)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectTaskMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectTask.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectTask))
            )
            .andExpect(status().isOk());

        // Validate the ProjectTask in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectTaskUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProjectTask, projectTask),
            getPersistedProjectTask(projectTask)
        );
    }

    @Test
    @Transactional
    void fullUpdateProjectTaskWithPatch() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectTask using partial update
        ProjectTask partialUpdatedProjectTask = new ProjectTask();
        partialUpdatedProjectTask.setId(projectTask.getId());

        partialUpdatedProjectTask
            .taskCode(UPDATED_TASK_CODE)
            .wbsCode(UPDATED_WBS_CODE)
            .name(UPDATED_NAME)
            .description(UPDATED_DESCRIPTION)
            .taskType(UPDATED_TASK_TYPE)
            .status(UPDATED_STATUS)
            .priority(UPDATED_PRIORITY)
            .sortOrder(UPDATED_SORT_ORDER)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .baselineStart(UPDATED_BASELINE_START)
            .baselineFinish(UPDATED_BASELINE_FINISH)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .progressPct(UPDATED_PROGRESS_PCT)
            .estimatedHours(UPDATED_ESTIMATED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .plannedCost(UPDATED_PLANNED_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectTaskMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectTask.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectTask))
            )
            .andExpect(status().isOk());

        // Validate the ProjectTask in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectTaskUpdatableFieldsEquals(partialUpdatedProjectTask, getPersistedProjectTask(partialUpdatedProjectTask));
    }

    @Test
    @Transactional
    void patchNonExistingProjectTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectTask.setId(longCount.incrementAndGet());

        // Create the ProjectTask
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectTaskMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, projectTaskDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectTaskDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProjectTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectTask.setId(longCount.incrementAndGet());

        // Create the ProjectTask
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectTaskMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectTaskDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProjectTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectTask.setId(longCount.incrementAndGet());

        // Create the ProjectTask
        ProjectTaskDTO projectTaskDTO = projectTaskMapper.toDto(projectTask);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectTaskMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(projectTaskDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProjectTask() throws Exception {
        // Initialize the database
        insertedProjectTask = projectTaskRepository.saveAndFlush(projectTask);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the projectTask
        restProjectTaskMockMvc
            .perform(delete(ENTITY_API_URL_ID, projectTask.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return projectTaskRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected ProjectTask getPersistedProjectTask(ProjectTask projectTask) {
        return projectTaskRepository.findById(projectTask.getId()).orElseThrow();
    }

    protected void assertPersistedProjectTaskToMatchAllProperties(ProjectTask expectedProjectTask) {
        assertProjectTaskAllPropertiesEquals(expectedProjectTask, getPersistedProjectTask(expectedProjectTask));
    }

    protected void assertPersistedProjectTaskToMatchUpdatableProperties(ProjectTask expectedProjectTask) {
        assertProjectTaskAllUpdatablePropertiesEquals(expectedProjectTask, getPersistedProjectTask(expectedProjectTask));
    }
}
