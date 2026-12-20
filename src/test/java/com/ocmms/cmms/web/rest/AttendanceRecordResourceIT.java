package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.AttendanceRecordAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AttendanceRecord;
import com.ocmms.cmms.domain.LeaveRequest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.RfidReadRecord;
import com.ocmms.cmms.domain.ShiftAssignment;
import com.ocmms.cmms.domain.enumeration.AttendanceSource;
import com.ocmms.cmms.domain.enumeration.AttendanceStatus;
import com.ocmms.cmms.repository.AttendanceRecordRepository;
import com.ocmms.cmms.service.AttendanceRecordService;
import com.ocmms.cmms.service.dto.AttendanceRecordDTO;
import com.ocmms.cmms.service.mapper.AttendanceRecordMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link AttendanceRecordResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class AttendanceRecordResourceIT {

    private static final String DEFAULT_RECORD_CODE = "AAAAAAAAAA";
    private static final String UPDATED_RECORD_CODE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_WORK_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_WORK_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_WORK_DATE = LocalDate.ofEpochDay(-1L);

    private static final ZonedDateTime DEFAULT_CHECK_IN_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CHECK_IN_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_CHECK_IN_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_CHECK_OUT_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CHECK_OUT_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_CHECK_OUT_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Integer DEFAULT_BREAK_MINUTES = 1;
    private static final Integer UPDATED_BREAK_MINUTES = 2;
    private static final Integer SMALLER_BREAK_MINUTES = 1 - 1;

    private static final Integer DEFAULT_WORKED_MINUTES = 1;
    private static final Integer UPDATED_WORKED_MINUTES = 2;
    private static final Integer SMALLER_WORKED_MINUTES = 1 - 1;

    private static final Integer DEFAULT_OVERTIME_MINUTES = 1;
    private static final Integer UPDATED_OVERTIME_MINUTES = 2;
    private static final Integer SMALLER_OVERTIME_MINUTES = 1 - 1;

    private static final Integer DEFAULT_LATE_MINUTES = 1;
    private static final Integer UPDATED_LATE_MINUTES = 2;
    private static final Integer SMALLER_LATE_MINUTES = 1 - 1;

    private static final Integer DEFAULT_EARLY_LEAVE_MINUTES = 1;
    private static final Integer UPDATED_EARLY_LEAVE_MINUTES = 2;
    private static final Integer SMALLER_EARLY_LEAVE_MINUTES = 1 - 1;

    private static final AttendanceStatus DEFAULT_STATUS = AttendanceStatus.PRESENT;
    private static final AttendanceStatus UPDATED_STATUS = AttendanceStatus.LATE;

    private static final AttendanceSource DEFAULT_SOURCE = AttendanceSource.RFID;
    private static final AttendanceSource UPDATED_SOURCE = AttendanceSource.BIOMETRIC_TERMINAL;

    private static final String DEFAULT_CORRECTION_REASON = "AAAAAAAAAA";
    private static final String UPDATED_CORRECTION_REASON = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/attendance-records";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AttendanceRecordRepository attendanceRecordRepository;

    @Mock
    private AttendanceRecordRepository attendanceRecordRepositoryMock;

    @Autowired
    private AttendanceRecordMapper attendanceRecordMapper;

    @Mock
    private AttendanceRecordService attendanceRecordServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAttendanceRecordMockMvc;

    private AttendanceRecord attendanceRecord;

    private AttendanceRecord insertedAttendanceRecord;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AttendanceRecord createEntity(EntityManager em) {
        AttendanceRecord attendanceRecord = new AttendanceRecord()
            .recordCode(DEFAULT_RECORD_CODE)
            .workDate(DEFAULT_WORK_DATE)
            .checkInAt(DEFAULT_CHECK_IN_AT)
            .checkOutAt(DEFAULT_CHECK_OUT_AT)
            .breakMinutes(DEFAULT_BREAK_MINUTES)
            .workedMinutes(DEFAULT_WORKED_MINUTES)
            .overtimeMinutes(DEFAULT_OVERTIME_MINUTES)
            .lateMinutes(DEFAULT_LATE_MINUTES)
            .earlyLeaveMinutes(DEFAULT_EARLY_LEAVE_MINUTES)
            .status(DEFAULT_STATUS)
            .source(DEFAULT_SOURCE)
            .correctionReason(DEFAULT_CORRECTION_REASON)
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
        attendanceRecord.setMember(organizationMember);
        return attendanceRecord;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AttendanceRecord createUpdatedEntity(EntityManager em) {
        AttendanceRecord updatedAttendanceRecord = new AttendanceRecord()
            .recordCode(UPDATED_RECORD_CODE)
            .workDate(UPDATED_WORK_DATE)
            .checkInAt(UPDATED_CHECK_IN_AT)
            .checkOutAt(UPDATED_CHECK_OUT_AT)
            .breakMinutes(UPDATED_BREAK_MINUTES)
            .workedMinutes(UPDATED_WORKED_MINUTES)
            .overtimeMinutes(UPDATED_OVERTIME_MINUTES)
            .lateMinutes(UPDATED_LATE_MINUTES)
            .earlyLeaveMinutes(UPDATED_EARLY_LEAVE_MINUTES)
            .status(UPDATED_STATUS)
            .source(UPDATED_SOURCE)
            .correctionReason(UPDATED_CORRECTION_REASON)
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
        updatedAttendanceRecord.setMember(organizationMember);
        return updatedAttendanceRecord;
    }

    @BeforeEach
    void initTest() {
        attendanceRecord = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedAttendanceRecord != null) {
            attendanceRecordRepository.delete(insertedAttendanceRecord);
            insertedAttendanceRecord = null;
        }
    }

    @Test
    @Transactional
    void createAttendanceRecord() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AttendanceRecord
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);
        var returnedAttendanceRecordDTO = om.readValue(
            restAttendanceRecordMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(attendanceRecordDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AttendanceRecordDTO.class
        );

        // Validate the AttendanceRecord in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAttendanceRecord = attendanceRecordMapper.toEntity(returnedAttendanceRecordDTO);
        assertAttendanceRecordUpdatableFieldsEquals(returnedAttendanceRecord, getPersistedAttendanceRecord(returnedAttendanceRecord));

        insertedAttendanceRecord = returnedAttendanceRecord;
    }

    @Test
    @Transactional
    void createAttendanceRecordWithExistingId() throws Exception {
        // Create the AttendanceRecord with an existing ID
        attendanceRecord.setId(1L);
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAttendanceRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(attendanceRecordDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AttendanceRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRecordCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        attendanceRecord.setRecordCode(null);

        // Create the AttendanceRecord, which fails.
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        restAttendanceRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(attendanceRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkWorkDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        attendanceRecord.setWorkDate(null);

        // Create the AttendanceRecord, which fails.
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        restAttendanceRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(attendanceRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        attendanceRecord.setStatus(null);

        // Create the AttendanceRecord, which fails.
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        restAttendanceRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(attendanceRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSourceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        attendanceRecord.setSource(null);

        // Create the AttendanceRecord, which fails.
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        restAttendanceRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(attendanceRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAttendanceRecords() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList
        restAttendanceRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(attendanceRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].recordCode").value(hasItem(DEFAULT_RECORD_CODE)))
            .andExpect(jsonPath("$.[*].workDate").value(hasItem(DEFAULT_WORK_DATE.toString())))
            .andExpect(jsonPath("$.[*].checkInAt").value(hasItem(sameInstant(DEFAULT_CHECK_IN_AT))))
            .andExpect(jsonPath("$.[*].checkOutAt").value(hasItem(sameInstant(DEFAULT_CHECK_OUT_AT))))
            .andExpect(jsonPath("$.[*].breakMinutes").value(hasItem(DEFAULT_BREAK_MINUTES)))
            .andExpect(jsonPath("$.[*].workedMinutes").value(hasItem(DEFAULT_WORKED_MINUTES)))
            .andExpect(jsonPath("$.[*].overtimeMinutes").value(hasItem(DEFAULT_OVERTIME_MINUTES)))
            .andExpect(jsonPath("$.[*].lateMinutes").value(hasItem(DEFAULT_LATE_MINUTES)))
            .andExpect(jsonPath("$.[*].earlyLeaveMinutes").value(hasItem(DEFAULT_EARLY_LEAVE_MINUTES)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].source").value(hasItem(DEFAULT_SOURCE.toString())))
            .andExpect(jsonPath("$.[*].correctionReason").value(hasItem(DEFAULT_CORRECTION_REASON)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAttendanceRecordsWithEagerRelationshipsIsEnabled() throws Exception {
        when(attendanceRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restAttendanceRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(attendanceRecordServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAttendanceRecordsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(attendanceRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restAttendanceRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(attendanceRecordRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getAttendanceRecord() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get the attendanceRecord
        restAttendanceRecordMockMvc
            .perform(get(ENTITY_API_URL_ID, attendanceRecord.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(attendanceRecord.getId().intValue()))
            .andExpect(jsonPath("$.recordCode").value(DEFAULT_RECORD_CODE))
            .andExpect(jsonPath("$.workDate").value(DEFAULT_WORK_DATE.toString()))
            .andExpect(jsonPath("$.checkInAt").value(sameInstant(DEFAULT_CHECK_IN_AT)))
            .andExpect(jsonPath("$.checkOutAt").value(sameInstant(DEFAULT_CHECK_OUT_AT)))
            .andExpect(jsonPath("$.breakMinutes").value(DEFAULT_BREAK_MINUTES))
            .andExpect(jsonPath("$.workedMinutes").value(DEFAULT_WORKED_MINUTES))
            .andExpect(jsonPath("$.overtimeMinutes").value(DEFAULT_OVERTIME_MINUTES))
            .andExpect(jsonPath("$.lateMinutes").value(DEFAULT_LATE_MINUTES))
            .andExpect(jsonPath("$.earlyLeaveMinutes").value(DEFAULT_EARLY_LEAVE_MINUTES))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.source").value(DEFAULT_SOURCE.toString()))
            .andExpect(jsonPath("$.correctionReason").value(DEFAULT_CORRECTION_REASON))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getAttendanceRecordsByIdFiltering() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        Long id = attendanceRecord.getId();

        defaultAttendanceRecordFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAttendanceRecordFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAttendanceRecordFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByRecordCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where recordCode equals to
        defaultAttendanceRecordFiltering("recordCode.equals=" + DEFAULT_RECORD_CODE, "recordCode.equals=" + UPDATED_RECORD_CODE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByRecordCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where recordCode in
        defaultAttendanceRecordFiltering(
            "recordCode.in=" + DEFAULT_RECORD_CODE + "," + UPDATED_RECORD_CODE,
            "recordCode.in=" + UPDATED_RECORD_CODE
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByRecordCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where recordCode is not null
        defaultAttendanceRecordFiltering("recordCode.specified=true", "recordCode.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByRecordCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where recordCode contains
        defaultAttendanceRecordFiltering("recordCode.contains=" + DEFAULT_RECORD_CODE, "recordCode.contains=" + UPDATED_RECORD_CODE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByRecordCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where recordCode does not contain
        defaultAttendanceRecordFiltering(
            "recordCode.doesNotContain=" + UPDATED_RECORD_CODE,
            "recordCode.doesNotContain=" + DEFAULT_RECORD_CODE
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workDate equals to
        defaultAttendanceRecordFiltering("workDate.equals=" + DEFAULT_WORK_DATE, "workDate.equals=" + UPDATED_WORK_DATE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workDate in
        defaultAttendanceRecordFiltering("workDate.in=" + DEFAULT_WORK_DATE + "," + UPDATED_WORK_DATE, "workDate.in=" + UPDATED_WORK_DATE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workDate is not null
        defaultAttendanceRecordFiltering("workDate.specified=true", "workDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workDate is greater than or equal to
        defaultAttendanceRecordFiltering(
            "workDate.greaterThanOrEqual=" + DEFAULT_WORK_DATE,
            "workDate.greaterThanOrEqual=" + UPDATED_WORK_DATE
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workDate is less than or equal to
        defaultAttendanceRecordFiltering("workDate.lessThanOrEqual=" + DEFAULT_WORK_DATE, "workDate.lessThanOrEqual=" + SMALLER_WORK_DATE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workDate is less than
        defaultAttendanceRecordFiltering("workDate.lessThan=" + UPDATED_WORK_DATE, "workDate.lessThan=" + DEFAULT_WORK_DATE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workDate is greater than
        defaultAttendanceRecordFiltering("workDate.greaterThan=" + SMALLER_WORK_DATE, "workDate.greaterThan=" + DEFAULT_WORK_DATE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckInAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkInAt equals to
        defaultAttendanceRecordFiltering("checkInAt.equals=" + DEFAULT_CHECK_IN_AT, "checkInAt.equals=" + UPDATED_CHECK_IN_AT);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckInAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkInAt in
        defaultAttendanceRecordFiltering(
            "checkInAt.in=" + DEFAULT_CHECK_IN_AT + "," + UPDATED_CHECK_IN_AT,
            "checkInAt.in=" + UPDATED_CHECK_IN_AT
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckInAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkInAt is not null
        defaultAttendanceRecordFiltering("checkInAt.specified=true", "checkInAt.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckInAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkInAt is greater than or equal to
        defaultAttendanceRecordFiltering(
            "checkInAt.greaterThanOrEqual=" + DEFAULT_CHECK_IN_AT,
            "checkInAt.greaterThanOrEqual=" + UPDATED_CHECK_IN_AT
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckInAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkInAt is less than or equal to
        defaultAttendanceRecordFiltering(
            "checkInAt.lessThanOrEqual=" + DEFAULT_CHECK_IN_AT,
            "checkInAt.lessThanOrEqual=" + SMALLER_CHECK_IN_AT
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckInAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkInAt is less than
        defaultAttendanceRecordFiltering("checkInAt.lessThan=" + UPDATED_CHECK_IN_AT, "checkInAt.lessThan=" + DEFAULT_CHECK_IN_AT);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckInAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkInAt is greater than
        defaultAttendanceRecordFiltering("checkInAt.greaterThan=" + SMALLER_CHECK_IN_AT, "checkInAt.greaterThan=" + DEFAULT_CHECK_IN_AT);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckOutAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkOutAt equals to
        defaultAttendanceRecordFiltering("checkOutAt.equals=" + DEFAULT_CHECK_OUT_AT, "checkOutAt.equals=" + UPDATED_CHECK_OUT_AT);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckOutAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkOutAt in
        defaultAttendanceRecordFiltering(
            "checkOutAt.in=" + DEFAULT_CHECK_OUT_AT + "," + UPDATED_CHECK_OUT_AT,
            "checkOutAt.in=" + UPDATED_CHECK_OUT_AT
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckOutAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkOutAt is not null
        defaultAttendanceRecordFiltering("checkOutAt.specified=true", "checkOutAt.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckOutAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkOutAt is greater than or equal to
        defaultAttendanceRecordFiltering(
            "checkOutAt.greaterThanOrEqual=" + DEFAULT_CHECK_OUT_AT,
            "checkOutAt.greaterThanOrEqual=" + UPDATED_CHECK_OUT_AT
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckOutAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkOutAt is less than or equal to
        defaultAttendanceRecordFiltering(
            "checkOutAt.lessThanOrEqual=" + DEFAULT_CHECK_OUT_AT,
            "checkOutAt.lessThanOrEqual=" + SMALLER_CHECK_OUT_AT
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckOutAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkOutAt is less than
        defaultAttendanceRecordFiltering("checkOutAt.lessThan=" + UPDATED_CHECK_OUT_AT, "checkOutAt.lessThan=" + DEFAULT_CHECK_OUT_AT);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckOutAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where checkOutAt is greater than
        defaultAttendanceRecordFiltering(
            "checkOutAt.greaterThan=" + SMALLER_CHECK_OUT_AT,
            "checkOutAt.greaterThan=" + DEFAULT_CHECK_OUT_AT
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByBreakMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where breakMinutes equals to
        defaultAttendanceRecordFiltering("breakMinutes.equals=" + DEFAULT_BREAK_MINUTES, "breakMinutes.equals=" + UPDATED_BREAK_MINUTES);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByBreakMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where breakMinutes in
        defaultAttendanceRecordFiltering(
            "breakMinutes.in=" + DEFAULT_BREAK_MINUTES + "," + UPDATED_BREAK_MINUTES,
            "breakMinutes.in=" + UPDATED_BREAK_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByBreakMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where breakMinutes is not null
        defaultAttendanceRecordFiltering("breakMinutes.specified=true", "breakMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByBreakMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where breakMinutes is greater than or equal to
        defaultAttendanceRecordFiltering(
            "breakMinutes.greaterThanOrEqual=" + DEFAULT_BREAK_MINUTES,
            "breakMinutes.greaterThanOrEqual=" + UPDATED_BREAK_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByBreakMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where breakMinutes is less than or equal to
        defaultAttendanceRecordFiltering(
            "breakMinutes.lessThanOrEqual=" + DEFAULT_BREAK_MINUTES,
            "breakMinutes.lessThanOrEqual=" + SMALLER_BREAK_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByBreakMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where breakMinutes is less than
        defaultAttendanceRecordFiltering(
            "breakMinutes.lessThan=" + UPDATED_BREAK_MINUTES,
            "breakMinutes.lessThan=" + DEFAULT_BREAK_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByBreakMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where breakMinutes is greater than
        defaultAttendanceRecordFiltering(
            "breakMinutes.greaterThan=" + SMALLER_BREAK_MINUTES,
            "breakMinutes.greaterThan=" + DEFAULT_BREAK_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkedMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workedMinutes equals to
        defaultAttendanceRecordFiltering(
            "workedMinutes.equals=" + DEFAULT_WORKED_MINUTES,
            "workedMinutes.equals=" + UPDATED_WORKED_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkedMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workedMinutes in
        defaultAttendanceRecordFiltering(
            "workedMinutes.in=" + DEFAULT_WORKED_MINUTES + "," + UPDATED_WORKED_MINUTES,
            "workedMinutes.in=" + UPDATED_WORKED_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkedMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workedMinutes is not null
        defaultAttendanceRecordFiltering("workedMinutes.specified=true", "workedMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkedMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workedMinutes is greater than or equal to
        defaultAttendanceRecordFiltering(
            "workedMinutes.greaterThanOrEqual=" + DEFAULT_WORKED_MINUTES,
            "workedMinutes.greaterThanOrEqual=" + UPDATED_WORKED_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkedMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workedMinutes is less than or equal to
        defaultAttendanceRecordFiltering(
            "workedMinutes.lessThanOrEqual=" + DEFAULT_WORKED_MINUTES,
            "workedMinutes.lessThanOrEqual=" + SMALLER_WORKED_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkedMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workedMinutes is less than
        defaultAttendanceRecordFiltering(
            "workedMinutes.lessThan=" + UPDATED_WORKED_MINUTES,
            "workedMinutes.lessThan=" + DEFAULT_WORKED_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByWorkedMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where workedMinutes is greater than
        defaultAttendanceRecordFiltering(
            "workedMinutes.greaterThan=" + SMALLER_WORKED_MINUTES,
            "workedMinutes.greaterThan=" + DEFAULT_WORKED_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByOvertimeMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where overtimeMinutes equals to
        defaultAttendanceRecordFiltering(
            "overtimeMinutes.equals=" + DEFAULT_OVERTIME_MINUTES,
            "overtimeMinutes.equals=" + UPDATED_OVERTIME_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByOvertimeMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where overtimeMinutes in
        defaultAttendanceRecordFiltering(
            "overtimeMinutes.in=" + DEFAULT_OVERTIME_MINUTES + "," + UPDATED_OVERTIME_MINUTES,
            "overtimeMinutes.in=" + UPDATED_OVERTIME_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByOvertimeMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where overtimeMinutes is not null
        defaultAttendanceRecordFiltering("overtimeMinutes.specified=true", "overtimeMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByOvertimeMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where overtimeMinutes is greater than or equal to
        defaultAttendanceRecordFiltering(
            "overtimeMinutes.greaterThanOrEqual=" + DEFAULT_OVERTIME_MINUTES,
            "overtimeMinutes.greaterThanOrEqual=" + UPDATED_OVERTIME_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByOvertimeMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where overtimeMinutes is less than or equal to
        defaultAttendanceRecordFiltering(
            "overtimeMinutes.lessThanOrEqual=" + DEFAULT_OVERTIME_MINUTES,
            "overtimeMinutes.lessThanOrEqual=" + SMALLER_OVERTIME_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByOvertimeMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where overtimeMinutes is less than
        defaultAttendanceRecordFiltering(
            "overtimeMinutes.lessThan=" + UPDATED_OVERTIME_MINUTES,
            "overtimeMinutes.lessThan=" + DEFAULT_OVERTIME_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByOvertimeMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where overtimeMinutes is greater than
        defaultAttendanceRecordFiltering(
            "overtimeMinutes.greaterThan=" + SMALLER_OVERTIME_MINUTES,
            "overtimeMinutes.greaterThan=" + DEFAULT_OVERTIME_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLateMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lateMinutes equals to
        defaultAttendanceRecordFiltering("lateMinutes.equals=" + DEFAULT_LATE_MINUTES, "lateMinutes.equals=" + UPDATED_LATE_MINUTES);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLateMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lateMinutes in
        defaultAttendanceRecordFiltering(
            "lateMinutes.in=" + DEFAULT_LATE_MINUTES + "," + UPDATED_LATE_MINUTES,
            "lateMinutes.in=" + UPDATED_LATE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLateMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lateMinutes is not null
        defaultAttendanceRecordFiltering("lateMinutes.specified=true", "lateMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLateMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lateMinutes is greater than or equal to
        defaultAttendanceRecordFiltering(
            "lateMinutes.greaterThanOrEqual=" + DEFAULT_LATE_MINUTES,
            "lateMinutes.greaterThanOrEqual=" + UPDATED_LATE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLateMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lateMinutes is less than or equal to
        defaultAttendanceRecordFiltering(
            "lateMinutes.lessThanOrEqual=" + DEFAULT_LATE_MINUTES,
            "lateMinutes.lessThanOrEqual=" + SMALLER_LATE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLateMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lateMinutes is less than
        defaultAttendanceRecordFiltering("lateMinutes.lessThan=" + UPDATED_LATE_MINUTES, "lateMinutes.lessThan=" + DEFAULT_LATE_MINUTES);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLateMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lateMinutes is greater than
        defaultAttendanceRecordFiltering(
            "lateMinutes.greaterThan=" + SMALLER_LATE_MINUTES,
            "lateMinutes.greaterThan=" + DEFAULT_LATE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByEarlyLeaveMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where earlyLeaveMinutes equals to
        defaultAttendanceRecordFiltering(
            "earlyLeaveMinutes.equals=" + DEFAULT_EARLY_LEAVE_MINUTES,
            "earlyLeaveMinutes.equals=" + UPDATED_EARLY_LEAVE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByEarlyLeaveMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where earlyLeaveMinutes in
        defaultAttendanceRecordFiltering(
            "earlyLeaveMinutes.in=" + DEFAULT_EARLY_LEAVE_MINUTES + "," + UPDATED_EARLY_LEAVE_MINUTES,
            "earlyLeaveMinutes.in=" + UPDATED_EARLY_LEAVE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByEarlyLeaveMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where earlyLeaveMinutes is not null
        defaultAttendanceRecordFiltering("earlyLeaveMinutes.specified=true", "earlyLeaveMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByEarlyLeaveMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where earlyLeaveMinutes is greater than or equal to
        defaultAttendanceRecordFiltering(
            "earlyLeaveMinutes.greaterThanOrEqual=" + DEFAULT_EARLY_LEAVE_MINUTES,
            "earlyLeaveMinutes.greaterThanOrEqual=" + UPDATED_EARLY_LEAVE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByEarlyLeaveMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where earlyLeaveMinutes is less than or equal to
        defaultAttendanceRecordFiltering(
            "earlyLeaveMinutes.lessThanOrEqual=" + DEFAULT_EARLY_LEAVE_MINUTES,
            "earlyLeaveMinutes.lessThanOrEqual=" + SMALLER_EARLY_LEAVE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByEarlyLeaveMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where earlyLeaveMinutes is less than
        defaultAttendanceRecordFiltering(
            "earlyLeaveMinutes.lessThan=" + UPDATED_EARLY_LEAVE_MINUTES,
            "earlyLeaveMinutes.lessThan=" + DEFAULT_EARLY_LEAVE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByEarlyLeaveMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where earlyLeaveMinutes is greater than
        defaultAttendanceRecordFiltering(
            "earlyLeaveMinutes.greaterThan=" + SMALLER_EARLY_LEAVE_MINUTES,
            "earlyLeaveMinutes.greaterThan=" + DEFAULT_EARLY_LEAVE_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where status equals to
        defaultAttendanceRecordFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where status in
        defaultAttendanceRecordFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where status is not null
        defaultAttendanceRecordFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsBySourceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where source equals to
        defaultAttendanceRecordFiltering("source.equals=" + DEFAULT_SOURCE, "source.equals=" + UPDATED_SOURCE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsBySourceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where source in
        defaultAttendanceRecordFiltering("source.in=" + DEFAULT_SOURCE + "," + UPDATED_SOURCE, "source.in=" + UPDATED_SOURCE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsBySourceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where source is not null
        defaultAttendanceRecordFiltering("source.specified=true", "source.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCorrectionReasonIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where correctionReason equals to
        defaultAttendanceRecordFiltering(
            "correctionReason.equals=" + DEFAULT_CORRECTION_REASON,
            "correctionReason.equals=" + UPDATED_CORRECTION_REASON
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCorrectionReasonIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where correctionReason in
        defaultAttendanceRecordFiltering(
            "correctionReason.in=" + DEFAULT_CORRECTION_REASON + "," + UPDATED_CORRECTION_REASON,
            "correctionReason.in=" + UPDATED_CORRECTION_REASON
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCorrectionReasonIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where correctionReason is not null
        defaultAttendanceRecordFiltering("correctionReason.specified=true", "correctionReason.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCorrectionReasonContainsSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where correctionReason contains
        defaultAttendanceRecordFiltering(
            "correctionReason.contains=" + DEFAULT_CORRECTION_REASON,
            "correctionReason.contains=" + UPDATED_CORRECTION_REASON
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCorrectionReasonNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where correctionReason does not contain
        defaultAttendanceRecordFiltering(
            "correctionReason.doesNotContain=" + UPDATED_CORRECTION_REASON,
            "correctionReason.doesNotContain=" + DEFAULT_CORRECTION_REASON
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where createdBy equals to
        defaultAttendanceRecordFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where createdBy in
        defaultAttendanceRecordFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where createdBy is not null
        defaultAttendanceRecordFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where createdBy contains
        defaultAttendanceRecordFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where createdBy does not contain
        defaultAttendanceRecordFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where createdDate equals to
        defaultAttendanceRecordFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where createdDate in
        defaultAttendanceRecordFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where createdDate is not null
        defaultAttendanceRecordFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lastModifiedBy equals to
        defaultAttendanceRecordFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lastModifiedBy in
        defaultAttendanceRecordFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lastModifiedBy is not null
        defaultAttendanceRecordFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lastModifiedBy contains
        defaultAttendanceRecordFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lastModifiedBy does not contain
        defaultAttendanceRecordFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lastModifiedDate equals to
        defaultAttendanceRecordFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lastModifiedDate in
        defaultAttendanceRecordFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        // Get all the attendanceRecordList where lastModifiedDate is not null
        defaultAttendanceRecordFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByMemberIsEqualToSomething() throws Exception {
        OrganizationMember member;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            attendanceRecordRepository.saveAndFlush(attendanceRecord);
            member = OrganizationMemberResourceIT.createEntity();
        } else {
            member = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(member);
        em.flush();
        attendanceRecord.setMember(member);
        attendanceRecordRepository.saveAndFlush(attendanceRecord);
        Long memberId = member.getId();
        // Get all the attendanceRecordList where member equals to memberId
        defaultAttendanceRecordShouldBeFound("memberId.equals=" + memberId);

        // Get all the attendanceRecordList where member equals to (memberId + 1)
        defaultAttendanceRecordShouldNotBeFound("memberId.equals=" + (memberId + 1));
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByShiftAssignmentIsEqualToSomething() throws Exception {
        ShiftAssignment shiftAssignment;
        if (TestUtil.findAll(em, ShiftAssignment.class).isEmpty()) {
            attendanceRecordRepository.saveAndFlush(attendanceRecord);
            shiftAssignment = ShiftAssignmentResourceIT.createEntity(em);
        } else {
            shiftAssignment = TestUtil.findAll(em, ShiftAssignment.class).getFirst();
        }
        em.persist(shiftAssignment);
        em.flush();
        attendanceRecord.setShiftAssignment(shiftAssignment);
        attendanceRecordRepository.saveAndFlush(attendanceRecord);
        Long shiftAssignmentId = shiftAssignment.getId();
        // Get all the attendanceRecordList where shiftAssignment equals to shiftAssignmentId
        defaultAttendanceRecordShouldBeFound("shiftAssignmentId.equals=" + shiftAssignmentId);

        // Get all the attendanceRecordList where shiftAssignment equals to (shiftAssignmentId + 1)
        defaultAttendanceRecordShouldNotBeFound("shiftAssignmentId.equals=" + (shiftAssignmentId + 1));
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByLeaveRequestIsEqualToSomething() throws Exception {
        LeaveRequest leaveRequest;
        if (TestUtil.findAll(em, LeaveRequest.class).isEmpty()) {
            attendanceRecordRepository.saveAndFlush(attendanceRecord);
            leaveRequest = LeaveRequestResourceIT.createEntity();
        } else {
            leaveRequest = TestUtil.findAll(em, LeaveRequest.class).getFirst();
        }
        em.persist(leaveRequest);
        em.flush();
        attendanceRecord.setLeaveRequest(leaveRequest);
        attendanceRecordRepository.saveAndFlush(attendanceRecord);
        Long leaveRequestId = leaveRequest.getId();
        // Get all the attendanceRecordList where leaveRequest equals to leaveRequestId
        defaultAttendanceRecordShouldBeFound("leaveRequestId.equals=" + leaveRequestId);

        // Get all the attendanceRecordList where leaveRequest equals to (leaveRequestId + 1)
        defaultAttendanceRecordShouldNotBeFound("leaveRequestId.equals=" + (leaveRequestId + 1));
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckInReadIsEqualToSomething() throws Exception {
        RfidReadRecord checkInRead;
        if (TestUtil.findAll(em, RfidReadRecord.class).isEmpty()) {
            attendanceRecordRepository.saveAndFlush(attendanceRecord);
            checkInRead = RfidReadRecordResourceIT.createEntity(em);
        } else {
            checkInRead = TestUtil.findAll(em, RfidReadRecord.class).getFirst();
        }
        em.persist(checkInRead);
        em.flush();
        attendanceRecord.setCheckInRead(checkInRead);
        attendanceRecordRepository.saveAndFlush(attendanceRecord);
        Long checkInReadId = checkInRead.getId();
        // Get all the attendanceRecordList where checkInRead equals to checkInReadId
        defaultAttendanceRecordShouldBeFound("checkInReadId.equals=" + checkInReadId);

        // Get all the attendanceRecordList where checkInRead equals to (checkInReadId + 1)
        defaultAttendanceRecordShouldNotBeFound("checkInReadId.equals=" + (checkInReadId + 1));
    }

    @Test
    @Transactional
    void getAllAttendanceRecordsByCheckOutReadIsEqualToSomething() throws Exception {
        RfidReadRecord checkOutRead;
        if (TestUtil.findAll(em, RfidReadRecord.class).isEmpty()) {
            attendanceRecordRepository.saveAndFlush(attendanceRecord);
            checkOutRead = RfidReadRecordResourceIT.createEntity(em);
        } else {
            checkOutRead = TestUtil.findAll(em, RfidReadRecord.class).getFirst();
        }
        em.persist(checkOutRead);
        em.flush();
        attendanceRecord.setCheckOutRead(checkOutRead);
        attendanceRecordRepository.saveAndFlush(attendanceRecord);
        Long checkOutReadId = checkOutRead.getId();
        // Get all the attendanceRecordList where checkOutRead equals to checkOutReadId
        defaultAttendanceRecordShouldBeFound("checkOutReadId.equals=" + checkOutReadId);

        // Get all the attendanceRecordList where checkOutRead equals to (checkOutReadId + 1)
        defaultAttendanceRecordShouldNotBeFound("checkOutReadId.equals=" + (checkOutReadId + 1));
    }

    private void defaultAttendanceRecordFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAttendanceRecordShouldBeFound(shouldBeFound);
        defaultAttendanceRecordShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAttendanceRecordShouldBeFound(String filter) throws Exception {
        restAttendanceRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(attendanceRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].recordCode").value(hasItem(DEFAULT_RECORD_CODE)))
            .andExpect(jsonPath("$.[*].workDate").value(hasItem(DEFAULT_WORK_DATE.toString())))
            .andExpect(jsonPath("$.[*].checkInAt").value(hasItem(sameInstant(DEFAULT_CHECK_IN_AT))))
            .andExpect(jsonPath("$.[*].checkOutAt").value(hasItem(sameInstant(DEFAULT_CHECK_OUT_AT))))
            .andExpect(jsonPath("$.[*].breakMinutes").value(hasItem(DEFAULT_BREAK_MINUTES)))
            .andExpect(jsonPath("$.[*].workedMinutes").value(hasItem(DEFAULT_WORKED_MINUTES)))
            .andExpect(jsonPath("$.[*].overtimeMinutes").value(hasItem(DEFAULT_OVERTIME_MINUTES)))
            .andExpect(jsonPath("$.[*].lateMinutes").value(hasItem(DEFAULT_LATE_MINUTES)))
            .andExpect(jsonPath("$.[*].earlyLeaveMinutes").value(hasItem(DEFAULT_EARLY_LEAVE_MINUTES)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].source").value(hasItem(DEFAULT_SOURCE.toString())))
            .andExpect(jsonPath("$.[*].correctionReason").value(hasItem(DEFAULT_CORRECTION_REASON)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restAttendanceRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAttendanceRecordShouldNotBeFound(String filter) throws Exception {
        restAttendanceRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAttendanceRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAttendanceRecord() throws Exception {
        // Get the attendanceRecord
        restAttendanceRecordMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAttendanceRecord() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the attendanceRecord
        AttendanceRecord updatedAttendanceRecord = attendanceRecordRepository.findById(attendanceRecord.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAttendanceRecord are not directly saved in db
        em.detach(updatedAttendanceRecord);
        updatedAttendanceRecord
            .recordCode(UPDATED_RECORD_CODE)
            .workDate(UPDATED_WORK_DATE)
            .checkInAt(UPDATED_CHECK_IN_AT)
            .checkOutAt(UPDATED_CHECK_OUT_AT)
            .breakMinutes(UPDATED_BREAK_MINUTES)
            .workedMinutes(UPDATED_WORKED_MINUTES)
            .overtimeMinutes(UPDATED_OVERTIME_MINUTES)
            .lateMinutes(UPDATED_LATE_MINUTES)
            .earlyLeaveMinutes(UPDATED_EARLY_LEAVE_MINUTES)
            .status(UPDATED_STATUS)
            .source(UPDATED_SOURCE)
            .correctionReason(UPDATED_CORRECTION_REASON)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(updatedAttendanceRecord);

        restAttendanceRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, attendanceRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(attendanceRecordDTO))
            )
            .andExpect(status().isOk());

        // Validate the AttendanceRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAttendanceRecordToMatchAllProperties(updatedAttendanceRecord);
    }

    @Test
    @Transactional
    void putNonExistingAttendanceRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        attendanceRecord.setId(longCount.incrementAndGet());

        // Create the AttendanceRecord
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAttendanceRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, attendanceRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(attendanceRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AttendanceRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAttendanceRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        attendanceRecord.setId(longCount.incrementAndGet());

        // Create the AttendanceRecord
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAttendanceRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(attendanceRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AttendanceRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAttendanceRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        attendanceRecord.setId(longCount.incrementAndGet());

        // Create the AttendanceRecord
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAttendanceRecordMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(attendanceRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AttendanceRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAttendanceRecordWithPatch() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the attendanceRecord using partial update
        AttendanceRecord partialUpdatedAttendanceRecord = new AttendanceRecord();
        partialUpdatedAttendanceRecord.setId(attendanceRecord.getId());

        partialUpdatedAttendanceRecord
            .workDate(UPDATED_WORK_DATE)
            .breakMinutes(UPDATED_BREAK_MINUTES)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restAttendanceRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAttendanceRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAttendanceRecord))
            )
            .andExpect(status().isOk());

        // Validate the AttendanceRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAttendanceRecordUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAttendanceRecord, attendanceRecord),
            getPersistedAttendanceRecord(attendanceRecord)
        );
    }

    @Test
    @Transactional
    void fullUpdateAttendanceRecordWithPatch() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the attendanceRecord using partial update
        AttendanceRecord partialUpdatedAttendanceRecord = new AttendanceRecord();
        partialUpdatedAttendanceRecord.setId(attendanceRecord.getId());

        partialUpdatedAttendanceRecord
            .recordCode(UPDATED_RECORD_CODE)
            .workDate(UPDATED_WORK_DATE)
            .checkInAt(UPDATED_CHECK_IN_AT)
            .checkOutAt(UPDATED_CHECK_OUT_AT)
            .breakMinutes(UPDATED_BREAK_MINUTES)
            .workedMinutes(UPDATED_WORKED_MINUTES)
            .overtimeMinutes(UPDATED_OVERTIME_MINUTES)
            .lateMinutes(UPDATED_LATE_MINUTES)
            .earlyLeaveMinutes(UPDATED_EARLY_LEAVE_MINUTES)
            .status(UPDATED_STATUS)
            .source(UPDATED_SOURCE)
            .correctionReason(UPDATED_CORRECTION_REASON)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAttendanceRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAttendanceRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAttendanceRecord))
            )
            .andExpect(status().isOk());

        // Validate the AttendanceRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAttendanceRecordUpdatableFieldsEquals(
            partialUpdatedAttendanceRecord,
            getPersistedAttendanceRecord(partialUpdatedAttendanceRecord)
        );
    }

    @Test
    @Transactional
    void patchNonExistingAttendanceRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        attendanceRecord.setId(longCount.incrementAndGet());

        // Create the AttendanceRecord
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAttendanceRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, attendanceRecordDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(attendanceRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AttendanceRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAttendanceRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        attendanceRecord.setId(longCount.incrementAndGet());

        // Create the AttendanceRecord
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAttendanceRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(attendanceRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AttendanceRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAttendanceRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        attendanceRecord.setId(longCount.incrementAndGet());

        // Create the AttendanceRecord
        AttendanceRecordDTO attendanceRecordDTO = attendanceRecordMapper.toDto(attendanceRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAttendanceRecordMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(attendanceRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AttendanceRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAttendanceRecord() throws Exception {
        // Initialize the database
        insertedAttendanceRecord = attendanceRecordRepository.saveAndFlush(attendanceRecord);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the attendanceRecord
        restAttendanceRecordMockMvc
            .perform(delete(ENTITY_API_URL_ID, attendanceRecord.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return attendanceRecordRepository.count();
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

    protected AttendanceRecord getPersistedAttendanceRecord(AttendanceRecord attendanceRecord) {
        return attendanceRecordRepository.findById(attendanceRecord.getId()).orElseThrow();
    }

    protected void assertPersistedAttendanceRecordToMatchAllProperties(AttendanceRecord expectedAttendanceRecord) {
        assertAttendanceRecordAllPropertiesEquals(expectedAttendanceRecord, getPersistedAttendanceRecord(expectedAttendanceRecord));
    }

    protected void assertPersistedAttendanceRecordToMatchUpdatableProperties(AttendanceRecord expectedAttendanceRecord) {
        assertAttendanceRecordAllUpdatablePropertiesEquals(
            expectedAttendanceRecord,
            getPersistedAttendanceRecord(expectedAttendanceRecord)
        );
    }
}
