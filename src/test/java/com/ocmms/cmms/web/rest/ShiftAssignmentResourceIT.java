package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ShiftAssignmentAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProductionShiftSchedule;
import com.ocmms.cmms.domain.ShiftAssignment;
import com.ocmms.cmms.domain.enumeration.ShiftAssignmentStatus;
import com.ocmms.cmms.repository.ShiftAssignmentRepository;
import com.ocmms.cmms.service.ShiftAssignmentService;
import com.ocmms.cmms.service.dto.ShiftAssignmentDTO;
import com.ocmms.cmms.service.mapper.ShiftAssignmentMapper;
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
 * Integration tests for the {@link ShiftAssignmentResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ShiftAssignmentResourceIT {

    private static final String DEFAULT_ASSIGNMENT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ASSIGNMENT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_ASSIGNMENT_ROLE = "AAAAAAAAAA";
    private static final String UPDATED_ASSIGNMENT_ROLE = "BBBBBBBBBB";

    private static final ShiftAssignmentStatus DEFAULT_STATUS = ShiftAssignmentStatus.ASSIGNED;
    private static final ShiftAssignmentStatus UPDATED_STATUS = ShiftAssignmentStatus.CONFIRMED;

    private static final ZonedDateTime DEFAULT_ASSIGNED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ASSIGNED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_ASSIGNED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/shift-assignments";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ShiftAssignmentRepository shiftAssignmentRepository;

    @Mock
    private ShiftAssignmentRepository shiftAssignmentRepositoryMock;

    @Autowired
    private ShiftAssignmentMapper shiftAssignmentMapper;

    @Mock
    private ShiftAssignmentService shiftAssignmentServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restShiftAssignmentMockMvc;

    private ShiftAssignment shiftAssignment;

    private ShiftAssignment insertedShiftAssignment;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ShiftAssignment createEntity(EntityManager em) {
        ShiftAssignment shiftAssignment = new ShiftAssignment()
            .assignmentCode(DEFAULT_ASSIGNMENT_CODE)
            .assignmentRole(DEFAULT_ASSIGNMENT_ROLE)
            .status(DEFAULT_STATUS)
            .assignedAt(DEFAULT_ASSIGNED_AT)
            .memo(DEFAULT_MEMO)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        ProductionShiftSchedule productionShiftSchedule;
        if (TestUtil.findAll(em, ProductionShiftSchedule.class).isEmpty()) {
            productionShiftSchedule = ProductionShiftScheduleResourceIT.createEntity(em);
            em.persist(productionShiftSchedule);
            em.flush();
        } else {
            productionShiftSchedule = TestUtil.findAll(em, ProductionShiftSchedule.class).getFirst();
        }
        shiftAssignment.setSchedule(productionShiftSchedule);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        shiftAssignment.setMember(organizationMember);
        return shiftAssignment;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ShiftAssignment createUpdatedEntity(EntityManager em) {
        ShiftAssignment updatedShiftAssignment = new ShiftAssignment()
            .assignmentCode(UPDATED_ASSIGNMENT_CODE)
            .assignmentRole(UPDATED_ASSIGNMENT_ROLE)
            .status(UPDATED_STATUS)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        ProductionShiftSchedule productionShiftSchedule;
        if (TestUtil.findAll(em, ProductionShiftSchedule.class).isEmpty()) {
            productionShiftSchedule = ProductionShiftScheduleResourceIT.createUpdatedEntity(em);
            em.persist(productionShiftSchedule);
            em.flush();
        } else {
            productionShiftSchedule = TestUtil.findAll(em, ProductionShiftSchedule.class).getFirst();
        }
        updatedShiftAssignment.setSchedule(productionShiftSchedule);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedShiftAssignment.setMember(organizationMember);
        return updatedShiftAssignment;
    }

    @BeforeEach
    void initTest() {
        shiftAssignment = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedShiftAssignment != null) {
            shiftAssignmentRepository.delete(insertedShiftAssignment);
            insertedShiftAssignment = null;
        }
    }

    @Test
    @Transactional
    void createShiftAssignment() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ShiftAssignment
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);
        var returnedShiftAssignmentDTO = om.readValue(
            restShiftAssignmentMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shiftAssignmentDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ShiftAssignmentDTO.class
        );

        // Validate the ShiftAssignment in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedShiftAssignment = shiftAssignmentMapper.toEntity(returnedShiftAssignmentDTO);
        assertShiftAssignmentUpdatableFieldsEquals(returnedShiftAssignment, getPersistedShiftAssignment(returnedShiftAssignment));

        insertedShiftAssignment = returnedShiftAssignment;
    }

    @Test
    @Transactional
    void createShiftAssignmentWithExistingId() throws Exception {
        // Create the ShiftAssignment with an existing ID
        shiftAssignment.setId(1L);
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restShiftAssignmentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shiftAssignmentDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ShiftAssignment in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkAssignmentCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        shiftAssignment.setAssignmentCode(null);

        // Create the ShiftAssignment, which fails.
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        restShiftAssignmentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shiftAssignmentDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        shiftAssignment.setStatus(null);

        // Create the ShiftAssignment, which fails.
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        restShiftAssignmentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shiftAssignmentDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAssignedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        shiftAssignment.setAssignedAt(null);

        // Create the ShiftAssignment, which fails.
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        restShiftAssignmentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shiftAssignmentDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllShiftAssignments() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList
        restShiftAssignmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(shiftAssignment.getId().intValue())))
            .andExpect(jsonPath("$.[*].assignmentCode").value(hasItem(DEFAULT_ASSIGNMENT_CODE)))
            .andExpect(jsonPath("$.[*].assignmentRole").value(hasItem(DEFAULT_ASSIGNMENT_ROLE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].assignedAt").value(hasItem(sameInstant(DEFAULT_ASSIGNED_AT))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllShiftAssignmentsWithEagerRelationshipsIsEnabled() throws Exception {
        when(shiftAssignmentServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restShiftAssignmentMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(shiftAssignmentServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllShiftAssignmentsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(shiftAssignmentServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restShiftAssignmentMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(shiftAssignmentRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getShiftAssignment() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get the shiftAssignment
        restShiftAssignmentMockMvc
            .perform(get(ENTITY_API_URL_ID, shiftAssignment.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(shiftAssignment.getId().intValue()))
            .andExpect(jsonPath("$.assignmentCode").value(DEFAULT_ASSIGNMENT_CODE))
            .andExpect(jsonPath("$.assignmentRole").value(DEFAULT_ASSIGNMENT_ROLE))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.assignedAt").value(sameInstant(DEFAULT_ASSIGNED_AT)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getShiftAssignmentsByIdFiltering() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        Long id = shiftAssignment.getId();

        defaultShiftAssignmentFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultShiftAssignmentFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultShiftAssignmentFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentCode equals to
        defaultShiftAssignmentFiltering(
            "assignmentCode.equals=" + DEFAULT_ASSIGNMENT_CODE,
            "assignmentCode.equals=" + UPDATED_ASSIGNMENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentCode in
        defaultShiftAssignmentFiltering(
            "assignmentCode.in=" + DEFAULT_ASSIGNMENT_CODE + "," + UPDATED_ASSIGNMENT_CODE,
            "assignmentCode.in=" + UPDATED_ASSIGNMENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentCode is not null
        defaultShiftAssignmentFiltering("assignmentCode.specified=true", "assignmentCode.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentCode contains
        defaultShiftAssignmentFiltering(
            "assignmentCode.contains=" + DEFAULT_ASSIGNMENT_CODE,
            "assignmentCode.contains=" + UPDATED_ASSIGNMENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentCode does not contain
        defaultShiftAssignmentFiltering(
            "assignmentCode.doesNotContain=" + UPDATED_ASSIGNMENT_CODE,
            "assignmentCode.doesNotContain=" + DEFAULT_ASSIGNMENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentRoleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentRole equals to
        defaultShiftAssignmentFiltering(
            "assignmentRole.equals=" + DEFAULT_ASSIGNMENT_ROLE,
            "assignmentRole.equals=" + UPDATED_ASSIGNMENT_ROLE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentRoleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentRole in
        defaultShiftAssignmentFiltering(
            "assignmentRole.in=" + DEFAULT_ASSIGNMENT_ROLE + "," + UPDATED_ASSIGNMENT_ROLE,
            "assignmentRole.in=" + UPDATED_ASSIGNMENT_ROLE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentRoleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentRole is not null
        defaultShiftAssignmentFiltering("assignmentRole.specified=true", "assignmentRole.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentRoleContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentRole contains
        defaultShiftAssignmentFiltering(
            "assignmentRole.contains=" + DEFAULT_ASSIGNMENT_ROLE,
            "assignmentRole.contains=" + UPDATED_ASSIGNMENT_ROLE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignmentRoleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignmentRole does not contain
        defaultShiftAssignmentFiltering(
            "assignmentRole.doesNotContain=" + UPDATED_ASSIGNMENT_ROLE,
            "assignmentRole.doesNotContain=" + DEFAULT_ASSIGNMENT_ROLE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where status equals to
        defaultShiftAssignmentFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where status in
        defaultShiftAssignmentFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where status is not null
        defaultShiftAssignmentFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignedAt equals to
        defaultShiftAssignmentFiltering("assignedAt.equals=" + DEFAULT_ASSIGNED_AT, "assignedAt.equals=" + UPDATED_ASSIGNED_AT);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignedAt in
        defaultShiftAssignmentFiltering(
            "assignedAt.in=" + DEFAULT_ASSIGNED_AT + "," + UPDATED_ASSIGNED_AT,
            "assignedAt.in=" + UPDATED_ASSIGNED_AT
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignedAt is not null
        defaultShiftAssignmentFiltering("assignedAt.specified=true", "assignedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignedAt is greater than or equal to
        defaultShiftAssignmentFiltering(
            "assignedAt.greaterThanOrEqual=" + DEFAULT_ASSIGNED_AT,
            "assignedAt.greaterThanOrEqual=" + UPDATED_ASSIGNED_AT
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignedAt is less than or equal to
        defaultShiftAssignmentFiltering(
            "assignedAt.lessThanOrEqual=" + DEFAULT_ASSIGNED_AT,
            "assignedAt.lessThanOrEqual=" + SMALLER_ASSIGNED_AT
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignedAt is less than
        defaultShiftAssignmentFiltering("assignedAt.lessThan=" + UPDATED_ASSIGNED_AT, "assignedAt.lessThan=" + DEFAULT_ASSIGNED_AT);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByAssignedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where assignedAt is greater than
        defaultShiftAssignmentFiltering("assignedAt.greaterThan=" + SMALLER_ASSIGNED_AT, "assignedAt.greaterThan=" + DEFAULT_ASSIGNED_AT);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where memo equals to
        defaultShiftAssignmentFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where memo in
        defaultShiftAssignmentFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where memo is not null
        defaultShiftAssignmentFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where memo contains
        defaultShiftAssignmentFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where memo does not contain
        defaultShiftAssignmentFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where createdBy equals to
        defaultShiftAssignmentFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where createdBy in
        defaultShiftAssignmentFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where createdBy is not null
        defaultShiftAssignmentFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where createdBy contains
        defaultShiftAssignmentFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where createdBy does not contain
        defaultShiftAssignmentFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where createdDate equals to
        defaultShiftAssignmentFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where createdDate in
        defaultShiftAssignmentFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where createdDate is not null
        defaultShiftAssignmentFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where lastModifiedBy equals to
        defaultShiftAssignmentFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where lastModifiedBy in
        defaultShiftAssignmentFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where lastModifiedBy is not null
        defaultShiftAssignmentFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where lastModifiedBy contains
        defaultShiftAssignmentFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where lastModifiedBy does not contain
        defaultShiftAssignmentFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where lastModifiedDate equals to
        defaultShiftAssignmentFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where lastModifiedDate in
        defaultShiftAssignmentFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        // Get all the shiftAssignmentList where lastModifiedDate is not null
        defaultShiftAssignmentFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByScheduleIsEqualToSomething() throws Exception {
        ProductionShiftSchedule schedule;
        if (TestUtil.findAll(em, ProductionShiftSchedule.class).isEmpty()) {
            shiftAssignmentRepository.saveAndFlush(shiftAssignment);
            schedule = ProductionShiftScheduleResourceIT.createEntity(em);
        } else {
            schedule = TestUtil.findAll(em, ProductionShiftSchedule.class).getFirst();
        }
        em.persist(schedule);
        em.flush();
        shiftAssignment.setSchedule(schedule);
        shiftAssignmentRepository.saveAndFlush(shiftAssignment);
        Long scheduleId = schedule.getId();
        // Get all the shiftAssignmentList where schedule equals to scheduleId
        defaultShiftAssignmentShouldBeFound("scheduleId.equals=" + scheduleId);

        // Get all the shiftAssignmentList where schedule equals to (scheduleId + 1)
        defaultShiftAssignmentShouldNotBeFound("scheduleId.equals=" + (scheduleId + 1));
    }

    @Test
    @Transactional
    void getAllShiftAssignmentsByMemberIsEqualToSomething() throws Exception {
        OrganizationMember member;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            shiftAssignmentRepository.saveAndFlush(shiftAssignment);
            member = OrganizationMemberResourceIT.createEntity();
        } else {
            member = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(member);
        em.flush();
        shiftAssignment.setMember(member);
        shiftAssignmentRepository.saveAndFlush(shiftAssignment);
        Long memberId = member.getId();
        // Get all the shiftAssignmentList where member equals to memberId
        defaultShiftAssignmentShouldBeFound("memberId.equals=" + memberId);

        // Get all the shiftAssignmentList where member equals to (memberId + 1)
        defaultShiftAssignmentShouldNotBeFound("memberId.equals=" + (memberId + 1));
    }

    private void defaultShiftAssignmentFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultShiftAssignmentShouldBeFound(shouldBeFound);
        defaultShiftAssignmentShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultShiftAssignmentShouldBeFound(String filter) throws Exception {
        restShiftAssignmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(shiftAssignment.getId().intValue())))
            .andExpect(jsonPath("$.[*].assignmentCode").value(hasItem(DEFAULT_ASSIGNMENT_CODE)))
            .andExpect(jsonPath("$.[*].assignmentRole").value(hasItem(DEFAULT_ASSIGNMENT_ROLE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].assignedAt").value(hasItem(sameInstant(DEFAULT_ASSIGNED_AT))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restShiftAssignmentMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultShiftAssignmentShouldNotBeFound(String filter) throws Exception {
        restShiftAssignmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restShiftAssignmentMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingShiftAssignment() throws Exception {
        // Get the shiftAssignment
        restShiftAssignmentMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingShiftAssignment() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shiftAssignment
        ShiftAssignment updatedShiftAssignment = shiftAssignmentRepository.findById(shiftAssignment.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedShiftAssignment are not directly saved in db
        em.detach(updatedShiftAssignment);
        updatedShiftAssignment
            .assignmentCode(UPDATED_ASSIGNMENT_CODE)
            .assignmentRole(UPDATED_ASSIGNMENT_ROLE)
            .status(UPDATED_STATUS)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(updatedShiftAssignment);

        restShiftAssignmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, shiftAssignmentDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(shiftAssignmentDTO))
            )
            .andExpect(status().isOk());

        // Validate the ShiftAssignment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedShiftAssignmentToMatchAllProperties(updatedShiftAssignment);
    }

    @Test
    @Transactional
    void putNonExistingShiftAssignment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shiftAssignment.setId(longCount.incrementAndGet());

        // Create the ShiftAssignment
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restShiftAssignmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, shiftAssignmentDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(shiftAssignmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ShiftAssignment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchShiftAssignment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shiftAssignment.setId(longCount.incrementAndGet());

        // Create the ShiftAssignment
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShiftAssignmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(shiftAssignmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ShiftAssignment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamShiftAssignment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shiftAssignment.setId(longCount.incrementAndGet());

        // Create the ShiftAssignment
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShiftAssignmentMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shiftAssignmentDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ShiftAssignment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateShiftAssignmentWithPatch() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shiftAssignment using partial update
        ShiftAssignment partialUpdatedShiftAssignment = new ShiftAssignment();
        partialUpdatedShiftAssignment.setId(shiftAssignment.getId());

        partialUpdatedShiftAssignment
            .status(UPDATED_STATUS)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restShiftAssignmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedShiftAssignment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedShiftAssignment))
            )
            .andExpect(status().isOk());

        // Validate the ShiftAssignment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertShiftAssignmentUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedShiftAssignment, shiftAssignment),
            getPersistedShiftAssignment(shiftAssignment)
        );
    }

    @Test
    @Transactional
    void fullUpdateShiftAssignmentWithPatch() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shiftAssignment using partial update
        ShiftAssignment partialUpdatedShiftAssignment = new ShiftAssignment();
        partialUpdatedShiftAssignment.setId(shiftAssignment.getId());

        partialUpdatedShiftAssignment
            .assignmentCode(UPDATED_ASSIGNMENT_CODE)
            .assignmentRole(UPDATED_ASSIGNMENT_ROLE)
            .status(UPDATED_STATUS)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restShiftAssignmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedShiftAssignment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedShiftAssignment))
            )
            .andExpect(status().isOk());

        // Validate the ShiftAssignment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertShiftAssignmentUpdatableFieldsEquals(
            partialUpdatedShiftAssignment,
            getPersistedShiftAssignment(partialUpdatedShiftAssignment)
        );
    }

    @Test
    @Transactional
    void patchNonExistingShiftAssignment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shiftAssignment.setId(longCount.incrementAndGet());

        // Create the ShiftAssignment
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restShiftAssignmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, shiftAssignmentDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(shiftAssignmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ShiftAssignment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchShiftAssignment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shiftAssignment.setId(longCount.incrementAndGet());

        // Create the ShiftAssignment
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShiftAssignmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(shiftAssignmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ShiftAssignment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamShiftAssignment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shiftAssignment.setId(longCount.incrementAndGet());

        // Create the ShiftAssignment
        ShiftAssignmentDTO shiftAssignmentDTO = shiftAssignmentMapper.toDto(shiftAssignment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShiftAssignmentMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(shiftAssignmentDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ShiftAssignment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteShiftAssignment() throws Exception {
        // Initialize the database
        insertedShiftAssignment = shiftAssignmentRepository.saveAndFlush(shiftAssignment);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the shiftAssignment
        restShiftAssignmentMockMvc
            .perform(delete(ENTITY_API_URL_ID, shiftAssignment.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return shiftAssignmentRepository.count();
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

    protected ShiftAssignment getPersistedShiftAssignment(ShiftAssignment shiftAssignment) {
        return shiftAssignmentRepository.findById(shiftAssignment.getId()).orElseThrow();
    }

    protected void assertPersistedShiftAssignmentToMatchAllProperties(ShiftAssignment expectedShiftAssignment) {
        assertShiftAssignmentAllPropertiesEquals(expectedShiftAssignment, getPersistedShiftAssignment(expectedShiftAssignment));
    }

    protected void assertPersistedShiftAssignmentToMatchUpdatableProperties(ShiftAssignment expectedShiftAssignment) {
        assertShiftAssignmentAllUpdatablePropertiesEquals(expectedShiftAssignment, getPersistedShiftAssignment(expectedShiftAssignment));
    }
}
