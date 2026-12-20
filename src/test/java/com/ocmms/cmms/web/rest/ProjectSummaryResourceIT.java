package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProjectSummaryAsserts.*;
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
import com.ocmms.cmms.domain.ProjectSummary;
import com.ocmms.cmms.domain.enumeration.ProjectStatus;
import com.ocmms.cmms.domain.enumeration.ProjectSummaryType;
import com.ocmms.cmms.repository.ProjectSummaryRepository;
import com.ocmms.cmms.service.ProjectSummaryService;
import com.ocmms.cmms.service.dto.ProjectSummaryDTO;
import com.ocmms.cmms.service.mapper.ProjectSummaryMapper;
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
 * Integration tests for the {@link ProjectSummaryResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProjectSummaryResourceIT {

    private static final String DEFAULT_SUMMARY_CODE = "AAAAAAAAAA";
    private static final String UPDATED_SUMMARY_CODE = "BBBBBBBBBB";

    private static final ProjectSummaryType DEFAULT_SUMMARY_TYPE = ProjectSummaryType.WEEKLY;
    private static final ProjectSummaryType UPDATED_SUMMARY_TYPE = ProjectSummaryType.MONTHLY;

    private static final LocalDate DEFAULT_PERIOD_START = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_START = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PERIOD_START = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_PERIOD_END = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_END = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PERIOD_END = LocalDate.ofEpochDay(-1L);

    private static final ProjectStatus DEFAULT_OVERALL_STATUS = ProjectStatus.DRAFT;
    private static final ProjectStatus UPDATED_OVERALL_STATUS = ProjectStatus.PLANNED;

    private static final String DEFAULT_EXECUTIVE_SUMMARY = "AAAAAAAAAA";
    private static final String UPDATED_EXECUTIVE_SUMMARY = "BBBBBBBBBB";

    private static final String DEFAULT_COMPLETED_MILESTONES = "AAAAAAAAAA";
    private static final String UPDATED_COMPLETED_MILESTONES = "BBBBBBBBBB";

    private static final String DEFAULT_RISKS_AND_ISSUES = "AAAAAAAAAA";
    private static final String UPDATED_RISKS_AND_ISSUES = "BBBBBBBBBB";

    private static final String DEFAULT_LESSONS_LEARNED = "AAAAAAAAAA";
    private static final String UPDATED_LESSONS_LEARNED = "BBBBBBBBBB";

    private static final String DEFAULT_NEXT_STEPS = "AAAAAAAAAA";
    private static final String UPDATED_NEXT_STEPS = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_FINAL_COST = new BigDecimal(1);
    private static final BigDecimal UPDATED_FINAL_COST = new BigDecimal(2);
    private static final BigDecimal SMALLER_FINAL_COST = new BigDecimal(1 - 1);

    private static final ZonedDateTime DEFAULT_REPORTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_REPORTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_REPORTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/project-summaries";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProjectSummaryRepository projectSummaryRepository;

    @Mock
    private ProjectSummaryRepository projectSummaryRepositoryMock;

    @Autowired
    private ProjectSummaryMapper projectSummaryMapper;

    @Mock
    private ProjectSummaryService projectSummaryServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProjectSummaryMockMvc;

    private ProjectSummary projectSummary;

    private ProjectSummary insertedProjectSummary;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectSummary createEntity(EntityManager em) {
        ProjectSummary projectSummary = new ProjectSummary()
            .summaryCode(DEFAULT_SUMMARY_CODE)
            .summaryType(DEFAULT_SUMMARY_TYPE)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .overallStatus(DEFAULT_OVERALL_STATUS)
            .executiveSummary(DEFAULT_EXECUTIVE_SUMMARY)
            .completedMilestones(DEFAULT_COMPLETED_MILESTONES)
            .risksAndIssues(DEFAULT_RISKS_AND_ISSUES)
            .lessonsLearned(DEFAULT_LESSONS_LEARNED)
            .nextSteps(DEFAULT_NEXT_STEPS)
            .finalCost(DEFAULT_FINAL_COST)
            .reportedAt(DEFAULT_REPORTED_AT)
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
        projectSummary.setProject(project);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        projectSummary.setReportedBy(organizationMember);
        return projectSummary;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectSummary createUpdatedEntity(EntityManager em) {
        ProjectSummary updatedProjectSummary = new ProjectSummary()
            .summaryCode(UPDATED_SUMMARY_CODE)
            .summaryType(UPDATED_SUMMARY_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .overallStatus(UPDATED_OVERALL_STATUS)
            .executiveSummary(UPDATED_EXECUTIVE_SUMMARY)
            .completedMilestones(UPDATED_COMPLETED_MILESTONES)
            .risksAndIssues(UPDATED_RISKS_AND_ISSUES)
            .lessonsLearned(UPDATED_LESSONS_LEARNED)
            .nextSteps(UPDATED_NEXT_STEPS)
            .finalCost(UPDATED_FINAL_COST)
            .reportedAt(UPDATED_REPORTED_AT)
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
        updatedProjectSummary.setProject(project);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedProjectSummary.setReportedBy(organizationMember);
        return updatedProjectSummary;
    }

    @BeforeEach
    void initTest() {
        projectSummary = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProjectSummary != null) {
            projectSummaryRepository.delete(insertedProjectSummary);
            insertedProjectSummary = null;
        }
    }

    @Test
    @Transactional
    void createProjectSummary() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProjectSummary
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);
        var returnedProjectSummaryDTO = om.readValue(
            restProjectSummaryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectSummaryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProjectSummaryDTO.class
        );

        // Validate the ProjectSummary in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProjectSummary = projectSummaryMapper.toEntity(returnedProjectSummaryDTO);
        assertProjectSummaryUpdatableFieldsEquals(returnedProjectSummary, getPersistedProjectSummary(returnedProjectSummary));

        insertedProjectSummary = returnedProjectSummary;
    }

    @Test
    @Transactional
    void createProjectSummaryWithExistingId() throws Exception {
        // Create the ProjectSummary with an existing ID
        projectSummary.setId(1L);
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProjectSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectSummaryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProjectSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSummaryCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectSummary.setSummaryCode(null);

        // Create the ProjectSummary, which fails.
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        restProjectSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectSummaryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSummaryTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectSummary.setSummaryType(null);

        // Create the ProjectSummary, which fails.
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        restProjectSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectSummaryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkOverallStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectSummary.setOverallStatus(null);

        // Create the ProjectSummary, which fails.
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        restProjectSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectSummaryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReportedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectSummary.setReportedAt(null);

        // Create the ProjectSummary, which fails.
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        restProjectSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectSummaryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProjectSummaries() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList
        restProjectSummaryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectSummary.getId().intValue())))
            .andExpect(jsonPath("$.[*].summaryCode").value(hasItem(DEFAULT_SUMMARY_CODE)))
            .andExpect(jsonPath("$.[*].summaryType").value(hasItem(DEFAULT_SUMMARY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(DEFAULT_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(DEFAULT_PERIOD_END.toString())))
            .andExpect(jsonPath("$.[*].overallStatus").value(hasItem(DEFAULT_OVERALL_STATUS.toString())))
            .andExpect(jsonPath("$.[*].executiveSummary").value(hasItem(DEFAULT_EXECUTIVE_SUMMARY)))
            .andExpect(jsonPath("$.[*].completedMilestones").value(hasItem(DEFAULT_COMPLETED_MILESTONES)))
            .andExpect(jsonPath("$.[*].risksAndIssues").value(hasItem(DEFAULT_RISKS_AND_ISSUES)))
            .andExpect(jsonPath("$.[*].lessonsLearned").value(hasItem(DEFAULT_LESSONS_LEARNED)))
            .andExpect(jsonPath("$.[*].nextSteps").value(hasItem(DEFAULT_NEXT_STEPS)))
            .andExpect(jsonPath("$.[*].finalCost").value(hasItem(sameNumber(DEFAULT_FINAL_COST))))
            .andExpect(jsonPath("$.[*].reportedAt").value(hasItem(sameInstant(DEFAULT_REPORTED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectSummariesWithEagerRelationshipsIsEnabled() throws Exception {
        when(projectSummaryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectSummaryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(projectSummaryServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectSummariesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(projectSummaryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectSummaryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(projectSummaryRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProjectSummary() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get the projectSummary
        restProjectSummaryMockMvc
            .perform(get(ENTITY_API_URL_ID, projectSummary.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(projectSummary.getId().intValue()))
            .andExpect(jsonPath("$.summaryCode").value(DEFAULT_SUMMARY_CODE))
            .andExpect(jsonPath("$.summaryType").value(DEFAULT_SUMMARY_TYPE.toString()))
            .andExpect(jsonPath("$.periodStart").value(DEFAULT_PERIOD_START.toString()))
            .andExpect(jsonPath("$.periodEnd").value(DEFAULT_PERIOD_END.toString()))
            .andExpect(jsonPath("$.overallStatus").value(DEFAULT_OVERALL_STATUS.toString()))
            .andExpect(jsonPath("$.executiveSummary").value(DEFAULT_EXECUTIVE_SUMMARY))
            .andExpect(jsonPath("$.completedMilestones").value(DEFAULT_COMPLETED_MILESTONES))
            .andExpect(jsonPath("$.risksAndIssues").value(DEFAULT_RISKS_AND_ISSUES))
            .andExpect(jsonPath("$.lessonsLearned").value(DEFAULT_LESSONS_LEARNED))
            .andExpect(jsonPath("$.nextSteps").value(DEFAULT_NEXT_STEPS))
            .andExpect(jsonPath("$.finalCost").value(sameNumber(DEFAULT_FINAL_COST)))
            .andExpect(jsonPath("$.reportedAt").value(sameInstant(DEFAULT_REPORTED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProjectSummariesByIdFiltering() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        Long id = projectSummary.getId();

        defaultProjectSummaryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProjectSummaryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProjectSummaryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProjectSummariesBySummaryCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where summaryCode equals to
        defaultProjectSummaryFiltering("summaryCode.equals=" + DEFAULT_SUMMARY_CODE, "summaryCode.equals=" + UPDATED_SUMMARY_CODE);
    }

    @Test
    @Transactional
    void getAllProjectSummariesBySummaryCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where summaryCode in
        defaultProjectSummaryFiltering(
            "summaryCode.in=" + DEFAULT_SUMMARY_CODE + "," + UPDATED_SUMMARY_CODE,
            "summaryCode.in=" + UPDATED_SUMMARY_CODE
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesBySummaryCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where summaryCode is not null
        defaultProjectSummaryFiltering("summaryCode.specified=true", "summaryCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesBySummaryCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where summaryCode contains
        defaultProjectSummaryFiltering("summaryCode.contains=" + DEFAULT_SUMMARY_CODE, "summaryCode.contains=" + UPDATED_SUMMARY_CODE);
    }

    @Test
    @Transactional
    void getAllProjectSummariesBySummaryCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where summaryCode does not contain
        defaultProjectSummaryFiltering(
            "summaryCode.doesNotContain=" + UPDATED_SUMMARY_CODE,
            "summaryCode.doesNotContain=" + DEFAULT_SUMMARY_CODE
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesBySummaryTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where summaryType equals to
        defaultProjectSummaryFiltering("summaryType.equals=" + DEFAULT_SUMMARY_TYPE, "summaryType.equals=" + UPDATED_SUMMARY_TYPE);
    }

    @Test
    @Transactional
    void getAllProjectSummariesBySummaryTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where summaryType in
        defaultProjectSummaryFiltering(
            "summaryType.in=" + DEFAULT_SUMMARY_TYPE + "," + UPDATED_SUMMARY_TYPE,
            "summaryType.in=" + UPDATED_SUMMARY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesBySummaryTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where summaryType is not null
        defaultProjectSummaryFiltering("summaryType.specified=true", "summaryType.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodStart equals to
        defaultProjectSummaryFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodStart in
        defaultProjectSummaryFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodStart is not null
        defaultProjectSummaryFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodStart is greater than or equal to
        defaultProjectSummaryFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodStart is less than or equal to
        defaultProjectSummaryFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodStart is less than
        defaultProjectSummaryFiltering("periodStart.lessThan=" + UPDATED_PERIOD_START, "periodStart.lessThan=" + DEFAULT_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodStart is greater than
        defaultProjectSummaryFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodEnd equals to
        defaultProjectSummaryFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodEnd in
        defaultProjectSummaryFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodEnd is not null
        defaultProjectSummaryFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodEnd is greater than or equal to
        defaultProjectSummaryFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodEnd is less than or equal to
        defaultProjectSummaryFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodEnd is less than
        defaultProjectSummaryFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where periodEnd is greater than
        defaultProjectSummaryFiltering("periodEnd.greaterThan=" + SMALLER_PERIOD_END, "periodEnd.greaterThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByOverallStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where overallStatus equals to
        defaultProjectSummaryFiltering("overallStatus.equals=" + DEFAULT_OVERALL_STATUS, "overallStatus.equals=" + UPDATED_OVERALL_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByOverallStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where overallStatus in
        defaultProjectSummaryFiltering(
            "overallStatus.in=" + DEFAULT_OVERALL_STATUS + "," + UPDATED_OVERALL_STATUS,
            "overallStatus.in=" + UPDATED_OVERALL_STATUS
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByOverallStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where overallStatus is not null
        defaultProjectSummaryFiltering("overallStatus.specified=true", "overallStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByFinalCostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where finalCost equals to
        defaultProjectSummaryFiltering("finalCost.equals=" + DEFAULT_FINAL_COST, "finalCost.equals=" + UPDATED_FINAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByFinalCostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where finalCost in
        defaultProjectSummaryFiltering(
            "finalCost.in=" + DEFAULT_FINAL_COST + "," + UPDATED_FINAL_COST,
            "finalCost.in=" + UPDATED_FINAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByFinalCostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where finalCost is not null
        defaultProjectSummaryFiltering("finalCost.specified=true", "finalCost.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByFinalCostIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where finalCost is greater than or equal to
        defaultProjectSummaryFiltering(
            "finalCost.greaterThanOrEqual=" + DEFAULT_FINAL_COST,
            "finalCost.greaterThanOrEqual=" + UPDATED_FINAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByFinalCostIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where finalCost is less than or equal to
        defaultProjectSummaryFiltering(
            "finalCost.lessThanOrEqual=" + DEFAULT_FINAL_COST,
            "finalCost.lessThanOrEqual=" + SMALLER_FINAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByFinalCostIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where finalCost is less than
        defaultProjectSummaryFiltering("finalCost.lessThan=" + UPDATED_FINAL_COST, "finalCost.lessThan=" + DEFAULT_FINAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByFinalCostIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where finalCost is greater than
        defaultProjectSummaryFiltering("finalCost.greaterThan=" + SMALLER_FINAL_COST, "finalCost.greaterThan=" + DEFAULT_FINAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByReportedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where reportedAt equals to
        defaultProjectSummaryFiltering("reportedAt.equals=" + DEFAULT_REPORTED_AT, "reportedAt.equals=" + UPDATED_REPORTED_AT);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByReportedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where reportedAt in
        defaultProjectSummaryFiltering(
            "reportedAt.in=" + DEFAULT_REPORTED_AT + "," + UPDATED_REPORTED_AT,
            "reportedAt.in=" + UPDATED_REPORTED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByReportedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where reportedAt is not null
        defaultProjectSummaryFiltering("reportedAt.specified=true", "reportedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByReportedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where reportedAt is greater than or equal to
        defaultProjectSummaryFiltering(
            "reportedAt.greaterThanOrEqual=" + DEFAULT_REPORTED_AT,
            "reportedAt.greaterThanOrEqual=" + UPDATED_REPORTED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByReportedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where reportedAt is less than or equal to
        defaultProjectSummaryFiltering(
            "reportedAt.lessThanOrEqual=" + DEFAULT_REPORTED_AT,
            "reportedAt.lessThanOrEqual=" + SMALLER_REPORTED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByReportedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where reportedAt is less than
        defaultProjectSummaryFiltering("reportedAt.lessThan=" + UPDATED_REPORTED_AT, "reportedAt.lessThan=" + DEFAULT_REPORTED_AT);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByReportedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where reportedAt is greater than
        defaultProjectSummaryFiltering("reportedAt.greaterThan=" + SMALLER_REPORTED_AT, "reportedAt.greaterThan=" + DEFAULT_REPORTED_AT);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where createdBy equals to
        defaultProjectSummaryFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where createdBy in
        defaultProjectSummaryFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where createdBy is not null
        defaultProjectSummaryFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where createdBy contains
        defaultProjectSummaryFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where createdBy does not contain
        defaultProjectSummaryFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where createdDate equals to
        defaultProjectSummaryFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProjectSummariesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where createdDate in
        defaultProjectSummaryFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where createdDate is not null
        defaultProjectSummaryFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where lastModifiedBy equals to
        defaultProjectSummaryFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where lastModifiedBy in
        defaultProjectSummaryFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where lastModifiedBy is not null
        defaultProjectSummaryFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where lastModifiedBy contains
        defaultProjectSummaryFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where lastModifiedBy does not contain
        defaultProjectSummaryFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where lastModifiedDate equals to
        defaultProjectSummaryFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where lastModifiedDate in
        defaultProjectSummaryFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectSummariesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        // Get all the projectSummaryList where lastModifiedDate is not null
        defaultProjectSummaryFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectSummariesByProjectIsEqualToSomething() throws Exception {
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            projectSummaryRepository.saveAndFlush(projectSummary);
            project = ProjectResourceIT.createEntity(em);
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        em.persist(project);
        em.flush();
        projectSummary.setProject(project);
        projectSummaryRepository.saveAndFlush(projectSummary);
        Long projectId = project.getId();
        // Get all the projectSummaryList where project equals to projectId
        defaultProjectSummaryShouldBeFound("projectId.equals=" + projectId);

        // Get all the projectSummaryList where project equals to (projectId + 1)
        defaultProjectSummaryShouldNotBeFound("projectId.equals=" + (projectId + 1));
    }

    @Test
    @Transactional
    void getAllProjectSummariesByReportedByIsEqualToSomething() throws Exception {
        OrganizationMember reportedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            projectSummaryRepository.saveAndFlush(projectSummary);
            reportedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            reportedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(reportedBy);
        em.flush();
        projectSummary.setReportedBy(reportedBy);
        projectSummaryRepository.saveAndFlush(projectSummary);
        Long reportedById = reportedBy.getId();
        // Get all the projectSummaryList where reportedBy equals to reportedById
        defaultProjectSummaryShouldBeFound("reportedById.equals=" + reportedById);

        // Get all the projectSummaryList where reportedBy equals to (reportedById + 1)
        defaultProjectSummaryShouldNotBeFound("reportedById.equals=" + (reportedById + 1));
    }

    private void defaultProjectSummaryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProjectSummaryShouldBeFound(shouldBeFound);
        defaultProjectSummaryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProjectSummaryShouldBeFound(String filter) throws Exception {
        restProjectSummaryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectSummary.getId().intValue())))
            .andExpect(jsonPath("$.[*].summaryCode").value(hasItem(DEFAULT_SUMMARY_CODE)))
            .andExpect(jsonPath("$.[*].summaryType").value(hasItem(DEFAULT_SUMMARY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(DEFAULT_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(DEFAULT_PERIOD_END.toString())))
            .andExpect(jsonPath("$.[*].overallStatus").value(hasItem(DEFAULT_OVERALL_STATUS.toString())))
            .andExpect(jsonPath("$.[*].executiveSummary").value(hasItem(DEFAULT_EXECUTIVE_SUMMARY)))
            .andExpect(jsonPath("$.[*].completedMilestones").value(hasItem(DEFAULT_COMPLETED_MILESTONES)))
            .andExpect(jsonPath("$.[*].risksAndIssues").value(hasItem(DEFAULT_RISKS_AND_ISSUES)))
            .andExpect(jsonPath("$.[*].lessonsLearned").value(hasItem(DEFAULT_LESSONS_LEARNED)))
            .andExpect(jsonPath("$.[*].nextSteps").value(hasItem(DEFAULT_NEXT_STEPS)))
            .andExpect(jsonPath("$.[*].finalCost").value(hasItem(sameNumber(DEFAULT_FINAL_COST))))
            .andExpect(jsonPath("$.[*].reportedAt").value(hasItem(sameInstant(DEFAULT_REPORTED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProjectSummaryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProjectSummaryShouldNotBeFound(String filter) throws Exception {
        restProjectSummaryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProjectSummaryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProjectSummary() throws Exception {
        // Get the projectSummary
        restProjectSummaryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProjectSummary() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectSummary
        ProjectSummary updatedProjectSummary = projectSummaryRepository.findById(projectSummary.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProjectSummary are not directly saved in db
        em.detach(updatedProjectSummary);
        updatedProjectSummary
            .summaryCode(UPDATED_SUMMARY_CODE)
            .summaryType(UPDATED_SUMMARY_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .overallStatus(UPDATED_OVERALL_STATUS)
            .executiveSummary(UPDATED_EXECUTIVE_SUMMARY)
            .completedMilestones(UPDATED_COMPLETED_MILESTONES)
            .risksAndIssues(UPDATED_RISKS_AND_ISSUES)
            .lessonsLearned(UPDATED_LESSONS_LEARNED)
            .nextSteps(UPDATED_NEXT_STEPS)
            .finalCost(UPDATED_FINAL_COST)
            .reportedAt(UPDATED_REPORTED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(updatedProjectSummary);

        restProjectSummaryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectSummaryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectSummaryDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProjectSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProjectSummaryToMatchAllProperties(updatedProjectSummary);
    }

    @Test
    @Transactional
    void putNonExistingProjectSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectSummary.setId(longCount.incrementAndGet());

        // Create the ProjectSummary
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectSummaryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectSummaryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectSummaryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProjectSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectSummary.setId(longCount.incrementAndGet());

        // Create the ProjectSummary
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectSummaryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectSummaryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProjectSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectSummary.setId(longCount.incrementAndGet());

        // Create the ProjectSummary
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectSummaryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectSummaryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProjectSummaryWithPatch() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectSummary using partial update
        ProjectSummary partialUpdatedProjectSummary = new ProjectSummary();
        partialUpdatedProjectSummary.setId(projectSummary.getId());

        partialUpdatedProjectSummary
            .summaryCode(UPDATED_SUMMARY_CODE)
            .periodStart(UPDATED_PERIOD_START)
            .overallStatus(UPDATED_OVERALL_STATUS)
            .executiveSummary(UPDATED_EXECUTIVE_SUMMARY)
            .completedMilestones(UPDATED_COMPLETED_MILESTONES)
            .risksAndIssues(UPDATED_RISKS_AND_ISSUES)
            .lessonsLearned(UPDATED_LESSONS_LEARNED)
            .reportedAt(UPDATED_REPORTED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restProjectSummaryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectSummary.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectSummary))
            )
            .andExpect(status().isOk());

        // Validate the ProjectSummary in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectSummaryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProjectSummary, projectSummary),
            getPersistedProjectSummary(projectSummary)
        );
    }

    @Test
    @Transactional
    void fullUpdateProjectSummaryWithPatch() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectSummary using partial update
        ProjectSummary partialUpdatedProjectSummary = new ProjectSummary();
        partialUpdatedProjectSummary.setId(projectSummary.getId());

        partialUpdatedProjectSummary
            .summaryCode(UPDATED_SUMMARY_CODE)
            .summaryType(UPDATED_SUMMARY_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .overallStatus(UPDATED_OVERALL_STATUS)
            .executiveSummary(UPDATED_EXECUTIVE_SUMMARY)
            .completedMilestones(UPDATED_COMPLETED_MILESTONES)
            .risksAndIssues(UPDATED_RISKS_AND_ISSUES)
            .lessonsLearned(UPDATED_LESSONS_LEARNED)
            .nextSteps(UPDATED_NEXT_STEPS)
            .finalCost(UPDATED_FINAL_COST)
            .reportedAt(UPDATED_REPORTED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectSummaryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectSummary.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectSummary))
            )
            .andExpect(status().isOk());

        // Validate the ProjectSummary in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectSummaryUpdatableFieldsEquals(partialUpdatedProjectSummary, getPersistedProjectSummary(partialUpdatedProjectSummary));
    }

    @Test
    @Transactional
    void patchNonExistingProjectSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectSummary.setId(longCount.incrementAndGet());

        // Create the ProjectSummary
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectSummaryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, projectSummaryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectSummaryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProjectSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectSummary.setId(longCount.incrementAndGet());

        // Create the ProjectSummary
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectSummaryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectSummaryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProjectSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectSummary.setId(longCount.incrementAndGet());

        // Create the ProjectSummary
        ProjectSummaryDTO projectSummaryDTO = projectSummaryMapper.toDto(projectSummary);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectSummaryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(projectSummaryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProjectSummary() throws Exception {
        // Initialize the database
        insertedProjectSummary = projectSummaryRepository.saveAndFlush(projectSummary);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the projectSummary
        restProjectSummaryMockMvc
            .perform(delete(ENTITY_API_URL_ID, projectSummary.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return projectSummaryRepository.count();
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

    protected ProjectSummary getPersistedProjectSummary(ProjectSummary projectSummary) {
        return projectSummaryRepository.findById(projectSummary.getId()).orElseThrow();
    }

    protected void assertPersistedProjectSummaryToMatchAllProperties(ProjectSummary expectedProjectSummary) {
        assertProjectSummaryAllPropertiesEquals(expectedProjectSummary, getPersistedProjectSummary(expectedProjectSummary));
    }

    protected void assertPersistedProjectSummaryToMatchUpdatableProperties(ProjectSummary expectedProjectSummary) {
        assertProjectSummaryAllUpdatablePropertiesEquals(expectedProjectSummary, getPersistedProjectSummary(expectedProjectSummary));
    }
}
