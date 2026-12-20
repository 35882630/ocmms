package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProjectPlanAsserts.*;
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
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectPlan;
import com.ocmms.cmms.domain.enumeration.ProjectPlanStatus;
import com.ocmms.cmms.domain.enumeration.ProjectPlanType;
import com.ocmms.cmms.repository.ProjectPlanRepository;
import com.ocmms.cmms.service.ProjectPlanService;
import com.ocmms.cmms.service.dto.ProjectPlanDTO;
import com.ocmms.cmms.service.mapper.ProjectPlanMapper;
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
 * Integration tests for the {@link ProjectPlanResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProjectPlanResourceIT {

    private static final String DEFAULT_PLAN_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PLAN_CODE = "BBBBBBBBBB";

    private static final Integer DEFAULT_VERSION_NUMBER = 1;
    private static final Integer UPDATED_VERSION_NUMBER = 2;
    private static final Integer SMALLER_VERSION_NUMBER = 1 - 1;

    private static final ProjectPlanType DEFAULT_PLAN_TYPE = ProjectPlanType.INITIAL;
    private static final ProjectPlanType UPDATED_PLAN_TYPE = ProjectPlanType.BASELINE;

    private static final ProjectPlanStatus DEFAULT_STATUS = ProjectPlanStatus.DRAFT;
    private static final ProjectPlanStatus UPDATED_STATUS = ProjectPlanStatus.UNDER_REVIEW;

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

    private static final BigDecimal DEFAULT_BUDGET_BASELINE = new BigDecimal(1);
    private static final BigDecimal UPDATED_BUDGET_BASELINE = new BigDecimal(2);
    private static final BigDecimal SMALLER_BUDGET_BASELINE = new BigDecimal(1 - 1);

    private static final ZonedDateTime DEFAULT_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CHANGE_SUMMARY = "AAAAAAAAAA";
    private static final String UPDATED_CHANGE_SUMMARY = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/project-plans";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProjectPlanRepository projectPlanRepository;

    @Mock
    private ProjectPlanRepository projectPlanRepositoryMock;

    @Autowired
    private ProjectPlanMapper projectPlanMapper;

    @Mock
    private ProjectPlanService projectPlanServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProjectPlanMockMvc;

    private ProjectPlan projectPlan;

    private ProjectPlan insertedProjectPlan;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectPlan createEntity(EntityManager em) {
        ProjectPlan projectPlan = new ProjectPlan()
            .planCode(DEFAULT_PLAN_CODE)
            .versionNumber(DEFAULT_VERSION_NUMBER)
            .planType(DEFAULT_PLAN_TYPE)
            .status(DEFAULT_STATUS)
            .plannedStart(DEFAULT_PLANNED_START)
            .plannedFinish(DEFAULT_PLANNED_FINISH)
            .baselineStart(DEFAULT_BASELINE_START)
            .baselineFinish(DEFAULT_BASELINE_FINISH)
            .budgetBaseline(DEFAULT_BUDGET_BASELINE)
            .approvedAt(DEFAULT_APPROVED_AT)
            .changeSummary(DEFAULT_CHANGE_SUMMARY)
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
        projectPlan.setProject(project);
        return projectPlan;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectPlan createUpdatedEntity(EntityManager em) {
        ProjectPlan updatedProjectPlan = new ProjectPlan()
            .planCode(UPDATED_PLAN_CODE)
            .versionNumber(UPDATED_VERSION_NUMBER)
            .planType(UPDATED_PLAN_TYPE)
            .status(UPDATED_STATUS)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .baselineStart(UPDATED_BASELINE_START)
            .baselineFinish(UPDATED_BASELINE_FINISH)
            .budgetBaseline(UPDATED_BUDGET_BASELINE)
            .approvedAt(UPDATED_APPROVED_AT)
            .changeSummary(UPDATED_CHANGE_SUMMARY)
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
        updatedProjectPlan.setProject(project);
        return updatedProjectPlan;
    }

    @BeforeEach
    void initTest() {
        projectPlan = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProjectPlan != null) {
            projectPlanRepository.delete(insertedProjectPlan);
            insertedProjectPlan = null;
        }
    }

    @Test
    @Transactional
    void createProjectPlan() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProjectPlan
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);
        var returnedProjectPlanDTO = om.readValue(
            restProjectPlanMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectPlanDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProjectPlanDTO.class
        );

        // Validate the ProjectPlan in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProjectPlan = projectPlanMapper.toEntity(returnedProjectPlanDTO);
        assertProjectPlanUpdatableFieldsEquals(returnedProjectPlan, getPersistedProjectPlan(returnedProjectPlan));

        insertedProjectPlan = returnedProjectPlan;
    }

    @Test
    @Transactional
    void createProjectPlanWithExistingId() throws Exception {
        // Create the ProjectPlan with an existing ID
        projectPlan.setId(1L);
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProjectPlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectPlanDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProjectPlan in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPlanCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectPlan.setPlanCode(null);

        // Create the ProjectPlan, which fails.
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        restProjectPlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectPlanDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVersionNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectPlan.setVersionNumber(null);

        // Create the ProjectPlan, which fails.
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        restProjectPlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectPlanDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlanTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectPlan.setPlanType(null);

        // Create the ProjectPlan, which fails.
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        restProjectPlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectPlanDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectPlan.setStatus(null);

        // Create the ProjectPlan, which fails.
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        restProjectPlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectPlanDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProjectPlans() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList
        restProjectPlanMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectPlan.getId().intValue())))
            .andExpect(jsonPath("$.[*].planCode").value(hasItem(DEFAULT_PLAN_CODE)))
            .andExpect(jsonPath("$.[*].versionNumber").value(hasItem(DEFAULT_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].planType").value(hasItem(DEFAULT_PLAN_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(DEFAULT_PLANNED_START.toString())))
            .andExpect(jsonPath("$.[*].plannedFinish").value(hasItem(DEFAULT_PLANNED_FINISH.toString())))
            .andExpect(jsonPath("$.[*].baselineStart").value(hasItem(DEFAULT_BASELINE_START.toString())))
            .andExpect(jsonPath("$.[*].baselineFinish").value(hasItem(DEFAULT_BASELINE_FINISH.toString())))
            .andExpect(jsonPath("$.[*].budgetBaseline").value(hasItem(sameNumber(DEFAULT_BUDGET_BASELINE))))
            .andExpect(jsonPath("$.[*].approvedAt").value(hasItem(sameInstant(DEFAULT_APPROVED_AT))))
            .andExpect(jsonPath("$.[*].changeSummary").value(hasItem(DEFAULT_CHANGE_SUMMARY)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectPlansWithEagerRelationshipsIsEnabled() throws Exception {
        when(projectPlanServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectPlanMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(projectPlanServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectPlansWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(projectPlanServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectPlanMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(projectPlanRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProjectPlan() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get the projectPlan
        restProjectPlanMockMvc
            .perform(get(ENTITY_API_URL_ID, projectPlan.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(projectPlan.getId().intValue()))
            .andExpect(jsonPath("$.planCode").value(DEFAULT_PLAN_CODE))
            .andExpect(jsonPath("$.versionNumber").value(DEFAULT_VERSION_NUMBER))
            .andExpect(jsonPath("$.planType").value(DEFAULT_PLAN_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.plannedStart").value(DEFAULT_PLANNED_START.toString()))
            .andExpect(jsonPath("$.plannedFinish").value(DEFAULT_PLANNED_FINISH.toString()))
            .andExpect(jsonPath("$.baselineStart").value(DEFAULT_BASELINE_START.toString()))
            .andExpect(jsonPath("$.baselineFinish").value(DEFAULT_BASELINE_FINISH.toString()))
            .andExpect(jsonPath("$.budgetBaseline").value(sameNumber(DEFAULT_BUDGET_BASELINE)))
            .andExpect(jsonPath("$.approvedAt").value(sameInstant(DEFAULT_APPROVED_AT)))
            .andExpect(jsonPath("$.changeSummary").value(DEFAULT_CHANGE_SUMMARY))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProjectPlansByIdFiltering() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        Long id = projectPlan.getId();

        defaultProjectPlanFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProjectPlanFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProjectPlanFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlanCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where planCode equals to
        defaultProjectPlanFiltering("planCode.equals=" + DEFAULT_PLAN_CODE, "planCode.equals=" + UPDATED_PLAN_CODE);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlanCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where planCode in
        defaultProjectPlanFiltering("planCode.in=" + DEFAULT_PLAN_CODE + "," + UPDATED_PLAN_CODE, "planCode.in=" + UPDATED_PLAN_CODE);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlanCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where planCode is not null
        defaultProjectPlanFiltering("planCode.specified=true", "planCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlanCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where planCode contains
        defaultProjectPlanFiltering("planCode.contains=" + DEFAULT_PLAN_CODE, "planCode.contains=" + UPDATED_PLAN_CODE);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlanCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where planCode does not contain
        defaultProjectPlanFiltering("planCode.doesNotContain=" + UPDATED_PLAN_CODE, "planCode.doesNotContain=" + DEFAULT_PLAN_CODE);
    }

    @Test
    @Transactional
    void getAllProjectPlansByVersionNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where versionNumber equals to
        defaultProjectPlanFiltering("versionNumber.equals=" + DEFAULT_VERSION_NUMBER, "versionNumber.equals=" + UPDATED_VERSION_NUMBER);
    }

    @Test
    @Transactional
    void getAllProjectPlansByVersionNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where versionNumber in
        defaultProjectPlanFiltering(
            "versionNumber.in=" + DEFAULT_VERSION_NUMBER + "," + UPDATED_VERSION_NUMBER,
            "versionNumber.in=" + UPDATED_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByVersionNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where versionNumber is not null
        defaultProjectPlanFiltering("versionNumber.specified=true", "versionNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByVersionNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where versionNumber is greater than or equal to
        defaultProjectPlanFiltering(
            "versionNumber.greaterThanOrEqual=" + DEFAULT_VERSION_NUMBER,
            "versionNumber.greaterThanOrEqual=" + UPDATED_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByVersionNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where versionNumber is less than or equal to
        defaultProjectPlanFiltering(
            "versionNumber.lessThanOrEqual=" + DEFAULT_VERSION_NUMBER,
            "versionNumber.lessThanOrEqual=" + SMALLER_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByVersionNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where versionNumber is less than
        defaultProjectPlanFiltering("versionNumber.lessThan=" + UPDATED_VERSION_NUMBER, "versionNumber.lessThan=" + DEFAULT_VERSION_NUMBER);
    }

    @Test
    @Transactional
    void getAllProjectPlansByVersionNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where versionNumber is greater than
        defaultProjectPlanFiltering(
            "versionNumber.greaterThan=" + SMALLER_VERSION_NUMBER,
            "versionNumber.greaterThan=" + DEFAULT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlanTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where planType equals to
        defaultProjectPlanFiltering("planType.equals=" + DEFAULT_PLAN_TYPE, "planType.equals=" + UPDATED_PLAN_TYPE);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlanTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where planType in
        defaultProjectPlanFiltering("planType.in=" + DEFAULT_PLAN_TYPE + "," + UPDATED_PLAN_TYPE, "planType.in=" + UPDATED_PLAN_TYPE);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlanTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where planType is not null
        defaultProjectPlanFiltering("planType.specified=true", "planType.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where status equals to
        defaultProjectPlanFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectPlansByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where status in
        defaultProjectPlanFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectPlansByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where status is not null
        defaultProjectPlanFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedStart equals to
        defaultProjectPlanFiltering("plannedStart.equals=" + DEFAULT_PLANNED_START, "plannedStart.equals=" + UPDATED_PLANNED_START);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedStart in
        defaultProjectPlanFiltering(
            "plannedStart.in=" + DEFAULT_PLANNED_START + "," + UPDATED_PLANNED_START,
            "plannedStart.in=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedStart is not null
        defaultProjectPlanFiltering("plannedStart.specified=true", "plannedStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedStart is greater than or equal to
        defaultProjectPlanFiltering(
            "plannedStart.greaterThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.greaterThanOrEqual=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedStart is less than or equal to
        defaultProjectPlanFiltering(
            "plannedStart.lessThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.lessThanOrEqual=" + SMALLER_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedStart is less than
        defaultProjectPlanFiltering("plannedStart.lessThan=" + UPDATED_PLANNED_START, "plannedStart.lessThan=" + DEFAULT_PLANNED_START);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedStart is greater than
        defaultProjectPlanFiltering(
            "plannedStart.greaterThan=" + SMALLER_PLANNED_START,
            "plannedStart.greaterThan=" + DEFAULT_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedFinish equals to
        defaultProjectPlanFiltering("plannedFinish.equals=" + DEFAULT_PLANNED_FINISH, "plannedFinish.equals=" + UPDATED_PLANNED_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedFinish in
        defaultProjectPlanFiltering(
            "plannedFinish.in=" + DEFAULT_PLANNED_FINISH + "," + UPDATED_PLANNED_FINISH,
            "plannedFinish.in=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedFinish is not null
        defaultProjectPlanFiltering("plannedFinish.specified=true", "plannedFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedFinish is greater than or equal to
        defaultProjectPlanFiltering(
            "plannedFinish.greaterThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.greaterThanOrEqual=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedFinish is less than or equal to
        defaultProjectPlanFiltering(
            "plannedFinish.lessThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.lessThanOrEqual=" + SMALLER_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedFinish is less than
        defaultProjectPlanFiltering("plannedFinish.lessThan=" + UPDATED_PLANNED_FINISH, "plannedFinish.lessThan=" + DEFAULT_PLANNED_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectPlansByPlannedFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where plannedFinish is greater than
        defaultProjectPlanFiltering(
            "plannedFinish.greaterThan=" + SMALLER_PLANNED_FINISH,
            "plannedFinish.greaterThan=" + DEFAULT_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineStart equals to
        defaultProjectPlanFiltering("baselineStart.equals=" + DEFAULT_BASELINE_START, "baselineStart.equals=" + UPDATED_BASELINE_START);
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineStart in
        defaultProjectPlanFiltering(
            "baselineStart.in=" + DEFAULT_BASELINE_START + "," + UPDATED_BASELINE_START,
            "baselineStart.in=" + UPDATED_BASELINE_START
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineStart is not null
        defaultProjectPlanFiltering("baselineStart.specified=true", "baselineStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineStart is greater than or equal to
        defaultProjectPlanFiltering(
            "baselineStart.greaterThanOrEqual=" + DEFAULT_BASELINE_START,
            "baselineStart.greaterThanOrEqual=" + UPDATED_BASELINE_START
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineStart is less than or equal to
        defaultProjectPlanFiltering(
            "baselineStart.lessThanOrEqual=" + DEFAULT_BASELINE_START,
            "baselineStart.lessThanOrEqual=" + SMALLER_BASELINE_START
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineStart is less than
        defaultProjectPlanFiltering("baselineStart.lessThan=" + UPDATED_BASELINE_START, "baselineStart.lessThan=" + DEFAULT_BASELINE_START);
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineStart is greater than
        defaultProjectPlanFiltering(
            "baselineStart.greaterThan=" + SMALLER_BASELINE_START,
            "baselineStart.greaterThan=" + DEFAULT_BASELINE_START
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineFinish equals to
        defaultProjectPlanFiltering("baselineFinish.equals=" + DEFAULT_BASELINE_FINISH, "baselineFinish.equals=" + UPDATED_BASELINE_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineFinish in
        defaultProjectPlanFiltering(
            "baselineFinish.in=" + DEFAULT_BASELINE_FINISH + "," + UPDATED_BASELINE_FINISH,
            "baselineFinish.in=" + UPDATED_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineFinish is not null
        defaultProjectPlanFiltering("baselineFinish.specified=true", "baselineFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineFinish is greater than or equal to
        defaultProjectPlanFiltering(
            "baselineFinish.greaterThanOrEqual=" + DEFAULT_BASELINE_FINISH,
            "baselineFinish.greaterThanOrEqual=" + UPDATED_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineFinish is less than or equal to
        defaultProjectPlanFiltering(
            "baselineFinish.lessThanOrEqual=" + DEFAULT_BASELINE_FINISH,
            "baselineFinish.lessThanOrEqual=" + SMALLER_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineFinish is less than
        defaultProjectPlanFiltering(
            "baselineFinish.lessThan=" + UPDATED_BASELINE_FINISH,
            "baselineFinish.lessThan=" + DEFAULT_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBaselineFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where baselineFinish is greater than
        defaultProjectPlanFiltering(
            "baselineFinish.greaterThan=" + SMALLER_BASELINE_FINISH,
            "baselineFinish.greaterThan=" + DEFAULT_BASELINE_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBudgetBaselineIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where budgetBaseline equals to
        defaultProjectPlanFiltering("budgetBaseline.equals=" + DEFAULT_BUDGET_BASELINE, "budgetBaseline.equals=" + UPDATED_BUDGET_BASELINE);
    }

    @Test
    @Transactional
    void getAllProjectPlansByBudgetBaselineIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where budgetBaseline in
        defaultProjectPlanFiltering(
            "budgetBaseline.in=" + DEFAULT_BUDGET_BASELINE + "," + UPDATED_BUDGET_BASELINE,
            "budgetBaseline.in=" + UPDATED_BUDGET_BASELINE
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBudgetBaselineIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where budgetBaseline is not null
        defaultProjectPlanFiltering("budgetBaseline.specified=true", "budgetBaseline.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByBudgetBaselineIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where budgetBaseline is greater than or equal to
        defaultProjectPlanFiltering(
            "budgetBaseline.greaterThanOrEqual=" + DEFAULT_BUDGET_BASELINE,
            "budgetBaseline.greaterThanOrEqual=" + UPDATED_BUDGET_BASELINE
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBudgetBaselineIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where budgetBaseline is less than or equal to
        defaultProjectPlanFiltering(
            "budgetBaseline.lessThanOrEqual=" + DEFAULT_BUDGET_BASELINE,
            "budgetBaseline.lessThanOrEqual=" + SMALLER_BUDGET_BASELINE
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBudgetBaselineIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where budgetBaseline is less than
        defaultProjectPlanFiltering(
            "budgetBaseline.lessThan=" + UPDATED_BUDGET_BASELINE,
            "budgetBaseline.lessThan=" + DEFAULT_BUDGET_BASELINE
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByBudgetBaselineIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where budgetBaseline is greater than
        defaultProjectPlanFiltering(
            "budgetBaseline.greaterThan=" + SMALLER_BUDGET_BASELINE,
            "budgetBaseline.greaterThan=" + DEFAULT_BUDGET_BASELINE
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByApprovedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where approvedAt equals to
        defaultProjectPlanFiltering("approvedAt.equals=" + DEFAULT_APPROVED_AT, "approvedAt.equals=" + UPDATED_APPROVED_AT);
    }

    @Test
    @Transactional
    void getAllProjectPlansByApprovedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where approvedAt in
        defaultProjectPlanFiltering(
            "approvedAt.in=" + DEFAULT_APPROVED_AT + "," + UPDATED_APPROVED_AT,
            "approvedAt.in=" + UPDATED_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByApprovedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where approvedAt is not null
        defaultProjectPlanFiltering("approvedAt.specified=true", "approvedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByApprovedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where approvedAt is greater than or equal to
        defaultProjectPlanFiltering(
            "approvedAt.greaterThanOrEqual=" + DEFAULT_APPROVED_AT,
            "approvedAt.greaterThanOrEqual=" + UPDATED_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByApprovedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where approvedAt is less than or equal to
        defaultProjectPlanFiltering(
            "approvedAt.lessThanOrEqual=" + DEFAULT_APPROVED_AT,
            "approvedAt.lessThanOrEqual=" + SMALLER_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByApprovedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where approvedAt is less than
        defaultProjectPlanFiltering("approvedAt.lessThan=" + UPDATED_APPROVED_AT, "approvedAt.lessThan=" + DEFAULT_APPROVED_AT);
    }

    @Test
    @Transactional
    void getAllProjectPlansByApprovedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where approvedAt is greater than
        defaultProjectPlanFiltering("approvedAt.greaterThan=" + SMALLER_APPROVED_AT, "approvedAt.greaterThan=" + DEFAULT_APPROVED_AT);
    }

    @Test
    @Transactional
    void getAllProjectPlansByChangeSummaryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where changeSummary equals to
        defaultProjectPlanFiltering("changeSummary.equals=" + DEFAULT_CHANGE_SUMMARY, "changeSummary.equals=" + UPDATED_CHANGE_SUMMARY);
    }

    @Test
    @Transactional
    void getAllProjectPlansByChangeSummaryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where changeSummary in
        defaultProjectPlanFiltering(
            "changeSummary.in=" + DEFAULT_CHANGE_SUMMARY + "," + UPDATED_CHANGE_SUMMARY,
            "changeSummary.in=" + UPDATED_CHANGE_SUMMARY
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByChangeSummaryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where changeSummary is not null
        defaultProjectPlanFiltering("changeSummary.specified=true", "changeSummary.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByChangeSummaryContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where changeSummary contains
        defaultProjectPlanFiltering("changeSummary.contains=" + DEFAULT_CHANGE_SUMMARY, "changeSummary.contains=" + UPDATED_CHANGE_SUMMARY);
    }

    @Test
    @Transactional
    void getAllProjectPlansByChangeSummaryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where changeSummary does not contain
        defaultProjectPlanFiltering(
            "changeSummary.doesNotContain=" + UPDATED_CHANGE_SUMMARY,
            "changeSummary.doesNotContain=" + DEFAULT_CHANGE_SUMMARY
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where createdBy equals to
        defaultProjectPlanFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectPlansByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where createdBy in
        defaultProjectPlanFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectPlansByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where createdBy is not null
        defaultProjectPlanFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where createdBy contains
        defaultProjectPlanFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectPlansByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where createdBy does not contain
        defaultProjectPlanFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectPlansByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where createdDate equals to
        defaultProjectPlanFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProjectPlansByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where createdDate in
        defaultProjectPlanFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where createdDate is not null
        defaultProjectPlanFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where lastModifiedBy equals to
        defaultProjectPlanFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where lastModifiedBy in
        defaultProjectPlanFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where lastModifiedBy is not null
        defaultProjectPlanFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where lastModifiedBy contains
        defaultProjectPlanFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where lastModifiedBy does not contain
        defaultProjectPlanFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where lastModifiedDate equals to
        defaultProjectPlanFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where lastModifiedDate in
        defaultProjectPlanFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectPlansByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        // Get all the projectPlanList where lastModifiedDate is not null
        defaultProjectPlanFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectPlansByProjectIsEqualToSomething() throws Exception {
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            projectPlanRepository.saveAndFlush(projectPlan);
            project = ProjectResourceIT.createEntity(em);
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        em.persist(project);
        em.flush();
        projectPlan.setProject(project);
        projectPlanRepository.saveAndFlush(projectPlan);
        Long projectId = project.getId();
        // Get all the projectPlanList where project equals to projectId
        defaultProjectPlanShouldBeFound("projectId.equals=" + projectId);

        // Get all the projectPlanList where project equals to (projectId + 1)
        defaultProjectPlanShouldNotBeFound("projectId.equals=" + (projectId + 1));
    }

    @Test
    @Transactional
    void getAllProjectPlansByApprovedByIsEqualToSomething() throws Exception {
        OrganizationMember approvedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            projectPlanRepository.saveAndFlush(projectPlan);
            approvedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            approvedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approvedBy);
        em.flush();
        projectPlan.setApprovedBy(approvedBy);
        projectPlanRepository.saveAndFlush(projectPlan);
        Long approvedById = approvedBy.getId();
        // Get all the projectPlanList where approvedBy equals to approvedById
        defaultProjectPlanShouldBeFound("approvedById.equals=" + approvedById);

        // Get all the projectPlanList where approvedBy equals to (approvedById + 1)
        defaultProjectPlanShouldNotBeFound("approvedById.equals=" + (approvedById + 1));
    }

    private void defaultProjectPlanFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProjectPlanShouldBeFound(shouldBeFound);
        defaultProjectPlanShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProjectPlanShouldBeFound(String filter) throws Exception {
        restProjectPlanMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectPlan.getId().intValue())))
            .andExpect(jsonPath("$.[*].planCode").value(hasItem(DEFAULT_PLAN_CODE)))
            .andExpect(jsonPath("$.[*].versionNumber").value(hasItem(DEFAULT_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].planType").value(hasItem(DEFAULT_PLAN_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(DEFAULT_PLANNED_START.toString())))
            .andExpect(jsonPath("$.[*].plannedFinish").value(hasItem(DEFAULT_PLANNED_FINISH.toString())))
            .andExpect(jsonPath("$.[*].baselineStart").value(hasItem(DEFAULT_BASELINE_START.toString())))
            .andExpect(jsonPath("$.[*].baselineFinish").value(hasItem(DEFAULT_BASELINE_FINISH.toString())))
            .andExpect(jsonPath("$.[*].budgetBaseline").value(hasItem(sameNumber(DEFAULT_BUDGET_BASELINE))))
            .andExpect(jsonPath("$.[*].approvedAt").value(hasItem(sameInstant(DEFAULT_APPROVED_AT))))
            .andExpect(jsonPath("$.[*].changeSummary").value(hasItem(DEFAULT_CHANGE_SUMMARY)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProjectPlanMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProjectPlanShouldNotBeFound(String filter) throws Exception {
        restProjectPlanMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProjectPlanMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProjectPlan() throws Exception {
        // Get the projectPlan
        restProjectPlanMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProjectPlan() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectPlan
        ProjectPlan updatedProjectPlan = projectPlanRepository.findById(projectPlan.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProjectPlan are not directly saved in db
        em.detach(updatedProjectPlan);
        updatedProjectPlan
            .planCode(UPDATED_PLAN_CODE)
            .versionNumber(UPDATED_VERSION_NUMBER)
            .planType(UPDATED_PLAN_TYPE)
            .status(UPDATED_STATUS)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .baselineStart(UPDATED_BASELINE_START)
            .baselineFinish(UPDATED_BASELINE_FINISH)
            .budgetBaseline(UPDATED_BUDGET_BASELINE)
            .approvedAt(UPDATED_APPROVED_AT)
            .changeSummary(UPDATED_CHANGE_SUMMARY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(updatedProjectPlan);

        restProjectPlanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectPlanDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectPlanDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProjectPlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProjectPlanToMatchAllProperties(updatedProjectPlan);
    }

    @Test
    @Transactional
    void putNonExistingProjectPlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectPlan.setId(longCount.incrementAndGet());

        // Create the ProjectPlan
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectPlanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectPlanDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectPlanDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectPlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProjectPlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectPlan.setId(longCount.incrementAndGet());

        // Create the ProjectPlan
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectPlanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectPlanDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectPlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProjectPlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectPlan.setId(longCount.incrementAndGet());

        // Create the ProjectPlan
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectPlanMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectPlanDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectPlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProjectPlanWithPatch() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectPlan using partial update
        ProjectPlan partialUpdatedProjectPlan = new ProjectPlan();
        partialUpdatedProjectPlan.setId(projectPlan.getId());

        partialUpdatedProjectPlan
            .planCode(UPDATED_PLAN_CODE)
            .planType(UPDATED_PLAN_TYPE)
            .status(UPDATED_STATUS)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .changeSummary(UPDATED_CHANGE_SUMMARY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE);

        restProjectPlanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectPlan.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectPlan))
            )
            .andExpect(status().isOk());

        // Validate the ProjectPlan in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectPlanUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProjectPlan, projectPlan),
            getPersistedProjectPlan(projectPlan)
        );
    }

    @Test
    @Transactional
    void fullUpdateProjectPlanWithPatch() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectPlan using partial update
        ProjectPlan partialUpdatedProjectPlan = new ProjectPlan();
        partialUpdatedProjectPlan.setId(projectPlan.getId());

        partialUpdatedProjectPlan
            .planCode(UPDATED_PLAN_CODE)
            .versionNumber(UPDATED_VERSION_NUMBER)
            .planType(UPDATED_PLAN_TYPE)
            .status(UPDATED_STATUS)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .baselineStart(UPDATED_BASELINE_START)
            .baselineFinish(UPDATED_BASELINE_FINISH)
            .budgetBaseline(UPDATED_BUDGET_BASELINE)
            .approvedAt(UPDATED_APPROVED_AT)
            .changeSummary(UPDATED_CHANGE_SUMMARY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectPlanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectPlan.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectPlan))
            )
            .andExpect(status().isOk());

        // Validate the ProjectPlan in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectPlanUpdatableFieldsEquals(partialUpdatedProjectPlan, getPersistedProjectPlan(partialUpdatedProjectPlan));
    }

    @Test
    @Transactional
    void patchNonExistingProjectPlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectPlan.setId(longCount.incrementAndGet());

        // Create the ProjectPlan
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectPlanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, projectPlanDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectPlanDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectPlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProjectPlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectPlan.setId(longCount.incrementAndGet());

        // Create the ProjectPlan
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectPlanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectPlanDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectPlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProjectPlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectPlan.setId(longCount.incrementAndGet());

        // Create the ProjectPlan
        ProjectPlanDTO projectPlanDTO = projectPlanMapper.toDto(projectPlan);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectPlanMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(projectPlanDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectPlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProjectPlan() throws Exception {
        // Initialize the database
        insertedProjectPlan = projectPlanRepository.saveAndFlush(projectPlan);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the projectPlan
        restProjectPlanMockMvc
            .perform(delete(ENTITY_API_URL_ID, projectPlan.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return projectPlanRepository.count();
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

    protected ProjectPlan getPersistedProjectPlan(ProjectPlan projectPlan) {
        return projectPlanRepository.findById(projectPlan.getId()).orElseThrow();
    }

    protected void assertPersistedProjectPlanToMatchAllProperties(ProjectPlan expectedProjectPlan) {
        assertProjectPlanAllPropertiesEquals(expectedProjectPlan, getPersistedProjectPlan(expectedProjectPlan));
    }

    protected void assertPersistedProjectPlanToMatchUpdatableProperties(ProjectPlan expectedProjectPlan) {
        assertProjectPlanAllUpdatablePropertiesEquals(expectedProjectPlan, getPersistedProjectPlan(expectedProjectPlan));
    }
}
