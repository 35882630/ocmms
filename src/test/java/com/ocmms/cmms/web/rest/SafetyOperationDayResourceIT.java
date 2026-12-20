package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SafetyOperationDayAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SafetyOperationDay;
import com.ocmms.cmms.domain.enumeration.SafetyDayType;
import com.ocmms.cmms.repository.SafetyOperationDayRepository;
import com.ocmms.cmms.service.dto.SafetyOperationDayDTO;
import com.ocmms.cmms.service.mapper.SafetyOperationDayMapper;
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
 * Integration tests for the {@link SafetyOperationDayResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class SafetyOperationDayResourceIT {

    private static final SafetyDayType DEFAULT_SAFETY_DAY_TYPE = SafetyDayType.NOSHOW;
    private static final SafetyDayType UPDATED_SAFETY_DAY_TYPE = SafetyDayType.CURRENT;

    private static final ZonedDateTime DEFAULT_START_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_START_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_START_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Integer DEFAULT_DAYS = 1;
    private static final Integer UPDATED_DAYS = 2;
    private static final Integer SMALLER_DAYS = 1 - 1;

    private static final ZonedDateTime DEFAULT_END_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_END_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_END_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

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

    private static final String ENTITY_API_URL = "/api/safety-operation-days";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SafetyOperationDayRepository safetyOperationDayRepository;

    @Autowired
    private SafetyOperationDayMapper safetyOperationDayMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSafetyOperationDayMockMvc;

    private SafetyOperationDay safetyOperationDay;

    private SafetyOperationDay insertedSafetyOperationDay;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SafetyOperationDay createEntity() {
        return new SafetyOperationDay()
            .safetyDayType(DEFAULT_SAFETY_DAY_TYPE)
            .startDay(DEFAULT_START_DAY)
            .days(DEFAULT_DAYS)
            .endDay(DEFAULT_END_DAY)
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
    public static SafetyOperationDay createUpdatedEntity() {
        return new SafetyOperationDay()
            .safetyDayType(UPDATED_SAFETY_DAY_TYPE)
            .startDay(UPDATED_START_DAY)
            .days(UPDATED_DAYS)
            .endDay(UPDATED_END_DAY)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        safetyOperationDay = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSafetyOperationDay != null) {
            safetyOperationDayRepository.delete(insertedSafetyOperationDay);
            insertedSafetyOperationDay = null;
        }
    }

    @Test
    @Transactional
    void createSafetyOperationDay() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SafetyOperationDay
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(safetyOperationDay);
        var returnedSafetyOperationDayDTO = om.readValue(
            restSafetyOperationDayMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(safetyOperationDayDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SafetyOperationDayDTO.class
        );

        // Validate the SafetyOperationDay in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSafetyOperationDay = safetyOperationDayMapper.toEntity(returnedSafetyOperationDayDTO);
        assertSafetyOperationDayUpdatableFieldsEquals(
            returnedSafetyOperationDay,
            getPersistedSafetyOperationDay(returnedSafetyOperationDay)
        );

        insertedSafetyOperationDay = returnedSafetyOperationDay;
    }

    @Test
    @Transactional
    void createSafetyOperationDayWithExistingId() throws Exception {
        // Create the SafetyOperationDay with an existing ID
        safetyOperationDay.setId(1L);
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(safetyOperationDay);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSafetyOperationDayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(safetyOperationDayDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SafetyOperationDay in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDays() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList
        restSafetyOperationDayMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(safetyOperationDay.getId().intValue())))
            .andExpect(jsonPath("$.[*].safetyDayType").value(hasItem(DEFAULT_SAFETY_DAY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].startDay").value(hasItem(sameInstant(DEFAULT_START_DAY))))
            .andExpect(jsonPath("$.[*].days").value(hasItem(DEFAULT_DAYS)))
            .andExpect(jsonPath("$.[*].endDay").value(hasItem(sameInstant(DEFAULT_END_DAY))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getSafetyOperationDay() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get the safetyOperationDay
        restSafetyOperationDayMockMvc
            .perform(get(ENTITY_API_URL_ID, safetyOperationDay.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(safetyOperationDay.getId().intValue()))
            .andExpect(jsonPath("$.safetyDayType").value(DEFAULT_SAFETY_DAY_TYPE.toString()))
            .andExpect(jsonPath("$.startDay").value(sameInstant(DEFAULT_START_DAY)))
            .andExpect(jsonPath("$.days").value(DEFAULT_DAYS))
            .andExpect(jsonPath("$.endDay").value(sameInstant(DEFAULT_END_DAY)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getSafetyOperationDaysByIdFiltering() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        Long id = safetyOperationDay.getId();

        defaultSafetyOperationDayFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultSafetyOperationDayFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultSafetyOperationDayFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysBySafetyDayTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where safetyDayType equals to
        defaultSafetyOperationDayFiltering(
            "safetyDayType.equals=" + DEFAULT_SAFETY_DAY_TYPE,
            "safetyDayType.equals=" + UPDATED_SAFETY_DAY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysBySafetyDayTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where safetyDayType in
        defaultSafetyOperationDayFiltering(
            "safetyDayType.in=" + DEFAULT_SAFETY_DAY_TYPE + "," + UPDATED_SAFETY_DAY_TYPE,
            "safetyDayType.in=" + UPDATED_SAFETY_DAY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysBySafetyDayTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where safetyDayType is not null
        defaultSafetyOperationDayFiltering("safetyDayType.specified=true", "safetyDayType.specified=false");
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByStartDayIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where startDay equals to
        defaultSafetyOperationDayFiltering("startDay.equals=" + DEFAULT_START_DAY, "startDay.equals=" + UPDATED_START_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByStartDayIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where startDay in
        defaultSafetyOperationDayFiltering(
            "startDay.in=" + DEFAULT_START_DAY + "," + UPDATED_START_DAY,
            "startDay.in=" + UPDATED_START_DAY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByStartDayIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where startDay is not null
        defaultSafetyOperationDayFiltering("startDay.specified=true", "startDay.specified=false");
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByStartDayIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where startDay is greater than or equal to
        defaultSafetyOperationDayFiltering(
            "startDay.greaterThanOrEqual=" + DEFAULT_START_DAY,
            "startDay.greaterThanOrEqual=" + UPDATED_START_DAY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByStartDayIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where startDay is less than or equal to
        defaultSafetyOperationDayFiltering(
            "startDay.lessThanOrEqual=" + DEFAULT_START_DAY,
            "startDay.lessThanOrEqual=" + SMALLER_START_DAY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByStartDayIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where startDay is less than
        defaultSafetyOperationDayFiltering("startDay.lessThan=" + UPDATED_START_DAY, "startDay.lessThan=" + DEFAULT_START_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByStartDayIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where startDay is greater than
        defaultSafetyOperationDayFiltering("startDay.greaterThan=" + SMALLER_START_DAY, "startDay.greaterThan=" + DEFAULT_START_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByDaysIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where days equals to
        defaultSafetyOperationDayFiltering("days.equals=" + DEFAULT_DAYS, "days.equals=" + UPDATED_DAYS);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByDaysIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where days in
        defaultSafetyOperationDayFiltering("days.in=" + DEFAULT_DAYS + "," + UPDATED_DAYS, "days.in=" + UPDATED_DAYS);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByDaysIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where days is not null
        defaultSafetyOperationDayFiltering("days.specified=true", "days.specified=false");
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByDaysIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where days is greater than or equal to
        defaultSafetyOperationDayFiltering("days.greaterThanOrEqual=" + DEFAULT_DAYS, "days.greaterThanOrEqual=" + UPDATED_DAYS);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByDaysIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where days is less than or equal to
        defaultSafetyOperationDayFiltering("days.lessThanOrEqual=" + DEFAULT_DAYS, "days.lessThanOrEqual=" + SMALLER_DAYS);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByDaysIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where days is less than
        defaultSafetyOperationDayFiltering("days.lessThan=" + UPDATED_DAYS, "days.lessThan=" + DEFAULT_DAYS);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByDaysIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where days is greater than
        defaultSafetyOperationDayFiltering("days.greaterThan=" + SMALLER_DAYS, "days.greaterThan=" + DEFAULT_DAYS);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByEndDayIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where endDay equals to
        defaultSafetyOperationDayFiltering("endDay.equals=" + DEFAULT_END_DAY, "endDay.equals=" + UPDATED_END_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByEndDayIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where endDay in
        defaultSafetyOperationDayFiltering("endDay.in=" + DEFAULT_END_DAY + "," + UPDATED_END_DAY, "endDay.in=" + UPDATED_END_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByEndDayIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where endDay is not null
        defaultSafetyOperationDayFiltering("endDay.specified=true", "endDay.specified=false");
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByEndDayIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where endDay is greater than or equal to
        defaultSafetyOperationDayFiltering("endDay.greaterThanOrEqual=" + DEFAULT_END_DAY, "endDay.greaterThanOrEqual=" + UPDATED_END_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByEndDayIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where endDay is less than or equal to
        defaultSafetyOperationDayFiltering("endDay.lessThanOrEqual=" + DEFAULT_END_DAY, "endDay.lessThanOrEqual=" + SMALLER_END_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByEndDayIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where endDay is less than
        defaultSafetyOperationDayFiltering("endDay.lessThan=" + UPDATED_END_DAY, "endDay.lessThan=" + DEFAULT_END_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByEndDayIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where endDay is greater than
        defaultSafetyOperationDayFiltering("endDay.greaterThan=" + SMALLER_END_DAY, "endDay.greaterThan=" + DEFAULT_END_DAY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where memo equals to
        defaultSafetyOperationDayFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where memo in
        defaultSafetyOperationDayFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where memo is not null
        defaultSafetyOperationDayFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where memo contains
        defaultSafetyOperationDayFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where memo does not contain
        defaultSafetyOperationDayFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where createdBy equals to
        defaultSafetyOperationDayFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where createdBy in
        defaultSafetyOperationDayFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where createdBy is not null
        defaultSafetyOperationDayFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where createdBy contains
        defaultSafetyOperationDayFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where createdBy does not contain
        defaultSafetyOperationDayFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where createdDate equals to
        defaultSafetyOperationDayFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where createdDate in
        defaultSafetyOperationDayFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where createdDate is not null
        defaultSafetyOperationDayFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where lastModifiedBy equals to
        defaultSafetyOperationDayFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where lastModifiedBy in
        defaultSafetyOperationDayFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where lastModifiedBy is not null
        defaultSafetyOperationDayFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where lastModifiedBy contains
        defaultSafetyOperationDayFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where lastModifiedBy does not contain
        defaultSafetyOperationDayFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where lastModifiedDate equals to
        defaultSafetyOperationDayFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where lastModifiedDate in
        defaultSafetyOperationDayFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSafetyOperationDaysByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        // Get all the safetyOperationDayList where lastModifiedDate is not null
        defaultSafetyOperationDayFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultSafetyOperationDayFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultSafetyOperationDayShouldBeFound(shouldBeFound);
        defaultSafetyOperationDayShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSafetyOperationDayShouldBeFound(String filter) throws Exception {
        restSafetyOperationDayMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(safetyOperationDay.getId().intValue())))
            .andExpect(jsonPath("$.[*].safetyDayType").value(hasItem(DEFAULT_SAFETY_DAY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].startDay").value(hasItem(sameInstant(DEFAULT_START_DAY))))
            .andExpect(jsonPath("$.[*].days").value(hasItem(DEFAULT_DAYS)))
            .andExpect(jsonPath("$.[*].endDay").value(hasItem(sameInstant(DEFAULT_END_DAY))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restSafetyOperationDayMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSafetyOperationDayShouldNotBeFound(String filter) throws Exception {
        restSafetyOperationDayMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSafetyOperationDayMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSafetyOperationDay() throws Exception {
        // Get the safetyOperationDay
        restSafetyOperationDayMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSafetyOperationDay() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the safetyOperationDay
        SafetyOperationDay updatedSafetyOperationDay = safetyOperationDayRepository.findById(safetyOperationDay.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSafetyOperationDay are not directly saved in db
        em.detach(updatedSafetyOperationDay);
        updatedSafetyOperationDay
            .safetyDayType(UPDATED_SAFETY_DAY_TYPE)
            .startDay(UPDATED_START_DAY)
            .days(UPDATED_DAYS)
            .endDay(UPDATED_END_DAY)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(updatedSafetyOperationDay);

        restSafetyOperationDayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, safetyOperationDayDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(safetyOperationDayDTO))
            )
            .andExpect(status().isOk());

        // Validate the SafetyOperationDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSafetyOperationDayToMatchAllProperties(updatedSafetyOperationDay);
    }

    @Test
    @Transactional
    void putNonExistingSafetyOperationDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        safetyOperationDay.setId(longCount.incrementAndGet());

        // Create the SafetyOperationDay
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(safetyOperationDay);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSafetyOperationDayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, safetyOperationDayDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(safetyOperationDayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SafetyOperationDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSafetyOperationDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        safetyOperationDay.setId(longCount.incrementAndGet());

        // Create the SafetyOperationDay
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(safetyOperationDay);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSafetyOperationDayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(safetyOperationDayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SafetyOperationDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSafetyOperationDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        safetyOperationDay.setId(longCount.incrementAndGet());

        // Create the SafetyOperationDay
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(safetyOperationDay);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSafetyOperationDayMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(safetyOperationDayDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SafetyOperationDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSafetyOperationDayWithPatch() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the safetyOperationDay using partial update
        SafetyOperationDay partialUpdatedSafetyOperationDay = new SafetyOperationDay();
        partialUpdatedSafetyOperationDay.setId(safetyOperationDay.getId());

        partialUpdatedSafetyOperationDay
            .safetyDayType(UPDATED_SAFETY_DAY_TYPE)
            .days(UPDATED_DAYS)
            .memo(UPDATED_MEMO)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSafetyOperationDayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSafetyOperationDay.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSafetyOperationDay))
            )
            .andExpect(status().isOk());

        // Validate the SafetyOperationDay in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSafetyOperationDayUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSafetyOperationDay, safetyOperationDay),
            getPersistedSafetyOperationDay(safetyOperationDay)
        );
    }

    @Test
    @Transactional
    void fullUpdateSafetyOperationDayWithPatch() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the safetyOperationDay using partial update
        SafetyOperationDay partialUpdatedSafetyOperationDay = new SafetyOperationDay();
        partialUpdatedSafetyOperationDay.setId(safetyOperationDay.getId());

        partialUpdatedSafetyOperationDay
            .safetyDayType(UPDATED_SAFETY_DAY_TYPE)
            .startDay(UPDATED_START_DAY)
            .days(UPDATED_DAYS)
            .endDay(UPDATED_END_DAY)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSafetyOperationDayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSafetyOperationDay.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSafetyOperationDay))
            )
            .andExpect(status().isOk());

        // Validate the SafetyOperationDay in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSafetyOperationDayUpdatableFieldsEquals(
            partialUpdatedSafetyOperationDay,
            getPersistedSafetyOperationDay(partialUpdatedSafetyOperationDay)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSafetyOperationDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        safetyOperationDay.setId(longCount.incrementAndGet());

        // Create the SafetyOperationDay
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(safetyOperationDay);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSafetyOperationDayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, safetyOperationDayDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(safetyOperationDayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SafetyOperationDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSafetyOperationDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        safetyOperationDay.setId(longCount.incrementAndGet());

        // Create the SafetyOperationDay
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(safetyOperationDay);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSafetyOperationDayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(safetyOperationDayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SafetyOperationDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSafetyOperationDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        safetyOperationDay.setId(longCount.incrementAndGet());

        // Create the SafetyOperationDay
        SafetyOperationDayDTO safetyOperationDayDTO = safetyOperationDayMapper.toDto(safetyOperationDay);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSafetyOperationDayMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(safetyOperationDayDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SafetyOperationDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSafetyOperationDay() throws Exception {
        // Initialize the database
        insertedSafetyOperationDay = safetyOperationDayRepository.saveAndFlush(safetyOperationDay);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the safetyOperationDay
        restSafetyOperationDayMockMvc
            .perform(delete(ENTITY_API_URL_ID, safetyOperationDay.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return safetyOperationDayRepository.count();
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

    protected SafetyOperationDay getPersistedSafetyOperationDay(SafetyOperationDay safetyOperationDay) {
        return safetyOperationDayRepository.findById(safetyOperationDay.getId()).orElseThrow();
    }

    protected void assertPersistedSafetyOperationDayToMatchAllProperties(SafetyOperationDay expectedSafetyOperationDay) {
        assertSafetyOperationDayAllPropertiesEquals(expectedSafetyOperationDay, getPersistedSafetyOperationDay(expectedSafetyOperationDay));
    }

    protected void assertPersistedSafetyOperationDayToMatchUpdatableProperties(SafetyOperationDay expectedSafetyOperationDay) {
        assertSafetyOperationDayAllUpdatablePropertiesEquals(
            expectedSafetyOperationDay,
            getPersistedSafetyOperationDay(expectedSafetyOperationDay)
        );
    }
}
