package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkHourSummaryAsserts.*;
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
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.WorkHourSummary;
import com.ocmms.cmms.domain.enumeration.WorkHourPeriodType;
import com.ocmms.cmms.repository.WorkHourSummaryRepository;
import com.ocmms.cmms.service.WorkHourSummaryService;
import com.ocmms.cmms.service.dto.WorkHourSummaryDTO;
import com.ocmms.cmms.service.mapper.WorkHourSummaryMapper;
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
 * Integration tests for the {@link WorkHourSummaryResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WorkHourSummaryResourceIT {

    private static final WorkHourPeriodType DEFAULT_PERIOD_TYPE = WorkHourPeriodType.DAY;
    private static final WorkHourPeriodType UPDATED_PERIOD_TYPE = WorkHourPeriodType.WEEK;

    private static final LocalDate DEFAULT_PERIOD_START = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_START = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PERIOD_START = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_PERIOD_END = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_END = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PERIOD_END = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_SCHEDULED_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_SCHEDULED_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_SCHEDULED_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ACTUAL_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_ACTUAL_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_ACTUAL_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_REGULAR_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_REGULAR_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_REGULAR_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_OVERTIME_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_OVERTIME_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_OVERTIME_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_APPROVED_OVERTIME_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_APPROVED_OVERTIME_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_APPROVED_OVERTIME_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_LEAVE_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_LEAVE_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_LEAVE_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ABSENCE_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_ABSENCE_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_ABSENCE_HOURS = new BigDecimal(1 - 1);

    private static final Integer DEFAULT_LATE_COUNT = 1;
    private static final Integer UPDATED_LATE_COUNT = 2;
    private static final Integer SMALLER_LATE_COUNT = 1 - 1;

    private static final ZonedDateTime DEFAULT_CALCULATED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CALCULATED_AT = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_CALCULATED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-hour-summaries";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkHourSummaryRepository workHourSummaryRepository;

    @Mock
    private WorkHourSummaryRepository workHourSummaryRepositoryMock;

    @Autowired
    private WorkHourSummaryMapper workHourSummaryMapper;

    @Mock
    private WorkHourSummaryService workHourSummaryServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkHourSummaryMockMvc;

    private WorkHourSummary workHourSummary;

    private WorkHourSummary insertedWorkHourSummary;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkHourSummary createEntity(EntityManager em) {
        WorkHourSummary workHourSummary = new WorkHourSummary()
            .periodType(DEFAULT_PERIOD_TYPE)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .scheduledHours(DEFAULT_SCHEDULED_HOURS)
            .actualHours(DEFAULT_ACTUAL_HOURS)
            .regularHours(DEFAULT_REGULAR_HOURS)
            .overtimeHours(DEFAULT_OVERTIME_HOURS)
            .approvedOvertimeHours(DEFAULT_APPROVED_OVERTIME_HOURS)
            .leaveHours(DEFAULT_LEAVE_HOURS)
            .absenceHours(DEFAULT_ABSENCE_HOURS)
            .lateCount(DEFAULT_LATE_COUNT)
            .calculatedAt(DEFAULT_CALCULATED_AT)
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
        workHourSummary.setMember(organizationMember);
        return workHourSummary;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkHourSummary createUpdatedEntity(EntityManager em) {
        WorkHourSummary updatedWorkHourSummary = new WorkHourSummary()
            .periodType(UPDATED_PERIOD_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .scheduledHours(UPDATED_SCHEDULED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .regularHours(UPDATED_REGULAR_HOURS)
            .overtimeHours(UPDATED_OVERTIME_HOURS)
            .approvedOvertimeHours(UPDATED_APPROVED_OVERTIME_HOURS)
            .leaveHours(UPDATED_LEAVE_HOURS)
            .absenceHours(UPDATED_ABSENCE_HOURS)
            .lateCount(UPDATED_LATE_COUNT)
            .calculatedAt(UPDATED_CALCULATED_AT)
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
        updatedWorkHourSummary.setMember(organizationMember);
        return updatedWorkHourSummary;
    }

    @BeforeEach
    void initTest() {
        workHourSummary = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkHourSummary != null) {
            workHourSummaryRepository.delete(insertedWorkHourSummary);
            insertedWorkHourSummary = null;
        }
    }

    @Test
    @Transactional
    void createWorkHourSummary() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkHourSummary
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);
        var returnedWorkHourSummaryDTO = om.readValue(
            restWorkHourSummaryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workHourSummaryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkHourSummaryDTO.class
        );

        // Validate the WorkHourSummary in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkHourSummary = workHourSummaryMapper.toEntity(returnedWorkHourSummaryDTO);
        assertWorkHourSummaryUpdatableFieldsEquals(returnedWorkHourSummary, getPersistedWorkHourSummary(returnedWorkHourSummary));

        insertedWorkHourSummary = returnedWorkHourSummary;
    }

    @Test
    @Transactional
    void createWorkHourSummaryWithExistingId() throws Exception {
        // Create the WorkHourSummary with an existing ID
        workHourSummary.setId(1L);
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkHourSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workHourSummaryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkHourSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPeriodTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workHourSummary.setPeriodType(null);

        // Create the WorkHourSummary, which fails.
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        restWorkHourSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workHourSummaryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workHourSummary.setPeriodStart(null);

        // Create the WorkHourSummary, which fails.
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        restWorkHourSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workHourSummaryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodEndIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workHourSummary.setPeriodEnd(null);

        // Create the WorkHourSummary, which fails.
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        restWorkHourSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workHourSummaryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCalculatedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workHourSummary.setCalculatedAt(null);

        // Create the WorkHourSummary, which fails.
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        restWorkHourSummaryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workHourSummaryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWorkHourSummaries() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList
        restWorkHourSummaryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workHourSummary.getId().intValue())))
            .andExpect(jsonPath("$.[*].periodType").value(hasItem(DEFAULT_PERIOD_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(DEFAULT_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(DEFAULT_PERIOD_END.toString())))
            .andExpect(jsonPath("$.[*].scheduledHours").value(hasItem(sameNumber(DEFAULT_SCHEDULED_HOURS))))
            .andExpect(jsonPath("$.[*].actualHours").value(hasItem(sameNumber(DEFAULT_ACTUAL_HOURS))))
            .andExpect(jsonPath("$.[*].regularHours").value(hasItem(sameNumber(DEFAULT_REGULAR_HOURS))))
            .andExpect(jsonPath("$.[*].overtimeHours").value(hasItem(sameNumber(DEFAULT_OVERTIME_HOURS))))
            .andExpect(jsonPath("$.[*].approvedOvertimeHours").value(hasItem(sameNumber(DEFAULT_APPROVED_OVERTIME_HOURS))))
            .andExpect(jsonPath("$.[*].leaveHours").value(hasItem(sameNumber(DEFAULT_LEAVE_HOURS))))
            .andExpect(jsonPath("$.[*].absenceHours").value(hasItem(sameNumber(DEFAULT_ABSENCE_HOURS))))
            .andExpect(jsonPath("$.[*].lateCount").value(hasItem(DEFAULT_LATE_COUNT)))
            .andExpect(jsonPath("$.[*].calculatedAt").value(hasItem(sameInstant(DEFAULT_CALCULATED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkHourSummariesWithEagerRelationshipsIsEnabled() throws Exception {
        when(workHourSummaryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkHourSummaryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(workHourSummaryServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkHourSummariesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(workHourSummaryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkHourSummaryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(workHourSummaryRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWorkHourSummary() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get the workHourSummary
        restWorkHourSummaryMockMvc
            .perform(get(ENTITY_API_URL_ID, workHourSummary.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workHourSummary.getId().intValue()))
            .andExpect(jsonPath("$.periodType").value(DEFAULT_PERIOD_TYPE.toString()))
            .andExpect(jsonPath("$.periodStart").value(DEFAULT_PERIOD_START.toString()))
            .andExpect(jsonPath("$.periodEnd").value(DEFAULT_PERIOD_END.toString()))
            .andExpect(jsonPath("$.scheduledHours").value(sameNumber(DEFAULT_SCHEDULED_HOURS)))
            .andExpect(jsonPath("$.actualHours").value(sameNumber(DEFAULT_ACTUAL_HOURS)))
            .andExpect(jsonPath("$.regularHours").value(sameNumber(DEFAULT_REGULAR_HOURS)))
            .andExpect(jsonPath("$.overtimeHours").value(sameNumber(DEFAULT_OVERTIME_HOURS)))
            .andExpect(jsonPath("$.approvedOvertimeHours").value(sameNumber(DEFAULT_APPROVED_OVERTIME_HOURS)))
            .andExpect(jsonPath("$.leaveHours").value(sameNumber(DEFAULT_LEAVE_HOURS)))
            .andExpect(jsonPath("$.absenceHours").value(sameNumber(DEFAULT_ABSENCE_HOURS)))
            .andExpect(jsonPath("$.lateCount").value(DEFAULT_LATE_COUNT))
            .andExpect(jsonPath("$.calculatedAt").value(sameInstant(DEFAULT_CALCULATED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWorkHourSummariesByIdFiltering() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        Long id = workHourSummary.getId();

        defaultWorkHourSummaryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWorkHourSummaryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWorkHourSummaryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodType equals to
        defaultWorkHourSummaryFiltering("periodType.equals=" + DEFAULT_PERIOD_TYPE, "periodType.equals=" + UPDATED_PERIOD_TYPE);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodType in
        defaultWorkHourSummaryFiltering(
            "periodType.in=" + DEFAULT_PERIOD_TYPE + "," + UPDATED_PERIOD_TYPE,
            "periodType.in=" + UPDATED_PERIOD_TYPE
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodType is not null
        defaultWorkHourSummaryFiltering("periodType.specified=true", "periodType.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodStart equals to
        defaultWorkHourSummaryFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodStart in
        defaultWorkHourSummaryFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodStart is not null
        defaultWorkHourSummaryFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodStart is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodStart is less than or equal to
        defaultWorkHourSummaryFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodStart is less than
        defaultWorkHourSummaryFiltering("periodStart.lessThan=" + UPDATED_PERIOD_START, "periodStart.lessThan=" + DEFAULT_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodStart is greater than
        defaultWorkHourSummaryFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodEnd equals to
        defaultWorkHourSummaryFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodEnd in
        defaultWorkHourSummaryFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodEnd is not null
        defaultWorkHourSummaryFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodEnd is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodEnd is less than or equal to
        defaultWorkHourSummaryFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodEnd is less than
        defaultWorkHourSummaryFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where periodEnd is greater than
        defaultWorkHourSummaryFiltering("periodEnd.greaterThan=" + SMALLER_PERIOD_END, "periodEnd.greaterThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByScheduledHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where scheduledHours equals to
        defaultWorkHourSummaryFiltering(
            "scheduledHours.equals=" + DEFAULT_SCHEDULED_HOURS,
            "scheduledHours.equals=" + UPDATED_SCHEDULED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByScheduledHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where scheduledHours in
        defaultWorkHourSummaryFiltering(
            "scheduledHours.in=" + DEFAULT_SCHEDULED_HOURS + "," + UPDATED_SCHEDULED_HOURS,
            "scheduledHours.in=" + UPDATED_SCHEDULED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByScheduledHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where scheduledHours is not null
        defaultWorkHourSummaryFiltering("scheduledHours.specified=true", "scheduledHours.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByScheduledHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where scheduledHours is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "scheduledHours.greaterThanOrEqual=" + DEFAULT_SCHEDULED_HOURS,
            "scheduledHours.greaterThanOrEqual=" + UPDATED_SCHEDULED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByScheduledHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where scheduledHours is less than or equal to
        defaultWorkHourSummaryFiltering(
            "scheduledHours.lessThanOrEqual=" + DEFAULT_SCHEDULED_HOURS,
            "scheduledHours.lessThanOrEqual=" + SMALLER_SCHEDULED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByScheduledHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where scheduledHours is less than
        defaultWorkHourSummaryFiltering(
            "scheduledHours.lessThan=" + UPDATED_SCHEDULED_HOURS,
            "scheduledHours.lessThan=" + DEFAULT_SCHEDULED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByScheduledHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where scheduledHours is greater than
        defaultWorkHourSummaryFiltering(
            "scheduledHours.greaterThan=" + SMALLER_SCHEDULED_HOURS,
            "scheduledHours.greaterThan=" + DEFAULT_SCHEDULED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByActualHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where actualHours equals to
        defaultWorkHourSummaryFiltering("actualHours.equals=" + DEFAULT_ACTUAL_HOURS, "actualHours.equals=" + UPDATED_ACTUAL_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByActualHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where actualHours in
        defaultWorkHourSummaryFiltering(
            "actualHours.in=" + DEFAULT_ACTUAL_HOURS + "," + UPDATED_ACTUAL_HOURS,
            "actualHours.in=" + UPDATED_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByActualHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where actualHours is not null
        defaultWorkHourSummaryFiltering("actualHours.specified=true", "actualHours.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByActualHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where actualHours is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "actualHours.greaterThanOrEqual=" + DEFAULT_ACTUAL_HOURS,
            "actualHours.greaterThanOrEqual=" + UPDATED_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByActualHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where actualHours is less than or equal to
        defaultWorkHourSummaryFiltering(
            "actualHours.lessThanOrEqual=" + DEFAULT_ACTUAL_HOURS,
            "actualHours.lessThanOrEqual=" + SMALLER_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByActualHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where actualHours is less than
        defaultWorkHourSummaryFiltering("actualHours.lessThan=" + UPDATED_ACTUAL_HOURS, "actualHours.lessThan=" + DEFAULT_ACTUAL_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByActualHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where actualHours is greater than
        defaultWorkHourSummaryFiltering(
            "actualHours.greaterThan=" + SMALLER_ACTUAL_HOURS,
            "actualHours.greaterThan=" + DEFAULT_ACTUAL_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByRegularHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where regularHours equals to
        defaultWorkHourSummaryFiltering("regularHours.equals=" + DEFAULT_REGULAR_HOURS, "regularHours.equals=" + UPDATED_REGULAR_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByRegularHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where regularHours in
        defaultWorkHourSummaryFiltering(
            "regularHours.in=" + DEFAULT_REGULAR_HOURS + "," + UPDATED_REGULAR_HOURS,
            "regularHours.in=" + UPDATED_REGULAR_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByRegularHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where regularHours is not null
        defaultWorkHourSummaryFiltering("regularHours.specified=true", "regularHours.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByRegularHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where regularHours is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "regularHours.greaterThanOrEqual=" + DEFAULT_REGULAR_HOURS,
            "regularHours.greaterThanOrEqual=" + UPDATED_REGULAR_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByRegularHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where regularHours is less than or equal to
        defaultWorkHourSummaryFiltering(
            "regularHours.lessThanOrEqual=" + DEFAULT_REGULAR_HOURS,
            "regularHours.lessThanOrEqual=" + SMALLER_REGULAR_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByRegularHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where regularHours is less than
        defaultWorkHourSummaryFiltering("regularHours.lessThan=" + UPDATED_REGULAR_HOURS, "regularHours.lessThan=" + DEFAULT_REGULAR_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByRegularHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where regularHours is greater than
        defaultWorkHourSummaryFiltering(
            "regularHours.greaterThan=" + SMALLER_REGULAR_HOURS,
            "regularHours.greaterThan=" + DEFAULT_REGULAR_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByOvertimeHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where overtimeHours equals to
        defaultWorkHourSummaryFiltering("overtimeHours.equals=" + DEFAULT_OVERTIME_HOURS, "overtimeHours.equals=" + UPDATED_OVERTIME_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByOvertimeHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where overtimeHours in
        defaultWorkHourSummaryFiltering(
            "overtimeHours.in=" + DEFAULT_OVERTIME_HOURS + "," + UPDATED_OVERTIME_HOURS,
            "overtimeHours.in=" + UPDATED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByOvertimeHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where overtimeHours is not null
        defaultWorkHourSummaryFiltering("overtimeHours.specified=true", "overtimeHours.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByOvertimeHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where overtimeHours is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "overtimeHours.greaterThanOrEqual=" + DEFAULT_OVERTIME_HOURS,
            "overtimeHours.greaterThanOrEqual=" + UPDATED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByOvertimeHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where overtimeHours is less than or equal to
        defaultWorkHourSummaryFiltering(
            "overtimeHours.lessThanOrEqual=" + DEFAULT_OVERTIME_HOURS,
            "overtimeHours.lessThanOrEqual=" + SMALLER_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByOvertimeHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where overtimeHours is less than
        defaultWorkHourSummaryFiltering(
            "overtimeHours.lessThan=" + UPDATED_OVERTIME_HOURS,
            "overtimeHours.lessThan=" + DEFAULT_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByOvertimeHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where overtimeHours is greater than
        defaultWorkHourSummaryFiltering(
            "overtimeHours.greaterThan=" + SMALLER_OVERTIME_HOURS,
            "overtimeHours.greaterThan=" + DEFAULT_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByApprovedOvertimeHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where approvedOvertimeHours equals to
        defaultWorkHourSummaryFiltering(
            "approvedOvertimeHours.equals=" + DEFAULT_APPROVED_OVERTIME_HOURS,
            "approvedOvertimeHours.equals=" + UPDATED_APPROVED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByApprovedOvertimeHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where approvedOvertimeHours in
        defaultWorkHourSummaryFiltering(
            "approvedOvertimeHours.in=" + DEFAULT_APPROVED_OVERTIME_HOURS + "," + UPDATED_APPROVED_OVERTIME_HOURS,
            "approvedOvertimeHours.in=" + UPDATED_APPROVED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByApprovedOvertimeHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where approvedOvertimeHours is not null
        defaultWorkHourSummaryFiltering("approvedOvertimeHours.specified=true", "approvedOvertimeHours.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByApprovedOvertimeHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where approvedOvertimeHours is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "approvedOvertimeHours.greaterThanOrEqual=" + DEFAULT_APPROVED_OVERTIME_HOURS,
            "approvedOvertimeHours.greaterThanOrEqual=" + UPDATED_APPROVED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByApprovedOvertimeHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where approvedOvertimeHours is less than or equal to
        defaultWorkHourSummaryFiltering(
            "approvedOvertimeHours.lessThanOrEqual=" + DEFAULT_APPROVED_OVERTIME_HOURS,
            "approvedOvertimeHours.lessThanOrEqual=" + SMALLER_APPROVED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByApprovedOvertimeHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where approvedOvertimeHours is less than
        defaultWorkHourSummaryFiltering(
            "approvedOvertimeHours.lessThan=" + UPDATED_APPROVED_OVERTIME_HOURS,
            "approvedOvertimeHours.lessThan=" + DEFAULT_APPROVED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByApprovedOvertimeHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where approvedOvertimeHours is greater than
        defaultWorkHourSummaryFiltering(
            "approvedOvertimeHours.greaterThan=" + SMALLER_APPROVED_OVERTIME_HOURS,
            "approvedOvertimeHours.greaterThan=" + DEFAULT_APPROVED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLeaveHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where leaveHours equals to
        defaultWorkHourSummaryFiltering("leaveHours.equals=" + DEFAULT_LEAVE_HOURS, "leaveHours.equals=" + UPDATED_LEAVE_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLeaveHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where leaveHours in
        defaultWorkHourSummaryFiltering(
            "leaveHours.in=" + DEFAULT_LEAVE_HOURS + "," + UPDATED_LEAVE_HOURS,
            "leaveHours.in=" + UPDATED_LEAVE_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLeaveHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where leaveHours is not null
        defaultWorkHourSummaryFiltering("leaveHours.specified=true", "leaveHours.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLeaveHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where leaveHours is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "leaveHours.greaterThanOrEqual=" + DEFAULT_LEAVE_HOURS,
            "leaveHours.greaterThanOrEqual=" + UPDATED_LEAVE_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLeaveHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where leaveHours is less than or equal to
        defaultWorkHourSummaryFiltering(
            "leaveHours.lessThanOrEqual=" + DEFAULT_LEAVE_HOURS,
            "leaveHours.lessThanOrEqual=" + SMALLER_LEAVE_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLeaveHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where leaveHours is less than
        defaultWorkHourSummaryFiltering("leaveHours.lessThan=" + UPDATED_LEAVE_HOURS, "leaveHours.lessThan=" + DEFAULT_LEAVE_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLeaveHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where leaveHours is greater than
        defaultWorkHourSummaryFiltering("leaveHours.greaterThan=" + SMALLER_LEAVE_HOURS, "leaveHours.greaterThan=" + DEFAULT_LEAVE_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByAbsenceHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where absenceHours equals to
        defaultWorkHourSummaryFiltering("absenceHours.equals=" + DEFAULT_ABSENCE_HOURS, "absenceHours.equals=" + UPDATED_ABSENCE_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByAbsenceHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where absenceHours in
        defaultWorkHourSummaryFiltering(
            "absenceHours.in=" + DEFAULT_ABSENCE_HOURS + "," + UPDATED_ABSENCE_HOURS,
            "absenceHours.in=" + UPDATED_ABSENCE_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByAbsenceHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where absenceHours is not null
        defaultWorkHourSummaryFiltering("absenceHours.specified=true", "absenceHours.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByAbsenceHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where absenceHours is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "absenceHours.greaterThanOrEqual=" + DEFAULT_ABSENCE_HOURS,
            "absenceHours.greaterThanOrEqual=" + UPDATED_ABSENCE_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByAbsenceHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where absenceHours is less than or equal to
        defaultWorkHourSummaryFiltering(
            "absenceHours.lessThanOrEqual=" + DEFAULT_ABSENCE_HOURS,
            "absenceHours.lessThanOrEqual=" + SMALLER_ABSENCE_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByAbsenceHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where absenceHours is less than
        defaultWorkHourSummaryFiltering("absenceHours.lessThan=" + UPDATED_ABSENCE_HOURS, "absenceHours.lessThan=" + DEFAULT_ABSENCE_HOURS);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByAbsenceHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where absenceHours is greater than
        defaultWorkHourSummaryFiltering(
            "absenceHours.greaterThan=" + SMALLER_ABSENCE_HOURS,
            "absenceHours.greaterThan=" + DEFAULT_ABSENCE_HOURS
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLateCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lateCount equals to
        defaultWorkHourSummaryFiltering("lateCount.equals=" + DEFAULT_LATE_COUNT, "lateCount.equals=" + UPDATED_LATE_COUNT);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLateCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lateCount in
        defaultWorkHourSummaryFiltering(
            "lateCount.in=" + DEFAULT_LATE_COUNT + "," + UPDATED_LATE_COUNT,
            "lateCount.in=" + UPDATED_LATE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLateCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lateCount is not null
        defaultWorkHourSummaryFiltering("lateCount.specified=true", "lateCount.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLateCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lateCount is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "lateCount.greaterThanOrEqual=" + DEFAULT_LATE_COUNT,
            "lateCount.greaterThanOrEqual=" + UPDATED_LATE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLateCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lateCount is less than or equal to
        defaultWorkHourSummaryFiltering(
            "lateCount.lessThanOrEqual=" + DEFAULT_LATE_COUNT,
            "lateCount.lessThanOrEqual=" + SMALLER_LATE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLateCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lateCount is less than
        defaultWorkHourSummaryFiltering("lateCount.lessThan=" + UPDATED_LATE_COUNT, "lateCount.lessThan=" + DEFAULT_LATE_COUNT);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLateCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lateCount is greater than
        defaultWorkHourSummaryFiltering("lateCount.greaterThan=" + SMALLER_LATE_COUNT, "lateCount.greaterThan=" + DEFAULT_LATE_COUNT);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCalculatedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where calculatedAt equals to
        defaultWorkHourSummaryFiltering("calculatedAt.equals=" + DEFAULT_CALCULATED_AT, "calculatedAt.equals=" + UPDATED_CALCULATED_AT);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCalculatedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where calculatedAt in
        defaultWorkHourSummaryFiltering(
            "calculatedAt.in=" + DEFAULT_CALCULATED_AT + "," + UPDATED_CALCULATED_AT,
            "calculatedAt.in=" + UPDATED_CALCULATED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCalculatedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where calculatedAt is not null
        defaultWorkHourSummaryFiltering("calculatedAt.specified=true", "calculatedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCalculatedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where calculatedAt is greater than or equal to
        defaultWorkHourSummaryFiltering(
            "calculatedAt.greaterThanOrEqual=" + DEFAULT_CALCULATED_AT,
            "calculatedAt.greaterThanOrEqual=" + UPDATED_CALCULATED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCalculatedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where calculatedAt is less than or equal to
        defaultWorkHourSummaryFiltering(
            "calculatedAt.lessThanOrEqual=" + DEFAULT_CALCULATED_AT,
            "calculatedAt.lessThanOrEqual=" + SMALLER_CALCULATED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCalculatedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where calculatedAt is less than
        defaultWorkHourSummaryFiltering("calculatedAt.lessThan=" + UPDATED_CALCULATED_AT, "calculatedAt.lessThan=" + DEFAULT_CALCULATED_AT);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCalculatedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where calculatedAt is greater than
        defaultWorkHourSummaryFiltering(
            "calculatedAt.greaterThan=" + SMALLER_CALCULATED_AT,
            "calculatedAt.greaterThan=" + DEFAULT_CALCULATED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where createdBy equals to
        defaultWorkHourSummaryFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where createdBy in
        defaultWorkHourSummaryFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where createdBy is not null
        defaultWorkHourSummaryFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where createdBy contains
        defaultWorkHourSummaryFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where createdBy does not contain
        defaultWorkHourSummaryFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where createdDate equals to
        defaultWorkHourSummaryFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where createdDate in
        defaultWorkHourSummaryFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where createdDate is not null
        defaultWorkHourSummaryFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lastModifiedBy equals to
        defaultWorkHourSummaryFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lastModifiedBy in
        defaultWorkHourSummaryFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lastModifiedBy is not null
        defaultWorkHourSummaryFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lastModifiedBy contains
        defaultWorkHourSummaryFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lastModifiedBy does not contain
        defaultWorkHourSummaryFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lastModifiedDate equals to
        defaultWorkHourSummaryFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lastModifiedDate in
        defaultWorkHourSummaryFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        // Get all the workHourSummaryList where lastModifiedDate is not null
        defaultWorkHourSummaryFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByMemberIsEqualToSomething() throws Exception {
        OrganizationMember member;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            workHourSummaryRepository.saveAndFlush(workHourSummary);
            member = OrganizationMemberResourceIT.createEntity();
        } else {
            member = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(member);
        em.flush();
        workHourSummary.setMember(member);
        workHourSummaryRepository.saveAndFlush(workHourSummary);
        Long memberId = member.getId();
        // Get all the workHourSummaryList where member equals to memberId
        defaultWorkHourSummaryShouldBeFound("memberId.equals=" + memberId);

        // Get all the workHourSummaryList where member equals to (memberId + 1)
        defaultWorkHourSummaryShouldNotBeFound("memberId.equals=" + (memberId + 1));
    }

    @Test
    @Transactional
    void getAllWorkHourSummariesByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            workHourSummaryRepository.saveAndFlush(workHourSummary);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        workHourSummary.setPlantSection(plantSection);
        workHourSummaryRepository.saveAndFlush(workHourSummary);
        Long plantSectionId = plantSection.getId();
        // Get all the workHourSummaryList where plantSection equals to plantSectionId
        defaultWorkHourSummaryShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the workHourSummaryList where plantSection equals to (plantSectionId + 1)
        defaultWorkHourSummaryShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    private void defaultWorkHourSummaryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWorkHourSummaryShouldBeFound(shouldBeFound);
        defaultWorkHourSummaryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWorkHourSummaryShouldBeFound(String filter) throws Exception {
        restWorkHourSummaryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workHourSummary.getId().intValue())))
            .andExpect(jsonPath("$.[*].periodType").value(hasItem(DEFAULT_PERIOD_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(DEFAULT_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(DEFAULT_PERIOD_END.toString())))
            .andExpect(jsonPath("$.[*].scheduledHours").value(hasItem(sameNumber(DEFAULT_SCHEDULED_HOURS))))
            .andExpect(jsonPath("$.[*].actualHours").value(hasItem(sameNumber(DEFAULT_ACTUAL_HOURS))))
            .andExpect(jsonPath("$.[*].regularHours").value(hasItem(sameNumber(DEFAULT_REGULAR_HOURS))))
            .andExpect(jsonPath("$.[*].overtimeHours").value(hasItem(sameNumber(DEFAULT_OVERTIME_HOURS))))
            .andExpect(jsonPath("$.[*].approvedOvertimeHours").value(hasItem(sameNumber(DEFAULT_APPROVED_OVERTIME_HOURS))))
            .andExpect(jsonPath("$.[*].leaveHours").value(hasItem(sameNumber(DEFAULT_LEAVE_HOURS))))
            .andExpect(jsonPath("$.[*].absenceHours").value(hasItem(sameNumber(DEFAULT_ABSENCE_HOURS))))
            .andExpect(jsonPath("$.[*].lateCount").value(hasItem(DEFAULT_LATE_COUNT)))
            .andExpect(jsonPath("$.[*].calculatedAt").value(hasItem(sameInstant(DEFAULT_CALCULATED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWorkHourSummaryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWorkHourSummaryShouldNotBeFound(String filter) throws Exception {
        restWorkHourSummaryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWorkHourSummaryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWorkHourSummary() throws Exception {
        // Get the workHourSummary
        restWorkHourSummaryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkHourSummary() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workHourSummary
        WorkHourSummary updatedWorkHourSummary = workHourSummaryRepository.findById(workHourSummary.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkHourSummary are not directly saved in db
        em.detach(updatedWorkHourSummary);
        updatedWorkHourSummary
            .periodType(UPDATED_PERIOD_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .scheduledHours(UPDATED_SCHEDULED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .regularHours(UPDATED_REGULAR_HOURS)
            .overtimeHours(UPDATED_OVERTIME_HOURS)
            .approvedOvertimeHours(UPDATED_APPROVED_OVERTIME_HOURS)
            .leaveHours(UPDATED_LEAVE_HOURS)
            .absenceHours(UPDATED_ABSENCE_HOURS)
            .lateCount(UPDATED_LATE_COUNT)
            .calculatedAt(UPDATED_CALCULATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(updatedWorkHourSummary);

        restWorkHourSummaryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workHourSummaryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workHourSummaryDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkHourSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkHourSummaryToMatchAllProperties(updatedWorkHourSummary);
    }

    @Test
    @Transactional
    void putNonExistingWorkHourSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workHourSummary.setId(longCount.incrementAndGet());

        // Create the WorkHourSummary
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkHourSummaryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workHourSummaryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workHourSummaryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkHourSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkHourSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workHourSummary.setId(longCount.incrementAndGet());

        // Create the WorkHourSummary
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkHourSummaryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workHourSummaryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkHourSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkHourSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workHourSummary.setId(longCount.incrementAndGet());

        // Create the WorkHourSummary
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkHourSummaryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workHourSummaryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkHourSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkHourSummaryWithPatch() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workHourSummary using partial update
        WorkHourSummary partialUpdatedWorkHourSummary = new WorkHourSummary();
        partialUpdatedWorkHourSummary.setId(workHourSummary.getId());

        partialUpdatedWorkHourSummary
            .periodType(UPDATED_PERIOD_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .scheduledHours(UPDATED_SCHEDULED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .overtimeHours(UPDATED_OVERTIME_HOURS)
            .approvedOvertimeHours(UPDATED_APPROVED_OVERTIME_HOURS)
            .leaveHours(UPDATED_LEAVE_HOURS)
            .absenceHours(UPDATED_ABSENCE_HOURS)
            .calculatedAt(UPDATED_CALCULATED_AT)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restWorkHourSummaryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkHourSummary.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkHourSummary))
            )
            .andExpect(status().isOk());

        // Validate the WorkHourSummary in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkHourSummaryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkHourSummary, workHourSummary),
            getPersistedWorkHourSummary(workHourSummary)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkHourSummaryWithPatch() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workHourSummary using partial update
        WorkHourSummary partialUpdatedWorkHourSummary = new WorkHourSummary();
        partialUpdatedWorkHourSummary.setId(workHourSummary.getId());

        partialUpdatedWorkHourSummary
            .periodType(UPDATED_PERIOD_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .scheduledHours(UPDATED_SCHEDULED_HOURS)
            .actualHours(UPDATED_ACTUAL_HOURS)
            .regularHours(UPDATED_REGULAR_HOURS)
            .overtimeHours(UPDATED_OVERTIME_HOURS)
            .approvedOvertimeHours(UPDATED_APPROVED_OVERTIME_HOURS)
            .leaveHours(UPDATED_LEAVE_HOURS)
            .absenceHours(UPDATED_ABSENCE_HOURS)
            .lateCount(UPDATED_LATE_COUNT)
            .calculatedAt(UPDATED_CALCULATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkHourSummaryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkHourSummary.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkHourSummary))
            )
            .andExpect(status().isOk());

        // Validate the WorkHourSummary in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkHourSummaryUpdatableFieldsEquals(
            partialUpdatedWorkHourSummary,
            getPersistedWorkHourSummary(partialUpdatedWorkHourSummary)
        );
    }

    @Test
    @Transactional
    void patchNonExistingWorkHourSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workHourSummary.setId(longCount.incrementAndGet());

        // Create the WorkHourSummary
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkHourSummaryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workHourSummaryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workHourSummaryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkHourSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkHourSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workHourSummary.setId(longCount.incrementAndGet());

        // Create the WorkHourSummary
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkHourSummaryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workHourSummaryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkHourSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkHourSummary() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workHourSummary.setId(longCount.incrementAndGet());

        // Create the WorkHourSummary
        WorkHourSummaryDTO workHourSummaryDTO = workHourSummaryMapper.toDto(workHourSummary);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkHourSummaryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workHourSummaryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkHourSummary in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkHourSummary() throws Exception {
        // Initialize the database
        insertedWorkHourSummary = workHourSummaryRepository.saveAndFlush(workHourSummary);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workHourSummary
        restWorkHourSummaryMockMvc
            .perform(delete(ENTITY_API_URL_ID, workHourSummary.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workHourSummaryRepository.count();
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

    protected WorkHourSummary getPersistedWorkHourSummary(WorkHourSummary workHourSummary) {
        return workHourSummaryRepository.findById(workHourSummary.getId()).orElseThrow();
    }

    protected void assertPersistedWorkHourSummaryToMatchAllProperties(WorkHourSummary expectedWorkHourSummary) {
        assertWorkHourSummaryAllPropertiesEquals(expectedWorkHourSummary, getPersistedWorkHourSummary(expectedWorkHourSummary));
    }

    protected void assertPersistedWorkHourSummaryToMatchUpdatableProperties(WorkHourSummary expectedWorkHourSummary) {
        assertWorkHourSummaryAllUpdatablePropertiesEquals(expectedWorkHourSummary, getPersistedWorkHourSummary(expectedWorkHourSummary));
    }
}
