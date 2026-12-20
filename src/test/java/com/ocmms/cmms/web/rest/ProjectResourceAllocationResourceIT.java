package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProjectResourceAllocationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectResourceAllocation;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.domain.enumeration.ProjectResourceStatus;
import com.ocmms.cmms.domain.enumeration.ProjectResourceType;
import com.ocmms.cmms.repository.ProjectResourceAllocationRepository;
import com.ocmms.cmms.service.ProjectResourceAllocationService;
import com.ocmms.cmms.service.dto.ProjectResourceAllocationDTO;
import com.ocmms.cmms.service.mapper.ProjectResourceAllocationMapper;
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
 * Integration tests for the {@link ProjectResourceAllocationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProjectResourceAllocationResourceIT {

    private static final String DEFAULT_ALLOCATION_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ALLOCATION_CODE = "BBBBBBBBBB";

    private static final ProjectResourceType DEFAULT_RESOURCE_TYPE = ProjectResourceType.PERSONNEL;
    private static final ProjectResourceType UPDATED_RESOURCE_TYPE = ProjectResourceType.EQUIPMENT;

    private static final String DEFAULT_RESOURCE_NAME = "AAAAAAAAAA";
    private static final String UPDATED_RESOURCE_NAME = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_PLANNED_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_PLANNED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_PLANNED_QUANTITY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ACTUAL_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_ACTUAL_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_ACTUAL_QUANTITY = new BigDecimal(1 - 1);

    private static final String DEFAULT_UNIT = "AAAAAAAAAA";
    private static final String UPDATED_UNIT = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_PLANNED_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_PLANNED_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_PLANNED_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ACTUAL_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_ACTUAL_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_ACTUAL_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_PLANNED_COST = new BigDecimal(1);
    private static final BigDecimal UPDATED_PLANNED_COST = new BigDecimal(2);
    private static final BigDecimal SMALLER_PLANNED_COST = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ACTUAL_COST = new BigDecimal(1);
    private static final BigDecimal UPDATED_ACTUAL_COST = new BigDecimal(2);
    private static final BigDecimal SMALLER_ACTUAL_COST = new BigDecimal(1 - 1);

    private static final LocalDate DEFAULT_ASSIGNED_FROM = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ASSIGNED_FROM = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_ASSIGNED_FROM = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_ASSIGNED_TO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ASSIGNED_TO = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_ASSIGNED_TO = LocalDate.ofEpochDay(-1L);

    private static final ProjectResourceStatus DEFAULT_STATUS = ProjectResourceStatus.PLANNED;
    private static final ProjectResourceStatus UPDATED_STATUS = ProjectResourceStatus.ALLOCATED;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/project-resource-allocations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProjectResourceAllocationRepository projectResourceAllocationRepository;

    @Mock
    private ProjectResourceAllocationRepository projectResourceAllocationRepositoryMock;

    @Autowired
    private ProjectResourceAllocationMapper projectResourceAllocationMapper;

    @Mock
    private ProjectResourceAllocationService projectResourceAllocationServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProjectResourceAllocationMockMvc;

    private ProjectResourceAllocation projectResourceAllocation;

    private ProjectResourceAllocation insertedProjectResourceAllocation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectResourceAllocation createEntity(EntityManager em) {
        ProjectResourceAllocation projectResourceAllocation = new ProjectResourceAllocation()
            .allocationCode(DEFAULT_ALLOCATION_CODE)
            .resourceType(DEFAULT_RESOURCE_TYPE)
            .resourceName(DEFAULT_RESOURCE_NAME)
            .plannedQuantity(DEFAULT_PLANNED_QUANTITY)
            .actualQuantity(DEFAULT_ACTUAL_QUANTITY)
            .unit(DEFAULT_UNIT)
            .plannedHours(DEFAULT_PLANNED_HOURS)
            .actualHours(DEFAULT_ACTUAL_HOURS)
            .plannedCost(DEFAULT_PLANNED_COST)
            .actualCost(DEFAULT_ACTUAL_COST)
            .assignedFrom(DEFAULT_ASSIGNED_FROM)
            .assignedTo(DEFAULT_ASSIGNED_TO)
            .status(DEFAULT_STATUS)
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
        projectResourceAllocation.setProject(project);
        return projectResourceAllocation;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectResourceAllocation createUpdatedEntity(EntityManager em) {
        ProjectResourceAllocation updatedProjectResourceAllocation = new ProjectResourceAllocation()
            .allocationCode(UPDATED_ALLOCATION_CODE)
            .resourceType(UPDATED_RESOURCE_TYPE)
            .resourceName(UPDATED_RESOURCE_NAME)
            .plannedQuantity(UPDATED_PLANNED_QUANTITY)
            .actualQuantity(UPDATED_ACTUAL_QUANTITY)
            .unit(UPDATED_UNIT)
            .plannedHours(UPDATED_PLANNED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .plannedCost(UPDATED_PLANNED_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .assignedFrom(UPDATED_ASSIGNED_FROM)
            .assignedTo(UPDATED_ASSIGNED_TO)
            .status(UPDATED_STATUS)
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
        updatedProjectResourceAllocation.setProject(project);
        return updatedProjectResourceAllocation;
    }

    @BeforeEach
    void initTest() {
        projectResourceAllocation = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProjectResourceAllocation != null) {
            projectResourceAllocationRepository.delete(insertedProjectResourceAllocation);
            insertedProjectResourceAllocation = null;
        }
    }

    @Test
    @Transactional
    void createProjectResourceAllocation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProjectResourceAllocation
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);
        var returnedProjectResourceAllocationDTO = om.readValue(
            restProjectResourceAllocationMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectResourceAllocationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProjectResourceAllocationDTO.class
        );

        // Validate the ProjectResourceAllocation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProjectResourceAllocation = projectResourceAllocationMapper.toEntity(returnedProjectResourceAllocationDTO);
        assertProjectResourceAllocationUpdatableFieldsEquals(
            returnedProjectResourceAllocation,
            getPersistedProjectResourceAllocation(returnedProjectResourceAllocation)
        );

        insertedProjectResourceAllocation = returnedProjectResourceAllocation;
    }

    @Test
    @Transactional
    void createProjectResourceAllocationWithExistingId() throws Exception {
        // Create the ProjectResourceAllocation with an existing ID
        projectResourceAllocation.setId(1L);
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProjectResourceAllocationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectResourceAllocation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkAllocationCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectResourceAllocation.setAllocationCode(null);

        // Create the ProjectResourceAllocation, which fails.
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        restProjectResourceAllocationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkResourceTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectResourceAllocation.setResourceType(null);

        // Create the ProjectResourceAllocation, which fails.
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        restProjectResourceAllocationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkResourceNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectResourceAllocation.setResourceName(null);

        // Create the ProjectResourceAllocation, which fails.
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        restProjectResourceAllocationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectResourceAllocation.setStatus(null);

        // Create the ProjectResourceAllocation, which fails.
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        restProjectResourceAllocationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocations() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList
        restProjectResourceAllocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectResourceAllocation.getId().intValue())))
            .andExpect(jsonPath("$.[*].allocationCode").value(hasItem(DEFAULT_ALLOCATION_CODE)))
            .andExpect(jsonPath("$.[*].resourceType").value(hasItem(DEFAULT_RESOURCE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].resourceName").value(hasItem(DEFAULT_RESOURCE_NAME)))
            .andExpect(jsonPath("$.[*].plannedQuantity").value(hasItem(sameNumber(DEFAULT_PLANNED_QUANTITY))))
            .andExpect(jsonPath("$.[*].actualQuantity").value(hasItem(sameNumber(DEFAULT_ACTUAL_QUANTITY))))
            .andExpect(jsonPath("$.[*].unit").value(hasItem(DEFAULT_UNIT)))
            .andExpect(jsonPath("$.[*].plannedHours").value(hasItem(sameNumber(DEFAULT_PLANNED_HOURS))))
            .andExpect(jsonPath("$.[*].actualHours").value(hasItem(sameNumber(DEFAULT_ACTUAL_HOURS))))
            .andExpect(jsonPath("$.[*].plannedCost").value(hasItem(sameNumber(DEFAULT_PLANNED_COST))))
            .andExpect(jsonPath("$.[*].actualCost").value(hasItem(sameNumber(DEFAULT_ACTUAL_COST))))
            .andExpect(jsonPath("$.[*].assignedFrom").value(hasItem(DEFAULT_ASSIGNED_FROM.toString())))
            .andExpect(jsonPath("$.[*].assignedTo").value(hasItem(DEFAULT_ASSIGNED_TO.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectResourceAllocationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(projectResourceAllocationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectResourceAllocationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(projectResourceAllocationServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectResourceAllocationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(projectResourceAllocationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectResourceAllocationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(projectResourceAllocationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProjectResourceAllocation() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get the projectResourceAllocation
        restProjectResourceAllocationMockMvc
            .perform(get(ENTITY_API_URL_ID, projectResourceAllocation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(projectResourceAllocation.getId().intValue()))
            .andExpect(jsonPath("$.allocationCode").value(DEFAULT_ALLOCATION_CODE))
            .andExpect(jsonPath("$.resourceType").value(DEFAULT_RESOURCE_TYPE.toString()))
            .andExpect(jsonPath("$.resourceName").value(DEFAULT_RESOURCE_NAME))
            .andExpect(jsonPath("$.plannedQuantity").value(sameNumber(DEFAULT_PLANNED_QUANTITY)))
            .andExpect(jsonPath("$.actualQuantity").value(sameNumber(DEFAULT_ACTUAL_QUANTITY)))
            .andExpect(jsonPath("$.unit").value(DEFAULT_UNIT))
            .andExpect(jsonPath("$.plannedHours").value(sameNumber(DEFAULT_PLANNED_HOURS)))
            .andExpect(jsonPath("$.actualHours").value(sameNumber(DEFAULT_ACTUAL_HOURS)))
            .andExpect(jsonPath("$.plannedCost").value(sameNumber(DEFAULT_PLANNED_COST)))
            .andExpect(jsonPath("$.actualCost").value(sameNumber(DEFAULT_ACTUAL_COST)))
            .andExpect(jsonPath("$.assignedFrom").value(DEFAULT_ASSIGNED_FROM.toString()))
            .andExpect(jsonPath("$.assignedTo").value(DEFAULT_ASSIGNED_TO.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProjectResourceAllocationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        Long id = projectResourceAllocation.getId();

        defaultProjectResourceAllocationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProjectResourceAllocationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProjectResourceAllocationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAllocationCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where allocationCode equals to
        defaultProjectResourceAllocationFiltering(
            "allocationCode.equals=" + DEFAULT_ALLOCATION_CODE,
            "allocationCode.equals=" + UPDATED_ALLOCATION_CODE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAllocationCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where allocationCode in
        defaultProjectResourceAllocationFiltering(
            "allocationCode.in=" + DEFAULT_ALLOCATION_CODE + "," + UPDATED_ALLOCATION_CODE,
            "allocationCode.in=" + UPDATED_ALLOCATION_CODE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAllocationCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where allocationCode is not null
        defaultProjectResourceAllocationFiltering("allocationCode.specified=true", "allocationCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAllocationCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where allocationCode contains
        defaultProjectResourceAllocationFiltering(
            "allocationCode.contains=" + DEFAULT_ALLOCATION_CODE,
            "allocationCode.contains=" + UPDATED_ALLOCATION_CODE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAllocationCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where allocationCode does not contain
        defaultProjectResourceAllocationFiltering(
            "allocationCode.doesNotContain=" + UPDATED_ALLOCATION_CODE,
            "allocationCode.doesNotContain=" + DEFAULT_ALLOCATION_CODE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByResourceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where resourceType equals to
        defaultProjectResourceAllocationFiltering(
            "resourceType.equals=" + DEFAULT_RESOURCE_TYPE,
            "resourceType.equals=" + UPDATED_RESOURCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByResourceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where resourceType in
        defaultProjectResourceAllocationFiltering(
            "resourceType.in=" + DEFAULT_RESOURCE_TYPE + "," + UPDATED_RESOURCE_TYPE,
            "resourceType.in=" + UPDATED_RESOURCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByResourceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where resourceType is not null
        defaultProjectResourceAllocationFiltering("resourceType.specified=true", "resourceType.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByResourceNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where resourceName equals to
        defaultProjectResourceAllocationFiltering(
            "resourceName.equals=" + DEFAULT_RESOURCE_NAME,
            "resourceName.equals=" + UPDATED_RESOURCE_NAME
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByResourceNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where resourceName in
        defaultProjectResourceAllocationFiltering(
            "resourceName.in=" + DEFAULT_RESOURCE_NAME + "," + UPDATED_RESOURCE_NAME,
            "resourceName.in=" + UPDATED_RESOURCE_NAME
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByResourceNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where resourceName is not null
        defaultProjectResourceAllocationFiltering("resourceName.specified=true", "resourceName.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByResourceNameContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where resourceName contains
        defaultProjectResourceAllocationFiltering(
            "resourceName.contains=" + DEFAULT_RESOURCE_NAME,
            "resourceName.contains=" + UPDATED_RESOURCE_NAME
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByResourceNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where resourceName does not contain
        defaultProjectResourceAllocationFiltering(
            "resourceName.doesNotContain=" + UPDATED_RESOURCE_NAME,
            "resourceName.doesNotContain=" + DEFAULT_RESOURCE_NAME
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedQuantity equals to
        defaultProjectResourceAllocationFiltering(
            "plannedQuantity.equals=" + DEFAULT_PLANNED_QUANTITY,
            "plannedQuantity.equals=" + UPDATED_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedQuantity in
        defaultProjectResourceAllocationFiltering(
            "plannedQuantity.in=" + DEFAULT_PLANNED_QUANTITY + "," + UPDATED_PLANNED_QUANTITY,
            "plannedQuantity.in=" + UPDATED_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedQuantity is not null
        defaultProjectResourceAllocationFiltering("plannedQuantity.specified=true", "plannedQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedQuantity is greater than or equal to
        defaultProjectResourceAllocationFiltering(
            "plannedQuantity.greaterThanOrEqual=" + DEFAULT_PLANNED_QUANTITY,
            "plannedQuantity.greaterThanOrEqual=" + UPDATED_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedQuantity is less than or equal to
        defaultProjectResourceAllocationFiltering(
            "plannedQuantity.lessThanOrEqual=" + DEFAULT_PLANNED_QUANTITY,
            "plannedQuantity.lessThanOrEqual=" + SMALLER_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedQuantity is less than
        defaultProjectResourceAllocationFiltering(
            "plannedQuantity.lessThan=" + UPDATED_PLANNED_QUANTITY,
            "plannedQuantity.lessThan=" + DEFAULT_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedQuantity is greater than
        defaultProjectResourceAllocationFiltering(
            "plannedQuantity.greaterThan=" + SMALLER_PLANNED_QUANTITY,
            "plannedQuantity.greaterThan=" + DEFAULT_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualQuantity equals to
        defaultProjectResourceAllocationFiltering(
            "actualQuantity.equals=" + DEFAULT_ACTUAL_QUANTITY,
            "actualQuantity.equals=" + UPDATED_ACTUAL_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualQuantity in
        defaultProjectResourceAllocationFiltering(
            "actualQuantity.in=" + DEFAULT_ACTUAL_QUANTITY + "," + UPDATED_ACTUAL_QUANTITY,
            "actualQuantity.in=" + UPDATED_ACTUAL_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualQuantity is not null
        defaultProjectResourceAllocationFiltering("actualQuantity.specified=true", "actualQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualQuantity is greater than or equal to
        defaultProjectResourceAllocationFiltering(
            "actualQuantity.greaterThanOrEqual=" + DEFAULT_ACTUAL_QUANTITY,
            "actualQuantity.greaterThanOrEqual=" + UPDATED_ACTUAL_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualQuantity is less than or equal to
        defaultProjectResourceAllocationFiltering(
            "actualQuantity.lessThanOrEqual=" + DEFAULT_ACTUAL_QUANTITY,
            "actualQuantity.lessThanOrEqual=" + SMALLER_ACTUAL_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualQuantity is less than
        defaultProjectResourceAllocationFiltering(
            "actualQuantity.lessThan=" + UPDATED_ACTUAL_QUANTITY,
            "actualQuantity.lessThan=" + DEFAULT_ACTUAL_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualQuantity is greater than
        defaultProjectResourceAllocationFiltering(
            "actualQuantity.greaterThan=" + SMALLER_ACTUAL_QUANTITY,
            "actualQuantity.greaterThan=" + DEFAULT_ACTUAL_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByUnitIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where unit equals to
        defaultProjectResourceAllocationFiltering("unit.equals=" + DEFAULT_UNIT, "unit.equals=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByUnitIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where unit in
        defaultProjectResourceAllocationFiltering("unit.in=" + DEFAULT_UNIT + "," + UPDATED_UNIT, "unit.in=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByUnitIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where unit is not null
        defaultProjectResourceAllocationFiltering("unit.specified=true", "unit.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByUnitContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where unit contains
        defaultProjectResourceAllocationFiltering("unit.contains=" + DEFAULT_UNIT, "unit.contains=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByUnitNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where unit does not contain
        defaultProjectResourceAllocationFiltering("unit.doesNotContain=" + UPDATED_UNIT, "unit.doesNotContain=" + DEFAULT_UNIT);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedHours equals to
        defaultProjectResourceAllocationFiltering(
            "plannedHours.equals=" + DEFAULT_PLANNED_HOURS,
            "plannedHours.equals=" + UPDATED_PLANNED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedHours in
        defaultProjectResourceAllocationFiltering(
            "plannedHours.in=" + DEFAULT_PLANNED_HOURS + "," + UPDATED_PLANNED_HOURS,
            "plannedHours.in=" + UPDATED_PLANNED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedHours is not null
        defaultProjectResourceAllocationFiltering("plannedHours.specified=true", "plannedHours.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedHours is greater than or equal to
        defaultProjectResourceAllocationFiltering(
            "plannedHours.greaterThanOrEqual=" + DEFAULT_PLANNED_HOURS,
            "plannedHours.greaterThanOrEqual=" + UPDATED_PLANNED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedHours is less than or equal to
        defaultProjectResourceAllocationFiltering(
            "plannedHours.lessThanOrEqual=" + DEFAULT_PLANNED_HOURS,
            "plannedHours.lessThanOrEqual=" + SMALLER_PLANNED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedHours is less than
        defaultProjectResourceAllocationFiltering(
            "plannedHours.lessThan=" + UPDATED_PLANNED_HOURS,
            "plannedHours.lessThan=" + DEFAULT_PLANNED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedHours is greater than
        defaultProjectResourceAllocationFiltering(
            "plannedHours.greaterThan=" + SMALLER_PLANNED_HOURS,
            "plannedHours.greaterThan=" + DEFAULT_PLANNED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualHours equals to
        defaultProjectResourceAllocationFiltering(
            "actualHours.equals=" + DEFAULT_ACTUAL_HOURS,
            "actualHours.equals=" + UPDATED_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualHours in
        defaultProjectResourceAllocationFiltering(
            "actualHours.in=" + DEFAULT_ACTUAL_HOURS + "," + UPDATED_ACTUAL_HOURS,
            "actualHours.in=" + UPDATED_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualHours is not null
        defaultProjectResourceAllocationFiltering("actualHours.specified=true", "actualHours.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualHours is greater than or equal to
        defaultProjectResourceAllocationFiltering(
            "actualHours.greaterThanOrEqual=" + DEFAULT_ACTUAL_HOURS,
            "actualHours.greaterThanOrEqual=" + UPDATED_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualHours is less than or equal to
        defaultProjectResourceAllocationFiltering(
            "actualHours.lessThanOrEqual=" + DEFAULT_ACTUAL_HOURS,
            "actualHours.lessThanOrEqual=" + SMALLER_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualHours is less than
        defaultProjectResourceAllocationFiltering(
            "actualHours.lessThan=" + UPDATED_ACTUAL_HOURS,
            "actualHours.lessThan=" + DEFAULT_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualHours is greater than
        defaultProjectResourceAllocationFiltering(
            "actualHours.greaterThan=" + SMALLER_ACTUAL_HOURS,
            "actualHours.greaterThan=" + DEFAULT_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedCostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedCost equals to
        defaultProjectResourceAllocationFiltering(
            "plannedCost.equals=" + DEFAULT_PLANNED_COST,
            "plannedCost.equals=" + UPDATED_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedCostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedCost in
        defaultProjectResourceAllocationFiltering(
            "plannedCost.in=" + DEFAULT_PLANNED_COST + "," + UPDATED_PLANNED_COST,
            "plannedCost.in=" + UPDATED_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedCostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedCost is not null
        defaultProjectResourceAllocationFiltering("plannedCost.specified=true", "plannedCost.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedCostIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedCost is greater than or equal to
        defaultProjectResourceAllocationFiltering(
            "plannedCost.greaterThanOrEqual=" + DEFAULT_PLANNED_COST,
            "plannedCost.greaterThanOrEqual=" + UPDATED_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedCostIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedCost is less than or equal to
        defaultProjectResourceAllocationFiltering(
            "plannedCost.lessThanOrEqual=" + DEFAULT_PLANNED_COST,
            "plannedCost.lessThanOrEqual=" + SMALLER_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedCostIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedCost is less than
        defaultProjectResourceAllocationFiltering(
            "plannedCost.lessThan=" + UPDATED_PLANNED_COST,
            "plannedCost.lessThan=" + DEFAULT_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByPlannedCostIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where plannedCost is greater than
        defaultProjectResourceAllocationFiltering(
            "plannedCost.greaterThan=" + SMALLER_PLANNED_COST,
            "plannedCost.greaterThan=" + DEFAULT_PLANNED_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualCostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualCost equals to
        defaultProjectResourceAllocationFiltering("actualCost.equals=" + DEFAULT_ACTUAL_COST, "actualCost.equals=" + UPDATED_ACTUAL_COST);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualCostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualCost in
        defaultProjectResourceAllocationFiltering(
            "actualCost.in=" + DEFAULT_ACTUAL_COST + "," + UPDATED_ACTUAL_COST,
            "actualCost.in=" + UPDATED_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualCostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualCost is not null
        defaultProjectResourceAllocationFiltering("actualCost.specified=true", "actualCost.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualCostIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualCost is greater than or equal to
        defaultProjectResourceAllocationFiltering(
            "actualCost.greaterThanOrEqual=" + DEFAULT_ACTUAL_COST,
            "actualCost.greaterThanOrEqual=" + UPDATED_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualCostIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualCost is less than or equal to
        defaultProjectResourceAllocationFiltering(
            "actualCost.lessThanOrEqual=" + DEFAULT_ACTUAL_COST,
            "actualCost.lessThanOrEqual=" + SMALLER_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualCostIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualCost is less than
        defaultProjectResourceAllocationFiltering(
            "actualCost.lessThan=" + UPDATED_ACTUAL_COST,
            "actualCost.lessThan=" + DEFAULT_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByActualCostIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where actualCost is greater than
        defaultProjectResourceAllocationFiltering(
            "actualCost.greaterThan=" + SMALLER_ACTUAL_COST,
            "actualCost.greaterThan=" + DEFAULT_ACTUAL_COST
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedFromIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedFrom equals to
        defaultProjectResourceAllocationFiltering(
            "assignedFrom.equals=" + DEFAULT_ASSIGNED_FROM,
            "assignedFrom.equals=" + UPDATED_ASSIGNED_FROM
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedFromIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedFrom in
        defaultProjectResourceAllocationFiltering(
            "assignedFrom.in=" + DEFAULT_ASSIGNED_FROM + "," + UPDATED_ASSIGNED_FROM,
            "assignedFrom.in=" + UPDATED_ASSIGNED_FROM
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedFromIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedFrom is not null
        defaultProjectResourceAllocationFiltering("assignedFrom.specified=true", "assignedFrom.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedFromIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedFrom is greater than or equal to
        defaultProjectResourceAllocationFiltering(
            "assignedFrom.greaterThanOrEqual=" + DEFAULT_ASSIGNED_FROM,
            "assignedFrom.greaterThanOrEqual=" + UPDATED_ASSIGNED_FROM
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedFromIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedFrom is less than or equal to
        defaultProjectResourceAllocationFiltering(
            "assignedFrom.lessThanOrEqual=" + DEFAULT_ASSIGNED_FROM,
            "assignedFrom.lessThanOrEqual=" + SMALLER_ASSIGNED_FROM
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedFromIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedFrom is less than
        defaultProjectResourceAllocationFiltering(
            "assignedFrom.lessThan=" + UPDATED_ASSIGNED_FROM,
            "assignedFrom.lessThan=" + DEFAULT_ASSIGNED_FROM
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedFromIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedFrom is greater than
        defaultProjectResourceAllocationFiltering(
            "assignedFrom.greaterThan=" + SMALLER_ASSIGNED_FROM,
            "assignedFrom.greaterThan=" + DEFAULT_ASSIGNED_FROM
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedToIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedTo equals to
        defaultProjectResourceAllocationFiltering("assignedTo.equals=" + DEFAULT_ASSIGNED_TO, "assignedTo.equals=" + UPDATED_ASSIGNED_TO);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedToIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedTo in
        defaultProjectResourceAllocationFiltering(
            "assignedTo.in=" + DEFAULT_ASSIGNED_TO + "," + UPDATED_ASSIGNED_TO,
            "assignedTo.in=" + UPDATED_ASSIGNED_TO
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedToIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedTo is not null
        defaultProjectResourceAllocationFiltering("assignedTo.specified=true", "assignedTo.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedToIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedTo is greater than or equal to
        defaultProjectResourceAllocationFiltering(
            "assignedTo.greaterThanOrEqual=" + DEFAULT_ASSIGNED_TO,
            "assignedTo.greaterThanOrEqual=" + UPDATED_ASSIGNED_TO
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedToIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedTo is less than or equal to
        defaultProjectResourceAllocationFiltering(
            "assignedTo.lessThanOrEqual=" + DEFAULT_ASSIGNED_TO,
            "assignedTo.lessThanOrEqual=" + SMALLER_ASSIGNED_TO
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedToIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedTo is less than
        defaultProjectResourceAllocationFiltering(
            "assignedTo.lessThan=" + UPDATED_ASSIGNED_TO,
            "assignedTo.lessThan=" + DEFAULT_ASSIGNED_TO
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByAssignedToIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where assignedTo is greater than
        defaultProjectResourceAllocationFiltering(
            "assignedTo.greaterThan=" + SMALLER_ASSIGNED_TO,
            "assignedTo.greaterThan=" + DEFAULT_ASSIGNED_TO
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where status equals to
        defaultProjectResourceAllocationFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where status in
        defaultProjectResourceAllocationFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where status is not null
        defaultProjectResourceAllocationFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where createdBy equals to
        defaultProjectResourceAllocationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where createdBy in
        defaultProjectResourceAllocationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where createdBy is not null
        defaultProjectResourceAllocationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where createdBy contains
        defaultProjectResourceAllocationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where createdBy does not contain
        defaultProjectResourceAllocationFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where createdDate equals to
        defaultProjectResourceAllocationFiltering(
            "createdDate.equals=" + DEFAULT_CREATED_DATE,
            "createdDate.equals=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where createdDate in
        defaultProjectResourceAllocationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where createdDate is not null
        defaultProjectResourceAllocationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where lastModifiedBy equals to
        defaultProjectResourceAllocationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where lastModifiedBy in
        defaultProjectResourceAllocationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where lastModifiedBy is not null
        defaultProjectResourceAllocationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where lastModifiedBy contains
        defaultProjectResourceAllocationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where lastModifiedBy does not contain
        defaultProjectResourceAllocationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where lastModifiedDate equals to
        defaultProjectResourceAllocationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where lastModifiedDate in
        defaultProjectResourceAllocationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        // Get all the projectResourceAllocationList where lastModifiedDate is not null
        defaultProjectResourceAllocationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByProjectIsEqualToSomething() throws Exception {
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
            project = ProjectResourceIT.createEntity(em);
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        em.persist(project);
        em.flush();
        projectResourceAllocation.setProject(project);
        projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
        Long projectId = project.getId();
        // Get all the projectResourceAllocationList where project equals to projectId
        defaultProjectResourceAllocationShouldBeFound("projectId.equals=" + projectId);

        // Get all the projectResourceAllocationList where project equals to (projectId + 1)
        defaultProjectResourceAllocationShouldNotBeFound("projectId.equals=" + (projectId + 1));
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByProjectTaskIsEqualToSomething() throws Exception {
        ProjectTask projectTask;
        if (TestUtil.findAll(em, ProjectTask.class).isEmpty()) {
            projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
            projectTask = ProjectTaskResourceIT.createEntity(em);
        } else {
            projectTask = TestUtil.findAll(em, ProjectTask.class).getFirst();
        }
        em.persist(projectTask);
        em.flush();
        projectResourceAllocation.setProjectTask(projectTask);
        projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
        Long projectTaskId = projectTask.getId();
        // Get all the projectResourceAllocationList where projectTask equals to projectTaskId
        defaultProjectResourceAllocationShouldBeFound("projectTaskId.equals=" + projectTaskId);

        // Get all the projectResourceAllocationList where projectTask equals to (projectTaskId + 1)
        defaultProjectResourceAllocationShouldNotBeFound("projectTaskId.equals=" + (projectTaskId + 1));
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByMemberIsEqualToSomething() throws Exception {
        OrganizationMember member;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
            member = OrganizationMemberResourceIT.createEntity();
        } else {
            member = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(member);
        em.flush();
        projectResourceAllocation.setMember(member);
        projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
        Long memberId = member.getId();
        // Get all the projectResourceAllocationList where member equals to memberId
        defaultProjectResourceAllocationShouldBeFound("memberId.equals=" + memberId);

        // Get all the projectResourceAllocationList where member equals to (memberId + 1)
        defaultProjectResourceAllocationShouldNotBeFound("memberId.equals=" + (memberId + 1));
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByEquipmentIsEqualToSomething() throws Exception {
        Equipment equipment;
        if (TestUtil.findAll(em, Equipment.class).isEmpty()) {
            projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
            equipment = EquipmentResourceIT.createEntity();
        } else {
            equipment = TestUtil.findAll(em, Equipment.class).getFirst();
        }
        em.persist(equipment);
        em.flush();
        projectResourceAllocation.setEquipment(equipment);
        projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
        Long equipmentId = equipment.getId();
        // Get all the projectResourceAllocationList where equipment equals to equipmentId
        defaultProjectResourceAllocationShouldBeFound("equipmentId.equals=" + equipmentId);

        // Get all the projectResourceAllocationList where equipment equals to (equipmentId + 1)
        defaultProjectResourceAllocationShouldNotBeFound("equipmentId.equals=" + (equipmentId + 1));
    }

    @Test
    @Transactional
    void getAllProjectResourceAllocationsByMaterialInventoryIsEqualToSomething() throws Exception {
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
            materialInventory = MaterialInventoryResourceIT.createEntity();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        em.persist(materialInventory);
        em.flush();
        projectResourceAllocation.setMaterialInventory(materialInventory);
        projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);
        Long materialInventoryId = materialInventory.getId();
        // Get all the projectResourceAllocationList where materialInventory equals to materialInventoryId
        defaultProjectResourceAllocationShouldBeFound("materialInventoryId.equals=" + materialInventoryId);

        // Get all the projectResourceAllocationList where materialInventory equals to (materialInventoryId + 1)
        defaultProjectResourceAllocationShouldNotBeFound("materialInventoryId.equals=" + (materialInventoryId + 1));
    }

    private void defaultProjectResourceAllocationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProjectResourceAllocationShouldBeFound(shouldBeFound);
        defaultProjectResourceAllocationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProjectResourceAllocationShouldBeFound(String filter) throws Exception {
        restProjectResourceAllocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectResourceAllocation.getId().intValue())))
            .andExpect(jsonPath("$.[*].allocationCode").value(hasItem(DEFAULT_ALLOCATION_CODE)))
            .andExpect(jsonPath("$.[*].resourceType").value(hasItem(DEFAULT_RESOURCE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].resourceName").value(hasItem(DEFAULT_RESOURCE_NAME)))
            .andExpect(jsonPath("$.[*].plannedQuantity").value(hasItem(sameNumber(DEFAULT_PLANNED_QUANTITY))))
            .andExpect(jsonPath("$.[*].actualQuantity").value(hasItem(sameNumber(DEFAULT_ACTUAL_QUANTITY))))
            .andExpect(jsonPath("$.[*].unit").value(hasItem(DEFAULT_UNIT)))
            .andExpect(jsonPath("$.[*].plannedHours").value(hasItem(sameNumber(DEFAULT_PLANNED_HOURS))))
            .andExpect(jsonPath("$.[*].actualHours").value(hasItem(sameNumber(DEFAULT_ACTUAL_HOURS))))
            .andExpect(jsonPath("$.[*].plannedCost").value(hasItem(sameNumber(DEFAULT_PLANNED_COST))))
            .andExpect(jsonPath("$.[*].actualCost").value(hasItem(sameNumber(DEFAULT_ACTUAL_COST))))
            .andExpect(jsonPath("$.[*].assignedFrom").value(hasItem(DEFAULT_ASSIGNED_FROM.toString())))
            .andExpect(jsonPath("$.[*].assignedTo").value(hasItem(DEFAULT_ASSIGNED_TO.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProjectResourceAllocationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProjectResourceAllocationShouldNotBeFound(String filter) throws Exception {
        restProjectResourceAllocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProjectResourceAllocationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProjectResourceAllocation() throws Exception {
        // Get the projectResourceAllocation
        restProjectResourceAllocationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProjectResourceAllocation() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectResourceAllocation
        ProjectResourceAllocation updatedProjectResourceAllocation = projectResourceAllocationRepository
            .findById(projectResourceAllocation.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedProjectResourceAllocation are not directly saved in db
        em.detach(updatedProjectResourceAllocation);
        updatedProjectResourceAllocation
            .allocationCode(UPDATED_ALLOCATION_CODE)
            .resourceType(UPDATED_RESOURCE_TYPE)
            .resourceName(UPDATED_RESOURCE_NAME)
            .plannedQuantity(UPDATED_PLANNED_QUANTITY)
            .actualQuantity(UPDATED_ACTUAL_QUANTITY)
            .unit(UPDATED_UNIT)
            .plannedHours(UPDATED_PLANNED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .plannedCost(UPDATED_PLANNED_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .assignedFrom(UPDATED_ASSIGNED_FROM)
            .assignedTo(UPDATED_ASSIGNED_TO)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(updatedProjectResourceAllocation);

        restProjectResourceAllocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectResourceAllocationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProjectResourceAllocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProjectResourceAllocationToMatchAllProperties(updatedProjectResourceAllocation);
    }

    @Test
    @Transactional
    void putNonExistingProjectResourceAllocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectResourceAllocation.setId(longCount.incrementAndGet());

        // Create the ProjectResourceAllocation
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectResourceAllocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectResourceAllocationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectResourceAllocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProjectResourceAllocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectResourceAllocation.setId(longCount.incrementAndGet());

        // Create the ProjectResourceAllocation
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectResourceAllocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectResourceAllocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProjectResourceAllocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectResourceAllocation.setId(longCount.incrementAndGet());

        // Create the ProjectResourceAllocation
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectResourceAllocationMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectResourceAllocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProjectResourceAllocationWithPatch() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectResourceAllocation using partial update
        ProjectResourceAllocation partialUpdatedProjectResourceAllocation = new ProjectResourceAllocation();
        partialUpdatedProjectResourceAllocation.setId(projectResourceAllocation.getId());

        partialUpdatedProjectResourceAllocation
            .plannedQuantity(UPDATED_PLANNED_QUANTITY)
            .plannedCost(UPDATED_PLANNED_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .assignedTo(UPDATED_ASSIGNED_TO)
            .status(UPDATED_STATUS)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectResourceAllocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectResourceAllocation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectResourceAllocation))
            )
            .andExpect(status().isOk());

        // Validate the ProjectResourceAllocation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectResourceAllocationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProjectResourceAllocation, projectResourceAllocation),
            getPersistedProjectResourceAllocation(projectResourceAllocation)
        );
    }

    @Test
    @Transactional
    void fullUpdateProjectResourceAllocationWithPatch() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectResourceAllocation using partial update
        ProjectResourceAllocation partialUpdatedProjectResourceAllocation = new ProjectResourceAllocation();
        partialUpdatedProjectResourceAllocation.setId(projectResourceAllocation.getId());

        partialUpdatedProjectResourceAllocation
            .allocationCode(UPDATED_ALLOCATION_CODE)
            .resourceType(UPDATED_RESOURCE_TYPE)
            .resourceName(UPDATED_RESOURCE_NAME)
            .plannedQuantity(UPDATED_PLANNED_QUANTITY)
            .actualQuantity(UPDATED_ACTUAL_QUANTITY)
            .unit(UPDATED_UNIT)
            .plannedHours(UPDATED_PLANNED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .plannedCost(UPDATED_PLANNED_COST)
            .actualCost(UPDATED_ACTUAL_COST)
            .assignedFrom(UPDATED_ASSIGNED_FROM)
            .assignedTo(UPDATED_ASSIGNED_TO)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectResourceAllocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectResourceAllocation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectResourceAllocation))
            )
            .andExpect(status().isOk());

        // Validate the ProjectResourceAllocation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectResourceAllocationUpdatableFieldsEquals(
            partialUpdatedProjectResourceAllocation,
            getPersistedProjectResourceAllocation(partialUpdatedProjectResourceAllocation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProjectResourceAllocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectResourceAllocation.setId(longCount.incrementAndGet());

        // Create the ProjectResourceAllocation
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectResourceAllocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, projectResourceAllocationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectResourceAllocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProjectResourceAllocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectResourceAllocation.setId(longCount.incrementAndGet());

        // Create the ProjectResourceAllocation
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectResourceAllocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectResourceAllocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProjectResourceAllocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectResourceAllocation.setId(longCount.incrementAndGet());

        // Create the ProjectResourceAllocation
        ProjectResourceAllocationDTO projectResourceAllocationDTO = projectResourceAllocationMapper.toDto(projectResourceAllocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectResourceAllocationMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectResourceAllocationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectResourceAllocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProjectResourceAllocation() throws Exception {
        // Initialize the database
        insertedProjectResourceAllocation = projectResourceAllocationRepository.saveAndFlush(projectResourceAllocation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the projectResourceAllocation
        restProjectResourceAllocationMockMvc
            .perform(delete(ENTITY_API_URL_ID, projectResourceAllocation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return projectResourceAllocationRepository.count();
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

    protected ProjectResourceAllocation getPersistedProjectResourceAllocation(ProjectResourceAllocation projectResourceAllocation) {
        return projectResourceAllocationRepository.findById(projectResourceAllocation.getId()).orElseThrow();
    }

    protected void assertPersistedProjectResourceAllocationToMatchAllProperties(
        ProjectResourceAllocation expectedProjectResourceAllocation
    ) {
        assertProjectResourceAllocationAllPropertiesEquals(
            expectedProjectResourceAllocation,
            getPersistedProjectResourceAllocation(expectedProjectResourceAllocation)
        );
    }

    protected void assertPersistedProjectResourceAllocationToMatchUpdatableProperties(
        ProjectResourceAllocation expectedProjectResourceAllocation
    ) {
        assertProjectResourceAllocationAllUpdatablePropertiesEquals(
            expectedProjectResourceAllocation,
            getPersistedProjectResourceAllocation(expectedProjectResourceAllocation)
        );
    }
}
