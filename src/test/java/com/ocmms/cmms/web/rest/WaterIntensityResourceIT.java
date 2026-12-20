package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WaterIntensityAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.WaterIntensity;
import com.ocmms.cmms.repository.WaterIntensityRepository;
import com.ocmms.cmms.service.WaterIntensityService;
import com.ocmms.cmms.service.dto.WaterIntensityDTO;
import com.ocmms.cmms.service.mapper.WaterIntensityMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link WaterIntensityResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WaterIntensityResourceIT {

    private static final BigDecimal DEFAULT_RESULT_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_RESULT_VALUE = new BigDecimal(2);
    private static final BigDecimal SMALLER_RESULT_VALUE = new BigDecimal(1 - 1);

    private static final ZonedDateTime DEFAULT_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_DATA_RECORD_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_CONSUMPTION_M_3 = new BigDecimal(1);
    private static final BigDecimal UPDATED_CONSUMPTION_M_3 = new BigDecimal(2);
    private static final BigDecimal SMALLER_CONSUMPTION_M_3 = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_PRODUCTION_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_PRODUCTION_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_PRODUCTION_QUANTITY = new BigDecimal(1 - 1);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/water-intensities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WaterIntensityRepository waterIntensityRepository;

    @Mock
    private WaterIntensityRepository waterIntensityRepositoryMock;

    @Autowired
    private WaterIntensityMapper waterIntensityMapper;

    @Mock
    private WaterIntensityService waterIntensityServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWaterIntensityMockMvc;

    private WaterIntensity waterIntensity;

    private WaterIntensity insertedWaterIntensity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WaterIntensity createEntity() {
        return new WaterIntensity()
            .resultValue(DEFAULT_RESULT_VALUE)
            .dataRecordTime(DEFAULT_DATA_RECORD_TIME)
            .memo(DEFAULT_MEMO)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .consumptionM3(DEFAULT_CONSUMPTION_M_3)
            .productionQuantity(DEFAULT_PRODUCTION_QUANTITY)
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
    public static WaterIntensity createUpdatedEntity() {
        return new WaterIntensity()
            .resultValue(UPDATED_RESULT_VALUE)
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .memo(UPDATED_MEMO)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .consumptionM3(UPDATED_CONSUMPTION_M_3)
            .productionQuantity(UPDATED_PRODUCTION_QUANTITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        waterIntensity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedWaterIntensity != null) {
            waterIntensityRepository.delete(insertedWaterIntensity);
            insertedWaterIntensity = null;
        }
    }

    @Test
    @Transactional
    void createWaterIntensity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WaterIntensity
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(waterIntensity);
        var returnedWaterIntensityDTO = om.readValue(
            restWaterIntensityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterIntensityDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WaterIntensityDTO.class
        );

        // Validate the WaterIntensity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWaterIntensity = waterIntensityMapper.toEntity(returnedWaterIntensityDTO);
        assertWaterIntensityUpdatableFieldsEquals(returnedWaterIntensity, getPersistedWaterIntensity(returnedWaterIntensity));

        insertedWaterIntensity = returnedWaterIntensity;
    }

    @Test
    @Transactional
    void createWaterIntensityWithExistingId() throws Exception {
        // Create the WaterIntensity with an existing ID
        waterIntensity.setId(1L);
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(waterIntensity);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWaterIntensityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterIntensityDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WaterIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllWaterIntensities() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList
        restWaterIntensityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(waterIntensity.getId().intValue())))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].consumptionM3").value(hasItem(sameNumber(DEFAULT_CONSUMPTION_M_3))))
            .andExpect(jsonPath("$.[*].productionQuantity").value(hasItem(sameNumber(DEFAULT_PRODUCTION_QUANTITY))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWaterIntensitiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(waterIntensityServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWaterIntensityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(waterIntensityServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWaterIntensitiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(waterIntensityServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWaterIntensityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(waterIntensityRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWaterIntensity() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get the waterIntensity
        restWaterIntensityMockMvc
            .perform(get(ENTITY_API_URL_ID, waterIntensity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(waterIntensity.getId().intValue()))
            .andExpect(jsonPath("$.resultValue").value(sameNumber(DEFAULT_RESULT_VALUE)))
            .andExpect(jsonPath("$.dataRecordTime").value(sameInstant(DEFAULT_DATA_RECORD_TIME)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.periodStart").value(sameInstant(DEFAULT_PERIOD_START)))
            .andExpect(jsonPath("$.periodEnd").value(sameInstant(DEFAULT_PERIOD_END)))
            .andExpect(jsonPath("$.consumptionM3").value(sameNumber(DEFAULT_CONSUMPTION_M_3)))
            .andExpect(jsonPath("$.productionQuantity").value(sameNumber(DEFAULT_PRODUCTION_QUANTITY)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWaterIntensitiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        Long id = waterIntensity.getId();

        defaultWaterIntensityFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWaterIntensityFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWaterIntensityFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where resultValue equals to
        defaultWaterIntensityFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where resultValue in
        defaultWaterIntensityFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where resultValue is not null
        defaultWaterIntensityFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where resultValue is greater than or equal to
        defaultWaterIntensityFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where resultValue is less than or equal to
        defaultWaterIntensityFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where resultValue is less than
        defaultWaterIntensityFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where resultValue is greater than
        defaultWaterIntensityFiltering(
            "resultValue.greaterThan=" + SMALLER_RESULT_VALUE,
            "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where dataRecordTime equals to
        defaultWaterIntensityFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where dataRecordTime in
        defaultWaterIntensityFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where dataRecordTime is not null
        defaultWaterIntensityFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where dataRecordTime is greater than or equal to
        defaultWaterIntensityFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where dataRecordTime is less than or equal to
        defaultWaterIntensityFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where dataRecordTime is less than
        defaultWaterIntensityFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where dataRecordTime is greater than
        defaultWaterIntensityFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where memo equals to
        defaultWaterIntensityFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where memo in
        defaultWaterIntensityFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where memo is not null
        defaultWaterIntensityFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where memo contains
        defaultWaterIntensityFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where memo does not contain
        defaultWaterIntensityFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodStart equals to
        defaultWaterIntensityFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodStart in
        defaultWaterIntensityFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodStart is not null
        defaultWaterIntensityFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodStart is greater than or equal to
        defaultWaterIntensityFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodStart is less than or equal to
        defaultWaterIntensityFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodStart is less than
        defaultWaterIntensityFiltering("periodStart.lessThan=" + UPDATED_PERIOD_START, "periodStart.lessThan=" + DEFAULT_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodStart is greater than
        defaultWaterIntensityFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodEnd equals to
        defaultWaterIntensityFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodEnd in
        defaultWaterIntensityFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodEnd is not null
        defaultWaterIntensityFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodEnd is greater than or equal to
        defaultWaterIntensityFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodEnd is less than or equal to
        defaultWaterIntensityFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodEnd is less than
        defaultWaterIntensityFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where periodEnd is greater than
        defaultWaterIntensityFiltering("periodEnd.greaterThan=" + SMALLER_PERIOD_END, "periodEnd.greaterThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByConsumptionM3IsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where consumptionM3 equals to
        defaultWaterIntensityFiltering(
            "consumptionM3.equals=" + DEFAULT_CONSUMPTION_M_3,
            "consumptionM3.equals=" + UPDATED_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByConsumptionM3IsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where consumptionM3 in
        defaultWaterIntensityFiltering(
            "consumptionM3.in=" + DEFAULT_CONSUMPTION_M_3 + "," + UPDATED_CONSUMPTION_M_3,
            "consumptionM3.in=" + UPDATED_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByConsumptionM3IsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where consumptionM3 is not null
        defaultWaterIntensityFiltering("consumptionM3.specified=true", "consumptionM3.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByConsumptionM3IsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where consumptionM3 is greater than or equal to
        defaultWaterIntensityFiltering(
            "consumptionM3.greaterThanOrEqual=" + DEFAULT_CONSUMPTION_M_3,
            "consumptionM3.greaterThanOrEqual=" + UPDATED_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByConsumptionM3IsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where consumptionM3 is less than or equal to
        defaultWaterIntensityFiltering(
            "consumptionM3.lessThanOrEqual=" + DEFAULT_CONSUMPTION_M_3,
            "consumptionM3.lessThanOrEqual=" + SMALLER_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByConsumptionM3IsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where consumptionM3 is less than
        defaultWaterIntensityFiltering(
            "consumptionM3.lessThan=" + UPDATED_CONSUMPTION_M_3,
            "consumptionM3.lessThan=" + DEFAULT_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByConsumptionM3IsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where consumptionM3 is greater than
        defaultWaterIntensityFiltering(
            "consumptionM3.greaterThan=" + SMALLER_CONSUMPTION_M_3,
            "consumptionM3.greaterThan=" + DEFAULT_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByProductionQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where productionQuantity equals to
        defaultWaterIntensityFiltering(
            "productionQuantity.equals=" + DEFAULT_PRODUCTION_QUANTITY,
            "productionQuantity.equals=" + UPDATED_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByProductionQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where productionQuantity in
        defaultWaterIntensityFiltering(
            "productionQuantity.in=" + DEFAULT_PRODUCTION_QUANTITY + "," + UPDATED_PRODUCTION_QUANTITY,
            "productionQuantity.in=" + UPDATED_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByProductionQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where productionQuantity is not null
        defaultWaterIntensityFiltering("productionQuantity.specified=true", "productionQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByProductionQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where productionQuantity is greater than or equal to
        defaultWaterIntensityFiltering(
            "productionQuantity.greaterThanOrEqual=" + DEFAULT_PRODUCTION_QUANTITY,
            "productionQuantity.greaterThanOrEqual=" + UPDATED_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByProductionQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where productionQuantity is less than or equal to
        defaultWaterIntensityFiltering(
            "productionQuantity.lessThanOrEqual=" + DEFAULT_PRODUCTION_QUANTITY,
            "productionQuantity.lessThanOrEqual=" + SMALLER_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByProductionQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where productionQuantity is less than
        defaultWaterIntensityFiltering(
            "productionQuantity.lessThan=" + UPDATED_PRODUCTION_QUANTITY,
            "productionQuantity.lessThan=" + DEFAULT_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByProductionQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where productionQuantity is greater than
        defaultWaterIntensityFiltering(
            "productionQuantity.greaterThan=" + SMALLER_PRODUCTION_QUANTITY,
            "productionQuantity.greaterThan=" + DEFAULT_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where createdBy equals to
        defaultWaterIntensityFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where createdBy in
        defaultWaterIntensityFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where createdBy is not null
        defaultWaterIntensityFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where createdBy contains
        defaultWaterIntensityFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where createdBy does not contain
        defaultWaterIntensityFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where createdDate equals to
        defaultWaterIntensityFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where createdDate in
        defaultWaterIntensityFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where createdDate is not null
        defaultWaterIntensityFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where lastModifiedBy equals to
        defaultWaterIntensityFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where lastModifiedBy in
        defaultWaterIntensityFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where lastModifiedBy is not null
        defaultWaterIntensityFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where lastModifiedBy contains
        defaultWaterIntensityFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where lastModifiedBy does not contain
        defaultWaterIntensityFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where lastModifiedDate equals to
        defaultWaterIntensityFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where lastModifiedDate in
        defaultWaterIntensityFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        // Get all the waterIntensityList where lastModifiedDate is not null
        defaultWaterIntensityFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            waterIntensityRepository.saveAndFlush(waterIntensity);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        waterIntensity.setPlantSection(plantSection);
        waterIntensityRepository.saveAndFlush(waterIntensity);
        Long plantSectionId = plantSection.getId();
        // Get all the waterIntensityList where plantSection equals to plantSectionId
        defaultWaterIntensityShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the waterIntensityList where plantSection equals to (plantSectionId + 1)
        defaultWaterIntensityShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            waterIntensityRepository.saveAndFlush(waterIntensity);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        waterIntensity.setUom(uom);
        waterIntensityRepository.saveAndFlush(waterIntensity);
        Long uomId = uom.getId();
        // Get all the waterIntensityList where uom equals to uomId
        defaultWaterIntensityShouldBeFound("uomId.equals=" + uomId);

        // Get all the waterIntensityList where uom equals to (uomId + 1)
        defaultWaterIntensityShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllWaterIntensitiesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            waterIntensityRepository.saveAndFlush(waterIntensity);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        waterIntensity.setDashboardSubTopic(dashboardSubTopic);
        waterIntensityRepository.saveAndFlush(waterIntensity);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the waterIntensityList where dashboardSubTopic equals to dashboardSubTopicId
        defaultWaterIntensityShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the waterIntensityList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultWaterIntensityShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultWaterIntensityFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWaterIntensityShouldBeFound(shouldBeFound);
        defaultWaterIntensityShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWaterIntensityShouldBeFound(String filter) throws Exception {
        restWaterIntensityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(waterIntensity.getId().intValue())))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].consumptionM3").value(hasItem(sameNumber(DEFAULT_CONSUMPTION_M_3))))
            .andExpect(jsonPath("$.[*].productionQuantity").value(hasItem(sameNumber(DEFAULT_PRODUCTION_QUANTITY))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWaterIntensityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWaterIntensityShouldNotBeFound(String filter) throws Exception {
        restWaterIntensityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWaterIntensityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWaterIntensity() throws Exception {
        // Get the waterIntensity
        restWaterIntensityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWaterIntensity() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the waterIntensity
        WaterIntensity updatedWaterIntensity = waterIntensityRepository.findById(waterIntensity.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWaterIntensity are not directly saved in db
        em.detach(updatedWaterIntensity);
        updatedWaterIntensity
            .resultValue(UPDATED_RESULT_VALUE)
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .memo(UPDATED_MEMO)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .consumptionM3(UPDATED_CONSUMPTION_M_3)
            .productionQuantity(UPDATED_PRODUCTION_QUANTITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(updatedWaterIntensity);

        restWaterIntensityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, waterIntensityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(waterIntensityDTO))
            )
            .andExpect(status().isOk());

        // Validate the WaterIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWaterIntensityToMatchAllProperties(updatedWaterIntensity);
    }

    @Test
    @Transactional
    void putNonExistingWaterIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterIntensity.setId(longCount.incrementAndGet());

        // Create the WaterIntensity
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(waterIntensity);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWaterIntensityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, waterIntensityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(waterIntensityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WaterIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWaterIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterIntensity.setId(longCount.incrementAndGet());

        // Create the WaterIntensity
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(waterIntensity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWaterIntensityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(waterIntensityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WaterIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWaterIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterIntensity.setId(longCount.incrementAndGet());

        // Create the WaterIntensity
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(waterIntensity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWaterIntensityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterIntensityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WaterIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWaterIntensityWithPatch() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the waterIntensity using partial update
        WaterIntensity partialUpdatedWaterIntensity = new WaterIntensity();
        partialUpdatedWaterIntensity.setId(waterIntensity.getId());

        partialUpdatedWaterIntensity
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .consumptionM3(UPDATED_CONSUMPTION_M_3)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWaterIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWaterIntensity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWaterIntensity))
            )
            .andExpect(status().isOk());

        // Validate the WaterIntensity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWaterIntensityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWaterIntensity, waterIntensity),
            getPersistedWaterIntensity(waterIntensity)
        );
    }

    @Test
    @Transactional
    void fullUpdateWaterIntensityWithPatch() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the waterIntensity using partial update
        WaterIntensity partialUpdatedWaterIntensity = new WaterIntensity();
        partialUpdatedWaterIntensity.setId(waterIntensity.getId());

        partialUpdatedWaterIntensity
            .resultValue(UPDATED_RESULT_VALUE)
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .memo(UPDATED_MEMO)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .consumptionM3(UPDATED_CONSUMPTION_M_3)
            .productionQuantity(UPDATED_PRODUCTION_QUANTITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWaterIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWaterIntensity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWaterIntensity))
            )
            .andExpect(status().isOk());

        // Validate the WaterIntensity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWaterIntensityUpdatableFieldsEquals(partialUpdatedWaterIntensity, getPersistedWaterIntensity(partialUpdatedWaterIntensity));
    }

    @Test
    @Transactional
    void patchNonExistingWaterIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterIntensity.setId(longCount.incrementAndGet());

        // Create the WaterIntensity
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(waterIntensity);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWaterIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, waterIntensityDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(waterIntensityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WaterIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWaterIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterIntensity.setId(longCount.incrementAndGet());

        // Create the WaterIntensity
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(waterIntensity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWaterIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(waterIntensityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WaterIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWaterIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterIntensity.setId(longCount.incrementAndGet());

        // Create the WaterIntensity
        WaterIntensityDTO waterIntensityDTO = waterIntensityMapper.toDto(waterIntensity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWaterIntensityMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(waterIntensityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WaterIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWaterIntensity() throws Exception {
        // Initialize the database
        insertedWaterIntensity = waterIntensityRepository.saveAndFlush(waterIntensity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the waterIntensity
        restWaterIntensityMockMvc
            .perform(delete(ENTITY_API_URL_ID, waterIntensity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return waterIntensityRepository.count();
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

    protected WaterIntensity getPersistedWaterIntensity(WaterIntensity waterIntensity) {
        return waterIntensityRepository.findById(waterIntensity.getId()).orElseThrow();
    }

    protected void assertPersistedWaterIntensityToMatchAllProperties(WaterIntensity expectedWaterIntensity) {
        assertWaterIntensityAllPropertiesEquals(expectedWaterIntensity, getPersistedWaterIntensity(expectedWaterIntensity));
    }

    protected void assertPersistedWaterIntensityToMatchUpdatableProperties(WaterIntensity expectedWaterIntensity) {
        assertWaterIntensityAllUpdatablePropertiesEquals(expectedWaterIntensity, getPersistedWaterIntensity(expectedWaterIntensity));
    }
}
