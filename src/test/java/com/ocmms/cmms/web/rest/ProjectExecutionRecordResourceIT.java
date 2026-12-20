package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProjectExecutionRecordAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProjectExecutionRecord;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.domain.enumeration.ProjectExecutionStatus;
import com.ocmms.cmms.repository.ProjectExecutionRecordRepository;
import com.ocmms.cmms.service.ProjectExecutionRecordService;
import com.ocmms.cmms.service.dto.ProjectExecutionRecordDTO;
import com.ocmms.cmms.service.mapper.ProjectExecutionRecordMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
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
 * Integration tests for the {@link ProjectExecutionRecordResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProjectExecutionRecordResourceIT {

    private static final LocalDate DEFAULT_EXECUTION_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_EXECUTION_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_EXECUTION_DATE = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_PROGRESS_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_PROGRESS_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_PROGRESS_PCT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_WORKED_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_WORKED_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_WORKED_HOURS = new BigDecimal(1 - 1);

    private static final String DEFAULT_COMPLETED_WORK = "AAAAAAAAAA";
    private static final String UPDATED_COMPLETED_WORK = "BBBBBBBBBB";

    private static final String DEFAULT_ISSUES = "AAAAAAAAAA";
    private static final String UPDATED_ISSUES = "BBBBBBBBBB";

    private static final String DEFAULT_NEXT_STEPS = "AAAAAAAAAA";
    private static final String UPDATED_NEXT_STEPS = "BBBBBBBBBB";

    private static final ProjectExecutionStatus DEFAULT_STATUS = ProjectExecutionStatus.ON_TRACK;
    private static final ProjectExecutionStatus UPDATED_STATUS = ProjectExecutionStatus.AT_RISK;

    private static final ZonedDateTime DEFAULT_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/project-execution-records";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProjectExecutionRecordRepository projectExecutionRecordRepository;

    @Mock
    private ProjectExecutionRecordRepository projectExecutionRecordRepositoryMock;

    @Autowired
    private ProjectExecutionRecordMapper projectExecutionRecordMapper;

    @Mock
    private ProjectExecutionRecordService projectExecutionRecordServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProjectExecutionRecordMockMvc;

    private ProjectExecutionRecord projectExecutionRecord;

    private ProjectExecutionRecord insertedProjectExecutionRecord;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectExecutionRecord createEntity(EntityManager em) {
        ProjectExecutionRecord projectExecutionRecord = new ProjectExecutionRecord()
            .executionDate(DEFAULT_EXECUTION_DATE)
            .progressPct(DEFAULT_PROGRESS_PCT)
            .workedHours(DEFAULT_WORKED_HOURS)
            .completedWork(DEFAULT_COMPLETED_WORK)
            .issues(DEFAULT_ISSUES)
            .nextSteps(DEFAULT_NEXT_STEPS)
            .status(DEFAULT_STATUS)
            .recordedAt(DEFAULT_RECORDED_AT)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        ProjectTask projectTask;
        if (TestUtil.findAll(em, ProjectTask.class).isEmpty()) {
            projectTask = ProjectTaskResourceIT.createEntity(em);
            em.persist(projectTask);
            em.flush();
        } else {
            projectTask = TestUtil.findAll(em, ProjectTask.class).getFirst();
        }
        projectExecutionRecord.setProjectTask(projectTask);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        projectExecutionRecord.setRecordedBy(organizationMember);
        return projectExecutionRecord;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectExecutionRecord createUpdatedEntity(EntityManager em) {
        ProjectExecutionRecord updatedProjectExecutionRecord = new ProjectExecutionRecord()
            .executionDate(UPDATED_EXECUTION_DATE)
            .progressPct(UPDATED_PROGRESS_PCT)
            .workedHours(UPDATED_WORKED_HOURS)
            .completedWork(UPDATED_COMPLETED_WORK)
            .issues(UPDATED_ISSUES)
            .nextSteps(UPDATED_NEXT_STEPS)
            .status(UPDATED_STATUS)
            .recordedAt(UPDATED_RECORDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        ProjectTask projectTask;
        if (TestUtil.findAll(em, ProjectTask.class).isEmpty()) {
            projectTask = ProjectTaskResourceIT.createUpdatedEntity(em);
            em.persist(projectTask);
            em.flush();
        } else {
            projectTask = TestUtil.findAll(em, ProjectTask.class).getFirst();
        }
        updatedProjectExecutionRecord.setProjectTask(projectTask);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedProjectExecutionRecord.setRecordedBy(organizationMember);
        return updatedProjectExecutionRecord;
    }

    @BeforeEach
    void initTest() {
        projectExecutionRecord = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProjectExecutionRecord != null) {
            projectExecutionRecordRepository.delete(insertedProjectExecutionRecord);
            insertedProjectExecutionRecord = null;
        }
    }

    @Test
    @Transactional
    void createProjectExecutionRecord() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProjectExecutionRecord
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);
        var returnedProjectExecutionRecordDTO = om.readValue(
            restProjectExecutionRecordMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectExecutionRecordDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProjectExecutionRecordDTO.class
        );

        // Validate the ProjectExecutionRecord in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProjectExecutionRecord = projectExecutionRecordMapper.toEntity(returnedProjectExecutionRecordDTO);
        assertProjectExecutionRecordUpdatableFieldsEquals(
            returnedProjectExecutionRecord,
            getPersistedProjectExecutionRecord(returnedProjectExecutionRecord)
        );

        insertedProjectExecutionRecord = returnedProjectExecutionRecord;
    }

    @Test
    @Transactional
    void createProjectExecutionRecordWithExistingId() throws Exception {
        // Create the ProjectExecutionRecord with an existing ID
        projectExecutionRecord.setId(1L);
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProjectExecutionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectExecutionRecordDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProjectExecutionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkExecutionDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectExecutionRecord.setExecutionDate(null);

        // Create the ProjectExecutionRecord, which fails.
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        restProjectExecutionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectExecutionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectExecutionRecord.setStatus(null);

        // Create the ProjectExecutionRecord, which fails.
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        restProjectExecutionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectExecutionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRecordedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectExecutionRecord.setRecordedAt(null);

        // Create the ProjectExecutionRecord, which fails.
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        restProjectExecutionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectExecutionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecords() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList
        restProjectExecutionRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectExecutionRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].executionDate").value(hasItem(DEFAULT_EXECUTION_DATE.toString())))
            .andExpect(jsonPath("$.[*].progressPct").value(hasItem(sameNumber(DEFAULT_PROGRESS_PCT))))
            .andExpect(jsonPath("$.[*].workedHours").value(hasItem(sameNumber(DEFAULT_WORKED_HOURS))))
            .andExpect(jsonPath("$.[*].completedWork").value(hasItem(DEFAULT_COMPLETED_WORK)))
            .andExpect(jsonPath("$.[*].issues").value(hasItem(DEFAULT_ISSUES)))
            .andExpect(jsonPath("$.[*].nextSteps").value(hasItem(DEFAULT_NEXT_STEPS)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].recordedAt").value(hasItem(sameInstant(DEFAULT_RECORDED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectExecutionRecordsWithEagerRelationshipsIsEnabled() throws Exception {
        when(projectExecutionRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectExecutionRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(projectExecutionRecordServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectExecutionRecordsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(projectExecutionRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectExecutionRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(projectExecutionRecordRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProjectExecutionRecord() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get the projectExecutionRecord
        restProjectExecutionRecordMockMvc
            .perform(get(ENTITY_API_URL_ID, projectExecutionRecord.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(projectExecutionRecord.getId().intValue()))
            .andExpect(jsonPath("$.executionDate").value(DEFAULT_EXECUTION_DATE.toString()))
            .andExpect(jsonPath("$.progressPct").value(sameNumber(DEFAULT_PROGRESS_PCT)))
            .andExpect(jsonPath("$.workedHours").value(sameNumber(DEFAULT_WORKED_HOURS)))
            .andExpect(jsonPath("$.completedWork").value(DEFAULT_COMPLETED_WORK))
            .andExpect(jsonPath("$.issues").value(DEFAULT_ISSUES))
            .andExpect(jsonPath("$.nextSteps").value(DEFAULT_NEXT_STEPS))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.recordedAt").value(sameInstant(DEFAULT_RECORDED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProjectExecutionRecordsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        Long id = projectExecutionRecord.getId();

        defaultProjectExecutionRecordFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProjectExecutionRecordFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProjectExecutionRecordFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByExecutionDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where executionDate equals to
        defaultProjectExecutionRecordFiltering(
            "executionDate.equals=" + DEFAULT_EXECUTION_DATE,
            "executionDate.equals=" + UPDATED_EXECUTION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByExecutionDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where executionDate in
        defaultProjectExecutionRecordFiltering(
            "executionDate.in=" + DEFAULT_EXECUTION_DATE + "," + UPDATED_EXECUTION_DATE,
            "executionDate.in=" + UPDATED_EXECUTION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByExecutionDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where executionDate is not null
        defaultProjectExecutionRecordFiltering("executionDate.specified=true", "executionDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByExecutionDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where executionDate is greater than or equal to
        defaultProjectExecutionRecordFiltering(
            "executionDate.greaterThanOrEqual=" + DEFAULT_EXECUTION_DATE,
            "executionDate.greaterThanOrEqual=" + UPDATED_EXECUTION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByExecutionDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where executionDate is less than or equal to
        defaultProjectExecutionRecordFiltering(
            "executionDate.lessThanOrEqual=" + DEFAULT_EXECUTION_DATE,
            "executionDate.lessThanOrEqual=" + SMALLER_EXECUTION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByExecutionDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where executionDate is less than
        defaultProjectExecutionRecordFiltering(
            "executionDate.lessThan=" + UPDATED_EXECUTION_DATE,
            "executionDate.lessThan=" + DEFAULT_EXECUTION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByExecutionDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where executionDate is greater than
        defaultProjectExecutionRecordFiltering(
            "executionDate.greaterThan=" + SMALLER_EXECUTION_DATE,
            "executionDate.greaterThan=" + DEFAULT_EXECUTION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByProgressPctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where progressPct equals to
        defaultProjectExecutionRecordFiltering("progressPct.equals=" + DEFAULT_PROGRESS_PCT, "progressPct.equals=" + UPDATED_PROGRESS_PCT);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByProgressPctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where progressPct in
        defaultProjectExecutionRecordFiltering(
            "progressPct.in=" + DEFAULT_PROGRESS_PCT + "," + UPDATED_PROGRESS_PCT,
            "progressPct.in=" + UPDATED_PROGRESS_PCT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByProgressPctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where progressPct is not null
        defaultProjectExecutionRecordFiltering("progressPct.specified=true", "progressPct.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByProgressPctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where progressPct is greater than or equal to
        defaultProjectExecutionRecordFiltering(
            "progressPct.greaterThanOrEqual=" + DEFAULT_PROGRESS_PCT,
            "progressPct.greaterThanOrEqual=" + UPDATED_PROGRESS_PCT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByProgressPctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where progressPct is less than or equal to
        defaultProjectExecutionRecordFiltering(
            "progressPct.lessThanOrEqual=" + DEFAULT_PROGRESS_PCT,
            "progressPct.lessThanOrEqual=" + SMALLER_PROGRESS_PCT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByProgressPctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where progressPct is less than
        defaultProjectExecutionRecordFiltering(
            "progressPct.lessThan=" + UPDATED_PROGRESS_PCT,
            "progressPct.lessThan=" + DEFAULT_PROGRESS_PCT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByProgressPctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where progressPct is greater than
        defaultProjectExecutionRecordFiltering(
            "progressPct.greaterThan=" + SMALLER_PROGRESS_PCT,
            "progressPct.greaterThan=" + DEFAULT_PROGRESS_PCT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByWorkedHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where workedHours equals to
        defaultProjectExecutionRecordFiltering("workedHours.equals=" + DEFAULT_WORKED_HOURS, "workedHours.equals=" + UPDATED_WORKED_HOURS);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByWorkedHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where workedHours in
        defaultProjectExecutionRecordFiltering(
            "workedHours.in=" + DEFAULT_WORKED_HOURS + "," + UPDATED_WORKED_HOURS,
            "workedHours.in=" + UPDATED_WORKED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByWorkedHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where workedHours is not null
        defaultProjectExecutionRecordFiltering("workedHours.specified=true", "workedHours.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByWorkedHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where workedHours is greater than or equal to
        defaultProjectExecutionRecordFiltering(
            "workedHours.greaterThanOrEqual=" + DEFAULT_WORKED_HOURS,
            "workedHours.greaterThanOrEqual=" + UPDATED_WORKED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByWorkedHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where workedHours is less than or equal to
        defaultProjectExecutionRecordFiltering(
            "workedHours.lessThanOrEqual=" + DEFAULT_WORKED_HOURS,
            "workedHours.lessThanOrEqual=" + SMALLER_WORKED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByWorkedHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where workedHours is less than
        defaultProjectExecutionRecordFiltering(
            "workedHours.lessThan=" + UPDATED_WORKED_HOURS,
            "workedHours.lessThan=" + DEFAULT_WORKED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByWorkedHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where workedHours is greater than
        defaultProjectExecutionRecordFiltering(
            "workedHours.greaterThan=" + SMALLER_WORKED_HOURS,
            "workedHours.greaterThan=" + DEFAULT_WORKED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where status equals to
        defaultProjectExecutionRecordFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where status in
        defaultProjectExecutionRecordFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where status is not null
        defaultProjectExecutionRecordFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByRecordedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where recordedAt equals to
        defaultProjectExecutionRecordFiltering("recordedAt.equals=" + DEFAULT_RECORDED_AT, "recordedAt.equals=" + UPDATED_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByRecordedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where recordedAt in
        defaultProjectExecutionRecordFiltering(
            "recordedAt.in=" + DEFAULT_RECORDED_AT + "," + UPDATED_RECORDED_AT,
            "recordedAt.in=" + UPDATED_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByRecordedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where recordedAt is not null
        defaultProjectExecutionRecordFiltering("recordedAt.specified=true", "recordedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByRecordedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where recordedAt is greater than or equal to
        defaultProjectExecutionRecordFiltering(
            "recordedAt.greaterThanOrEqual=" + DEFAULT_RECORDED_AT,
            "recordedAt.greaterThanOrEqual=" + UPDATED_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByRecordedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where recordedAt is less than or equal to
        defaultProjectExecutionRecordFiltering(
            "recordedAt.lessThanOrEqual=" + DEFAULT_RECORDED_AT,
            "recordedAt.lessThanOrEqual=" + SMALLER_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByRecordedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where recordedAt is less than
        defaultProjectExecutionRecordFiltering("recordedAt.lessThan=" + UPDATED_RECORDED_AT, "recordedAt.lessThan=" + DEFAULT_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByRecordedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where recordedAt is greater than
        defaultProjectExecutionRecordFiltering(
            "recordedAt.greaterThan=" + SMALLER_RECORDED_AT,
            "recordedAt.greaterThan=" + DEFAULT_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where createdBy equals to
        defaultProjectExecutionRecordFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where createdBy in
        defaultProjectExecutionRecordFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where createdBy is not null
        defaultProjectExecutionRecordFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where createdBy contains
        defaultProjectExecutionRecordFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where createdBy does not contain
        defaultProjectExecutionRecordFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where createdDate equals to
        defaultProjectExecutionRecordFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where createdDate in
        defaultProjectExecutionRecordFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where createdDate is not null
        defaultProjectExecutionRecordFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where lastModifiedBy equals to
        defaultProjectExecutionRecordFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where lastModifiedBy in
        defaultProjectExecutionRecordFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where lastModifiedBy is not null
        defaultProjectExecutionRecordFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where lastModifiedBy contains
        defaultProjectExecutionRecordFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where lastModifiedBy does not contain
        defaultProjectExecutionRecordFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where lastModifiedDate equals to
        defaultProjectExecutionRecordFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where lastModifiedDate in
        defaultProjectExecutionRecordFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        // Get all the projectExecutionRecordList where lastModifiedDate is not null
        defaultProjectExecutionRecordFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByProjectTaskIsEqualToSomething() throws Exception {
        ProjectTask projectTask;
        if (TestUtil.findAll(em, ProjectTask.class).isEmpty()) {
            projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);
            projectTask = ProjectTaskResourceIT.createEntity(em);
        } else {
            projectTask = TestUtil.findAll(em, ProjectTask.class).getFirst();
        }
        em.persist(projectTask);
        em.flush();
        projectExecutionRecord.setProjectTask(projectTask);
        projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);
        Long projectTaskId = projectTask.getId();
        // Get all the projectExecutionRecordList where projectTask equals to projectTaskId
        defaultProjectExecutionRecordShouldBeFound("projectTaskId.equals=" + projectTaskId);

        // Get all the projectExecutionRecordList where projectTask equals to (projectTaskId + 1)
        defaultProjectExecutionRecordShouldNotBeFound("projectTaskId.equals=" + (projectTaskId + 1));
    }

    @Test
    @Transactional
    void getAllProjectExecutionRecordsByRecordedByIsEqualToSomething() throws Exception {
        OrganizationMember recordedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);
            recordedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            recordedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(recordedBy);
        em.flush();
        projectExecutionRecord.setRecordedBy(recordedBy);
        projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);
        Long recordedById = recordedBy.getId();
        // Get all the projectExecutionRecordList where recordedBy equals to recordedById
        defaultProjectExecutionRecordShouldBeFound("recordedById.equals=" + recordedById);

        // Get all the projectExecutionRecordList where recordedBy equals to (recordedById + 1)
        defaultProjectExecutionRecordShouldNotBeFound("recordedById.equals=" + (recordedById + 1));
    }

    private void defaultProjectExecutionRecordFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProjectExecutionRecordShouldBeFound(shouldBeFound);
        defaultProjectExecutionRecordShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProjectExecutionRecordShouldBeFound(String filter) throws Exception {
        restProjectExecutionRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectExecutionRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].executionDate").value(hasItem(DEFAULT_EXECUTION_DATE.toString())))
            .andExpect(jsonPath("$.[*].progressPct").value(hasItem(sameNumber(DEFAULT_PROGRESS_PCT))))
            .andExpect(jsonPath("$.[*].workedHours").value(hasItem(sameNumber(DEFAULT_WORKED_HOURS))))
            .andExpect(jsonPath("$.[*].completedWork").value(hasItem(DEFAULT_COMPLETED_WORK)))
            .andExpect(jsonPath("$.[*].issues").value(hasItem(DEFAULT_ISSUES)))
            .andExpect(jsonPath("$.[*].nextSteps").value(hasItem(DEFAULT_NEXT_STEPS)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].recordedAt").value(hasItem(sameInstant(DEFAULT_RECORDED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProjectExecutionRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProjectExecutionRecordShouldNotBeFound(String filter) throws Exception {
        restProjectExecutionRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProjectExecutionRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProjectExecutionRecord() throws Exception {
        // Get the projectExecutionRecord
        restProjectExecutionRecordMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProjectExecutionRecord() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectExecutionRecord
        ProjectExecutionRecord updatedProjectExecutionRecord = projectExecutionRecordRepository
            .findById(projectExecutionRecord.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedProjectExecutionRecord are not directly saved in db
        em.detach(updatedProjectExecutionRecord);
        updatedProjectExecutionRecord
            .executionDate(UPDATED_EXECUTION_DATE)
            .progressPct(UPDATED_PROGRESS_PCT)
            .workedHours(UPDATED_WORKED_HOURS)
            .completedWork(UPDATED_COMPLETED_WORK)
            .issues(UPDATED_ISSUES)
            .nextSteps(UPDATED_NEXT_STEPS)
            .status(UPDATED_STATUS)
            .recordedAt(UPDATED_RECORDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(updatedProjectExecutionRecord);

        restProjectExecutionRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectExecutionRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectExecutionRecordDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProjectExecutionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProjectExecutionRecordToMatchAllProperties(updatedProjectExecutionRecord);
    }

    @Test
    @Transactional
    void putNonExistingProjectExecutionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectExecutionRecord.setId(longCount.incrementAndGet());

        // Create the ProjectExecutionRecord
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectExecutionRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectExecutionRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectExecutionRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectExecutionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProjectExecutionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectExecutionRecord.setId(longCount.incrementAndGet());

        // Create the ProjectExecutionRecord
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectExecutionRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectExecutionRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectExecutionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProjectExecutionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectExecutionRecord.setId(longCount.incrementAndGet());

        // Create the ProjectExecutionRecord
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectExecutionRecordMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectExecutionRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectExecutionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProjectExecutionRecordWithPatch() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectExecutionRecord using partial update
        ProjectExecutionRecord partialUpdatedProjectExecutionRecord = new ProjectExecutionRecord();
        partialUpdatedProjectExecutionRecord.setId(projectExecutionRecord.getId());

        partialUpdatedProjectExecutionRecord
            .progressPct(UPDATED_PROGRESS_PCT)
            .completedWork(UPDATED_COMPLETED_WORK)
            .status(UPDATED_STATUS)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectExecutionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectExecutionRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectExecutionRecord))
            )
            .andExpect(status().isOk());

        // Validate the ProjectExecutionRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectExecutionRecordUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProjectExecutionRecord, projectExecutionRecord),
            getPersistedProjectExecutionRecord(projectExecutionRecord)
        );
    }

    @Test
    @Transactional
    void fullUpdateProjectExecutionRecordWithPatch() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectExecutionRecord using partial update
        ProjectExecutionRecord partialUpdatedProjectExecutionRecord = new ProjectExecutionRecord();
        partialUpdatedProjectExecutionRecord.setId(projectExecutionRecord.getId());

        partialUpdatedProjectExecutionRecord
            .executionDate(UPDATED_EXECUTION_DATE)
            .progressPct(UPDATED_PROGRESS_PCT)
            .workedHours(UPDATED_WORKED_HOURS)
            .completedWork(UPDATED_COMPLETED_WORK)
            .issues(UPDATED_ISSUES)
            .nextSteps(UPDATED_NEXT_STEPS)
            .status(UPDATED_STATUS)
            .recordedAt(UPDATED_RECORDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectExecutionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectExecutionRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectExecutionRecord))
            )
            .andExpect(status().isOk());

        // Validate the ProjectExecutionRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectExecutionRecordUpdatableFieldsEquals(
            partialUpdatedProjectExecutionRecord,
            getPersistedProjectExecutionRecord(partialUpdatedProjectExecutionRecord)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProjectExecutionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectExecutionRecord.setId(longCount.incrementAndGet());

        // Create the ProjectExecutionRecord
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectExecutionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, projectExecutionRecordDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectExecutionRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectExecutionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProjectExecutionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectExecutionRecord.setId(longCount.incrementAndGet());

        // Create the ProjectExecutionRecord
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectExecutionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectExecutionRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectExecutionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProjectExecutionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectExecutionRecord.setId(longCount.incrementAndGet());

        // Create the ProjectExecutionRecord
        ProjectExecutionRecordDTO projectExecutionRecordDTO = projectExecutionRecordMapper.toDto(projectExecutionRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectExecutionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(projectExecutionRecordDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectExecutionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProjectExecutionRecord() throws Exception {
        // Initialize the database
        insertedProjectExecutionRecord = projectExecutionRecordRepository.saveAndFlush(projectExecutionRecord);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the projectExecutionRecord
        restProjectExecutionRecordMockMvc
            .perform(delete(ENTITY_API_URL_ID, projectExecutionRecord.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return projectExecutionRecordRepository.count();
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

    protected ProjectExecutionRecord getPersistedProjectExecutionRecord(ProjectExecutionRecord projectExecutionRecord) {
        return projectExecutionRecordRepository.findById(projectExecutionRecord.getId()).orElseThrow();
    }

    protected void assertPersistedProjectExecutionRecordToMatchAllProperties(ProjectExecutionRecord expectedProjectExecutionRecord) {
        assertProjectExecutionRecordAllPropertiesEquals(
            expectedProjectExecutionRecord,
            getPersistedProjectExecutionRecord(expectedProjectExecutionRecord)
        );
    }

    protected void assertPersistedProjectExecutionRecordToMatchUpdatableProperties(ProjectExecutionRecord expectedProjectExecutionRecord) {
        assertProjectExecutionRecordAllUpdatablePropertiesEquals(
            expectedProjectExecutionRecord,
            getPersistedProjectExecutionRecord(expectedProjectExecutionRecord)
        );
    }
}
