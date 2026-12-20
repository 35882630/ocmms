package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ElectricityIntensityAsserts.*;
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
import com.ocmms.cmms.domain.ElectricityIntensity;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.ElectricityIntensityRepository;
import com.ocmms.cmms.service.ElectricityIntensityService;
import com.ocmms.cmms.service.dto.ElectricityIntensityDTO;
import com.ocmms.cmms.service.mapper.ElectricityIntensityMapper;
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
 * Integration tests for the {@link ElectricityIntensityResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ElectricityIntensityResourceIT {

    private static final ZonedDateTime DEFAULT_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_DATA_RECORD_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_RESULT_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_RESULT_VALUE = new BigDecimal(2);
    private static final BigDecimal SMALLER_RESULT_VALUE = new BigDecimal(1 - 1);

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_CONSUMPTION_KWH = new BigDecimal(1);
    private static final BigDecimal UPDATED_CONSUMPTION_KWH = new BigDecimal(2);
    private static final BigDecimal SMALLER_CONSUMPTION_KWH = new BigDecimal(1 - 1);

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

    private static final String ENTITY_API_URL = "/api/electricity-intensities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ElectricityIntensityRepository electricityIntensityRepository;

    @Mock
    private ElectricityIntensityRepository electricityIntensityRepositoryMock;

    @Autowired
    private ElectricityIntensityMapper electricityIntensityMapper;

    @Mock
    private ElectricityIntensityService electricityIntensityServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restElectricityIntensityMockMvc;

    private ElectricityIntensity electricityIntensity;

    private ElectricityIntensity insertedElectricityIntensity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ElectricityIntensity createEntity() {
        return new ElectricityIntensity()
            .dataRecordTime(DEFAULT_DATA_RECORD_TIME)
            .resultValue(DEFAULT_RESULT_VALUE)
            .memo(DEFAULT_MEMO)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .consumptionKwh(DEFAULT_CONSUMPTION_KWH)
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
    public static ElectricityIntensity createUpdatedEntity() {
        return new ElectricityIntensity()
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .consumptionKwh(UPDATED_CONSUMPTION_KWH)
            .productionQuantity(UPDATED_PRODUCTION_QUANTITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        electricityIntensity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedElectricityIntensity != null) {
            electricityIntensityRepository.delete(insertedElectricityIntensity);
            insertedElectricityIntensity = null;
        }
    }

    @Test
    @Transactional
    void createElectricityIntensity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ElectricityIntensity
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(electricityIntensity);
        var returnedElectricityIntensityDTO = om.readValue(
            restElectricityIntensityMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricityIntensityDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ElectricityIntensityDTO.class
        );

        // Validate the ElectricityIntensity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedElectricityIntensity = electricityIntensityMapper.toEntity(returnedElectricityIntensityDTO);
        assertElectricityIntensityUpdatableFieldsEquals(
            returnedElectricityIntensity,
            getPersistedElectricityIntensity(returnedElectricityIntensity)
        );

        insertedElectricityIntensity = returnedElectricityIntensity;
    }

    @Test
    @Transactional
    void createElectricityIntensityWithExistingId() throws Exception {
        // Create the ElectricityIntensity with an existing ID
        electricityIntensity.setId(1L);
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(electricityIntensity);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restElectricityIntensityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricityIntensityDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ElectricityIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllElectricityIntensities() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList
        restElectricityIntensityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(electricityIntensity.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].consumptionKwh").value(hasItem(sameNumber(DEFAULT_CONSUMPTION_KWH))))
            .andExpect(jsonPath("$.[*].productionQuantity").value(hasItem(sameNumber(DEFAULT_PRODUCTION_QUANTITY))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllElectricityIntensitiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(electricityIntensityServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restElectricityIntensityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(electricityIntensityServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllElectricityIntensitiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(electricityIntensityServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restElectricityIntensityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(electricityIntensityRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getElectricityIntensity() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get the electricityIntensity
        restElectricityIntensityMockMvc
            .perform(get(ENTITY_API_URL_ID, electricityIntensity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(electricityIntensity.getId().intValue()))
            .andExpect(jsonPath("$.dataRecordTime").value(sameInstant(DEFAULT_DATA_RECORD_TIME)))
            .andExpect(jsonPath("$.resultValue").value(sameNumber(DEFAULT_RESULT_VALUE)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.periodStart").value(sameInstant(DEFAULT_PERIOD_START)))
            .andExpect(jsonPath("$.periodEnd").value(sameInstant(DEFAULT_PERIOD_END)))
            .andExpect(jsonPath("$.consumptionKwh").value(sameNumber(DEFAULT_CONSUMPTION_KWH)))
            .andExpect(jsonPath("$.productionQuantity").value(sameNumber(DEFAULT_PRODUCTION_QUANTITY)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getElectricityIntensitiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        Long id = electricityIntensity.getId();

        defaultElectricityIntensityFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultElectricityIntensityFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultElectricityIntensityFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where dataRecordTime equals to
        defaultElectricityIntensityFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where dataRecordTime in
        defaultElectricityIntensityFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where dataRecordTime is not null
        defaultElectricityIntensityFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where dataRecordTime is greater than or equal to
        defaultElectricityIntensityFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where dataRecordTime is less than or equal to
        defaultElectricityIntensityFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where dataRecordTime is less than
        defaultElectricityIntensityFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where dataRecordTime is greater than
        defaultElectricityIntensityFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where resultValue equals to
        defaultElectricityIntensityFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where resultValue in
        defaultElectricityIntensityFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where resultValue is not null
        defaultElectricityIntensityFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where resultValue is greater than or equal to
        defaultElectricityIntensityFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where resultValue is less than or equal to
        defaultElectricityIntensityFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where resultValue is less than
        defaultElectricityIntensityFiltering(
            "resultValue.lessThan=" + UPDATED_RESULT_VALUE,
            "resultValue.lessThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where resultValue is greater than
        defaultElectricityIntensityFiltering(
            "resultValue.greaterThan=" + SMALLER_RESULT_VALUE,
            "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where memo equals to
        defaultElectricityIntensityFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where memo in
        defaultElectricityIntensityFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where memo is not null
        defaultElectricityIntensityFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where memo contains
        defaultElectricityIntensityFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where memo does not contain
        defaultElectricityIntensityFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodStart equals to
        defaultElectricityIntensityFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodStart in
        defaultElectricityIntensityFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodStart is not null
        defaultElectricityIntensityFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodStart is greater than or equal to
        defaultElectricityIntensityFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodStart is less than or equal to
        defaultElectricityIntensityFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodStart is less than
        defaultElectricityIntensityFiltering(
            "periodStart.lessThan=" + UPDATED_PERIOD_START,
            "periodStart.lessThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodStart is greater than
        defaultElectricityIntensityFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodEnd equals to
        defaultElectricityIntensityFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodEnd in
        defaultElectricityIntensityFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodEnd is not null
        defaultElectricityIntensityFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodEnd is greater than or equal to
        defaultElectricityIntensityFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodEnd is less than or equal to
        defaultElectricityIntensityFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodEnd is less than
        defaultElectricityIntensityFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where periodEnd is greater than
        defaultElectricityIntensityFiltering("periodEnd.greaterThan=" + SMALLER_PERIOD_END, "periodEnd.greaterThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByConsumptionKwhIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where consumptionKwh equals to
        defaultElectricityIntensityFiltering(
            "consumptionKwh.equals=" + DEFAULT_CONSUMPTION_KWH,
            "consumptionKwh.equals=" + UPDATED_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByConsumptionKwhIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where consumptionKwh in
        defaultElectricityIntensityFiltering(
            "consumptionKwh.in=" + DEFAULT_CONSUMPTION_KWH + "," + UPDATED_CONSUMPTION_KWH,
            "consumptionKwh.in=" + UPDATED_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByConsumptionKwhIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where consumptionKwh is not null
        defaultElectricityIntensityFiltering("consumptionKwh.specified=true", "consumptionKwh.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByConsumptionKwhIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where consumptionKwh is greater than or equal to
        defaultElectricityIntensityFiltering(
            "consumptionKwh.greaterThanOrEqual=" + DEFAULT_CONSUMPTION_KWH,
            "consumptionKwh.greaterThanOrEqual=" + UPDATED_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByConsumptionKwhIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where consumptionKwh is less than or equal to
        defaultElectricityIntensityFiltering(
            "consumptionKwh.lessThanOrEqual=" + DEFAULT_CONSUMPTION_KWH,
            "consumptionKwh.lessThanOrEqual=" + SMALLER_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByConsumptionKwhIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where consumptionKwh is less than
        defaultElectricityIntensityFiltering(
            "consumptionKwh.lessThan=" + UPDATED_CONSUMPTION_KWH,
            "consumptionKwh.lessThan=" + DEFAULT_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByConsumptionKwhIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where consumptionKwh is greater than
        defaultElectricityIntensityFiltering(
            "consumptionKwh.greaterThan=" + SMALLER_CONSUMPTION_KWH,
            "consumptionKwh.greaterThan=" + DEFAULT_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByProductionQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where productionQuantity equals to
        defaultElectricityIntensityFiltering(
            "productionQuantity.equals=" + DEFAULT_PRODUCTION_QUANTITY,
            "productionQuantity.equals=" + UPDATED_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByProductionQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where productionQuantity in
        defaultElectricityIntensityFiltering(
            "productionQuantity.in=" + DEFAULT_PRODUCTION_QUANTITY + "," + UPDATED_PRODUCTION_QUANTITY,
            "productionQuantity.in=" + UPDATED_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByProductionQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where productionQuantity is not null
        defaultElectricityIntensityFiltering("productionQuantity.specified=true", "productionQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByProductionQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where productionQuantity is greater than or equal to
        defaultElectricityIntensityFiltering(
            "productionQuantity.greaterThanOrEqual=" + DEFAULT_PRODUCTION_QUANTITY,
            "productionQuantity.greaterThanOrEqual=" + UPDATED_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByProductionQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where productionQuantity is less than or equal to
        defaultElectricityIntensityFiltering(
            "productionQuantity.lessThanOrEqual=" + DEFAULT_PRODUCTION_QUANTITY,
            "productionQuantity.lessThanOrEqual=" + SMALLER_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByProductionQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where productionQuantity is less than
        defaultElectricityIntensityFiltering(
            "productionQuantity.lessThan=" + UPDATED_PRODUCTION_QUANTITY,
            "productionQuantity.lessThan=" + DEFAULT_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByProductionQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where productionQuantity is greater than
        defaultElectricityIntensityFiltering(
            "productionQuantity.greaterThan=" + SMALLER_PRODUCTION_QUANTITY,
            "productionQuantity.greaterThan=" + DEFAULT_PRODUCTION_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where createdBy equals to
        defaultElectricityIntensityFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where createdBy in
        defaultElectricityIntensityFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where createdBy is not null
        defaultElectricityIntensityFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where createdBy contains
        defaultElectricityIntensityFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where createdBy does not contain
        defaultElectricityIntensityFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where createdDate equals to
        defaultElectricityIntensityFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where createdDate in
        defaultElectricityIntensityFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where createdDate is not null
        defaultElectricityIntensityFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where lastModifiedBy equals to
        defaultElectricityIntensityFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where lastModifiedBy in
        defaultElectricityIntensityFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where lastModifiedBy is not null
        defaultElectricityIntensityFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where lastModifiedBy contains
        defaultElectricityIntensityFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where lastModifiedBy does not contain
        defaultElectricityIntensityFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where lastModifiedDate equals to
        defaultElectricityIntensityFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where lastModifiedDate in
        defaultElectricityIntensityFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        // Get all the electricityIntensityList where lastModifiedDate is not null
        defaultElectricityIntensityFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            electricityIntensityRepository.saveAndFlush(electricityIntensity);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        electricityIntensity.setPlantSection(plantSection);
        electricityIntensityRepository.saveAndFlush(electricityIntensity);
        Long plantSectionId = plantSection.getId();
        // Get all the electricityIntensityList where plantSection equals to plantSectionId
        defaultElectricityIntensityShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the electricityIntensityList where plantSection equals to (plantSectionId + 1)
        defaultElectricityIntensityShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            electricityIntensityRepository.saveAndFlush(electricityIntensity);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        electricityIntensity.setUom(uom);
        electricityIntensityRepository.saveAndFlush(electricityIntensity);
        Long uomId = uom.getId();
        // Get all the electricityIntensityList where uom equals to uomId
        defaultElectricityIntensityShouldBeFound("uomId.equals=" + uomId);

        // Get all the electricityIntensityList where uom equals to (uomId + 1)
        defaultElectricityIntensityShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllElectricityIntensitiesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            electricityIntensityRepository.saveAndFlush(electricityIntensity);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        electricityIntensity.setDashboardSubTopic(dashboardSubTopic);
        electricityIntensityRepository.saveAndFlush(electricityIntensity);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the electricityIntensityList where dashboardSubTopic equals to dashboardSubTopicId
        defaultElectricityIntensityShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the electricityIntensityList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultElectricityIntensityShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultElectricityIntensityFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultElectricityIntensityShouldBeFound(shouldBeFound);
        defaultElectricityIntensityShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultElectricityIntensityShouldBeFound(String filter) throws Exception {
        restElectricityIntensityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(electricityIntensity.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].consumptionKwh").value(hasItem(sameNumber(DEFAULT_CONSUMPTION_KWH))))
            .andExpect(jsonPath("$.[*].productionQuantity").value(hasItem(sameNumber(DEFAULT_PRODUCTION_QUANTITY))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restElectricityIntensityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultElectricityIntensityShouldNotBeFound(String filter) throws Exception {
        restElectricityIntensityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restElectricityIntensityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingElectricityIntensity() throws Exception {
        // Get the electricityIntensity
        restElectricityIntensityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingElectricityIntensity() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricityIntensity
        ElectricityIntensity updatedElectricityIntensity = electricityIntensityRepository
            .findById(electricityIntensity.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedElectricityIntensity are not directly saved in db
        em.detach(updatedElectricityIntensity);
        updatedElectricityIntensity
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .consumptionKwh(UPDATED_CONSUMPTION_KWH)
            .productionQuantity(UPDATED_PRODUCTION_QUANTITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(updatedElectricityIntensity);

        restElectricityIntensityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, electricityIntensityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricityIntensityDTO))
            )
            .andExpect(status().isOk());

        // Validate the ElectricityIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedElectricityIntensityToMatchAllProperties(updatedElectricityIntensity);
    }

    @Test
    @Transactional
    void putNonExistingElectricityIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityIntensity.setId(longCount.incrementAndGet());

        // Create the ElectricityIntensity
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(electricityIntensity);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restElectricityIntensityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, electricityIntensityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricityIntensityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricityIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchElectricityIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityIntensity.setId(longCount.incrementAndGet());

        // Create the ElectricityIntensity
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(electricityIntensity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricityIntensityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricityIntensityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricityIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamElectricityIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityIntensity.setId(longCount.incrementAndGet());

        // Create the ElectricityIntensity
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(electricityIntensity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricityIntensityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricityIntensityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ElectricityIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateElectricityIntensityWithPatch() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricityIntensity using partial update
        ElectricityIntensity partialUpdatedElectricityIntensity = new ElectricityIntensity();
        partialUpdatedElectricityIntensity.setId(electricityIntensity.getId());

        partialUpdatedElectricityIntensity
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restElectricityIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedElectricityIntensity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedElectricityIntensity))
            )
            .andExpect(status().isOk());

        // Validate the ElectricityIntensity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertElectricityIntensityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedElectricityIntensity, electricityIntensity),
            getPersistedElectricityIntensity(electricityIntensity)
        );
    }

    @Test
    @Transactional
    void fullUpdateElectricityIntensityWithPatch() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricityIntensity using partial update
        ElectricityIntensity partialUpdatedElectricityIntensity = new ElectricityIntensity();
        partialUpdatedElectricityIntensity.setId(electricityIntensity.getId());

        partialUpdatedElectricityIntensity
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .consumptionKwh(UPDATED_CONSUMPTION_KWH)
            .productionQuantity(UPDATED_PRODUCTION_QUANTITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restElectricityIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedElectricityIntensity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedElectricityIntensity))
            )
            .andExpect(status().isOk());

        // Validate the ElectricityIntensity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertElectricityIntensityUpdatableFieldsEquals(
            partialUpdatedElectricityIntensity,
            getPersistedElectricityIntensity(partialUpdatedElectricityIntensity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingElectricityIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityIntensity.setId(longCount.incrementAndGet());

        // Create the ElectricityIntensity
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(electricityIntensity);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restElectricityIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, electricityIntensityDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(electricityIntensityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricityIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchElectricityIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityIntensity.setId(longCount.incrementAndGet());

        // Create the ElectricityIntensity
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(electricityIntensity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricityIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(electricityIntensityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricityIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamElectricityIntensity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityIntensity.setId(longCount.incrementAndGet());

        // Create the ElectricityIntensity
        ElectricityIntensityDTO electricityIntensityDTO = electricityIntensityMapper.toDto(electricityIntensity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricityIntensityMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(electricityIntensityDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ElectricityIntensity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteElectricityIntensity() throws Exception {
        // Initialize the database
        insertedElectricityIntensity = electricityIntensityRepository.saveAndFlush(electricityIntensity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the electricityIntensity
        restElectricityIntensityMockMvc
            .perform(delete(ENTITY_API_URL_ID, electricityIntensity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return electricityIntensityRepository.count();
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

    protected ElectricityIntensity getPersistedElectricityIntensity(ElectricityIntensity electricityIntensity) {
        return electricityIntensityRepository.findById(electricityIntensity.getId()).orElseThrow();
    }

    protected void assertPersistedElectricityIntensityToMatchAllProperties(ElectricityIntensity expectedElectricityIntensity) {
        assertElectricityIntensityAllPropertiesEquals(
            expectedElectricityIntensity,
            getPersistedElectricityIntensity(expectedElectricityIntensity)
        );
    }

    protected void assertPersistedElectricityIntensityToMatchUpdatableProperties(ElectricityIntensity expectedElectricityIntensity) {
        assertElectricityIntensityAllUpdatablePropertiesEquals(
            expectedElectricityIntensity,
            getPersistedElectricityIntensity(expectedElectricityIntensity)
        );
    }
}
