package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OvertimeRegisterAsserts.*;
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
import com.ocmms.cmms.domain.OvertimeRegister;
import com.ocmms.cmms.domain.enumeration.CompensationType;
import com.ocmms.cmms.domain.enumeration.OvertimeRate;
import com.ocmms.cmms.domain.enumeration.OvertimeRequestStatus;
import com.ocmms.cmms.domain.enumeration.OvertimeType;
import com.ocmms.cmms.repository.OvertimeRegisterRepository;
import com.ocmms.cmms.service.OvertimeRegisterService;
import com.ocmms.cmms.service.dto.OvertimeRegisterDTO;
import com.ocmms.cmms.service.mapper.OvertimeRegisterMapper;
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
 * Integration tests for the {@link OvertimeRegisterResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OvertimeRegisterResourceIT {

    private static final String DEFAULT_REQUEST_CODE = "AAAAAAAAAA";
    private static final String UPDATED_REQUEST_CODE = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_START_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_START_DATE_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_START_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_END_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_END_DATE_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_END_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_OVERTIME_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_OVERTIME_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_OVERTIME_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_APPROVED_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_APPROVED_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_APPROVED_HOURS = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_CONFIRMED_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_CONFIRMED_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_CONFIRMED_HOURS = new BigDecimal(1 - 1);

    private static final OvertimeRate DEFAULT_PAYROLL = OvertimeRate.TIMEANDAHALF;
    private static final OvertimeRate UPDATED_PAYROLL = OvertimeRate.DOUBLETIME;

    private static final OvertimeType DEFAULT_OVERTIME_TYPE = OvertimeType.PLAN;
    private static final OvertimeType UPDATED_OVERTIME_TYPE = OvertimeType.UNPLAN;

    private static final CompensationType DEFAULT_COMPENSATION_TYPE = CompensationType.COMPENSATORYLEAVE;
    private static final CompensationType UPDATED_COMPENSATION_TYPE = CompensationType.OVERTIMEPAY;

    private static final OvertimeRequestStatus DEFAULT_STATUS = OvertimeRequestStatus.DRAFT;
    private static final OvertimeRequestStatus UPDATED_STATUS = OvertimeRequestStatus.SUBMITTED;

    private static final ZonedDateTime DEFAULT_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final LocalDate DEFAULT_REQUEST_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_REQUEST_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_REQUEST_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_REQUEST_APPROVE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_REQUEST_APPROVE_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_REQUEST_APPROVE_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_CONFIRM_APPROVE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_CONFIRM_APPROVE_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_CONFIRM_APPROVE_DATE = LocalDate.ofEpochDay(-1L);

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

    private static final String ENTITY_API_URL = "/api/overtime-registers";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OvertimeRegisterRepository overtimeRegisterRepository;

    @Mock
    private OvertimeRegisterRepository overtimeRegisterRepositoryMock;

    @Autowired
    private OvertimeRegisterMapper overtimeRegisterMapper;

    @Mock
    private OvertimeRegisterService overtimeRegisterServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOvertimeRegisterMockMvc;

    private OvertimeRegister overtimeRegister;

    private OvertimeRegister insertedOvertimeRegister;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OvertimeRegister createEntity() {
        return new OvertimeRegister()
            .requestCode(DEFAULT_REQUEST_CODE)
            .startDateTime(DEFAULT_START_DATE_TIME)
            .endDateTime(DEFAULT_END_DATE_TIME)
            .description(DEFAULT_DESCRIPTION)
            .overtimeHours(DEFAULT_OVERTIME_HOURS)
            .approvedHours(DEFAULT_APPROVED_HOURS)
            .confirmedHours(DEFAULT_CONFIRMED_HOURS)
            .payroll(DEFAULT_PAYROLL)
            .overtimeType(DEFAULT_OVERTIME_TYPE)
            .compensationType(DEFAULT_COMPENSATION_TYPE)
            .status(DEFAULT_STATUS)
            .submittedAt(DEFAULT_SUBMITTED_AT)
            .requestDate(DEFAULT_REQUEST_DATE)
            .requestApproveDate(DEFAULT_REQUEST_APPROVE_DATE)
            .confirmApproveDate(DEFAULT_CONFIRM_APPROVE_DATE)
            .memo(DEFAULT_MEMO)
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
    public static OvertimeRegister createUpdatedEntity() {
        return new OvertimeRegister()
            .requestCode(UPDATED_REQUEST_CODE)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .description(UPDATED_DESCRIPTION)
            .overtimeHours(UPDATED_OVERTIME_HOURS)
            .approvedHours(UPDATED_APPROVED_HOURS)
            .confirmedHours(UPDATED_CONFIRMED_HOURS)
            .payroll(UPDATED_PAYROLL)
            .overtimeType(UPDATED_OVERTIME_TYPE)
            .compensationType(UPDATED_COMPENSATION_TYPE)
            .status(UPDATED_STATUS)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .requestDate(UPDATED_REQUEST_DATE)
            .requestApproveDate(UPDATED_REQUEST_APPROVE_DATE)
            .confirmApproveDate(UPDATED_CONFIRM_APPROVE_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        overtimeRegister = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOvertimeRegister != null) {
            overtimeRegisterRepository.delete(insertedOvertimeRegister);
            insertedOvertimeRegister = null;
        }
    }

    @Test
    @Transactional
    void createOvertimeRegister() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OvertimeRegister
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);
        var returnedOvertimeRegisterDTO = om.readValue(
            restOvertimeRegisterMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overtimeRegisterDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OvertimeRegisterDTO.class
        );

        // Validate the OvertimeRegister in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOvertimeRegister = overtimeRegisterMapper.toEntity(returnedOvertimeRegisterDTO);
        assertOvertimeRegisterUpdatableFieldsEquals(returnedOvertimeRegister, getPersistedOvertimeRegister(returnedOvertimeRegister));

        insertedOvertimeRegister = returnedOvertimeRegister;
    }

    @Test
    @Transactional
    void createOvertimeRegisterWithExistingId() throws Exception {
        // Create the OvertimeRegister with an existing ID
        overtimeRegister.setId(1L);
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOvertimeRegisterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overtimeRegisterDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OvertimeRegister in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRequestCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overtimeRegister.setRequestCode(null);

        // Create the OvertimeRegister, which fails.
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        restOvertimeRegisterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overtimeRegisterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overtimeRegister.setStatus(null);

        // Create the OvertimeRegister, which fails.
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        restOvertimeRegisterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overtimeRegisterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllOvertimeRegisters() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList
        restOvertimeRegisterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(overtimeRegister.getId().intValue())))
            .andExpect(jsonPath("$.[*].requestCode").value(hasItem(DEFAULT_REQUEST_CODE)))
            .andExpect(jsonPath("$.[*].startDateTime").value(hasItem(sameInstant(DEFAULT_START_DATE_TIME))))
            .andExpect(jsonPath("$.[*].endDateTime").value(hasItem(sameInstant(DEFAULT_END_DATE_TIME))))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].overtimeHours").value(hasItem(sameNumber(DEFAULT_OVERTIME_HOURS))))
            .andExpect(jsonPath("$.[*].approvedHours").value(hasItem(sameNumber(DEFAULT_APPROVED_HOURS))))
            .andExpect(jsonPath("$.[*].confirmedHours").value(hasItem(sameNumber(DEFAULT_CONFIRMED_HOURS))))
            .andExpect(jsonPath("$.[*].payroll").value(hasItem(DEFAULT_PAYROLL.toString())))
            .andExpect(jsonPath("$.[*].overtimeType").value(hasItem(DEFAULT_OVERTIME_TYPE.toString())))
            .andExpect(jsonPath("$.[*].compensationType").value(hasItem(DEFAULT_COMPENSATION_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].submittedAt").value(hasItem(sameInstant(DEFAULT_SUBMITTED_AT))))
            .andExpect(jsonPath("$.[*].requestDate").value(hasItem(DEFAULT_REQUEST_DATE.toString())))
            .andExpect(jsonPath("$.[*].requestApproveDate").value(hasItem(DEFAULT_REQUEST_APPROVE_DATE.toString())))
            .andExpect(jsonPath("$.[*].confirmApproveDate").value(hasItem(DEFAULT_CONFIRM_APPROVE_DATE.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOvertimeRegistersWithEagerRelationshipsIsEnabled() throws Exception {
        when(overtimeRegisterServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOvertimeRegisterMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(overtimeRegisterServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOvertimeRegistersWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(overtimeRegisterServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOvertimeRegisterMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(overtimeRegisterRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOvertimeRegister() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get the overtimeRegister
        restOvertimeRegisterMockMvc
            .perform(get(ENTITY_API_URL_ID, overtimeRegister.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(overtimeRegister.getId().intValue()))
            .andExpect(jsonPath("$.requestCode").value(DEFAULT_REQUEST_CODE))
            .andExpect(jsonPath("$.startDateTime").value(sameInstant(DEFAULT_START_DATE_TIME)))
            .andExpect(jsonPath("$.endDateTime").value(sameInstant(DEFAULT_END_DATE_TIME)))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.overtimeHours").value(sameNumber(DEFAULT_OVERTIME_HOURS)))
            .andExpect(jsonPath("$.approvedHours").value(sameNumber(DEFAULT_APPROVED_HOURS)))
            .andExpect(jsonPath("$.confirmedHours").value(sameNumber(DEFAULT_CONFIRMED_HOURS)))
            .andExpect(jsonPath("$.payroll").value(DEFAULT_PAYROLL.toString()))
            .andExpect(jsonPath("$.overtimeType").value(DEFAULT_OVERTIME_TYPE.toString()))
            .andExpect(jsonPath("$.compensationType").value(DEFAULT_COMPENSATION_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.submittedAt").value(sameInstant(DEFAULT_SUBMITTED_AT)))
            .andExpect(jsonPath("$.requestDate").value(DEFAULT_REQUEST_DATE.toString()))
            .andExpect(jsonPath("$.requestApproveDate").value(DEFAULT_REQUEST_APPROVE_DATE.toString()))
            .andExpect(jsonPath("$.confirmApproveDate").value(DEFAULT_CONFIRM_APPROVE_DATE.toString()))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getOvertimeRegistersByIdFiltering() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        Long id = overtimeRegister.getId();

        defaultOvertimeRegisterFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOvertimeRegisterFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOvertimeRegisterFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestCode equals to
        defaultOvertimeRegisterFiltering("requestCode.equals=" + DEFAULT_REQUEST_CODE, "requestCode.equals=" + UPDATED_REQUEST_CODE);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestCode in
        defaultOvertimeRegisterFiltering(
            "requestCode.in=" + DEFAULT_REQUEST_CODE + "," + UPDATED_REQUEST_CODE,
            "requestCode.in=" + UPDATED_REQUEST_CODE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestCode is not null
        defaultOvertimeRegisterFiltering("requestCode.specified=true", "requestCode.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestCode contains
        defaultOvertimeRegisterFiltering("requestCode.contains=" + DEFAULT_REQUEST_CODE, "requestCode.contains=" + UPDATED_REQUEST_CODE);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestCode does not contain
        defaultOvertimeRegisterFiltering(
            "requestCode.doesNotContain=" + UPDATED_REQUEST_CODE,
            "requestCode.doesNotContain=" + DEFAULT_REQUEST_CODE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStartDateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where startDateTime equals to
        defaultOvertimeRegisterFiltering(
            "startDateTime.equals=" + DEFAULT_START_DATE_TIME,
            "startDateTime.equals=" + UPDATED_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStartDateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where startDateTime in
        defaultOvertimeRegisterFiltering(
            "startDateTime.in=" + DEFAULT_START_DATE_TIME + "," + UPDATED_START_DATE_TIME,
            "startDateTime.in=" + UPDATED_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStartDateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where startDateTime is not null
        defaultOvertimeRegisterFiltering("startDateTime.specified=true", "startDateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStartDateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where startDateTime is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "startDateTime.greaterThanOrEqual=" + DEFAULT_START_DATE_TIME,
            "startDateTime.greaterThanOrEqual=" + UPDATED_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStartDateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where startDateTime is less than or equal to
        defaultOvertimeRegisterFiltering(
            "startDateTime.lessThanOrEqual=" + DEFAULT_START_DATE_TIME,
            "startDateTime.lessThanOrEqual=" + SMALLER_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStartDateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where startDateTime is less than
        defaultOvertimeRegisterFiltering(
            "startDateTime.lessThan=" + UPDATED_START_DATE_TIME,
            "startDateTime.lessThan=" + DEFAULT_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStartDateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where startDateTime is greater than
        defaultOvertimeRegisterFiltering(
            "startDateTime.greaterThan=" + SMALLER_START_DATE_TIME,
            "startDateTime.greaterThan=" + DEFAULT_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByEndDateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where endDateTime equals to
        defaultOvertimeRegisterFiltering("endDateTime.equals=" + DEFAULT_END_DATE_TIME, "endDateTime.equals=" + UPDATED_END_DATE_TIME);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByEndDateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where endDateTime in
        defaultOvertimeRegisterFiltering(
            "endDateTime.in=" + DEFAULT_END_DATE_TIME + "," + UPDATED_END_DATE_TIME,
            "endDateTime.in=" + UPDATED_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByEndDateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where endDateTime is not null
        defaultOvertimeRegisterFiltering("endDateTime.specified=true", "endDateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByEndDateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where endDateTime is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "endDateTime.greaterThanOrEqual=" + DEFAULT_END_DATE_TIME,
            "endDateTime.greaterThanOrEqual=" + UPDATED_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByEndDateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where endDateTime is less than or equal to
        defaultOvertimeRegisterFiltering(
            "endDateTime.lessThanOrEqual=" + DEFAULT_END_DATE_TIME,
            "endDateTime.lessThanOrEqual=" + SMALLER_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByEndDateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where endDateTime is less than
        defaultOvertimeRegisterFiltering("endDateTime.lessThan=" + UPDATED_END_DATE_TIME, "endDateTime.lessThan=" + DEFAULT_END_DATE_TIME);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByEndDateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where endDateTime is greater than
        defaultOvertimeRegisterFiltering(
            "endDateTime.greaterThan=" + SMALLER_END_DATE_TIME,
            "endDateTime.greaterThan=" + DEFAULT_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where description equals to
        defaultOvertimeRegisterFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where description in
        defaultOvertimeRegisterFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where description is not null
        defaultOvertimeRegisterFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where description contains
        defaultOvertimeRegisterFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where description does not contain
        defaultOvertimeRegisterFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeHours equals to
        defaultOvertimeRegisterFiltering(
            "overtimeHours.equals=" + DEFAULT_OVERTIME_HOURS,
            "overtimeHours.equals=" + UPDATED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeHours in
        defaultOvertimeRegisterFiltering(
            "overtimeHours.in=" + DEFAULT_OVERTIME_HOURS + "," + UPDATED_OVERTIME_HOURS,
            "overtimeHours.in=" + UPDATED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeHours is not null
        defaultOvertimeRegisterFiltering("overtimeHours.specified=true", "overtimeHours.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeHours is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "overtimeHours.greaterThanOrEqual=" + DEFAULT_OVERTIME_HOURS,
            "overtimeHours.greaterThanOrEqual=" + UPDATED_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeHours is less than or equal to
        defaultOvertimeRegisterFiltering(
            "overtimeHours.lessThanOrEqual=" + DEFAULT_OVERTIME_HOURS,
            "overtimeHours.lessThanOrEqual=" + SMALLER_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeHours is less than
        defaultOvertimeRegisterFiltering(
            "overtimeHours.lessThan=" + UPDATED_OVERTIME_HOURS,
            "overtimeHours.lessThan=" + DEFAULT_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeHours is greater than
        defaultOvertimeRegisterFiltering(
            "overtimeHours.greaterThan=" + SMALLER_OVERTIME_HOURS,
            "overtimeHours.greaterThan=" + DEFAULT_OVERTIME_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByApprovedHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where approvedHours equals to
        defaultOvertimeRegisterFiltering(
            "approvedHours.equals=" + DEFAULT_APPROVED_HOURS,
            "approvedHours.equals=" + UPDATED_APPROVED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByApprovedHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where approvedHours in
        defaultOvertimeRegisterFiltering(
            "approvedHours.in=" + DEFAULT_APPROVED_HOURS + "," + UPDATED_APPROVED_HOURS,
            "approvedHours.in=" + UPDATED_APPROVED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByApprovedHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where approvedHours is not null
        defaultOvertimeRegisterFiltering("approvedHours.specified=true", "approvedHours.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByApprovedHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where approvedHours is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "approvedHours.greaterThanOrEqual=" + DEFAULT_APPROVED_HOURS,
            "approvedHours.greaterThanOrEqual=" + UPDATED_APPROVED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByApprovedHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where approvedHours is less than or equal to
        defaultOvertimeRegisterFiltering(
            "approvedHours.lessThanOrEqual=" + DEFAULT_APPROVED_HOURS,
            "approvedHours.lessThanOrEqual=" + SMALLER_APPROVED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByApprovedHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where approvedHours is less than
        defaultOvertimeRegisterFiltering(
            "approvedHours.lessThan=" + UPDATED_APPROVED_HOURS,
            "approvedHours.lessThan=" + DEFAULT_APPROVED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByApprovedHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where approvedHours is greater than
        defaultOvertimeRegisterFiltering(
            "approvedHours.greaterThan=" + SMALLER_APPROVED_HOURS,
            "approvedHours.greaterThan=" + DEFAULT_APPROVED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmedHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmedHours equals to
        defaultOvertimeRegisterFiltering(
            "confirmedHours.equals=" + DEFAULT_CONFIRMED_HOURS,
            "confirmedHours.equals=" + UPDATED_CONFIRMED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmedHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmedHours in
        defaultOvertimeRegisterFiltering(
            "confirmedHours.in=" + DEFAULT_CONFIRMED_HOURS + "," + UPDATED_CONFIRMED_HOURS,
            "confirmedHours.in=" + UPDATED_CONFIRMED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmedHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmedHours is not null
        defaultOvertimeRegisterFiltering("confirmedHours.specified=true", "confirmedHours.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmedHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmedHours is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "confirmedHours.greaterThanOrEqual=" + DEFAULT_CONFIRMED_HOURS,
            "confirmedHours.greaterThanOrEqual=" + UPDATED_CONFIRMED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmedHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmedHours is less than or equal to
        defaultOvertimeRegisterFiltering(
            "confirmedHours.lessThanOrEqual=" + DEFAULT_CONFIRMED_HOURS,
            "confirmedHours.lessThanOrEqual=" + SMALLER_CONFIRMED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmedHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmedHours is less than
        defaultOvertimeRegisterFiltering(
            "confirmedHours.lessThan=" + UPDATED_CONFIRMED_HOURS,
            "confirmedHours.lessThan=" + DEFAULT_CONFIRMED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmedHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmedHours is greater than
        defaultOvertimeRegisterFiltering(
            "confirmedHours.greaterThan=" + SMALLER_CONFIRMED_HOURS,
            "confirmedHours.greaterThan=" + DEFAULT_CONFIRMED_HOURS
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByPayrollIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where payroll equals to
        defaultOvertimeRegisterFiltering("payroll.equals=" + DEFAULT_PAYROLL, "payroll.equals=" + UPDATED_PAYROLL);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByPayrollIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where payroll in
        defaultOvertimeRegisterFiltering("payroll.in=" + DEFAULT_PAYROLL + "," + UPDATED_PAYROLL, "payroll.in=" + UPDATED_PAYROLL);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByPayrollIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where payroll is not null
        defaultOvertimeRegisterFiltering("payroll.specified=true", "payroll.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeType equals to
        defaultOvertimeRegisterFiltering("overtimeType.equals=" + DEFAULT_OVERTIME_TYPE, "overtimeType.equals=" + UPDATED_OVERTIME_TYPE);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeType in
        defaultOvertimeRegisterFiltering(
            "overtimeType.in=" + DEFAULT_OVERTIME_TYPE + "," + UPDATED_OVERTIME_TYPE,
            "overtimeType.in=" + UPDATED_OVERTIME_TYPE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByOvertimeTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where overtimeType is not null
        defaultOvertimeRegisterFiltering("overtimeType.specified=true", "overtimeType.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCompensationTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where compensationType equals to
        defaultOvertimeRegisterFiltering(
            "compensationType.equals=" + DEFAULT_COMPENSATION_TYPE,
            "compensationType.equals=" + UPDATED_COMPENSATION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCompensationTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where compensationType in
        defaultOvertimeRegisterFiltering(
            "compensationType.in=" + DEFAULT_COMPENSATION_TYPE + "," + UPDATED_COMPENSATION_TYPE,
            "compensationType.in=" + UPDATED_COMPENSATION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCompensationTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where compensationType is not null
        defaultOvertimeRegisterFiltering("compensationType.specified=true", "compensationType.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where status equals to
        defaultOvertimeRegisterFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where status in
        defaultOvertimeRegisterFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where status is not null
        defaultOvertimeRegisterFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersBySubmittedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where submittedAt equals to
        defaultOvertimeRegisterFiltering("submittedAt.equals=" + DEFAULT_SUBMITTED_AT, "submittedAt.equals=" + UPDATED_SUBMITTED_AT);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersBySubmittedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where submittedAt in
        defaultOvertimeRegisterFiltering(
            "submittedAt.in=" + DEFAULT_SUBMITTED_AT + "," + UPDATED_SUBMITTED_AT,
            "submittedAt.in=" + UPDATED_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersBySubmittedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where submittedAt is not null
        defaultOvertimeRegisterFiltering("submittedAt.specified=true", "submittedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersBySubmittedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where submittedAt is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "submittedAt.greaterThanOrEqual=" + DEFAULT_SUBMITTED_AT,
            "submittedAt.greaterThanOrEqual=" + UPDATED_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersBySubmittedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where submittedAt is less than or equal to
        defaultOvertimeRegisterFiltering(
            "submittedAt.lessThanOrEqual=" + DEFAULT_SUBMITTED_AT,
            "submittedAt.lessThanOrEqual=" + SMALLER_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersBySubmittedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where submittedAt is less than
        defaultOvertimeRegisterFiltering("submittedAt.lessThan=" + UPDATED_SUBMITTED_AT, "submittedAt.lessThan=" + DEFAULT_SUBMITTED_AT);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersBySubmittedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where submittedAt is greater than
        defaultOvertimeRegisterFiltering(
            "submittedAt.greaterThan=" + SMALLER_SUBMITTED_AT,
            "submittedAt.greaterThan=" + DEFAULT_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestDate equals to
        defaultOvertimeRegisterFiltering("requestDate.equals=" + DEFAULT_REQUEST_DATE, "requestDate.equals=" + UPDATED_REQUEST_DATE);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestDate in
        defaultOvertimeRegisterFiltering(
            "requestDate.in=" + DEFAULT_REQUEST_DATE + "," + UPDATED_REQUEST_DATE,
            "requestDate.in=" + UPDATED_REQUEST_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestDate is not null
        defaultOvertimeRegisterFiltering("requestDate.specified=true", "requestDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestDate is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "requestDate.greaterThanOrEqual=" + DEFAULT_REQUEST_DATE,
            "requestDate.greaterThanOrEqual=" + UPDATED_REQUEST_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestDate is less than or equal to
        defaultOvertimeRegisterFiltering(
            "requestDate.lessThanOrEqual=" + DEFAULT_REQUEST_DATE,
            "requestDate.lessThanOrEqual=" + SMALLER_REQUEST_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestDate is less than
        defaultOvertimeRegisterFiltering("requestDate.lessThan=" + UPDATED_REQUEST_DATE, "requestDate.lessThan=" + DEFAULT_REQUEST_DATE);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestDate is greater than
        defaultOvertimeRegisterFiltering(
            "requestDate.greaterThan=" + SMALLER_REQUEST_DATE,
            "requestDate.greaterThan=" + DEFAULT_REQUEST_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestApproveDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestApproveDate equals to
        defaultOvertimeRegisterFiltering(
            "requestApproveDate.equals=" + DEFAULT_REQUEST_APPROVE_DATE,
            "requestApproveDate.equals=" + UPDATED_REQUEST_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestApproveDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestApproveDate in
        defaultOvertimeRegisterFiltering(
            "requestApproveDate.in=" + DEFAULT_REQUEST_APPROVE_DATE + "," + UPDATED_REQUEST_APPROVE_DATE,
            "requestApproveDate.in=" + UPDATED_REQUEST_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestApproveDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestApproveDate is not null
        defaultOvertimeRegisterFiltering("requestApproveDate.specified=true", "requestApproveDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestApproveDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestApproveDate is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "requestApproveDate.greaterThanOrEqual=" + DEFAULT_REQUEST_APPROVE_DATE,
            "requestApproveDate.greaterThanOrEqual=" + UPDATED_REQUEST_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestApproveDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestApproveDate is less than or equal to
        defaultOvertimeRegisterFiltering(
            "requestApproveDate.lessThanOrEqual=" + DEFAULT_REQUEST_APPROVE_DATE,
            "requestApproveDate.lessThanOrEqual=" + SMALLER_REQUEST_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestApproveDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestApproveDate is less than
        defaultOvertimeRegisterFiltering(
            "requestApproveDate.lessThan=" + UPDATED_REQUEST_APPROVE_DATE,
            "requestApproveDate.lessThan=" + DEFAULT_REQUEST_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequestApproveDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where requestApproveDate is greater than
        defaultOvertimeRegisterFiltering(
            "requestApproveDate.greaterThan=" + SMALLER_REQUEST_APPROVE_DATE,
            "requestApproveDate.greaterThan=" + DEFAULT_REQUEST_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmApproveDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmApproveDate equals to
        defaultOvertimeRegisterFiltering(
            "confirmApproveDate.equals=" + DEFAULT_CONFIRM_APPROVE_DATE,
            "confirmApproveDate.equals=" + UPDATED_CONFIRM_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmApproveDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmApproveDate in
        defaultOvertimeRegisterFiltering(
            "confirmApproveDate.in=" + DEFAULT_CONFIRM_APPROVE_DATE + "," + UPDATED_CONFIRM_APPROVE_DATE,
            "confirmApproveDate.in=" + UPDATED_CONFIRM_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmApproveDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmApproveDate is not null
        defaultOvertimeRegisterFiltering("confirmApproveDate.specified=true", "confirmApproveDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmApproveDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmApproveDate is greater than or equal to
        defaultOvertimeRegisterFiltering(
            "confirmApproveDate.greaterThanOrEqual=" + DEFAULT_CONFIRM_APPROVE_DATE,
            "confirmApproveDate.greaterThanOrEqual=" + UPDATED_CONFIRM_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmApproveDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmApproveDate is less than or equal to
        defaultOvertimeRegisterFiltering(
            "confirmApproveDate.lessThanOrEqual=" + DEFAULT_CONFIRM_APPROVE_DATE,
            "confirmApproveDate.lessThanOrEqual=" + SMALLER_CONFIRM_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmApproveDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmApproveDate is less than
        defaultOvertimeRegisterFiltering(
            "confirmApproveDate.lessThan=" + UPDATED_CONFIRM_APPROVE_DATE,
            "confirmApproveDate.lessThan=" + DEFAULT_CONFIRM_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmApproveDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where confirmApproveDate is greater than
        defaultOvertimeRegisterFiltering(
            "confirmApproveDate.greaterThan=" + SMALLER_CONFIRM_APPROVE_DATE,
            "confirmApproveDate.greaterThan=" + DEFAULT_CONFIRM_APPROVE_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where memo equals to
        defaultOvertimeRegisterFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where memo in
        defaultOvertimeRegisterFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where memo is not null
        defaultOvertimeRegisterFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where memo contains
        defaultOvertimeRegisterFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where memo does not contain
        defaultOvertimeRegisterFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where createdBy equals to
        defaultOvertimeRegisterFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where createdBy in
        defaultOvertimeRegisterFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where createdBy is not null
        defaultOvertimeRegisterFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where createdBy contains
        defaultOvertimeRegisterFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where createdBy does not contain
        defaultOvertimeRegisterFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where createdDate equals to
        defaultOvertimeRegisterFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where createdDate in
        defaultOvertimeRegisterFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where createdDate is not null
        defaultOvertimeRegisterFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where lastModifiedBy equals to
        defaultOvertimeRegisterFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where lastModifiedBy in
        defaultOvertimeRegisterFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where lastModifiedBy is not null
        defaultOvertimeRegisterFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where lastModifiedBy contains
        defaultOvertimeRegisterFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where lastModifiedBy does not contain
        defaultOvertimeRegisterFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where lastModifiedDate equals to
        defaultOvertimeRegisterFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where lastModifiedDate in
        defaultOvertimeRegisterFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        // Get all the overtimeRegisterList where lastModifiedDate is not null
        defaultOvertimeRegisterFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByRequesterIsEqualToSomething() throws Exception {
        OrganizationMember requester;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            overtimeRegisterRepository.saveAndFlush(overtimeRegister);
            requester = OrganizationMemberResourceIT.createEntity();
        } else {
            requester = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(requester);
        em.flush();
        overtimeRegister.setRequester(requester);
        overtimeRegisterRepository.saveAndFlush(overtimeRegister);
        Long requesterId = requester.getId();
        // Get all the overtimeRegisterList where requester equals to requesterId
        defaultOvertimeRegisterShouldBeFound("requesterId.equals=" + requesterId);

        // Get all the overtimeRegisterList where requester equals to (requesterId + 1)
        defaultOvertimeRegisterShouldNotBeFound("requesterId.equals=" + (requesterId + 1));
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByApprovedByIsEqualToSomething() throws Exception {
        OrganizationMember approvedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            overtimeRegisterRepository.saveAndFlush(overtimeRegister);
            approvedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            approvedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approvedBy);
        em.flush();
        overtimeRegister.setApprovedBy(approvedBy);
        overtimeRegisterRepository.saveAndFlush(overtimeRegister);
        Long approvedById = approvedBy.getId();
        // Get all the overtimeRegisterList where approvedBy equals to approvedById
        defaultOvertimeRegisterShouldBeFound("approvedById.equals=" + approvedById);

        // Get all the overtimeRegisterList where approvedBy equals to (approvedById + 1)
        defaultOvertimeRegisterShouldNotBeFound("approvedById.equals=" + (approvedById + 1));
    }

    @Test
    @Transactional
    void getAllOvertimeRegistersByConfirmedByIsEqualToSomething() throws Exception {
        OrganizationMember confirmedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            overtimeRegisterRepository.saveAndFlush(overtimeRegister);
            confirmedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            confirmedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(confirmedBy);
        em.flush();
        overtimeRegister.setConfirmedBy(confirmedBy);
        overtimeRegisterRepository.saveAndFlush(overtimeRegister);
        Long confirmedById = confirmedBy.getId();
        // Get all the overtimeRegisterList where confirmedBy equals to confirmedById
        defaultOvertimeRegisterShouldBeFound("confirmedById.equals=" + confirmedById);

        // Get all the overtimeRegisterList where confirmedBy equals to (confirmedById + 1)
        defaultOvertimeRegisterShouldNotBeFound("confirmedById.equals=" + (confirmedById + 1));
    }

    private void defaultOvertimeRegisterFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOvertimeRegisterShouldBeFound(shouldBeFound);
        defaultOvertimeRegisterShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOvertimeRegisterShouldBeFound(String filter) throws Exception {
        restOvertimeRegisterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(overtimeRegister.getId().intValue())))
            .andExpect(jsonPath("$.[*].requestCode").value(hasItem(DEFAULT_REQUEST_CODE)))
            .andExpect(jsonPath("$.[*].startDateTime").value(hasItem(sameInstant(DEFAULT_START_DATE_TIME))))
            .andExpect(jsonPath("$.[*].endDateTime").value(hasItem(sameInstant(DEFAULT_END_DATE_TIME))))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].overtimeHours").value(hasItem(sameNumber(DEFAULT_OVERTIME_HOURS))))
            .andExpect(jsonPath("$.[*].approvedHours").value(hasItem(sameNumber(DEFAULT_APPROVED_HOURS))))
            .andExpect(jsonPath("$.[*].confirmedHours").value(hasItem(sameNumber(DEFAULT_CONFIRMED_HOURS))))
            .andExpect(jsonPath("$.[*].payroll").value(hasItem(DEFAULT_PAYROLL.toString())))
            .andExpect(jsonPath("$.[*].overtimeType").value(hasItem(DEFAULT_OVERTIME_TYPE.toString())))
            .andExpect(jsonPath("$.[*].compensationType").value(hasItem(DEFAULT_COMPENSATION_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].submittedAt").value(hasItem(sameInstant(DEFAULT_SUBMITTED_AT))))
            .andExpect(jsonPath("$.[*].requestDate").value(hasItem(DEFAULT_REQUEST_DATE.toString())))
            .andExpect(jsonPath("$.[*].requestApproveDate").value(hasItem(DEFAULT_REQUEST_APPROVE_DATE.toString())))
            .andExpect(jsonPath("$.[*].confirmApproveDate").value(hasItem(DEFAULT_CONFIRM_APPROVE_DATE.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restOvertimeRegisterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOvertimeRegisterShouldNotBeFound(String filter) throws Exception {
        restOvertimeRegisterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOvertimeRegisterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOvertimeRegister() throws Exception {
        // Get the overtimeRegister
        restOvertimeRegisterMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOvertimeRegister() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overtimeRegister
        OvertimeRegister updatedOvertimeRegister = overtimeRegisterRepository.findById(overtimeRegister.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOvertimeRegister are not directly saved in db
        em.detach(updatedOvertimeRegister);
        updatedOvertimeRegister
            .requestCode(UPDATED_REQUEST_CODE)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .description(UPDATED_DESCRIPTION)
            .overtimeHours(UPDATED_OVERTIME_HOURS)
            .approvedHours(UPDATED_APPROVED_HOURS)
            .confirmedHours(UPDATED_CONFIRMED_HOURS)
            .payroll(UPDATED_PAYROLL)
            .overtimeType(UPDATED_OVERTIME_TYPE)
            .compensationType(UPDATED_COMPENSATION_TYPE)
            .status(UPDATED_STATUS)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .requestDate(UPDATED_REQUEST_DATE)
            .requestApproveDate(UPDATED_REQUEST_APPROVE_DATE)
            .confirmApproveDate(UPDATED_CONFIRM_APPROVE_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(updatedOvertimeRegister);

        restOvertimeRegisterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, overtimeRegisterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(overtimeRegisterDTO))
            )
            .andExpect(status().isOk());

        // Validate the OvertimeRegister in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOvertimeRegisterToMatchAllProperties(updatedOvertimeRegister);
    }

    @Test
    @Transactional
    void putNonExistingOvertimeRegister() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overtimeRegister.setId(longCount.incrementAndGet());

        // Create the OvertimeRegister
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOvertimeRegisterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, overtimeRegisterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(overtimeRegisterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OvertimeRegister in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOvertimeRegister() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overtimeRegister.setId(longCount.incrementAndGet());

        // Create the OvertimeRegister
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOvertimeRegisterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(overtimeRegisterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OvertimeRegister in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOvertimeRegister() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overtimeRegister.setId(longCount.incrementAndGet());

        // Create the OvertimeRegister
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOvertimeRegisterMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overtimeRegisterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OvertimeRegister in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOvertimeRegisterWithPatch() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overtimeRegister using partial update
        OvertimeRegister partialUpdatedOvertimeRegister = new OvertimeRegister();
        partialUpdatedOvertimeRegister.setId(overtimeRegister.getId());

        partialUpdatedOvertimeRegister
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .description(UPDATED_DESCRIPTION)
            .overtimeHours(UPDATED_OVERTIME_HOURS)
            .confirmedHours(UPDATED_CONFIRMED_HOURS)
            .payroll(UPDATED_PAYROLL)
            .overtimeType(UPDATED_OVERTIME_TYPE)
            .compensationType(UPDATED_COMPENSATION_TYPE)
            .status(UPDATED_STATUS)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .memo(UPDATED_MEMO)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOvertimeRegisterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOvertimeRegister.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOvertimeRegister))
            )
            .andExpect(status().isOk());

        // Validate the OvertimeRegister in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOvertimeRegisterUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOvertimeRegister, overtimeRegister),
            getPersistedOvertimeRegister(overtimeRegister)
        );
    }

    @Test
    @Transactional
    void fullUpdateOvertimeRegisterWithPatch() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overtimeRegister using partial update
        OvertimeRegister partialUpdatedOvertimeRegister = new OvertimeRegister();
        partialUpdatedOvertimeRegister.setId(overtimeRegister.getId());

        partialUpdatedOvertimeRegister
            .requestCode(UPDATED_REQUEST_CODE)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .description(UPDATED_DESCRIPTION)
            .overtimeHours(UPDATED_OVERTIME_HOURS)
            .approvedHours(UPDATED_APPROVED_HOURS)
            .confirmedHours(UPDATED_CONFIRMED_HOURS)
            .payroll(UPDATED_PAYROLL)
            .overtimeType(UPDATED_OVERTIME_TYPE)
            .compensationType(UPDATED_COMPENSATION_TYPE)
            .status(UPDATED_STATUS)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .requestDate(UPDATED_REQUEST_DATE)
            .requestApproveDate(UPDATED_REQUEST_APPROVE_DATE)
            .confirmApproveDate(UPDATED_CONFIRM_APPROVE_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOvertimeRegisterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOvertimeRegister.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOvertimeRegister))
            )
            .andExpect(status().isOk());

        // Validate the OvertimeRegister in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOvertimeRegisterUpdatableFieldsEquals(
            partialUpdatedOvertimeRegister,
            getPersistedOvertimeRegister(partialUpdatedOvertimeRegister)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOvertimeRegister() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overtimeRegister.setId(longCount.incrementAndGet());

        // Create the OvertimeRegister
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOvertimeRegisterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, overtimeRegisterDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(overtimeRegisterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OvertimeRegister in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOvertimeRegister() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overtimeRegister.setId(longCount.incrementAndGet());

        // Create the OvertimeRegister
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOvertimeRegisterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(overtimeRegisterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OvertimeRegister in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOvertimeRegister() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overtimeRegister.setId(longCount.incrementAndGet());

        // Create the OvertimeRegister
        OvertimeRegisterDTO overtimeRegisterDTO = overtimeRegisterMapper.toDto(overtimeRegister);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOvertimeRegisterMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(overtimeRegisterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OvertimeRegister in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOvertimeRegister() throws Exception {
        // Initialize the database
        insertedOvertimeRegister = overtimeRegisterRepository.saveAndFlush(overtimeRegister);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the overtimeRegister
        restOvertimeRegisterMockMvc
            .perform(delete(ENTITY_API_URL_ID, overtimeRegister.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return overtimeRegisterRepository.count();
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

    protected OvertimeRegister getPersistedOvertimeRegister(OvertimeRegister overtimeRegister) {
        return overtimeRegisterRepository.findById(overtimeRegister.getId()).orElseThrow();
    }

    protected void assertPersistedOvertimeRegisterToMatchAllProperties(OvertimeRegister expectedOvertimeRegister) {
        assertOvertimeRegisterAllPropertiesEquals(expectedOvertimeRegister, getPersistedOvertimeRegister(expectedOvertimeRegister));
    }

    protected void assertPersistedOvertimeRegisterToMatchUpdatableProperties(OvertimeRegister expectedOvertimeRegister) {
        assertOvertimeRegisterAllUpdatablePropertiesEquals(
            expectedOvertimeRegister,
            getPersistedOvertimeRegister(expectedOvertimeRegister)
        );
    }
}
