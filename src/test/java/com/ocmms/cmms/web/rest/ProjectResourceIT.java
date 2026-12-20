package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProjectAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import com.ocmms.cmms.domain.enumeration.ProjectStatus;
import com.ocmms.cmms.domain.enumeration.ProjectType;
import com.ocmms.cmms.repository.ProjectRepository;
import com.ocmms.cmms.service.ProjectService;
import com.ocmms.cmms.service.dto.ProjectDTO;
import com.ocmms.cmms.service.mapper.ProjectMapper;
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
 * Integration tests for the {@link ProjectResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProjectResourceIT {

    private static final String DEFAULT_PROJECT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PROJECT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final ProjectType DEFAULT_PROJECT_TYPE = ProjectType.CAPITAL;
    private static final ProjectType UPDATED_PROJECT_TYPE = ProjectType.MAINTENANCE;

    private static final ProjectStatus DEFAULT_STATUS = ProjectStatus.DRAFT;
    private static final ProjectStatus UPDATED_STATUS = ProjectStatus.PLANNED;

    private static final ProjectPriority DEFAULT_PRIORITY = ProjectPriority.LOW;
    private static final ProjectPriority UPDATED_PRIORITY = ProjectPriority.MEDIUM;

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_PLANNED_START = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PLANNED_START = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PLANNED_START = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_PLANNED_FINISH = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PLANNED_FINISH = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PLANNED_FINISH = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_ACTUAL_START = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ACTUAL_START = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_ACTUAL_START = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_ACTUAL_FINISH = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ACTUAL_FINISH = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_ACTUAL_FINISH = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_APPROVED_BUDGET = new BigDecimal(1);
    private static final BigDecimal UPDATED_APPROVED_BUDGET = new BigDecimal(2);
    private static final BigDecimal SMALLER_APPROVED_BUDGET = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_FORECAST_COST = new BigDecimal(1);
    private static final BigDecimal UPDATED_FORECAST_COST = new BigDecimal(2);
    private static final BigDecimal SMALLER_FORECAST_COST = new BigDecimal(1 - 1);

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

    private static final String ENTITY_API_URL = "/api/projects";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProjectRepository projectRepository;

    @Mock
    private ProjectRepository projectRepositoryMock;

    @Autowired
    private ProjectMapper projectMapper;

    @Mock
    private ProjectService projectServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProjectMockMvc;

    private Project project;

    private Project insertedProject;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Project createEntity(EntityManager em) {
        Project project = new Project()
            .projectCode(DEFAULT_PROJECT_CODE)
            .name(DEFAULT_NAME)
            .projectType(DEFAULT_PROJECT_TYPE)
            .status(DEFAULT_STATUS)
            .priority(DEFAULT_PRIORITY)
            .description(DEFAULT_DESCRIPTION)
            .plannedStart(DEFAULT_PLANNED_START)
            .plannedFinish(DEFAULT_PLANNED_FINISH)
            .actualStart(DEFAULT_ACTUAL_START)
            .actualFinish(DEFAULT_ACTUAL_FINISH)
            .approvedBudget(DEFAULT_APPROVED_BUDGET)
            .forecastCost(DEFAULT_FORECAST_COST)
            .actualCost(DEFAULT_ACTUAL_COST)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        project.setManager(organizationMember);
        return project;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Project createUpdatedEntity(EntityManager em) {
        Project updatedProject = new Project()
            .projectCode(UPDATED_PROJECT_CODE)
            .name(UPDATED_NAME)
            .projectType(UPDATED_PROJECT_TYPE)
            .status(UPDATED_STATUS)
            .priority(UPDATED_PRIORITY)
            .description(UPDATED_DESCRIPTION)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .approvedBudget(UPDATED_APPROVED_BUDGET)
            .forecastCost(UPDATED_FORECAST_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedProject.setManager(organizationMember);
        return updatedProject;
    }

    @BeforeEach
    void initTest() {
        project = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProject != null) {
            projectRepository.delete(insertedProject);
            insertedProject = null;
        }
    }

    @Test
    @Transactional
    void createProject() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Project
        ProjectDTO projectDTO = projectMapper.toDto(project);
        var returnedProjectDTO = om.readValue(
            restProjectMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProjectDTO.class
        );

        // Validate the Project in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProject = projectMapper.toEntity(returnedProjectDTO);
        assertProjectUpdatableFieldsEquals(returnedProject, getPersistedProject(returnedProject));

        insertedProject = returnedProject;
    }

    @Test
    @Transactional
    void createProjectWithExistingId() throws Exception {
        // Create the Project with an existing ID
        project.setId(1L);
        ProjectDTO projectDTO = projectMapper.toDto(project);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProjectMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Project in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkProjectCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        project.setProjectCode(null);

        // Create the Project, which fails.
        ProjectDTO projectDTO = projectMapper.toDto(project);

        restProjectMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        project.setName(null);

        // Create the Project, which fails.
        ProjectDTO projectDTO = projectMapper.toDto(project);

        restProjectMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkProjectTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        project.setProjectType(null);

        // Create the Project, which fails.
        ProjectDTO projectDTO = projectMapper.toDto(project);

        restProjectMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        project.setStatus(null);

        // Create the Project, which fails.
        ProjectDTO projectDTO = projectMapper.toDto(project);

        restProjectMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPriorityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        project.setPriority(null);

        // Create the Project, which fails.
        ProjectDTO projectDTO = projectMapper.toDto(project);

        restProjectMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProjects() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList
        restProjectMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(project.getId().intValue())))
            .andExpect(jsonPath("$.[*].projectCode").value(hasItem(DEFAULT_PROJECT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].projectType").value(hasItem(DEFAULT_PROJECT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(DEFAULT_PLANNED_START.toString())))
            .andExpect(jsonPath("$.[*].plannedFinish").value(hasItem(DEFAULT_PLANNED_FINISH.toString())))
            .andExpect(jsonPath("$.[*].actualStart").value(hasItem(DEFAULT_ACTUAL_START.toString())))
            .andExpect(jsonPath("$.[*].actualFinish").value(hasItem(DEFAULT_ACTUAL_FINISH.toString())))
            .andExpect(jsonPath("$.[*].approvedBudget").value(hasItem(sameNumber(DEFAULT_APPROVED_BUDGET))))
            .andExpect(jsonPath("$.[*].forecastCost").value(hasItem(sameNumber(DEFAULT_FORECAST_COST))))
            .andExpect(jsonPath("$.[*].actualCost").value(hasItem(sameNumber(DEFAULT_ACTUAL_COST))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectsWithEagerRelationshipsIsEnabled() throws Exception {
        when(projectServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(projectServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(projectServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(projectRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProject() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get the project
        restProjectMockMvc
            .perform(get(ENTITY_API_URL_ID, project.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(project.getId().intValue()))
            .andExpect(jsonPath("$.projectCode").value(DEFAULT_PROJECT_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.projectType").value(DEFAULT_PROJECT_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.priority").value(DEFAULT_PRIORITY.toString()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.plannedStart").value(DEFAULT_PLANNED_START.toString()))
            .andExpect(jsonPath("$.plannedFinish").value(DEFAULT_PLANNED_FINISH.toString()))
            .andExpect(jsonPath("$.actualStart").value(DEFAULT_ACTUAL_START.toString()))
            .andExpect(jsonPath("$.actualFinish").value(DEFAULT_ACTUAL_FINISH.toString()))
            .andExpect(jsonPath("$.approvedBudget").value(sameNumber(DEFAULT_APPROVED_BUDGET)))
            .andExpect(jsonPath("$.forecastCost").value(sameNumber(DEFAULT_FORECAST_COST)))
            .andExpect(jsonPath("$.actualCost").value(sameNumber(DEFAULT_ACTUAL_COST)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProjectsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        Long id = project.getId();

        defaultProjectFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProjectFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProjectFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProjectsByProjectCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where projectCode equals to
        defaultProjectFiltering("projectCode.equals=" + DEFAULT_PROJECT_CODE, "projectCode.equals=" + UPDATED_PROJECT_CODE);
    }

    @Test
    @Transactional
    void getAllProjectsByProjectCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where projectCode in
        defaultProjectFiltering(
            "projectCode.in=" + DEFAULT_PROJECT_CODE + "," + UPDATED_PROJECT_CODE,
            "projectCode.in=" + UPDATED_PROJECT_CODE
        );
    }

    @Test
    @Transactional
    void getAllProjectsByProjectCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where projectCode is not null
        defaultProjectFiltering("projectCode.specified=true", "projectCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByProjectCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where projectCode contains
        defaultProjectFiltering("projectCode.contains=" + DEFAULT_PROJECT_CODE, "projectCode.contains=" + UPDATED_PROJECT_CODE);
    }

    @Test
    @Transactional
    void getAllProjectsByProjectCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where projectCode does not contain
        defaultProjectFiltering("projectCode.doesNotContain=" + UPDATED_PROJECT_CODE, "projectCode.doesNotContain=" + DEFAULT_PROJECT_CODE);
    }

    @Test
    @Transactional
    void getAllProjectsByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where name equals to
        defaultProjectFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllProjectsByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where name in
        defaultProjectFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllProjectsByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where name is not null
        defaultProjectFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where name contains
        defaultProjectFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllProjectsByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where name does not contain
        defaultProjectFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllProjectsByProjectTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where projectType equals to
        defaultProjectFiltering("projectType.equals=" + DEFAULT_PROJECT_TYPE, "projectType.equals=" + UPDATED_PROJECT_TYPE);
    }

    @Test
    @Transactional
    void getAllProjectsByProjectTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where projectType in
        defaultProjectFiltering(
            "projectType.in=" + DEFAULT_PROJECT_TYPE + "," + UPDATED_PROJECT_TYPE,
            "projectType.in=" + UPDATED_PROJECT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllProjectsByProjectTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where projectType is not null
        defaultProjectFiltering("projectType.specified=true", "projectType.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where status equals to
        defaultProjectFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where status in
        defaultProjectFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where status is not null
        defaultProjectFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByPriorityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where priority equals to
        defaultProjectFiltering("priority.equals=" + DEFAULT_PRIORITY, "priority.equals=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllProjectsByPriorityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where priority in
        defaultProjectFiltering("priority.in=" + DEFAULT_PRIORITY + "," + UPDATED_PRIORITY, "priority.in=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllProjectsByPriorityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where priority is not null
        defaultProjectFiltering("priority.specified=true", "priority.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedStart equals to
        defaultProjectFiltering("plannedStart.equals=" + DEFAULT_PLANNED_START, "plannedStart.equals=" + UPDATED_PLANNED_START);
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedStart in
        defaultProjectFiltering(
            "plannedStart.in=" + DEFAULT_PLANNED_START + "," + UPDATED_PLANNED_START,
            "plannedStart.in=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedStart is not null
        defaultProjectFiltering("plannedStart.specified=true", "plannedStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedStart is greater than or equal to
        defaultProjectFiltering(
            "plannedStart.greaterThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.greaterThanOrEqual=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedStart is less than or equal to
        defaultProjectFiltering(
            "plannedStart.lessThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.lessThanOrEqual=" + SMALLER_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedStart is less than
        defaultProjectFiltering("plannedStart.lessThan=" + UPDATED_PLANNED_START, "plannedStart.lessThan=" + DEFAULT_PLANNED_START);
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedStart is greater than
        defaultProjectFiltering("plannedStart.greaterThan=" + SMALLER_PLANNED_START, "plannedStart.greaterThan=" + DEFAULT_PLANNED_START);
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedFinish equals to
        defaultProjectFiltering("plannedFinish.equals=" + DEFAULT_PLANNED_FINISH, "plannedFinish.equals=" + UPDATED_PLANNED_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedFinish in
        defaultProjectFiltering(
            "plannedFinish.in=" + DEFAULT_PLANNED_FINISH + "," + UPDATED_PLANNED_FINISH,
            "plannedFinish.in=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedFinish is not null
        defaultProjectFiltering("plannedFinish.specified=true", "plannedFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedFinish is greater than or equal to
        defaultProjectFiltering(
            "plannedFinish.greaterThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.greaterThanOrEqual=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedFinish is less than or equal to
        defaultProjectFiltering(
            "plannedFinish.lessThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.lessThanOrEqual=" + SMALLER_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedFinish is less than
        defaultProjectFiltering("plannedFinish.lessThan=" + UPDATED_PLANNED_FINISH, "plannedFinish.lessThan=" + DEFAULT_PLANNED_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectsByPlannedFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where plannedFinish is greater than
        defaultProjectFiltering(
            "plannedFinish.greaterThan=" + SMALLER_PLANNED_FINISH,
            "plannedFinish.greaterThan=" + DEFAULT_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectsByActualStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualStart equals to
        defaultProjectFiltering("actualStart.equals=" + DEFAULT_ACTUAL_START, "actualStart.equals=" + UPDATED_ACTUAL_START);
    }

    @Test
    @Transactional
    void getAllProjectsByActualStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualStart in
        defaultProjectFiltering(
            "actualStart.in=" + DEFAULT_ACTUAL_START + "," + UPDATED_ACTUAL_START,
            "actualStart.in=" + UPDATED_ACTUAL_START
        );
    }

    @Test
    @Transactional
    void getAllProjectsByActualStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualStart is not null
        defaultProjectFiltering("actualStart.specified=true", "actualStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByActualStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualStart is greater than or equal to
        defaultProjectFiltering(
            "actualStart.greaterThanOrEqual=" + DEFAULT_ACTUAL_START,
            "actualStart.greaterThanOrEqual=" + UPDATED_ACTUAL_START
        );
    }

    @Test
    @Transactional
    void getAllProjectsByActualStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualStart is less than or equal to
        defaultProjectFiltering(
            "actualStart.lessThanOrEqual=" + DEFAULT_ACTUAL_START,
            "actualStart.lessThanOrEqual=" + SMALLER_ACTUAL_START
        );
    }

    @Test
    @Transactional
    void getAllProjectsByActualStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualStart is less than
        defaultProjectFiltering("actualStart.lessThan=" + UPDATED_ACTUAL_START, "actualStart.lessThan=" + DEFAULT_ACTUAL_START);
    }

    @Test
    @Transactional
    void getAllProjectsByActualStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualStart is greater than
        defaultProjectFiltering("actualStart.greaterThan=" + SMALLER_ACTUAL_START, "actualStart.greaterThan=" + DEFAULT_ACTUAL_START);
    }

    @Test
    @Transactional
    void getAllProjectsByActualFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualFinish equals to
        defaultProjectFiltering("actualFinish.equals=" + DEFAULT_ACTUAL_FINISH, "actualFinish.equals=" + UPDATED_ACTUAL_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectsByActualFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualFinish in
        defaultProjectFiltering(
            "actualFinish.in=" + DEFAULT_ACTUAL_FINISH + "," + UPDATED_ACTUAL_FINISH,
            "actualFinish.in=" + UPDATED_ACTUAL_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectsByActualFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualFinish is not null
        defaultProjectFiltering("actualFinish.specified=true", "actualFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByActualFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualFinish is greater than or equal to
        defaultProjectFiltering(
            "actualFinish.greaterThanOrEqual=" + DEFAULT_ACTUAL_FINISH,
            "actualFinish.greaterThanOrEqual=" + UPDATED_ACTUAL_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectsByActualFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualFinish is less than or equal to
        defaultProjectFiltering(
            "actualFinish.lessThanOrEqual=" + DEFAULT_ACTUAL_FINISH,
            "actualFinish.lessThanOrEqual=" + SMALLER_ACTUAL_FINISH
        );
    }

    @Test
    @Transactional
    void getAllProjectsByActualFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualFinish is less than
        defaultProjectFiltering("actualFinish.lessThan=" + UPDATED_ACTUAL_FINISH, "actualFinish.lessThan=" + DEFAULT_ACTUAL_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectsByActualFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualFinish is greater than
        defaultProjectFiltering("actualFinish.greaterThan=" + SMALLER_ACTUAL_FINISH, "actualFinish.greaterThan=" + DEFAULT_ACTUAL_FINISH);
    }

    @Test
    @Transactional
    void getAllProjectsByApprovedBudgetIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where approvedBudget equals to
        defaultProjectFiltering("approvedBudget.equals=" + DEFAULT_APPROVED_BUDGET, "approvedBudget.equals=" + UPDATED_APPROVED_BUDGET);
    }

    @Test
    @Transactional
    void getAllProjectsByApprovedBudgetIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where approvedBudget in
        defaultProjectFiltering(
            "approvedBudget.in=" + DEFAULT_APPROVED_BUDGET + "," + UPDATED_APPROVED_BUDGET,
            "approvedBudget.in=" + UPDATED_APPROVED_BUDGET
        );
    }

    @Test
    @Transactional
    void getAllProjectsByApprovedBudgetIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where approvedBudget is not null
        defaultProjectFiltering("approvedBudget.specified=true", "approvedBudget.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByApprovedBudgetIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where approvedBudget is greater than or equal to
        defaultProjectFiltering(
            "approvedBudget.greaterThanOrEqual=" + DEFAULT_APPROVED_BUDGET,
            "approvedBudget.greaterThanOrEqual=" + UPDATED_APPROVED_BUDGET
        );
    }

    @Test
    @Transactional
    void getAllProjectsByApprovedBudgetIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where approvedBudget is less than or equal to
        defaultProjectFiltering(
            "approvedBudget.lessThanOrEqual=" + DEFAULT_APPROVED_BUDGET,
            "approvedBudget.lessThanOrEqual=" + SMALLER_APPROVED_BUDGET
        );
    }

    @Test
    @Transactional
    void getAllProjectsByApprovedBudgetIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where approvedBudget is less than
        defaultProjectFiltering("approvedBudget.lessThan=" + UPDATED_APPROVED_BUDGET, "approvedBudget.lessThan=" + DEFAULT_APPROVED_BUDGET);
    }

    @Test
    @Transactional
    void getAllProjectsByApprovedBudgetIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where approvedBudget is greater than
        defaultProjectFiltering(
            "approvedBudget.greaterThan=" + SMALLER_APPROVED_BUDGET,
            "approvedBudget.greaterThan=" + DEFAULT_APPROVED_BUDGET
        );
    }

    @Test
    @Transactional
    void getAllProjectsByForecastCostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where forecastCost equals to
        defaultProjectFiltering("forecastCost.equals=" + DEFAULT_FORECAST_COST, "forecastCost.equals=" + UPDATED_FORECAST_COST);
    }

    @Test
    @Transactional
    void getAllProjectsByForecastCostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where forecastCost in
        defaultProjectFiltering(
            "forecastCost.in=" + DEFAULT_FORECAST_COST + "," + UPDATED_FORECAST_COST,
            "forecastCost.in=" + UPDATED_FORECAST_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectsByForecastCostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where forecastCost is not null
        defaultProjectFiltering("forecastCost.specified=true", "forecastCost.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByForecastCostIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where forecastCost is greater than or equal to
        defaultProjectFiltering(
            "forecastCost.greaterThanOrEqual=" + DEFAULT_FORECAST_COST,
            "forecastCost.greaterThanOrEqual=" + UPDATED_FORECAST_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectsByForecastCostIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where forecastCost is less than or equal to
        defaultProjectFiltering(
            "forecastCost.lessThanOrEqual=" + DEFAULT_FORECAST_COST,
            "forecastCost.lessThanOrEqual=" + SMALLER_FORECAST_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectsByForecastCostIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where forecastCost is less than
        defaultProjectFiltering("forecastCost.lessThan=" + UPDATED_FORECAST_COST, "forecastCost.lessThan=" + DEFAULT_FORECAST_COST);
    }

    @Test
    @Transactional
    void getAllProjectsByForecastCostIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where forecastCost is greater than
        defaultProjectFiltering("forecastCost.greaterThan=" + SMALLER_FORECAST_COST, "forecastCost.greaterThan=" + DEFAULT_FORECAST_COST);
    }

    @Test
    @Transactional
    void getAllProjectsByActualCostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualCost equals to
        defaultProjectFiltering("actualCost.equals=" + DEFAULT_ACTUAL_COST, "actualCost.equals=" + UPDATED_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectsByActualCostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualCost in
        defaultProjectFiltering("actualCost.in=" + DEFAULT_ACTUAL_COST + "," + UPDATED_ACTUAL_COST, "actualCost.in=" + UPDATED_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectsByActualCostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualCost is not null
        defaultProjectFiltering("actualCost.specified=true", "actualCost.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByActualCostIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualCost is greater than or equal to
        defaultProjectFiltering(
            "actualCost.greaterThanOrEqual=" + DEFAULT_ACTUAL_COST,
            "actualCost.greaterThanOrEqual=" + UPDATED_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectsByActualCostIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualCost is less than or equal to
        defaultProjectFiltering("actualCost.lessThanOrEqual=" + DEFAULT_ACTUAL_COST, "actualCost.lessThanOrEqual=" + SMALLER_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectsByActualCostIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualCost is less than
        defaultProjectFiltering("actualCost.lessThan=" + UPDATED_ACTUAL_COST, "actualCost.lessThan=" + DEFAULT_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectsByActualCostIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where actualCost is greater than
        defaultProjectFiltering("actualCost.greaterThan=" + SMALLER_ACTUAL_COST, "actualCost.greaterThan=" + DEFAULT_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where createdBy equals to
        defaultProjectFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where createdBy in
        defaultProjectFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where createdBy is not null
        defaultProjectFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where createdBy contains
        defaultProjectFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where createdBy does not contain
        defaultProjectFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where createdDate equals to
        defaultProjectFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProjectsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where createdDate in
        defaultProjectFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where createdDate is not null
        defaultProjectFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where lastModifiedBy equals to
        defaultProjectFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllProjectsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where lastModifiedBy in
        defaultProjectFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where lastModifiedBy is not null
        defaultProjectFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where lastModifiedBy contains
        defaultProjectFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where lastModifiedBy does not contain
        defaultProjectFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where lastModifiedDate equals to
        defaultProjectFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where lastModifiedDate in
        defaultProjectFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        // Get all the projectList where lastModifiedDate is not null
        defaultProjectFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectsByManagerIsEqualToSomething() throws Exception {
        OrganizationMember manager;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            projectRepository.saveAndFlush(project);
            manager = OrganizationMemberResourceIT.createEntity();
        } else {
            manager = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(manager);
        em.flush();
        project.setManager(manager);
        projectRepository.saveAndFlush(project);
        Long managerId = manager.getId();
        // Get all the projectList where manager equals to managerId
        defaultProjectShouldBeFound("managerId.equals=" + managerId);

        // Get all the projectList where manager equals to (managerId + 1)
        defaultProjectShouldNotBeFound("managerId.equals=" + (managerId + 1));
    }

    @Test
    @Transactional
    void getAllProjectsBySponsorIsEqualToSomething() throws Exception {
        OrganizationMember sponsor;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            projectRepository.saveAndFlush(project);
            sponsor = OrganizationMemberResourceIT.createEntity();
        } else {
            sponsor = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(sponsor);
        em.flush();
        project.setSponsor(sponsor);
        projectRepository.saveAndFlush(project);
        Long sponsorId = sponsor.getId();
        // Get all the projectList where sponsor equals to sponsorId
        defaultProjectShouldBeFound("sponsorId.equals=" + sponsorId);

        // Get all the projectList where sponsor equals to (sponsorId + 1)
        defaultProjectShouldNotBeFound("sponsorId.equals=" + (sponsorId + 1));
    }

    @Test
    @Transactional
    void getAllProjectsByCustomerIsEqualToSomething() throws Exception {
        Organization customer;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            projectRepository.saveAndFlush(project);
            customer = OrganizationResourceIT.createEntity();
        } else {
            customer = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(customer);
        em.flush();
        project.setCustomer(customer);
        projectRepository.saveAndFlush(project);
        Long customerId = customer.getId();
        // Get all the projectList where customer equals to customerId
        defaultProjectShouldBeFound("customerId.equals=" + customerId);

        // Get all the projectList where customer equals to (customerId + 1)
        defaultProjectShouldNotBeFound("customerId.equals=" + (customerId + 1));
    }

    private void defaultProjectFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProjectShouldBeFound(shouldBeFound);
        defaultProjectShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProjectShouldBeFound(String filter) throws Exception {
        restProjectMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(project.getId().intValue())))
            .andExpect(jsonPath("$.[*].projectCode").value(hasItem(DEFAULT_PROJECT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].projectType").value(hasItem(DEFAULT_PROJECT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(DEFAULT_PLANNED_START.toString())))
            .andExpect(jsonPath("$.[*].plannedFinish").value(hasItem(DEFAULT_PLANNED_FINISH.toString())))
            .andExpect(jsonPath("$.[*].actualStart").value(hasItem(DEFAULT_ACTUAL_START.toString())))
            .andExpect(jsonPath("$.[*].actualFinish").value(hasItem(DEFAULT_ACTUAL_FINISH.toString())))
            .andExpect(jsonPath("$.[*].approvedBudget").value(hasItem(sameNumber(DEFAULT_APPROVED_BUDGET))))
            .andExpect(jsonPath("$.[*].forecastCost").value(hasItem(sameNumber(DEFAULT_FORECAST_COST))))
            .andExpect(jsonPath("$.[*].actualCost").value(hasItem(sameNumber(DEFAULT_ACTUAL_COST))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProjectMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProjectShouldNotBeFound(String filter) throws Exception {
        restProjectMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProjectMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProject() throws Exception {
        // Get the project
        restProjectMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProject() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the project
        Project updatedProject = projectRepository.findById(project.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProject are not directly saved in db
        em.detach(updatedProject);
        updatedProject
            .projectCode(UPDATED_PROJECT_CODE)
            .name(UPDATED_NAME)
            .projectType(UPDATED_PROJECT_TYPE)
            .status(UPDATED_STATUS)
            .priority(UPDATED_PRIORITY)
            .description(UPDATED_DESCRIPTION)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .approvedBudget(UPDATED_APPROVED_BUDGET)
            .forecastCost(UPDATED_FORECAST_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProjectDTO projectDTO = projectMapper.toDto(updatedProject);

        restProjectMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO))
            )
            .andExpect(status().isOk());

        // Validate the Project in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProjectToMatchAllProperties(updatedProject);
    }

    @Test
    @Transactional
    void putNonExistingProject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        project.setId(longCount.incrementAndGet());

        // Create the Project
        ProjectDTO projectDTO = projectMapper.toDto(project);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Project in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        project.setId(longCount.incrementAndGet());

        // Create the Project
        ProjectDTO projectDTO = projectMapper.toDto(project);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Project in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        project.setId(longCount.incrementAndGet());

        // Create the Project
        ProjectDTO projectDTO = projectMapper.toDto(project);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Project in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProjectWithPatch() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the project using partial update
        Project partialUpdatedProject = new Project();
        partialUpdatedProject.setId(project.getId());

        partialUpdatedProject
            .projectType(UPDATED_PROJECT_TYPE)
            .description(UPDATED_DESCRIPTION)
            .plannedStart(UPDATED_PLANNED_START)
            .actualStart(UPDATED_ACTUAL_START)
            .approvedBudget(UPDATED_APPROVED_BUDGET)
            .forecastCost(UPDATED_FORECAST_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProject.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProject))
            )
            .andExpect(status().isOk());

        // Validate the Project in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedProject, project), getPersistedProject(project));
    }

    @Test
    @Transactional
    void fullUpdateProjectWithPatch() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the project using partial update
        Project partialUpdatedProject = new Project();
        partialUpdatedProject.setId(project.getId());

        partialUpdatedProject
            .projectCode(UPDATED_PROJECT_CODE)
            .name(UPDATED_NAME)
            .projectType(UPDATED_PROJECT_TYPE)
            .status(UPDATED_STATUS)
            .priority(UPDATED_PRIORITY)
            .description(UPDATED_DESCRIPTION)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .approvedBudget(UPDATED_APPROVED_BUDGET)
            .forecastCost(UPDATED_FORECAST_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProject.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProject))
            )
            .andExpect(status().isOk());

        // Validate the Project in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectUpdatableFieldsEquals(partialUpdatedProject, getPersistedProject(partialUpdatedProject));
    }

    @Test
    @Transactional
    void patchNonExistingProject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        project.setId(longCount.incrementAndGet());

        // Create the Project
        ProjectDTO projectDTO = projectMapper.toDto(project);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, projectDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Project in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        project.setId(longCount.incrementAndGet());

        // Create the Project
        ProjectDTO projectDTO = projectMapper.toDto(project);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Project in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        project.setId(longCount.incrementAndGet());

        // Create the Project
        ProjectDTO projectDTO = projectMapper.toDto(project);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(projectDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Project in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProject() throws Exception {
        // Initialize the database
        insertedProject = projectRepository.saveAndFlush(project);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the project
        restProjectMockMvc
            .perform(delete(ENTITY_API_URL_ID, project.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return projectRepository.count();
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

    protected Project getPersistedProject(Project project) {
        return projectRepository.findById(project.getId()).orElseThrow();
    }

    protected void assertPersistedProjectToMatchAllProperties(Project expectedProject) {
        assertProjectAllPropertiesEquals(expectedProject, getPersistedProject(expectedProject));
    }

    protected void assertPersistedProjectToMatchUpdatableProperties(Project expectedProject) {
        assertProjectAllUpdatablePropertiesEquals(expectedProject, getPersistedProject(expectedProject));
    }
}
