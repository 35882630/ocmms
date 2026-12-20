package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkShiftAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.WorkShift;
import com.ocmms.cmms.domain.enumeration.WorkShiftType;
import com.ocmms.cmms.repository.WorkShiftRepository;
import com.ocmms.cmms.service.dto.WorkShiftDTO;
import com.ocmms.cmms.service.mapper.WorkShiftMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link WorkShiftResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class WorkShiftResourceIT {

    private static final String DEFAULT_SHIFT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_SHIFT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final WorkShiftType DEFAULT_SHIFT_TYPE = WorkShiftType.DAY;
    private static final WorkShiftType UPDATED_SHIFT_TYPE = WorkShiftType.NIGHT;

    private static final ZonedDateTime DEFAULT_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Integer DEFAULT_BREAK_MINUTES = 1;
    private static final Integer UPDATED_BREAK_MINUTES = 2;
    private static final Integer SMALLER_BREAK_MINUTES = 1 - 1;

    private static final Boolean DEFAULT_CROSSES_MIDNIGHT = false;
    private static final Boolean UPDATED_CROSSES_MIDNIGHT = true;

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-shifts";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkShiftRepository workShiftRepository;

    @Autowired
    private WorkShiftMapper workShiftMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkShiftMockMvc;

    private WorkShift workShift;

    private WorkShift insertedWorkShift;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkShift createEntity() {
        return new WorkShift()
            .shiftCode(DEFAULT_SHIFT_CODE)
            .name(DEFAULT_NAME)
            .shiftType(DEFAULT_SHIFT_TYPE)
            .startTime(DEFAULT_START_TIME)
            .endTime(DEFAULT_END_TIME)
            .breakMinutes(DEFAULT_BREAK_MINUTES)
            .crossesMidnight(DEFAULT_CROSSES_MIDNIGHT)
            .active(DEFAULT_ACTIVE)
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
    public static WorkShift createUpdatedEntity() {
        return new WorkShift()
            .shiftCode(UPDATED_SHIFT_CODE)
            .name(UPDATED_NAME)
            .shiftType(UPDATED_SHIFT_TYPE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .breakMinutes(UPDATED_BREAK_MINUTES)
            .crossesMidnight(UPDATED_CROSSES_MIDNIGHT)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        workShift = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkShift != null) {
            workShiftRepository.delete(insertedWorkShift);
            insertedWorkShift = null;
        }
    }

    @Test
    @Transactional
    void createWorkShift() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkShift
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);
        var returnedWorkShiftDTO = om.readValue(
            restWorkShiftMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkShiftDTO.class
        );

        // Validate the WorkShift in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkShift = workShiftMapper.toEntity(returnedWorkShiftDTO);
        assertWorkShiftUpdatableFieldsEquals(returnedWorkShift, getPersistedWorkShift(returnedWorkShift));

        insertedWorkShift = returnedWorkShift;
    }

    @Test
    @Transactional
    void createWorkShiftWithExistingId() throws Exception {
        // Create the WorkShift with an existing ID
        workShift.setId(1L);
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkShift in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkShiftCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workShift.setShiftCode(null);

        // Create the WorkShift, which fails.
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workShift.setName(null);

        // Create the WorkShift, which fails.
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkShiftTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workShift.setShiftType(null);

        // Create the WorkShift, which fails.
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStartTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workShift.setStartTime(null);

        // Create the WorkShift, which fails.
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEndTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workShift.setEndTime(null);

        // Create the WorkShift, which fails.
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBreakMinutesIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workShift.setBreakMinutes(null);

        // Create the WorkShift, which fails.
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCrossesMidnightIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workShift.setCrossesMidnight(null);

        // Create the WorkShift, which fails.
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActiveIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workShift.setActive(null);

        // Create the WorkShift, which fails.
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        restWorkShiftMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWorkShifts() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList
        restWorkShiftMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workShift.getId().intValue())))
            .andExpect(jsonPath("$.[*].shiftCode").value(hasItem(DEFAULT_SHIFT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].shiftType").value(hasItem(DEFAULT_SHIFT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(sameInstant(DEFAULT_START_TIME))))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(sameInstant(DEFAULT_END_TIME))))
            .andExpect(jsonPath("$.[*].breakMinutes").value(hasItem(DEFAULT_BREAK_MINUTES)))
            .andExpect(jsonPath("$.[*].crossesMidnight").value(hasItem(DEFAULT_CROSSES_MIDNIGHT)))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getWorkShift() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get the workShift
        restWorkShiftMockMvc
            .perform(get(ENTITY_API_URL_ID, workShift.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workShift.getId().intValue()))
            .andExpect(jsonPath("$.shiftCode").value(DEFAULT_SHIFT_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.shiftType").value(DEFAULT_SHIFT_TYPE.toString()))
            .andExpect(jsonPath("$.startTime").value(sameInstant(DEFAULT_START_TIME)))
            .andExpect(jsonPath("$.endTime").value(sameInstant(DEFAULT_END_TIME)))
            .andExpect(jsonPath("$.breakMinutes").value(DEFAULT_BREAK_MINUTES))
            .andExpect(jsonPath("$.crossesMidnight").value(DEFAULT_CROSSES_MIDNIGHT))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWorkShiftsByIdFiltering() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        Long id = workShift.getId();

        defaultWorkShiftFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWorkShiftFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWorkShiftFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByShiftCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where shiftCode equals to
        defaultWorkShiftFiltering("shiftCode.equals=" + DEFAULT_SHIFT_CODE, "shiftCode.equals=" + UPDATED_SHIFT_CODE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByShiftCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where shiftCode in
        defaultWorkShiftFiltering("shiftCode.in=" + DEFAULT_SHIFT_CODE + "," + UPDATED_SHIFT_CODE, "shiftCode.in=" + UPDATED_SHIFT_CODE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByShiftCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where shiftCode is not null
        defaultWorkShiftFiltering("shiftCode.specified=true", "shiftCode.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByShiftCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where shiftCode contains
        defaultWorkShiftFiltering("shiftCode.contains=" + DEFAULT_SHIFT_CODE, "shiftCode.contains=" + UPDATED_SHIFT_CODE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByShiftCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where shiftCode does not contain
        defaultWorkShiftFiltering("shiftCode.doesNotContain=" + UPDATED_SHIFT_CODE, "shiftCode.doesNotContain=" + DEFAULT_SHIFT_CODE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where name equals to
        defaultWorkShiftFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where name in
        defaultWorkShiftFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where name is not null
        defaultWorkShiftFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where name contains
        defaultWorkShiftFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where name does not contain
        defaultWorkShiftFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByShiftTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where shiftType equals to
        defaultWorkShiftFiltering("shiftType.equals=" + DEFAULT_SHIFT_TYPE, "shiftType.equals=" + UPDATED_SHIFT_TYPE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByShiftTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where shiftType in
        defaultWorkShiftFiltering("shiftType.in=" + DEFAULT_SHIFT_TYPE + "," + UPDATED_SHIFT_TYPE, "shiftType.in=" + UPDATED_SHIFT_TYPE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByShiftTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where shiftType is not null
        defaultWorkShiftFiltering("shiftType.specified=true", "shiftType.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByStartTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where startTime equals to
        defaultWorkShiftFiltering("startTime.equals=" + DEFAULT_START_TIME, "startTime.equals=" + UPDATED_START_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByStartTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where startTime in
        defaultWorkShiftFiltering("startTime.in=" + DEFAULT_START_TIME + "," + UPDATED_START_TIME, "startTime.in=" + UPDATED_START_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByStartTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where startTime is not null
        defaultWorkShiftFiltering("startTime.specified=true", "startTime.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByStartTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where startTime is greater than or equal to
        defaultWorkShiftFiltering(
            "startTime.greaterThanOrEqual=" + DEFAULT_START_TIME,
            "startTime.greaterThanOrEqual=" + UPDATED_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByStartTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where startTime is less than or equal to
        defaultWorkShiftFiltering("startTime.lessThanOrEqual=" + DEFAULT_START_TIME, "startTime.lessThanOrEqual=" + SMALLER_START_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByStartTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where startTime is less than
        defaultWorkShiftFiltering("startTime.lessThan=" + UPDATED_START_TIME, "startTime.lessThan=" + DEFAULT_START_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByStartTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where startTime is greater than
        defaultWorkShiftFiltering("startTime.greaterThan=" + SMALLER_START_TIME, "startTime.greaterThan=" + DEFAULT_START_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByEndTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where endTime equals to
        defaultWorkShiftFiltering("endTime.equals=" + DEFAULT_END_TIME, "endTime.equals=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByEndTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where endTime in
        defaultWorkShiftFiltering("endTime.in=" + DEFAULT_END_TIME + "," + UPDATED_END_TIME, "endTime.in=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByEndTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where endTime is not null
        defaultWorkShiftFiltering("endTime.specified=true", "endTime.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByEndTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where endTime is greater than or equal to
        defaultWorkShiftFiltering("endTime.greaterThanOrEqual=" + DEFAULT_END_TIME, "endTime.greaterThanOrEqual=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByEndTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where endTime is less than or equal to
        defaultWorkShiftFiltering("endTime.lessThanOrEqual=" + DEFAULT_END_TIME, "endTime.lessThanOrEqual=" + SMALLER_END_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByEndTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where endTime is less than
        defaultWorkShiftFiltering("endTime.lessThan=" + UPDATED_END_TIME, "endTime.lessThan=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByEndTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where endTime is greater than
        defaultWorkShiftFiltering("endTime.greaterThan=" + SMALLER_END_TIME, "endTime.greaterThan=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByBreakMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where breakMinutes equals to
        defaultWorkShiftFiltering("breakMinutes.equals=" + DEFAULT_BREAK_MINUTES, "breakMinutes.equals=" + UPDATED_BREAK_MINUTES);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByBreakMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where breakMinutes in
        defaultWorkShiftFiltering(
            "breakMinutes.in=" + DEFAULT_BREAK_MINUTES + "," + UPDATED_BREAK_MINUTES,
            "breakMinutes.in=" + UPDATED_BREAK_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByBreakMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where breakMinutes is not null
        defaultWorkShiftFiltering("breakMinutes.specified=true", "breakMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByBreakMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where breakMinutes is greater than or equal to
        defaultWorkShiftFiltering(
            "breakMinutes.greaterThanOrEqual=" + DEFAULT_BREAK_MINUTES,
            "breakMinutes.greaterThanOrEqual=" + UPDATED_BREAK_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByBreakMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where breakMinutes is less than or equal to
        defaultWorkShiftFiltering(
            "breakMinutes.lessThanOrEqual=" + DEFAULT_BREAK_MINUTES,
            "breakMinutes.lessThanOrEqual=" + SMALLER_BREAK_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByBreakMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where breakMinutes is less than
        defaultWorkShiftFiltering("breakMinutes.lessThan=" + UPDATED_BREAK_MINUTES, "breakMinutes.lessThan=" + DEFAULT_BREAK_MINUTES);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByBreakMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where breakMinutes is greater than
        defaultWorkShiftFiltering("breakMinutes.greaterThan=" + SMALLER_BREAK_MINUTES, "breakMinutes.greaterThan=" + DEFAULT_BREAK_MINUTES);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCrossesMidnightIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where crossesMidnight equals to
        defaultWorkShiftFiltering(
            "crossesMidnight.equals=" + DEFAULT_CROSSES_MIDNIGHT,
            "crossesMidnight.equals=" + UPDATED_CROSSES_MIDNIGHT
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCrossesMidnightIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where crossesMidnight in
        defaultWorkShiftFiltering(
            "crossesMidnight.in=" + DEFAULT_CROSSES_MIDNIGHT + "," + UPDATED_CROSSES_MIDNIGHT,
            "crossesMidnight.in=" + UPDATED_CROSSES_MIDNIGHT
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCrossesMidnightIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where crossesMidnight is not null
        defaultWorkShiftFiltering("crossesMidnight.specified=true", "crossesMidnight.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByActiveIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where active equals to
        defaultWorkShiftFiltering("active.equals=" + DEFAULT_ACTIVE, "active.equals=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByActiveIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where active in
        defaultWorkShiftFiltering("active.in=" + DEFAULT_ACTIVE + "," + UPDATED_ACTIVE, "active.in=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByActiveIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where active is not null
        defaultWorkShiftFiltering("active.specified=true", "active.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where createdBy equals to
        defaultWorkShiftFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where createdBy in
        defaultWorkShiftFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where createdBy is not null
        defaultWorkShiftFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where createdBy contains
        defaultWorkShiftFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where createdBy does not contain
        defaultWorkShiftFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where createdDate equals to
        defaultWorkShiftFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where createdDate in
        defaultWorkShiftFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where createdDate is not null
        defaultWorkShiftFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where lastModifiedBy equals to
        defaultWorkShiftFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllWorkShiftsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where lastModifiedBy in
        defaultWorkShiftFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where lastModifiedBy is not null
        defaultWorkShiftFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkShiftsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where lastModifiedBy contains
        defaultWorkShiftFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where lastModifiedBy does not contain
        defaultWorkShiftFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where lastModifiedDate equals to
        defaultWorkShiftFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where lastModifiedDate in
        defaultWorkShiftFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkShiftsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        // Get all the workShiftList where lastModifiedDate is not null
        defaultWorkShiftFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultWorkShiftFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWorkShiftShouldBeFound(shouldBeFound);
        defaultWorkShiftShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWorkShiftShouldBeFound(String filter) throws Exception {
        restWorkShiftMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workShift.getId().intValue())))
            .andExpect(jsonPath("$.[*].shiftCode").value(hasItem(DEFAULT_SHIFT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].shiftType").value(hasItem(DEFAULT_SHIFT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(sameInstant(DEFAULT_START_TIME))))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(sameInstant(DEFAULT_END_TIME))))
            .andExpect(jsonPath("$.[*].breakMinutes").value(hasItem(DEFAULT_BREAK_MINUTES)))
            .andExpect(jsonPath("$.[*].crossesMidnight").value(hasItem(DEFAULT_CROSSES_MIDNIGHT)))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWorkShiftMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWorkShiftShouldNotBeFound(String filter) throws Exception {
        restWorkShiftMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWorkShiftMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWorkShift() throws Exception {
        // Get the workShift
        restWorkShiftMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkShift() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workShift
        WorkShift updatedWorkShift = workShiftRepository.findById(workShift.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkShift are not directly saved in db
        em.detach(updatedWorkShift);
        updatedWorkShift
            .shiftCode(UPDATED_SHIFT_CODE)
            .name(UPDATED_NAME)
            .shiftType(UPDATED_SHIFT_TYPE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .breakMinutes(UPDATED_BREAK_MINUTES)
            .crossesMidnight(UPDATED_CROSSES_MIDNIGHT)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(updatedWorkShift);

        restWorkShiftMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workShiftDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workShiftDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkShift in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkShiftToMatchAllProperties(updatedWorkShift);
    }

    @Test
    @Transactional
    void putNonExistingWorkShift() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workShift.setId(longCount.incrementAndGet());

        // Create the WorkShift
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkShiftMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workShiftDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workShiftDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkShift in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkShift() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workShift.setId(longCount.incrementAndGet());

        // Create the WorkShift
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkShiftMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workShiftDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkShift in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkShift() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workShift.setId(longCount.incrementAndGet());

        // Create the WorkShift
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkShiftMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkShift in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkShiftWithPatch() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workShift using partial update
        WorkShift partialUpdatedWorkShift = new WorkShift();
        partialUpdatedWorkShift.setId(workShift.getId());

        partialUpdatedWorkShift.name(UPDATED_NAME).shiftType(UPDATED_SHIFT_TYPE).breakMinutes(UPDATED_BREAK_MINUTES);

        restWorkShiftMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkShift.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkShift))
            )
            .andExpect(status().isOk());

        // Validate the WorkShift in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkShiftUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkShift, workShift),
            getPersistedWorkShift(workShift)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkShiftWithPatch() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workShift using partial update
        WorkShift partialUpdatedWorkShift = new WorkShift();
        partialUpdatedWorkShift.setId(workShift.getId());

        partialUpdatedWorkShift
            .shiftCode(UPDATED_SHIFT_CODE)
            .name(UPDATED_NAME)
            .shiftType(UPDATED_SHIFT_TYPE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .breakMinutes(UPDATED_BREAK_MINUTES)
            .crossesMidnight(UPDATED_CROSSES_MIDNIGHT)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkShiftMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkShift.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkShift))
            )
            .andExpect(status().isOk());

        // Validate the WorkShift in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkShiftUpdatableFieldsEquals(partialUpdatedWorkShift, getPersistedWorkShift(partialUpdatedWorkShift));
    }

    @Test
    @Transactional
    void patchNonExistingWorkShift() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workShift.setId(longCount.incrementAndGet());

        // Create the WorkShift
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkShiftMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workShiftDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workShiftDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkShift in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkShift() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workShift.setId(longCount.incrementAndGet());

        // Create the WorkShift
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkShiftMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workShiftDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkShift in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkShift() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workShift.setId(longCount.incrementAndGet());

        // Create the WorkShift
        WorkShiftDTO workShiftDTO = workShiftMapper.toDto(workShift);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkShiftMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workShiftDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkShift in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkShift() throws Exception {
        // Initialize the database
        insertedWorkShift = workShiftRepository.saveAndFlush(workShift);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workShift
        restWorkShiftMockMvc
            .perform(delete(ENTITY_API_URL_ID, workShift.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workShiftRepository.count();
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

    protected WorkShift getPersistedWorkShift(WorkShift workShift) {
        return workShiftRepository.findById(workShift.getId()).orElseThrow();
    }

    protected void assertPersistedWorkShiftToMatchAllProperties(WorkShift expectedWorkShift) {
        assertWorkShiftAllPropertiesEquals(expectedWorkShift, getPersistedWorkShift(expectedWorkShift));
    }

    protected void assertPersistedWorkShiftToMatchUpdatableProperties(WorkShift expectedWorkShift) {
        assertWorkShiftAllUpdatablePropertiesEquals(expectedWorkShift, getPersistedWorkShift(expectedWorkShift));
    }
}
