package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LeaveRequestAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LeaveRequest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.LeaveRequestStatus;
import com.ocmms.cmms.domain.enumeration.LeaveType;
import com.ocmms.cmms.repository.LeaveRequestRepository;
import com.ocmms.cmms.service.LeaveRequestService;
import com.ocmms.cmms.service.dto.LeaveRequestDTO;
import com.ocmms.cmms.service.mapper.LeaveRequestMapper;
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
 * Integration tests for the {@link LeaveRequestResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class LeaveRequestResourceIT {

    private static final String DEFAULT_REQUEST_CODE = "AAAAAAAAAA";
    private static final String UPDATED_REQUEST_CODE = "BBBBBBBBBB";

    private static final LeaveType DEFAULT_LEAVE_TYPE = LeaveType.ANNUALLEAVE;
    private static final LeaveType UPDATED_LEAVE_TYPE = LeaveType.LEAVEINLIEU;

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

    private static final ZonedDateTime DEFAULT_APPROVE_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_APPROVE_DATE_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_APPROVE_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final LocalDate DEFAULT_REQUEST_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_REQUEST_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_REQUEST_DATE = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_DURATION_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_DURATION_HOURS = new BigDecimal(2);
    private static final BigDecimal SMALLER_DURATION_HOURS = new BigDecimal(1 - 1);

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_ATTACHMENTS = "AAAAAAAAAA";
    private static final String UPDATED_ATTACHMENTS = "BBBBBBBBBB";

    private static final LeaveRequestStatus DEFAULT_STATUS = LeaveRequestStatus.DRAFT;
    private static final LeaveRequestStatus UPDATED_STATUS = LeaveRequestStatus.SUBMITTED;

    private static final ZonedDateTime DEFAULT_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_DECISION_COMMENT = "AAAAAAAAAA";
    private static final String UPDATED_DECISION_COMMENT = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/leave-requests";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LeaveRequestRepository leaveRequestRepository;

    @Mock
    private LeaveRequestRepository leaveRequestRepositoryMock;

    @Autowired
    private LeaveRequestMapper leaveRequestMapper;

    @Mock
    private LeaveRequestService leaveRequestServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLeaveRequestMockMvc;

    private LeaveRequest leaveRequest;

    private LeaveRequest insertedLeaveRequest;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LeaveRequest createEntity() {
        return new LeaveRequest()
            .requestCode(DEFAULT_REQUEST_CODE)
            .leaveType(DEFAULT_LEAVE_TYPE)
            .startDateTime(DEFAULT_START_DATE_TIME)
            .endDateTime(DEFAULT_END_DATE_TIME)
            .approveDateTime(DEFAULT_APPROVE_DATE_TIME)
            .requestDate(DEFAULT_REQUEST_DATE)
            .durationHours(DEFAULT_DURATION_HOURS)
            .description(DEFAULT_DESCRIPTION)
            .attachments(DEFAULT_ATTACHMENTS)
            .status(DEFAULT_STATUS)
            .submittedAt(DEFAULT_SUBMITTED_AT)
            .decisionComment(DEFAULT_DECISION_COMMENT)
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
    public static LeaveRequest createUpdatedEntity() {
        return new LeaveRequest()
            .requestCode(UPDATED_REQUEST_CODE)
            .leaveType(UPDATED_LEAVE_TYPE)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .approveDateTime(UPDATED_APPROVE_DATE_TIME)
            .requestDate(UPDATED_REQUEST_DATE)
            .durationHours(UPDATED_DURATION_HOURS)
            .description(UPDATED_DESCRIPTION)
            .attachments(UPDATED_ATTACHMENTS)
            .status(UPDATED_STATUS)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .decisionComment(UPDATED_DECISION_COMMENT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        leaveRequest = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedLeaveRequest != null) {
            leaveRequestRepository.delete(insertedLeaveRequest);
            insertedLeaveRequest = null;
        }
    }

    @Test
    @Transactional
    void createLeaveRequest() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LeaveRequest
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);
        var returnedLeaveRequestDTO = om.readValue(
            restLeaveRequestMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(leaveRequestDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LeaveRequestDTO.class
        );

        // Validate the LeaveRequest in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLeaveRequest = leaveRequestMapper.toEntity(returnedLeaveRequestDTO);
        assertLeaveRequestUpdatableFieldsEquals(returnedLeaveRequest, getPersistedLeaveRequest(returnedLeaveRequest));

        insertedLeaveRequest = returnedLeaveRequest;
    }

    @Test
    @Transactional
    void createLeaveRequestWithExistingId() throws Exception {
        // Create the LeaveRequest with an existing ID
        leaveRequest.setId(1L);
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLeaveRequestMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(leaveRequestDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LeaveRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRequestCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        leaveRequest.setRequestCode(null);

        // Create the LeaveRequest, which fails.
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        restLeaveRequestMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(leaveRequestDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        leaveRequest.setStatus(null);

        // Create the LeaveRequest, which fails.
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        restLeaveRequestMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(leaveRequestDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllLeaveRequests() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList
        restLeaveRequestMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(leaveRequest.getId().intValue())))
            .andExpect(jsonPath("$.[*].requestCode").value(hasItem(DEFAULT_REQUEST_CODE)))
            .andExpect(jsonPath("$.[*].leaveType").value(hasItem(DEFAULT_LEAVE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].startDateTime").value(hasItem(sameInstant(DEFAULT_START_DATE_TIME))))
            .andExpect(jsonPath("$.[*].endDateTime").value(hasItem(sameInstant(DEFAULT_END_DATE_TIME))))
            .andExpect(jsonPath("$.[*].approveDateTime").value(hasItem(sameInstant(DEFAULT_APPROVE_DATE_TIME))))
            .andExpect(jsonPath("$.[*].requestDate").value(hasItem(DEFAULT_REQUEST_DATE.toString())))
            .andExpect(jsonPath("$.[*].durationHours").value(hasItem(sameNumber(DEFAULT_DURATION_HOURS))))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].attachments").value(hasItem(DEFAULT_ATTACHMENTS)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].submittedAt").value(hasItem(sameInstant(DEFAULT_SUBMITTED_AT))))
            .andExpect(jsonPath("$.[*].decisionComment").value(hasItem(DEFAULT_DECISION_COMMENT)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLeaveRequestsWithEagerRelationshipsIsEnabled() throws Exception {
        when(leaveRequestServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLeaveRequestMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(leaveRequestServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLeaveRequestsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(leaveRequestServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLeaveRequestMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(leaveRequestRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getLeaveRequest() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get the leaveRequest
        restLeaveRequestMockMvc
            .perform(get(ENTITY_API_URL_ID, leaveRequest.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(leaveRequest.getId().intValue()))
            .andExpect(jsonPath("$.requestCode").value(DEFAULT_REQUEST_CODE))
            .andExpect(jsonPath("$.leaveType").value(DEFAULT_LEAVE_TYPE.toString()))
            .andExpect(jsonPath("$.startDateTime").value(sameInstant(DEFAULT_START_DATE_TIME)))
            .andExpect(jsonPath("$.endDateTime").value(sameInstant(DEFAULT_END_DATE_TIME)))
            .andExpect(jsonPath("$.approveDateTime").value(sameInstant(DEFAULT_APPROVE_DATE_TIME)))
            .andExpect(jsonPath("$.requestDate").value(DEFAULT_REQUEST_DATE.toString()))
            .andExpect(jsonPath("$.durationHours").value(sameNumber(DEFAULT_DURATION_HOURS)))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.attachments").value(DEFAULT_ATTACHMENTS))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.submittedAt").value(sameInstant(DEFAULT_SUBMITTED_AT)))
            .andExpect(jsonPath("$.decisionComment").value(DEFAULT_DECISION_COMMENT))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getLeaveRequestsByIdFiltering() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        Long id = leaveRequest.getId();

        defaultLeaveRequestFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultLeaveRequestFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultLeaveRequestFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestCode equals to
        defaultLeaveRequestFiltering("requestCode.equals=" + DEFAULT_REQUEST_CODE, "requestCode.equals=" + UPDATED_REQUEST_CODE);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestCode in
        defaultLeaveRequestFiltering(
            "requestCode.in=" + DEFAULT_REQUEST_CODE + "," + UPDATED_REQUEST_CODE,
            "requestCode.in=" + UPDATED_REQUEST_CODE
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestCode is not null
        defaultLeaveRequestFiltering("requestCode.specified=true", "requestCode.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestCode contains
        defaultLeaveRequestFiltering("requestCode.contains=" + DEFAULT_REQUEST_CODE, "requestCode.contains=" + UPDATED_REQUEST_CODE);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestCode does not contain
        defaultLeaveRequestFiltering(
            "requestCode.doesNotContain=" + UPDATED_REQUEST_CODE,
            "requestCode.doesNotContain=" + DEFAULT_REQUEST_CODE
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLeaveTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where leaveType equals to
        defaultLeaveRequestFiltering("leaveType.equals=" + DEFAULT_LEAVE_TYPE, "leaveType.equals=" + UPDATED_LEAVE_TYPE);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLeaveTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where leaveType in
        defaultLeaveRequestFiltering("leaveType.in=" + DEFAULT_LEAVE_TYPE + "," + UPDATED_LEAVE_TYPE, "leaveType.in=" + UPDATED_LEAVE_TYPE);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLeaveTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where leaveType is not null
        defaultLeaveRequestFiltering("leaveType.specified=true", "leaveType.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStartDateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where startDateTime equals to
        defaultLeaveRequestFiltering("startDateTime.equals=" + DEFAULT_START_DATE_TIME, "startDateTime.equals=" + UPDATED_START_DATE_TIME);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStartDateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where startDateTime in
        defaultLeaveRequestFiltering(
            "startDateTime.in=" + DEFAULT_START_DATE_TIME + "," + UPDATED_START_DATE_TIME,
            "startDateTime.in=" + UPDATED_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStartDateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where startDateTime is not null
        defaultLeaveRequestFiltering("startDateTime.specified=true", "startDateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStartDateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where startDateTime is greater than or equal to
        defaultLeaveRequestFiltering(
            "startDateTime.greaterThanOrEqual=" + DEFAULT_START_DATE_TIME,
            "startDateTime.greaterThanOrEqual=" + UPDATED_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStartDateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where startDateTime is less than or equal to
        defaultLeaveRequestFiltering(
            "startDateTime.lessThanOrEqual=" + DEFAULT_START_DATE_TIME,
            "startDateTime.lessThanOrEqual=" + SMALLER_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStartDateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where startDateTime is less than
        defaultLeaveRequestFiltering(
            "startDateTime.lessThan=" + UPDATED_START_DATE_TIME,
            "startDateTime.lessThan=" + DEFAULT_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStartDateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where startDateTime is greater than
        defaultLeaveRequestFiltering(
            "startDateTime.greaterThan=" + SMALLER_START_DATE_TIME,
            "startDateTime.greaterThan=" + DEFAULT_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByEndDateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where endDateTime equals to
        defaultLeaveRequestFiltering("endDateTime.equals=" + DEFAULT_END_DATE_TIME, "endDateTime.equals=" + UPDATED_END_DATE_TIME);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByEndDateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where endDateTime in
        defaultLeaveRequestFiltering(
            "endDateTime.in=" + DEFAULT_END_DATE_TIME + "," + UPDATED_END_DATE_TIME,
            "endDateTime.in=" + UPDATED_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByEndDateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where endDateTime is not null
        defaultLeaveRequestFiltering("endDateTime.specified=true", "endDateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByEndDateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where endDateTime is greater than or equal to
        defaultLeaveRequestFiltering(
            "endDateTime.greaterThanOrEqual=" + DEFAULT_END_DATE_TIME,
            "endDateTime.greaterThanOrEqual=" + UPDATED_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByEndDateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where endDateTime is less than or equal to
        defaultLeaveRequestFiltering(
            "endDateTime.lessThanOrEqual=" + DEFAULT_END_DATE_TIME,
            "endDateTime.lessThanOrEqual=" + SMALLER_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByEndDateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where endDateTime is less than
        defaultLeaveRequestFiltering("endDateTime.lessThan=" + UPDATED_END_DATE_TIME, "endDateTime.lessThan=" + DEFAULT_END_DATE_TIME);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByEndDateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where endDateTime is greater than
        defaultLeaveRequestFiltering(
            "endDateTime.greaterThan=" + SMALLER_END_DATE_TIME,
            "endDateTime.greaterThan=" + DEFAULT_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByApproveDateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where approveDateTime equals to
        defaultLeaveRequestFiltering(
            "approveDateTime.equals=" + DEFAULT_APPROVE_DATE_TIME,
            "approveDateTime.equals=" + UPDATED_APPROVE_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByApproveDateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where approveDateTime in
        defaultLeaveRequestFiltering(
            "approveDateTime.in=" + DEFAULT_APPROVE_DATE_TIME + "," + UPDATED_APPROVE_DATE_TIME,
            "approveDateTime.in=" + UPDATED_APPROVE_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByApproveDateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where approveDateTime is not null
        defaultLeaveRequestFiltering("approveDateTime.specified=true", "approveDateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByApproveDateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where approveDateTime is greater than or equal to
        defaultLeaveRequestFiltering(
            "approveDateTime.greaterThanOrEqual=" + DEFAULT_APPROVE_DATE_TIME,
            "approveDateTime.greaterThanOrEqual=" + UPDATED_APPROVE_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByApproveDateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where approveDateTime is less than or equal to
        defaultLeaveRequestFiltering(
            "approveDateTime.lessThanOrEqual=" + DEFAULT_APPROVE_DATE_TIME,
            "approveDateTime.lessThanOrEqual=" + SMALLER_APPROVE_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByApproveDateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where approveDateTime is less than
        defaultLeaveRequestFiltering(
            "approveDateTime.lessThan=" + UPDATED_APPROVE_DATE_TIME,
            "approveDateTime.lessThan=" + DEFAULT_APPROVE_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByApproveDateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where approveDateTime is greater than
        defaultLeaveRequestFiltering(
            "approveDateTime.greaterThan=" + SMALLER_APPROVE_DATE_TIME,
            "approveDateTime.greaterThan=" + DEFAULT_APPROVE_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestDate equals to
        defaultLeaveRequestFiltering("requestDate.equals=" + DEFAULT_REQUEST_DATE, "requestDate.equals=" + UPDATED_REQUEST_DATE);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestDate in
        defaultLeaveRequestFiltering(
            "requestDate.in=" + DEFAULT_REQUEST_DATE + "," + UPDATED_REQUEST_DATE,
            "requestDate.in=" + UPDATED_REQUEST_DATE
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestDate is not null
        defaultLeaveRequestFiltering("requestDate.specified=true", "requestDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestDate is greater than or equal to
        defaultLeaveRequestFiltering(
            "requestDate.greaterThanOrEqual=" + DEFAULT_REQUEST_DATE,
            "requestDate.greaterThanOrEqual=" + UPDATED_REQUEST_DATE
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestDate is less than or equal to
        defaultLeaveRequestFiltering(
            "requestDate.lessThanOrEqual=" + DEFAULT_REQUEST_DATE,
            "requestDate.lessThanOrEqual=" + SMALLER_REQUEST_DATE
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestDate is less than
        defaultLeaveRequestFiltering("requestDate.lessThan=" + UPDATED_REQUEST_DATE, "requestDate.lessThan=" + DEFAULT_REQUEST_DATE);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where requestDate is greater than
        defaultLeaveRequestFiltering("requestDate.greaterThan=" + SMALLER_REQUEST_DATE, "requestDate.greaterThan=" + DEFAULT_REQUEST_DATE);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDurationHoursIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where durationHours equals to
        defaultLeaveRequestFiltering("durationHours.equals=" + DEFAULT_DURATION_HOURS, "durationHours.equals=" + UPDATED_DURATION_HOURS);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDurationHoursIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where durationHours in
        defaultLeaveRequestFiltering(
            "durationHours.in=" + DEFAULT_DURATION_HOURS + "," + UPDATED_DURATION_HOURS,
            "durationHours.in=" + UPDATED_DURATION_HOURS
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDurationHoursIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where durationHours is not null
        defaultLeaveRequestFiltering("durationHours.specified=true", "durationHours.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDurationHoursIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where durationHours is greater than or equal to
        defaultLeaveRequestFiltering(
            "durationHours.greaterThanOrEqual=" + DEFAULT_DURATION_HOURS,
            "durationHours.greaterThanOrEqual=" + UPDATED_DURATION_HOURS
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDurationHoursIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where durationHours is less than or equal to
        defaultLeaveRequestFiltering(
            "durationHours.lessThanOrEqual=" + DEFAULT_DURATION_HOURS,
            "durationHours.lessThanOrEqual=" + SMALLER_DURATION_HOURS
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDurationHoursIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where durationHours is less than
        defaultLeaveRequestFiltering(
            "durationHours.lessThan=" + UPDATED_DURATION_HOURS,
            "durationHours.lessThan=" + DEFAULT_DURATION_HOURS
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDurationHoursIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where durationHours is greater than
        defaultLeaveRequestFiltering(
            "durationHours.greaterThan=" + SMALLER_DURATION_HOURS,
            "durationHours.greaterThan=" + DEFAULT_DURATION_HOURS
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where description equals to
        defaultLeaveRequestFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where description in
        defaultLeaveRequestFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where description is not null
        defaultLeaveRequestFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where description contains
        defaultLeaveRequestFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where description does not contain
        defaultLeaveRequestFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByAttachmentsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where attachments equals to
        defaultLeaveRequestFiltering("attachments.equals=" + DEFAULT_ATTACHMENTS, "attachments.equals=" + UPDATED_ATTACHMENTS);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByAttachmentsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where attachments in
        defaultLeaveRequestFiltering(
            "attachments.in=" + DEFAULT_ATTACHMENTS + "," + UPDATED_ATTACHMENTS,
            "attachments.in=" + UPDATED_ATTACHMENTS
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByAttachmentsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where attachments is not null
        defaultLeaveRequestFiltering("attachments.specified=true", "attachments.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByAttachmentsContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where attachments contains
        defaultLeaveRequestFiltering("attachments.contains=" + DEFAULT_ATTACHMENTS, "attachments.contains=" + UPDATED_ATTACHMENTS);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByAttachmentsNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where attachments does not contain
        defaultLeaveRequestFiltering(
            "attachments.doesNotContain=" + UPDATED_ATTACHMENTS,
            "attachments.doesNotContain=" + DEFAULT_ATTACHMENTS
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where status equals to
        defaultLeaveRequestFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where status in
        defaultLeaveRequestFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where status is not null
        defaultLeaveRequestFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsBySubmittedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where submittedAt equals to
        defaultLeaveRequestFiltering("submittedAt.equals=" + DEFAULT_SUBMITTED_AT, "submittedAt.equals=" + UPDATED_SUBMITTED_AT);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsBySubmittedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where submittedAt in
        defaultLeaveRequestFiltering(
            "submittedAt.in=" + DEFAULT_SUBMITTED_AT + "," + UPDATED_SUBMITTED_AT,
            "submittedAt.in=" + UPDATED_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsBySubmittedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where submittedAt is not null
        defaultLeaveRequestFiltering("submittedAt.specified=true", "submittedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsBySubmittedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where submittedAt is greater than or equal to
        defaultLeaveRequestFiltering(
            "submittedAt.greaterThanOrEqual=" + DEFAULT_SUBMITTED_AT,
            "submittedAt.greaterThanOrEqual=" + UPDATED_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsBySubmittedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where submittedAt is less than or equal to
        defaultLeaveRequestFiltering(
            "submittedAt.lessThanOrEqual=" + DEFAULT_SUBMITTED_AT,
            "submittedAt.lessThanOrEqual=" + SMALLER_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsBySubmittedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where submittedAt is less than
        defaultLeaveRequestFiltering("submittedAt.lessThan=" + UPDATED_SUBMITTED_AT, "submittedAt.lessThan=" + DEFAULT_SUBMITTED_AT);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsBySubmittedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where submittedAt is greater than
        defaultLeaveRequestFiltering("submittedAt.greaterThan=" + SMALLER_SUBMITTED_AT, "submittedAt.greaterThan=" + DEFAULT_SUBMITTED_AT);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDecisionCommentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where decisionComment equals to
        defaultLeaveRequestFiltering(
            "decisionComment.equals=" + DEFAULT_DECISION_COMMENT,
            "decisionComment.equals=" + UPDATED_DECISION_COMMENT
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDecisionCommentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where decisionComment in
        defaultLeaveRequestFiltering(
            "decisionComment.in=" + DEFAULT_DECISION_COMMENT + "," + UPDATED_DECISION_COMMENT,
            "decisionComment.in=" + UPDATED_DECISION_COMMENT
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDecisionCommentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where decisionComment is not null
        defaultLeaveRequestFiltering("decisionComment.specified=true", "decisionComment.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDecisionCommentContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where decisionComment contains
        defaultLeaveRequestFiltering(
            "decisionComment.contains=" + DEFAULT_DECISION_COMMENT,
            "decisionComment.contains=" + UPDATED_DECISION_COMMENT
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByDecisionCommentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where decisionComment does not contain
        defaultLeaveRequestFiltering(
            "decisionComment.doesNotContain=" + UPDATED_DECISION_COMMENT,
            "decisionComment.doesNotContain=" + DEFAULT_DECISION_COMMENT
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where createdBy equals to
        defaultLeaveRequestFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where createdBy in
        defaultLeaveRequestFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where createdBy is not null
        defaultLeaveRequestFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where createdBy contains
        defaultLeaveRequestFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where createdBy does not contain
        defaultLeaveRequestFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where createdDate equals to
        defaultLeaveRequestFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where createdDate in
        defaultLeaveRequestFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where createdDate is not null
        defaultLeaveRequestFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where lastModifiedBy equals to
        defaultLeaveRequestFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where lastModifiedBy in
        defaultLeaveRequestFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where lastModifiedBy is not null
        defaultLeaveRequestFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where lastModifiedBy contains
        defaultLeaveRequestFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where lastModifiedBy does not contain
        defaultLeaveRequestFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where lastModifiedDate equals to
        defaultLeaveRequestFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where lastModifiedDate in
        defaultLeaveRequestFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        // Get all the leaveRequestList where lastModifiedDate is not null
        defaultLeaveRequestFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByRequestorIsEqualToSomething() throws Exception {
        OrganizationMember requestor;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            leaveRequestRepository.saveAndFlush(leaveRequest);
            requestor = OrganizationMemberResourceIT.createEntity();
        } else {
            requestor = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(requestor);
        em.flush();
        leaveRequest.setRequestor(requestor);
        leaveRequestRepository.saveAndFlush(leaveRequest);
        Long requestorId = requestor.getId();
        // Get all the leaveRequestList where requestor equals to requestorId
        defaultLeaveRequestShouldBeFound("requestorId.equals=" + requestorId);

        // Get all the leaveRequestList where requestor equals to (requestorId + 1)
        defaultLeaveRequestShouldNotBeFound("requestorId.equals=" + (requestorId + 1));
    }

    @Test
    @Transactional
    void getAllLeaveRequestsByApproverIsEqualToSomething() throws Exception {
        OrganizationMember approver;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            leaveRequestRepository.saveAndFlush(leaveRequest);
            approver = OrganizationMemberResourceIT.createEntity();
        } else {
            approver = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approver);
        em.flush();
        leaveRequest.setApprover(approver);
        leaveRequestRepository.saveAndFlush(leaveRequest);
        Long approverId = approver.getId();
        // Get all the leaveRequestList where approver equals to approverId
        defaultLeaveRequestShouldBeFound("approverId.equals=" + approverId);

        // Get all the leaveRequestList where approver equals to (approverId + 1)
        defaultLeaveRequestShouldNotBeFound("approverId.equals=" + (approverId + 1));
    }

    private void defaultLeaveRequestFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultLeaveRequestShouldBeFound(shouldBeFound);
        defaultLeaveRequestShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultLeaveRequestShouldBeFound(String filter) throws Exception {
        restLeaveRequestMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(leaveRequest.getId().intValue())))
            .andExpect(jsonPath("$.[*].requestCode").value(hasItem(DEFAULT_REQUEST_CODE)))
            .andExpect(jsonPath("$.[*].leaveType").value(hasItem(DEFAULT_LEAVE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].startDateTime").value(hasItem(sameInstant(DEFAULT_START_DATE_TIME))))
            .andExpect(jsonPath("$.[*].endDateTime").value(hasItem(sameInstant(DEFAULT_END_DATE_TIME))))
            .andExpect(jsonPath("$.[*].approveDateTime").value(hasItem(sameInstant(DEFAULT_APPROVE_DATE_TIME))))
            .andExpect(jsonPath("$.[*].requestDate").value(hasItem(DEFAULT_REQUEST_DATE.toString())))
            .andExpect(jsonPath("$.[*].durationHours").value(hasItem(sameNumber(DEFAULT_DURATION_HOURS))))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].attachments").value(hasItem(DEFAULT_ATTACHMENTS)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].submittedAt").value(hasItem(sameInstant(DEFAULT_SUBMITTED_AT))))
            .andExpect(jsonPath("$.[*].decisionComment").value(hasItem(DEFAULT_DECISION_COMMENT)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restLeaveRequestMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultLeaveRequestShouldNotBeFound(String filter) throws Exception {
        restLeaveRequestMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restLeaveRequestMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingLeaveRequest() throws Exception {
        // Get the leaveRequest
        restLeaveRequestMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLeaveRequest() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the leaveRequest
        LeaveRequest updatedLeaveRequest = leaveRequestRepository.findById(leaveRequest.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedLeaveRequest are not directly saved in db
        em.detach(updatedLeaveRequest);
        updatedLeaveRequest
            .requestCode(UPDATED_REQUEST_CODE)
            .leaveType(UPDATED_LEAVE_TYPE)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .approveDateTime(UPDATED_APPROVE_DATE_TIME)
            .requestDate(UPDATED_REQUEST_DATE)
            .durationHours(UPDATED_DURATION_HOURS)
            .description(UPDATED_DESCRIPTION)
            .attachments(UPDATED_ATTACHMENTS)
            .status(UPDATED_STATUS)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .decisionComment(UPDATED_DECISION_COMMENT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(updatedLeaveRequest);

        restLeaveRequestMockMvc
            .perform(
                put(ENTITY_API_URL_ID, leaveRequestDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(leaveRequestDTO))
            )
            .andExpect(status().isOk());

        // Validate the LeaveRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLeaveRequestToMatchAllProperties(updatedLeaveRequest);
    }

    @Test
    @Transactional
    void putNonExistingLeaveRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        leaveRequest.setId(longCount.incrementAndGet());

        // Create the LeaveRequest
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLeaveRequestMockMvc
            .perform(
                put(ENTITY_API_URL_ID, leaveRequestDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(leaveRequestDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LeaveRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLeaveRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        leaveRequest.setId(longCount.incrementAndGet());

        // Create the LeaveRequest
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLeaveRequestMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(leaveRequestDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LeaveRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLeaveRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        leaveRequest.setId(longCount.incrementAndGet());

        // Create the LeaveRequest
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLeaveRequestMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(leaveRequestDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LeaveRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLeaveRequestWithPatch() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the leaveRequest using partial update
        LeaveRequest partialUpdatedLeaveRequest = new LeaveRequest();
        partialUpdatedLeaveRequest.setId(leaveRequest.getId());

        partialUpdatedLeaveRequest
            .requestCode(UPDATED_REQUEST_CODE)
            .leaveType(UPDATED_LEAVE_TYPE)
            .endDateTime(UPDATED_END_DATE_TIME)
            .approveDateTime(UPDATED_APPROVE_DATE_TIME)
            .requestDate(UPDATED_REQUEST_DATE)
            .description(UPDATED_DESCRIPTION)
            .attachments(UPDATED_ATTACHMENTS)
            .status(UPDATED_STATUS)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLeaveRequestMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLeaveRequest.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLeaveRequest))
            )
            .andExpect(status().isOk());

        // Validate the LeaveRequest in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLeaveRequestUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLeaveRequest, leaveRequest),
            getPersistedLeaveRequest(leaveRequest)
        );
    }

    @Test
    @Transactional
    void fullUpdateLeaveRequestWithPatch() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the leaveRequest using partial update
        LeaveRequest partialUpdatedLeaveRequest = new LeaveRequest();
        partialUpdatedLeaveRequest.setId(leaveRequest.getId());

        partialUpdatedLeaveRequest
            .requestCode(UPDATED_REQUEST_CODE)
            .leaveType(UPDATED_LEAVE_TYPE)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .approveDateTime(UPDATED_APPROVE_DATE_TIME)
            .requestDate(UPDATED_REQUEST_DATE)
            .durationHours(UPDATED_DURATION_HOURS)
            .description(UPDATED_DESCRIPTION)
            .attachments(UPDATED_ATTACHMENTS)
            .status(UPDATED_STATUS)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .decisionComment(UPDATED_DECISION_COMMENT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLeaveRequestMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLeaveRequest.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLeaveRequest))
            )
            .andExpect(status().isOk());

        // Validate the LeaveRequest in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLeaveRequestUpdatableFieldsEquals(partialUpdatedLeaveRequest, getPersistedLeaveRequest(partialUpdatedLeaveRequest));
    }

    @Test
    @Transactional
    void patchNonExistingLeaveRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        leaveRequest.setId(longCount.incrementAndGet());

        // Create the LeaveRequest
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLeaveRequestMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, leaveRequestDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(leaveRequestDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LeaveRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLeaveRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        leaveRequest.setId(longCount.incrementAndGet());

        // Create the LeaveRequest
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLeaveRequestMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(leaveRequestDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LeaveRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLeaveRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        leaveRequest.setId(longCount.incrementAndGet());

        // Create the LeaveRequest
        LeaveRequestDTO leaveRequestDTO = leaveRequestMapper.toDto(leaveRequest);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLeaveRequestMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(leaveRequestDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LeaveRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLeaveRequest() throws Exception {
        // Initialize the database
        insertedLeaveRequest = leaveRequestRepository.saveAndFlush(leaveRequest);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the leaveRequest
        restLeaveRequestMockMvc
            .perform(delete(ENTITY_API_URL_ID, leaveRequest.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return leaveRequestRepository.count();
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

    protected LeaveRequest getPersistedLeaveRequest(LeaveRequest leaveRequest) {
        return leaveRequestRepository.findById(leaveRequest.getId()).orElseThrow();
    }

    protected void assertPersistedLeaveRequestToMatchAllProperties(LeaveRequest expectedLeaveRequest) {
        assertLeaveRequestAllPropertiesEquals(expectedLeaveRequest, getPersistedLeaveRequest(expectedLeaveRequest));
    }

    protected void assertPersistedLeaveRequestToMatchUpdatableProperties(LeaveRequest expectedLeaveRequest) {
        assertLeaveRequestAllUpdatablePropertiesEquals(expectedLeaveRequest, getPersistedLeaveRequest(expectedLeaveRequest));
    }
}
