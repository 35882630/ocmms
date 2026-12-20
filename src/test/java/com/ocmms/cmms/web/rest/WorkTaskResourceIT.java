package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkTaskAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.ObservationHazardous;
import com.ocmms.cmms.domain.ObservationStatus;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.WorkTaskCategory;
import com.ocmms.cmms.domain.WorkTaskPriority;
import com.ocmms.cmms.repository.WorkTaskRepository;
import com.ocmms.cmms.service.WorkTaskService;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
import com.ocmms.cmms.service.mapper.WorkTaskMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
 * Integration tests for the {@link WorkTaskResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WorkTaskResourceIT {

    private static final String DEFAULT_TASK_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_TASK_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_PLANNED_COMPLETION_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_COMPLETION_DATE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_PLANNED_COMPLETION_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_ACTUAL_COMPLETION_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ACTUAL_COMPLETION_DATE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_ACTUAL_COMPLETION_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-tasks";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkTaskRepository workTaskRepository;

    @Mock
    private WorkTaskRepository workTaskRepositoryMock;

    @Autowired
    private WorkTaskMapper workTaskMapper;

    @Mock
    private WorkTaskService workTaskServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkTaskMockMvc;

    private WorkTask workTask;

    private WorkTask insertedWorkTask;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkTask createEntity() {
        return new WorkTask()
            .taskNumber(DEFAULT_TASK_NUMBER)
            .description(DEFAULT_DESCRIPTION)
            .memo(DEFAULT_MEMO)
            .plannedCompletionDate(DEFAULT_PLANNED_COMPLETION_DATE)
            .actualCompletionDate(DEFAULT_ACTUAL_COMPLETION_DATE)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkTask createUpdatedEntity() {
        return new WorkTask()
            .taskNumber(UPDATED_TASK_NUMBER)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .plannedCompletionDate(UPDATED_PLANNED_COMPLETION_DATE)
            .actualCompletionDate(UPDATED_ACTUAL_COMPLETION_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        workTask = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkTask != null) {
            workTaskRepository.delete(insertedWorkTask);
            insertedWorkTask = null;
        }
    }

    @Test
    @Transactional
    void createWorkTask() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkTask
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(workTask);
        var returnedWorkTaskDTO = om.readValue(
            restWorkTaskMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkTaskDTO.class
        );

        // Validate the WorkTask in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkTask = workTaskMapper.toEntity(returnedWorkTaskDTO);
        assertWorkTaskUpdatableFieldsEquals(returnedWorkTask, getPersistedWorkTask(returnedWorkTask));

        insertedWorkTask = returnedWorkTask;
    }

    @Test
    @Transactional
    void createWorkTaskWithExistingId() throws Exception {
        // Create the WorkTask with an existing ID
        workTask.setId(1L);
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(workTask);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkTaskMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkTask in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllWorkTasks() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList
        restWorkTaskMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workTask.getId().intValue())))
            .andExpect(jsonPath("$.[*].taskNumber").value(hasItem(DEFAULT_TASK_NUMBER)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].plannedCompletionDate").value(hasItem(sameInstant(DEFAULT_PLANNED_COMPLETION_DATE))))
            .andExpect(jsonPath("$.[*].actualCompletionDate").value(hasItem(sameInstant(DEFAULT_ACTUAL_COMPLETION_DATE))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkTasksWithEagerRelationshipsIsEnabled() throws Exception {
        when(workTaskServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkTaskMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(workTaskServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkTasksWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(workTaskServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkTaskMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(workTaskRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWorkTask() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get the workTask
        restWorkTaskMockMvc
            .perform(get(ENTITY_API_URL_ID, workTask.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workTask.getId().intValue()))
            .andExpect(jsonPath("$.taskNumber").value(DEFAULT_TASK_NUMBER))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.plannedCompletionDate").value(sameInstant(DEFAULT_PLANNED_COMPLETION_DATE)))
            .andExpect(jsonPath("$.actualCompletionDate").value(sameInstant(DEFAULT_ACTUAL_COMPLETION_DATE)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWorkTasksByIdFiltering() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        Long id = workTask.getId();

        defaultWorkTaskFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWorkTaskFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWorkTaskFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWorkTasksByTaskNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where taskNumber equals to
        defaultWorkTaskFiltering("taskNumber.equals=" + DEFAULT_TASK_NUMBER, "taskNumber.equals=" + UPDATED_TASK_NUMBER);
    }

    @Test
    @Transactional
    void getAllWorkTasksByTaskNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where taskNumber in
        defaultWorkTaskFiltering(
            "taskNumber.in=" + DEFAULT_TASK_NUMBER + "," + UPDATED_TASK_NUMBER,
            "taskNumber.in=" + UPDATED_TASK_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByTaskNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where taskNumber is not null
        defaultWorkTaskFiltering("taskNumber.specified=true", "taskNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByTaskNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where taskNumber contains
        defaultWorkTaskFiltering("taskNumber.contains=" + DEFAULT_TASK_NUMBER, "taskNumber.contains=" + UPDATED_TASK_NUMBER);
    }

    @Test
    @Transactional
    void getAllWorkTasksByTaskNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where taskNumber does not contain
        defaultWorkTaskFiltering("taskNumber.doesNotContain=" + UPDATED_TASK_NUMBER, "taskNumber.doesNotContain=" + DEFAULT_TASK_NUMBER);
    }

    @Test
    @Transactional
    void getAllWorkTasksByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where description equals to
        defaultWorkTaskFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkTasksByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where description in
        defaultWorkTaskFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where description is not null
        defaultWorkTaskFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where description contains
        defaultWorkTaskFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkTasksByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where description does not contain
        defaultWorkTaskFiltering("description.doesNotContain=" + UPDATED_DESCRIPTION, "description.doesNotContain=" + DEFAULT_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkTasksByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where memo equals to
        defaultWorkTaskFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWorkTasksByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where memo in
        defaultWorkTaskFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWorkTasksByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where memo is not null
        defaultWorkTaskFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where memo contains
        defaultWorkTaskFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWorkTasksByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where memo does not contain
        defaultWorkTaskFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllWorkTasksByPlannedCompletionDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where plannedCompletionDate equals to
        defaultWorkTaskFiltering(
            "plannedCompletionDate.equals=" + DEFAULT_PLANNED_COMPLETION_DATE,
            "plannedCompletionDate.equals=" + UPDATED_PLANNED_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByPlannedCompletionDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where plannedCompletionDate in
        defaultWorkTaskFiltering(
            "plannedCompletionDate.in=" + DEFAULT_PLANNED_COMPLETION_DATE + "," + UPDATED_PLANNED_COMPLETION_DATE,
            "plannedCompletionDate.in=" + UPDATED_PLANNED_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByPlannedCompletionDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where plannedCompletionDate is not null
        defaultWorkTaskFiltering("plannedCompletionDate.specified=true", "plannedCompletionDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByPlannedCompletionDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where plannedCompletionDate is greater than or equal to
        defaultWorkTaskFiltering(
            "plannedCompletionDate.greaterThanOrEqual=" + DEFAULT_PLANNED_COMPLETION_DATE,
            "plannedCompletionDate.greaterThanOrEqual=" + UPDATED_PLANNED_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByPlannedCompletionDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where plannedCompletionDate is less than or equal to
        defaultWorkTaskFiltering(
            "plannedCompletionDate.lessThanOrEqual=" + DEFAULT_PLANNED_COMPLETION_DATE,
            "plannedCompletionDate.lessThanOrEqual=" + SMALLER_PLANNED_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByPlannedCompletionDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where plannedCompletionDate is less than
        defaultWorkTaskFiltering(
            "plannedCompletionDate.lessThan=" + UPDATED_PLANNED_COMPLETION_DATE,
            "plannedCompletionDate.lessThan=" + DEFAULT_PLANNED_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByPlannedCompletionDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where plannedCompletionDate is greater than
        defaultWorkTaskFiltering(
            "plannedCompletionDate.greaterThan=" + SMALLER_PLANNED_COMPLETION_DATE,
            "plannedCompletionDate.greaterThan=" + DEFAULT_PLANNED_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByActualCompletionDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where actualCompletionDate equals to
        defaultWorkTaskFiltering(
            "actualCompletionDate.equals=" + DEFAULT_ACTUAL_COMPLETION_DATE,
            "actualCompletionDate.equals=" + UPDATED_ACTUAL_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByActualCompletionDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where actualCompletionDate in
        defaultWorkTaskFiltering(
            "actualCompletionDate.in=" + DEFAULT_ACTUAL_COMPLETION_DATE + "," + UPDATED_ACTUAL_COMPLETION_DATE,
            "actualCompletionDate.in=" + UPDATED_ACTUAL_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByActualCompletionDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where actualCompletionDate is not null
        defaultWorkTaskFiltering("actualCompletionDate.specified=true", "actualCompletionDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByActualCompletionDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where actualCompletionDate is greater than or equal to
        defaultWorkTaskFiltering(
            "actualCompletionDate.greaterThanOrEqual=" + DEFAULT_ACTUAL_COMPLETION_DATE,
            "actualCompletionDate.greaterThanOrEqual=" + UPDATED_ACTUAL_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByActualCompletionDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where actualCompletionDate is less than or equal to
        defaultWorkTaskFiltering(
            "actualCompletionDate.lessThanOrEqual=" + DEFAULT_ACTUAL_COMPLETION_DATE,
            "actualCompletionDate.lessThanOrEqual=" + SMALLER_ACTUAL_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByActualCompletionDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where actualCompletionDate is less than
        defaultWorkTaskFiltering(
            "actualCompletionDate.lessThan=" + UPDATED_ACTUAL_COMPLETION_DATE,
            "actualCompletionDate.lessThan=" + DEFAULT_ACTUAL_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByActualCompletionDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where actualCompletionDate is greater than
        defaultWorkTaskFiltering(
            "actualCompletionDate.greaterThan=" + SMALLER_ACTUAL_COMPLETION_DATE,
            "actualCompletionDate.greaterThan=" + DEFAULT_ACTUAL_COMPLETION_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where createdBy equals to
        defaultWorkTaskFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTasksByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where createdBy in
        defaultWorkTaskFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTasksByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where createdBy is not null
        defaultWorkTaskFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where createdBy contains
        defaultWorkTaskFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTasksByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where createdBy does not contain
        defaultWorkTaskFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTasksByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where createdDate equals to
        defaultWorkTaskFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWorkTasksByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where createdDate in
        defaultWorkTaskFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where createdDate is not null
        defaultWorkTaskFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where lastModifiedBy equals to
        defaultWorkTaskFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTasksByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where lastModifiedBy in
        defaultWorkTaskFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where lastModifiedBy is not null
        defaultWorkTaskFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where lastModifiedBy contains
        defaultWorkTaskFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where lastModifiedBy does not contain
        defaultWorkTaskFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where lastModifiedDate equals to
        defaultWorkTaskFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where lastModifiedDate in
        defaultWorkTaskFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTasksByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        // Get all the workTaskList where lastModifiedDate is not null
        defaultWorkTaskFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTasksByObservationHazardousIsEqualToSomething() throws Exception {
        ObservationHazardous observationHazardous;
        if (TestUtil.findAll(em, ObservationHazardous.class).isEmpty()) {
            workTaskRepository.saveAndFlush(workTask);
            observationHazardous = ObservationHazardousResourceIT.createEntity();
        } else {
            observationHazardous = TestUtil.findAll(em, ObservationHazardous.class).getFirst();
        }
        em.persist(observationHazardous);
        em.flush();
        workTask.setObservationHazardous(observationHazardous);
        workTaskRepository.saveAndFlush(workTask);
        Long observationHazardousId = observationHazardous.getId();
        // Get all the workTaskList where observationHazardous equals to observationHazardousId
        defaultWorkTaskShouldBeFound("observationHazardousId.equals=" + observationHazardousId);

        // Get all the workTaskList where observationHazardous equals to (observationHazardousId + 1)
        defaultWorkTaskShouldNotBeFound("observationHazardousId.equals=" + (observationHazardousId + 1));
    }

    @Test
    @Transactional
    void getAllWorkTasksByWorkTaskPriorityIsEqualToSomething() throws Exception {
        WorkTaskPriority workTaskPriority;
        if (TestUtil.findAll(em, WorkTaskPriority.class).isEmpty()) {
            workTaskRepository.saveAndFlush(workTask);
            workTaskPriority = WorkTaskPriorityResourceIT.createEntity();
        } else {
            workTaskPriority = TestUtil.findAll(em, WorkTaskPriority.class).getFirst();
        }
        em.persist(workTaskPriority);
        em.flush();
        workTask.setWorkTaskPriority(workTaskPriority);
        workTaskRepository.saveAndFlush(workTask);
        Long workTaskPriorityId = workTaskPriority.getId();
        // Get all the workTaskList where workTaskPriority equals to workTaskPriorityId
        defaultWorkTaskShouldBeFound("workTaskPriorityId.equals=" + workTaskPriorityId);

        // Get all the workTaskList where workTaskPriority equals to (workTaskPriorityId + 1)
        defaultWorkTaskShouldNotBeFound("workTaskPriorityId.equals=" + (workTaskPriorityId + 1));
    }

    @Test
    @Transactional
    void getAllWorkTasksByOwnerIsEqualToSomething() throws Exception {
        OrganizationMember owner;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            workTaskRepository.saveAndFlush(workTask);
            owner = OrganizationMemberResourceIT.createEntity();
        } else {
            owner = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(owner);
        em.flush();
        workTask.setOwner(owner);
        workTaskRepository.saveAndFlush(workTask);
        Long ownerId = owner.getId();
        // Get all the workTaskList where owner equals to ownerId
        defaultWorkTaskShouldBeFound("ownerId.equals=" + ownerId);

        // Get all the workTaskList where owner equals to (ownerId + 1)
        defaultWorkTaskShouldNotBeFound("ownerId.equals=" + (ownerId + 1));
    }

    @Test
    @Transactional
    void getAllWorkTasksByObservationStatusIsEqualToSomething() throws Exception {
        ObservationStatus observationStatus;
        if (TestUtil.findAll(em, ObservationStatus.class).isEmpty()) {
            workTaskRepository.saveAndFlush(workTask);
            observationStatus = ObservationStatusResourceIT.createEntity();
        } else {
            observationStatus = TestUtil.findAll(em, ObservationStatus.class).getFirst();
        }
        em.persist(observationStatus);
        em.flush();
        workTask.setObservationStatus(observationStatus);
        workTaskRepository.saveAndFlush(workTask);
        Long observationStatusId = observationStatus.getId();
        // Get all the workTaskList where observationStatus equals to observationStatusId
        defaultWorkTaskShouldBeFound("observationStatusId.equals=" + observationStatusId);

        // Get all the workTaskList where observationStatus equals to (observationStatusId + 1)
        defaultWorkTaskShouldNotBeFound("observationStatusId.equals=" + (observationStatusId + 1));
    }

    @Test
    @Transactional
    void getAllWorkTasksByApproverIsEqualToSomething() throws Exception {
        OrganizationMember approver;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            workTaskRepository.saveAndFlush(workTask);
            approver = OrganizationMemberResourceIT.createEntity();
        } else {
            approver = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approver);
        em.flush();
        workTask.setApprover(approver);
        workTaskRepository.saveAndFlush(workTask);
        Long approverId = approver.getId();
        // Get all the workTaskList where approver equals to approverId
        defaultWorkTaskShouldBeFound("approverId.equals=" + approverId);

        // Get all the workTaskList where approver equals to (approverId + 1)
        defaultWorkTaskShouldNotBeFound("approverId.equals=" + (approverId + 1));
    }

    @Test
    @Transactional
    void getAllWorkTasksByFunctionalLocationIsEqualToSomething() throws Exception {
        FunctionalLocation functionalLocation;
        if (TestUtil.findAll(em, FunctionalLocation.class).isEmpty()) {
            workTaskRepository.saveAndFlush(workTask);
            functionalLocation = FunctionalLocationResourceIT.createEntity();
        } else {
            functionalLocation = TestUtil.findAll(em, FunctionalLocation.class).getFirst();
        }
        em.persist(functionalLocation);
        em.flush();
        workTask.addFunctionalLocation(functionalLocation);
        workTaskRepository.saveAndFlush(workTask);
        Long functionalLocationId = functionalLocation.getId();
        // Get all the workTaskList where functionalLocation equals to functionalLocationId
        defaultWorkTaskShouldBeFound("functionalLocationId.equals=" + functionalLocationId);

        // Get all the workTaskList where functionalLocation equals to (functionalLocationId + 1)
        defaultWorkTaskShouldNotBeFound("functionalLocationId.equals=" + (functionalLocationId + 1));
    }

    @Test
    @Transactional
    void getAllWorkTasksByEquipmentIsEqualToSomething() throws Exception {
        Equipment equipment;
        if (TestUtil.findAll(em, Equipment.class).isEmpty()) {
            workTaskRepository.saveAndFlush(workTask);
            equipment = EquipmentResourceIT.createEntity();
        } else {
            equipment = TestUtil.findAll(em, Equipment.class).getFirst();
        }
        em.persist(equipment);
        em.flush();
        workTask.addEquipment(equipment);
        workTaskRepository.saveAndFlush(workTask);
        Long equipmentId = equipment.getId();
        // Get all the workTaskList where equipment equals to equipmentId
        defaultWorkTaskShouldBeFound("equipmentId.equals=" + equipmentId);

        // Get all the workTaskList where equipment equals to (equipmentId + 1)
        defaultWorkTaskShouldNotBeFound("equipmentId.equals=" + (equipmentId + 1));
    }

    @Test
    @Transactional
    void getAllWorkTasksByWorkTaskCategoriesIsEqualToSomething() throws Exception {
        WorkTaskCategory workTaskCategories;
        if (TestUtil.findAll(em, WorkTaskCategory.class).isEmpty()) {
            workTaskRepository.saveAndFlush(workTask);
            workTaskCategories = WorkTaskCategoryResourceIT.createEntity();
        } else {
            workTaskCategories = TestUtil.findAll(em, WorkTaskCategory.class).getFirst();
        }
        em.persist(workTaskCategories);
        em.flush();
        workTask.addWorkTaskCategories(workTaskCategories);
        workTaskRepository.saveAndFlush(workTask);
        Long workTaskCategoriesId = workTaskCategories.getId();
        // Get all the workTaskList where workTaskCategories equals to workTaskCategoriesId
        defaultWorkTaskShouldBeFound("workTaskCategoriesId.equals=" + workTaskCategoriesId);

        // Get all the workTaskList where workTaskCategories equals to (workTaskCategoriesId + 1)
        defaultWorkTaskShouldNotBeFound("workTaskCategoriesId.equals=" + (workTaskCategoriesId + 1));
    }

    private void defaultWorkTaskFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWorkTaskShouldBeFound(shouldBeFound);
        defaultWorkTaskShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWorkTaskShouldBeFound(String filter) throws Exception {
        restWorkTaskMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workTask.getId().intValue())))
            .andExpect(jsonPath("$.[*].taskNumber").value(hasItem(DEFAULT_TASK_NUMBER)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].plannedCompletionDate").value(hasItem(sameInstant(DEFAULT_PLANNED_COMPLETION_DATE))))
            .andExpect(jsonPath("$.[*].actualCompletionDate").value(hasItem(sameInstant(DEFAULT_ACTUAL_COMPLETION_DATE))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWorkTaskMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWorkTaskShouldNotBeFound(String filter) throws Exception {
        restWorkTaskMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWorkTaskMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWorkTask() throws Exception {
        // Get the workTask
        restWorkTaskMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkTask() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTask
        WorkTask updatedWorkTask = workTaskRepository.findById(workTask.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkTask are not directly saved in db
        em.detach(updatedWorkTask);
        updatedWorkTask
            .taskNumber(UPDATED_TASK_NUMBER)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .plannedCompletionDate(UPDATED_PLANNED_COMPLETION_DATE)
            .actualCompletionDate(UPDATED_ACTUAL_COMPLETION_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(updatedWorkTask);

        restWorkTaskMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workTaskDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkTaskToMatchAllProperties(updatedWorkTask);
    }

    @Test
    @Transactional
    void putNonExistingWorkTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTask.setId(longCount.incrementAndGet());

        // Create the WorkTask
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(workTask);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkTaskMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workTaskDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTask.setId(longCount.incrementAndGet());

        // Create the WorkTask
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(workTask);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTask.setId(longCount.incrementAndGet());

        // Create the WorkTask
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(workTask);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkTaskWithPatch() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTask using partial update
        WorkTask partialUpdatedWorkTask = new WorkTask();
        partialUpdatedWorkTask.setId(workTask.getId());

        partialUpdatedWorkTask
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .plannedCompletionDate(UPDATED_PLANNED_COMPLETION_DATE)
            .actualCompletionDate(UPDATED_ACTUAL_COMPLETION_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkTaskMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkTask.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkTask))
            )
            .andExpect(status().isOk());

        // Validate the WorkTask in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkTaskUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedWorkTask, workTask), getPersistedWorkTask(workTask));
    }

    @Test
    @Transactional
    void fullUpdateWorkTaskWithPatch() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTask using partial update
        WorkTask partialUpdatedWorkTask = new WorkTask();
        partialUpdatedWorkTask.setId(workTask.getId());

        partialUpdatedWorkTask
            .taskNumber(UPDATED_TASK_NUMBER)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .plannedCompletionDate(UPDATED_PLANNED_COMPLETION_DATE)
            .actualCompletionDate(UPDATED_ACTUAL_COMPLETION_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkTaskMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkTask.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkTask))
            )
            .andExpect(status().isOk());

        // Validate the WorkTask in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkTaskUpdatableFieldsEquals(partialUpdatedWorkTask, getPersistedWorkTask(partialUpdatedWorkTask));
    }

    @Test
    @Transactional
    void patchNonExistingWorkTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTask.setId(longCount.incrementAndGet());

        // Create the WorkTask
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(workTask);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkTaskMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workTaskDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workTaskDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTask.setId(longCount.incrementAndGet());

        // Create the WorkTask
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(workTask);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workTaskDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkTask() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTask.setId(longCount.incrementAndGet());

        // Create the WorkTask
        WorkTaskDTO workTaskDTO = workTaskMapper.toDto(workTask);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workTaskDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkTask in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkTask() throws Exception {
        // Initialize the database
        insertedWorkTask = workTaskRepository.saveAndFlush(workTask);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workTask
        restWorkTaskMockMvc
            .perform(delete(ENTITY_API_URL_ID, workTask.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workTaskRepository.count();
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

    protected WorkTask getPersistedWorkTask(WorkTask workTask) {
        return workTaskRepository.findById(workTask.getId()).orElseThrow();
    }

    protected void assertPersistedWorkTaskToMatchAllProperties(WorkTask expectedWorkTask) {
        assertWorkTaskAllPropertiesEquals(expectedWorkTask, getPersistedWorkTask(expectedWorkTask));
    }

    protected void assertPersistedWorkTaskToMatchUpdatableProperties(WorkTask expectedWorkTask) {
        assertWorkTaskAllUpdatablePropertiesEquals(expectedWorkTask, getPersistedWorkTask(expectedWorkTask));
    }
}
