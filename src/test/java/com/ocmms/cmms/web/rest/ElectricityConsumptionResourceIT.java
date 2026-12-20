package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ElectricityConsumptionAsserts.*;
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
import com.ocmms.cmms.domain.ElectricityConsumption;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.domain.enumeration.ConsumptionRecordQuality;
import com.ocmms.cmms.domain.enumeration.ElectricityType;
import com.ocmms.cmms.repository.ElectricityConsumptionRepository;
import com.ocmms.cmms.service.ElectricityConsumptionService;
import com.ocmms.cmms.service.dto.ElectricityConsumptionDTO;
import com.ocmms.cmms.service.mapper.ElectricityConsumptionMapper;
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
 * Integration tests for the {@link ElectricityConsumptionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ElectricityConsumptionResourceIT {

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

    private static final ElectricityType DEFAULT_ELECTRICITY_TYPE = ElectricityType.EXTERNAL_GREEN_POWER;
    private static final ElectricityType UPDATED_ELECTRICITY_TYPE = ElectricityType.INTERNAL_SOLAR_POWER;

    private static final ZonedDateTime DEFAULT_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_PREVIOUS_READING = new BigDecimal(1);
    private static final BigDecimal UPDATED_PREVIOUS_READING = new BigDecimal(2);
    private static final BigDecimal SMALLER_PREVIOUS_READING = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_CURRENT_READING = new BigDecimal(1);
    private static final BigDecimal UPDATED_CURRENT_READING = new BigDecimal(2);
    private static final BigDecimal SMALLER_CURRENT_READING = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_CONSUMPTION_KWH = new BigDecimal(1);
    private static final BigDecimal UPDATED_CONSUMPTION_KWH = new BigDecimal(2);
    private static final BigDecimal SMALLER_CONSUMPTION_KWH = new BigDecimal(1 - 1);

    private static final ConsumptionRecordQuality DEFAULT_RECORD_QUALITY = ConsumptionRecordQuality.ACTUAL;
    private static final ConsumptionRecordQuality UPDATED_RECORD_QUALITY = ConsumptionRecordQuality.ESTIMATED;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/electricity-consumptions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ElectricityConsumptionRepository electricityConsumptionRepository;

    @Mock
    private ElectricityConsumptionRepository electricityConsumptionRepositoryMock;

    @Autowired
    private ElectricityConsumptionMapper electricityConsumptionMapper;

    @Mock
    private ElectricityConsumptionService electricityConsumptionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restElectricityConsumptionMockMvc;

    private ElectricityConsumption electricityConsumption;

    private ElectricityConsumption insertedElectricityConsumption;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ElectricityConsumption createEntity() {
        return new ElectricityConsumption()
            .dataRecordTime(DEFAULT_DATA_RECORD_TIME)
            .resultValue(DEFAULT_RESULT_VALUE)
            .memo(DEFAULT_MEMO)
            .electricityType(DEFAULT_ELECTRICITY_TYPE)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .previousReading(DEFAULT_PREVIOUS_READING)
            .currentReading(DEFAULT_CURRENT_READING)
            .consumptionKwh(DEFAULT_CONSUMPTION_KWH)
            .recordQuality(DEFAULT_RECORD_QUALITY)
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
    public static ElectricityConsumption createUpdatedEntity() {
        return new ElectricityConsumption()
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .electricityType(UPDATED_ELECTRICITY_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .previousReading(UPDATED_PREVIOUS_READING)
            .currentReading(UPDATED_CURRENT_READING)
            .consumptionKwh(UPDATED_CONSUMPTION_KWH)
            .recordQuality(UPDATED_RECORD_QUALITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        electricityConsumption = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedElectricityConsumption != null) {
            electricityConsumptionRepository.delete(insertedElectricityConsumption);
            insertedElectricityConsumption = null;
        }
    }

    @Test
    @Transactional
    void createElectricityConsumption() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ElectricityConsumption
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(electricityConsumption);
        var returnedElectricityConsumptionDTO = om.readValue(
            restElectricityConsumptionMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricityConsumptionDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ElectricityConsumptionDTO.class
        );

        // Validate the ElectricityConsumption in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedElectricityConsumption = electricityConsumptionMapper.toEntity(returnedElectricityConsumptionDTO);
        assertElectricityConsumptionUpdatableFieldsEquals(
            returnedElectricityConsumption,
            getPersistedElectricityConsumption(returnedElectricityConsumption)
        );

        insertedElectricityConsumption = returnedElectricityConsumption;
    }

    @Test
    @Transactional
    void createElectricityConsumptionWithExistingId() throws Exception {
        // Create the ElectricityConsumption with an existing ID
        electricityConsumption.setId(1L);
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(electricityConsumption);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restElectricityConsumptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricityConsumptionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ElectricityConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptions() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList
        restElectricityConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(electricityConsumption.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].electricityType").value(hasItem(DEFAULT_ELECTRICITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].previousReading").value(hasItem(sameNumber(DEFAULT_PREVIOUS_READING))))
            .andExpect(jsonPath("$.[*].currentReading").value(hasItem(sameNumber(DEFAULT_CURRENT_READING))))
            .andExpect(jsonPath("$.[*].consumptionKwh").value(hasItem(sameNumber(DEFAULT_CONSUMPTION_KWH))))
            .andExpect(jsonPath("$.[*].recordQuality").value(hasItem(DEFAULT_RECORD_QUALITY.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllElectricityConsumptionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(electricityConsumptionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restElectricityConsumptionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(electricityConsumptionServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllElectricityConsumptionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(electricityConsumptionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restElectricityConsumptionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(electricityConsumptionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getElectricityConsumption() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get the electricityConsumption
        restElectricityConsumptionMockMvc
            .perform(get(ENTITY_API_URL_ID, electricityConsumption.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(electricityConsumption.getId().intValue()))
            .andExpect(jsonPath("$.dataRecordTime").value(sameInstant(DEFAULT_DATA_RECORD_TIME)))
            .andExpect(jsonPath("$.resultValue").value(sameNumber(DEFAULT_RESULT_VALUE)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.electricityType").value(DEFAULT_ELECTRICITY_TYPE.toString()))
            .andExpect(jsonPath("$.periodStart").value(sameInstant(DEFAULT_PERIOD_START)))
            .andExpect(jsonPath("$.periodEnd").value(sameInstant(DEFAULT_PERIOD_END)))
            .andExpect(jsonPath("$.previousReading").value(sameNumber(DEFAULT_PREVIOUS_READING)))
            .andExpect(jsonPath("$.currentReading").value(sameNumber(DEFAULT_CURRENT_READING)))
            .andExpect(jsonPath("$.consumptionKwh").value(sameNumber(DEFAULT_CONSUMPTION_KWH)))
            .andExpect(jsonPath("$.recordQuality").value(DEFAULT_RECORD_QUALITY.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getElectricityConsumptionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        Long id = electricityConsumption.getId();

        defaultElectricityConsumptionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultElectricityConsumptionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultElectricityConsumptionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where dataRecordTime equals to
        defaultElectricityConsumptionFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where dataRecordTime in
        defaultElectricityConsumptionFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where dataRecordTime is not null
        defaultElectricityConsumptionFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where dataRecordTime is greater than or equal to
        defaultElectricityConsumptionFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where dataRecordTime is less than or equal to
        defaultElectricityConsumptionFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where dataRecordTime is less than
        defaultElectricityConsumptionFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where dataRecordTime is greater than
        defaultElectricityConsumptionFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where resultValue equals to
        defaultElectricityConsumptionFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where resultValue in
        defaultElectricityConsumptionFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where resultValue is not null
        defaultElectricityConsumptionFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where resultValue is greater than or equal to
        defaultElectricityConsumptionFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where resultValue is less than or equal to
        defaultElectricityConsumptionFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where resultValue is less than
        defaultElectricityConsumptionFiltering(
            "resultValue.lessThan=" + UPDATED_RESULT_VALUE,
            "resultValue.lessThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where resultValue is greater than
        defaultElectricityConsumptionFiltering(
            "resultValue.greaterThan=" + SMALLER_RESULT_VALUE,
            "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where memo equals to
        defaultElectricityConsumptionFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where memo in
        defaultElectricityConsumptionFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where memo is not null
        defaultElectricityConsumptionFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where memo contains
        defaultElectricityConsumptionFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where memo does not contain
        defaultElectricityConsumptionFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByElectricityTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where electricityType equals to
        defaultElectricityConsumptionFiltering(
            "electricityType.equals=" + DEFAULT_ELECTRICITY_TYPE,
            "electricityType.equals=" + UPDATED_ELECTRICITY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByElectricityTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where electricityType in
        defaultElectricityConsumptionFiltering(
            "electricityType.in=" + DEFAULT_ELECTRICITY_TYPE + "," + UPDATED_ELECTRICITY_TYPE,
            "electricityType.in=" + UPDATED_ELECTRICITY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByElectricityTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where electricityType is not null
        defaultElectricityConsumptionFiltering("electricityType.specified=true", "electricityType.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodStart equals to
        defaultElectricityConsumptionFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodStart in
        defaultElectricityConsumptionFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodStart is not null
        defaultElectricityConsumptionFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodStart is greater than or equal to
        defaultElectricityConsumptionFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodStart is less than or equal to
        defaultElectricityConsumptionFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodStart is less than
        defaultElectricityConsumptionFiltering(
            "periodStart.lessThan=" + UPDATED_PERIOD_START,
            "periodStart.lessThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodStart is greater than
        defaultElectricityConsumptionFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodEnd equals to
        defaultElectricityConsumptionFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodEnd in
        defaultElectricityConsumptionFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodEnd is not null
        defaultElectricityConsumptionFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodEnd is greater than or equal to
        defaultElectricityConsumptionFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodEnd is less than or equal to
        defaultElectricityConsumptionFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodEnd is less than
        defaultElectricityConsumptionFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where periodEnd is greater than
        defaultElectricityConsumptionFiltering(
            "periodEnd.greaterThan=" + SMALLER_PERIOD_END,
            "periodEnd.greaterThan=" + DEFAULT_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPreviousReadingIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where previousReading equals to
        defaultElectricityConsumptionFiltering(
            "previousReading.equals=" + DEFAULT_PREVIOUS_READING,
            "previousReading.equals=" + UPDATED_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPreviousReadingIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where previousReading in
        defaultElectricityConsumptionFiltering(
            "previousReading.in=" + DEFAULT_PREVIOUS_READING + "," + UPDATED_PREVIOUS_READING,
            "previousReading.in=" + UPDATED_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPreviousReadingIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where previousReading is not null
        defaultElectricityConsumptionFiltering("previousReading.specified=true", "previousReading.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPreviousReadingIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where previousReading is greater than or equal to
        defaultElectricityConsumptionFiltering(
            "previousReading.greaterThanOrEqual=" + DEFAULT_PREVIOUS_READING,
            "previousReading.greaterThanOrEqual=" + UPDATED_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPreviousReadingIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where previousReading is less than or equal to
        defaultElectricityConsumptionFiltering(
            "previousReading.lessThanOrEqual=" + DEFAULT_PREVIOUS_READING,
            "previousReading.lessThanOrEqual=" + SMALLER_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPreviousReadingIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where previousReading is less than
        defaultElectricityConsumptionFiltering(
            "previousReading.lessThan=" + UPDATED_PREVIOUS_READING,
            "previousReading.lessThan=" + DEFAULT_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPreviousReadingIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where previousReading is greater than
        defaultElectricityConsumptionFiltering(
            "previousReading.greaterThan=" + SMALLER_PREVIOUS_READING,
            "previousReading.greaterThan=" + DEFAULT_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCurrentReadingIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where currentReading equals to
        defaultElectricityConsumptionFiltering(
            "currentReading.equals=" + DEFAULT_CURRENT_READING,
            "currentReading.equals=" + UPDATED_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCurrentReadingIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where currentReading in
        defaultElectricityConsumptionFiltering(
            "currentReading.in=" + DEFAULT_CURRENT_READING + "," + UPDATED_CURRENT_READING,
            "currentReading.in=" + UPDATED_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCurrentReadingIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where currentReading is not null
        defaultElectricityConsumptionFiltering("currentReading.specified=true", "currentReading.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCurrentReadingIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where currentReading is greater than or equal to
        defaultElectricityConsumptionFiltering(
            "currentReading.greaterThanOrEqual=" + DEFAULT_CURRENT_READING,
            "currentReading.greaterThanOrEqual=" + UPDATED_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCurrentReadingIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where currentReading is less than or equal to
        defaultElectricityConsumptionFiltering(
            "currentReading.lessThanOrEqual=" + DEFAULT_CURRENT_READING,
            "currentReading.lessThanOrEqual=" + SMALLER_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCurrentReadingIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where currentReading is less than
        defaultElectricityConsumptionFiltering(
            "currentReading.lessThan=" + UPDATED_CURRENT_READING,
            "currentReading.lessThan=" + DEFAULT_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCurrentReadingIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where currentReading is greater than
        defaultElectricityConsumptionFiltering(
            "currentReading.greaterThan=" + SMALLER_CURRENT_READING,
            "currentReading.greaterThan=" + DEFAULT_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByConsumptionKwhIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where consumptionKwh equals to
        defaultElectricityConsumptionFiltering(
            "consumptionKwh.equals=" + DEFAULT_CONSUMPTION_KWH,
            "consumptionKwh.equals=" + UPDATED_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByConsumptionKwhIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where consumptionKwh in
        defaultElectricityConsumptionFiltering(
            "consumptionKwh.in=" + DEFAULT_CONSUMPTION_KWH + "," + UPDATED_CONSUMPTION_KWH,
            "consumptionKwh.in=" + UPDATED_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByConsumptionKwhIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where consumptionKwh is not null
        defaultElectricityConsumptionFiltering("consumptionKwh.specified=true", "consumptionKwh.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByConsumptionKwhIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where consumptionKwh is greater than or equal to
        defaultElectricityConsumptionFiltering(
            "consumptionKwh.greaterThanOrEqual=" + DEFAULT_CONSUMPTION_KWH,
            "consumptionKwh.greaterThanOrEqual=" + UPDATED_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByConsumptionKwhIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where consumptionKwh is less than or equal to
        defaultElectricityConsumptionFiltering(
            "consumptionKwh.lessThanOrEqual=" + DEFAULT_CONSUMPTION_KWH,
            "consumptionKwh.lessThanOrEqual=" + SMALLER_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByConsumptionKwhIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where consumptionKwh is less than
        defaultElectricityConsumptionFiltering(
            "consumptionKwh.lessThan=" + UPDATED_CONSUMPTION_KWH,
            "consumptionKwh.lessThan=" + DEFAULT_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByConsumptionKwhIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where consumptionKwh is greater than
        defaultElectricityConsumptionFiltering(
            "consumptionKwh.greaterThan=" + SMALLER_CONSUMPTION_KWH,
            "consumptionKwh.greaterThan=" + DEFAULT_CONSUMPTION_KWH
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByRecordQualityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where recordQuality equals to
        defaultElectricityConsumptionFiltering(
            "recordQuality.equals=" + DEFAULT_RECORD_QUALITY,
            "recordQuality.equals=" + UPDATED_RECORD_QUALITY
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByRecordQualityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where recordQuality in
        defaultElectricityConsumptionFiltering(
            "recordQuality.in=" + DEFAULT_RECORD_QUALITY + "," + UPDATED_RECORD_QUALITY,
            "recordQuality.in=" + UPDATED_RECORD_QUALITY
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByRecordQualityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where recordQuality is not null
        defaultElectricityConsumptionFiltering("recordQuality.specified=true", "recordQuality.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where createdBy equals to
        defaultElectricityConsumptionFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where createdBy in
        defaultElectricityConsumptionFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where createdBy is not null
        defaultElectricityConsumptionFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where createdBy contains
        defaultElectricityConsumptionFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where createdBy does not contain
        defaultElectricityConsumptionFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where createdDate equals to
        defaultElectricityConsumptionFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where createdDate in
        defaultElectricityConsumptionFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where createdDate is not null
        defaultElectricityConsumptionFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where lastModifiedBy equals to
        defaultElectricityConsumptionFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where lastModifiedBy in
        defaultElectricityConsumptionFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where lastModifiedBy is not null
        defaultElectricityConsumptionFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where lastModifiedBy contains
        defaultElectricityConsumptionFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where lastModifiedBy does not contain
        defaultElectricityConsumptionFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where lastModifiedDate equals to
        defaultElectricityConsumptionFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where lastModifiedDate in
        defaultElectricityConsumptionFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        // Get all the electricityConsumptionList where lastModifiedDate is not null
        defaultElectricityConsumptionFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByMeterIsEqualToSomething() throws Exception {
        UtilityMeter meter;
        if (TestUtil.findAll(em, UtilityMeter.class).isEmpty()) {
            electricityConsumptionRepository.saveAndFlush(electricityConsumption);
            meter = UtilityMeterResourceIT.createEntity(em);
        } else {
            meter = TestUtil.findAll(em, UtilityMeter.class).getFirst();
        }
        em.persist(meter);
        em.flush();
        electricityConsumption.setMeter(meter);
        electricityConsumptionRepository.saveAndFlush(electricityConsumption);
        Long meterId = meter.getId();
        // Get all the electricityConsumptionList where meter equals to meterId
        defaultElectricityConsumptionShouldBeFound("meterId.equals=" + meterId);

        // Get all the electricityConsumptionList where meter equals to (meterId + 1)
        defaultElectricityConsumptionShouldNotBeFound("meterId.equals=" + (meterId + 1));
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            electricityConsumptionRepository.saveAndFlush(electricityConsumption);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        electricityConsumption.setPlantSection(plantSection);
        electricityConsumptionRepository.saveAndFlush(electricityConsumption);
        Long plantSectionId = plantSection.getId();
        // Get all the electricityConsumptionList where plantSection equals to plantSectionId
        defaultElectricityConsumptionShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the electricityConsumptionList where plantSection equals to (plantSectionId + 1)
        defaultElectricityConsumptionShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            electricityConsumptionRepository.saveAndFlush(electricityConsumption);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        electricityConsumption.setUom(uom);
        electricityConsumptionRepository.saveAndFlush(electricityConsumption);
        Long uomId = uom.getId();
        // Get all the electricityConsumptionList where uom equals to uomId
        defaultElectricityConsumptionShouldBeFound("uomId.equals=" + uomId);

        // Get all the electricityConsumptionList where uom equals to (uomId + 1)
        defaultElectricityConsumptionShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllElectricityConsumptionsByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            electricityConsumptionRepository.saveAndFlush(electricityConsumption);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        electricityConsumption.setDashboardSubTopic(dashboardSubTopic);
        electricityConsumptionRepository.saveAndFlush(electricityConsumption);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the electricityConsumptionList where dashboardSubTopic equals to dashboardSubTopicId
        defaultElectricityConsumptionShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the electricityConsumptionList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultElectricityConsumptionShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultElectricityConsumptionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultElectricityConsumptionShouldBeFound(shouldBeFound);
        defaultElectricityConsumptionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultElectricityConsumptionShouldBeFound(String filter) throws Exception {
        restElectricityConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(electricityConsumption.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].electricityType").value(hasItem(DEFAULT_ELECTRICITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].previousReading").value(hasItem(sameNumber(DEFAULT_PREVIOUS_READING))))
            .andExpect(jsonPath("$.[*].currentReading").value(hasItem(sameNumber(DEFAULT_CURRENT_READING))))
            .andExpect(jsonPath("$.[*].consumptionKwh").value(hasItem(sameNumber(DEFAULT_CONSUMPTION_KWH))))
            .andExpect(jsonPath("$.[*].recordQuality").value(hasItem(DEFAULT_RECORD_QUALITY.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restElectricityConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultElectricityConsumptionShouldNotBeFound(String filter) throws Exception {
        restElectricityConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restElectricityConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingElectricityConsumption() throws Exception {
        // Get the electricityConsumption
        restElectricityConsumptionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingElectricityConsumption() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricityConsumption
        ElectricityConsumption updatedElectricityConsumption = electricityConsumptionRepository
            .findById(electricityConsumption.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedElectricityConsumption are not directly saved in db
        em.detach(updatedElectricityConsumption);
        updatedElectricityConsumption
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .electricityType(UPDATED_ELECTRICITY_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .previousReading(UPDATED_PREVIOUS_READING)
            .currentReading(UPDATED_CURRENT_READING)
            .consumptionKwh(UPDATED_CONSUMPTION_KWH)
            .recordQuality(UPDATED_RECORD_QUALITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(updatedElectricityConsumption);

        restElectricityConsumptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, electricityConsumptionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricityConsumptionDTO))
            )
            .andExpect(status().isOk());

        // Validate the ElectricityConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedElectricityConsumptionToMatchAllProperties(updatedElectricityConsumption);
    }

    @Test
    @Transactional
    void putNonExistingElectricityConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityConsumption.setId(longCount.incrementAndGet());

        // Create the ElectricityConsumption
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(electricityConsumption);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restElectricityConsumptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, electricityConsumptionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricityConsumptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricityConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchElectricityConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityConsumption.setId(longCount.incrementAndGet());

        // Create the ElectricityConsumption
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(electricityConsumption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricityConsumptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricityConsumptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricityConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamElectricityConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityConsumption.setId(longCount.incrementAndGet());

        // Create the ElectricityConsumption
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(electricityConsumption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricityConsumptionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricityConsumptionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ElectricityConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateElectricityConsumptionWithPatch() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricityConsumption using partial update
        ElectricityConsumption partialUpdatedElectricityConsumption = new ElectricityConsumption();
        partialUpdatedElectricityConsumption.setId(electricityConsumption.getId());

        partialUpdatedElectricityConsumption
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .electricityType(UPDATED_ELECTRICITY_TYPE)
            .periodEnd(UPDATED_PERIOD_END)
            .consumptionKwh(UPDATED_CONSUMPTION_KWH)
            .recordQuality(UPDATED_RECORD_QUALITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restElectricityConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedElectricityConsumption.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedElectricityConsumption))
            )
            .andExpect(status().isOk());

        // Validate the ElectricityConsumption in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertElectricityConsumptionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedElectricityConsumption, electricityConsumption),
            getPersistedElectricityConsumption(electricityConsumption)
        );
    }

    @Test
    @Transactional
    void fullUpdateElectricityConsumptionWithPatch() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricityConsumption using partial update
        ElectricityConsumption partialUpdatedElectricityConsumption = new ElectricityConsumption();
        partialUpdatedElectricityConsumption.setId(electricityConsumption.getId());

        partialUpdatedElectricityConsumption
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .electricityType(UPDATED_ELECTRICITY_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .previousReading(UPDATED_PREVIOUS_READING)
            .currentReading(UPDATED_CURRENT_READING)
            .consumptionKwh(UPDATED_CONSUMPTION_KWH)
            .recordQuality(UPDATED_RECORD_QUALITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restElectricityConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedElectricityConsumption.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedElectricityConsumption))
            )
            .andExpect(status().isOk());

        // Validate the ElectricityConsumption in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertElectricityConsumptionUpdatableFieldsEquals(
            partialUpdatedElectricityConsumption,
            getPersistedElectricityConsumption(partialUpdatedElectricityConsumption)
        );
    }

    @Test
    @Transactional
    void patchNonExistingElectricityConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityConsumption.setId(longCount.incrementAndGet());

        // Create the ElectricityConsumption
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(electricityConsumption);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restElectricityConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, electricityConsumptionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(electricityConsumptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricityConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchElectricityConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityConsumption.setId(longCount.incrementAndGet());

        // Create the ElectricityConsumption
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(electricityConsumption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricityConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(electricityConsumptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricityConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamElectricityConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricityConsumption.setId(longCount.incrementAndGet());

        // Create the ElectricityConsumption
        ElectricityConsumptionDTO electricityConsumptionDTO = electricityConsumptionMapper.toDto(electricityConsumption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricityConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(electricityConsumptionDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ElectricityConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteElectricityConsumption() throws Exception {
        // Initialize the database
        insertedElectricityConsumption = electricityConsumptionRepository.saveAndFlush(electricityConsumption);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the electricityConsumption
        restElectricityConsumptionMockMvc
            .perform(delete(ENTITY_API_URL_ID, electricityConsumption.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return electricityConsumptionRepository.count();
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

    protected ElectricityConsumption getPersistedElectricityConsumption(ElectricityConsumption electricityConsumption) {
        return electricityConsumptionRepository.findById(electricityConsumption.getId()).orElseThrow();
    }

    protected void assertPersistedElectricityConsumptionToMatchAllProperties(ElectricityConsumption expectedElectricityConsumption) {
        assertElectricityConsumptionAllPropertiesEquals(
            expectedElectricityConsumption,
            getPersistedElectricityConsumption(expectedElectricityConsumption)
        );
    }

    protected void assertPersistedElectricityConsumptionToMatchUpdatableProperties(ElectricityConsumption expectedElectricityConsumption) {
        assertElectricityConsumptionAllUpdatablePropertiesEquals(
            expectedElectricityConsumption,
            getPersistedElectricityConsumption(expectedElectricityConsumption)
        );
    }
}
