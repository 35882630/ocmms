package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WaterConsumptionAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.domain.WaterConsumption;
import com.ocmms.cmms.domain.enumeration.ConsumptionRecordQuality;
import com.ocmms.cmms.repository.WaterConsumptionRepository;
import com.ocmms.cmms.service.WaterConsumptionService;
import com.ocmms.cmms.service.dto.WaterConsumptionDTO;
import com.ocmms.cmms.service.mapper.WaterConsumptionMapper;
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
 * Integration tests for the {@link WaterConsumptionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WaterConsumptionResourceIT {

    private static final ZonedDateTime DEFAULT_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_DATA_RECORD_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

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

    private static final BigDecimal DEFAULT_CONSUMPTION_M_3 = new BigDecimal(1);
    private static final BigDecimal UPDATED_CONSUMPTION_M_3 = new BigDecimal(2);
    private static final BigDecimal SMALLER_CONSUMPTION_M_3 = new BigDecimal(1 - 1);

    private static final ConsumptionRecordQuality DEFAULT_RECORD_QUALITY = ConsumptionRecordQuality.ACTUAL;
    private static final ConsumptionRecordQuality UPDATED_RECORD_QUALITY = ConsumptionRecordQuality.ESTIMATED;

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

    private static final String ENTITY_API_URL = "/api/water-consumptions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WaterConsumptionRepository waterConsumptionRepository;

    @Mock
    private WaterConsumptionRepository waterConsumptionRepositoryMock;

    @Autowired
    private WaterConsumptionMapper waterConsumptionMapper;

    @Mock
    private WaterConsumptionService waterConsumptionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWaterConsumptionMockMvc;

    private WaterConsumption waterConsumption;

    private WaterConsumption insertedWaterConsumption;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WaterConsumption createEntity(EntityManager em) {
        WaterConsumption waterConsumption = new WaterConsumption()
            .dataRecordTime(DEFAULT_DATA_RECORD_TIME)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .previousReading(DEFAULT_PREVIOUS_READING)
            .currentReading(DEFAULT_CURRENT_READING)
            .consumptionM3(DEFAULT_CONSUMPTION_M_3)
            .recordQuality(DEFAULT_RECORD_QUALITY)
            .memo(DEFAULT_MEMO)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        UtilityMeter utilityMeter;
        if (TestUtil.findAll(em, UtilityMeter.class).isEmpty()) {
            utilityMeter = UtilityMeterResourceIT.createEntity(em);
            em.persist(utilityMeter);
            em.flush();
        } else {
            utilityMeter = TestUtil.findAll(em, UtilityMeter.class).getFirst();
        }
        waterConsumption.setMeter(utilityMeter);
        // Add required entity
        UnitOfMeasure unitOfMeasure;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            unitOfMeasure = UnitOfMeasureResourceIT.createEntity();
            em.persist(unitOfMeasure);
            em.flush();
        } else {
            unitOfMeasure = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        waterConsumption.setUnit(unitOfMeasure);
        return waterConsumption;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WaterConsumption createUpdatedEntity(EntityManager em) {
        WaterConsumption updatedWaterConsumption = new WaterConsumption()
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .previousReading(UPDATED_PREVIOUS_READING)
            .currentReading(UPDATED_CURRENT_READING)
            .consumptionM3(UPDATED_CONSUMPTION_M_3)
            .recordQuality(UPDATED_RECORD_QUALITY)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        UtilityMeter utilityMeter;
        if (TestUtil.findAll(em, UtilityMeter.class).isEmpty()) {
            utilityMeter = UtilityMeterResourceIT.createUpdatedEntity(em);
            em.persist(utilityMeter);
            em.flush();
        } else {
            utilityMeter = TestUtil.findAll(em, UtilityMeter.class).getFirst();
        }
        updatedWaterConsumption.setMeter(utilityMeter);
        // Add required entity
        UnitOfMeasure unitOfMeasure;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            unitOfMeasure = UnitOfMeasureResourceIT.createUpdatedEntity();
            em.persist(unitOfMeasure);
            em.flush();
        } else {
            unitOfMeasure = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        updatedWaterConsumption.setUnit(unitOfMeasure);
        return updatedWaterConsumption;
    }

    @BeforeEach
    void initTest() {
        waterConsumption = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedWaterConsumption != null) {
            waterConsumptionRepository.delete(insertedWaterConsumption);
            insertedWaterConsumption = null;
        }
    }

    @Test
    @Transactional
    void createWaterConsumption() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WaterConsumption
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);
        var returnedWaterConsumptionDTO = om.readValue(
            restWaterConsumptionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterConsumptionDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WaterConsumptionDTO.class
        );

        // Validate the WaterConsumption in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWaterConsumption = waterConsumptionMapper.toEntity(returnedWaterConsumptionDTO);
        assertWaterConsumptionUpdatableFieldsEquals(returnedWaterConsumption, getPersistedWaterConsumption(returnedWaterConsumption));

        insertedWaterConsumption = returnedWaterConsumption;
    }

    @Test
    @Transactional
    void createWaterConsumptionWithExistingId() throws Exception {
        // Create the WaterConsumption with an existing ID
        waterConsumption.setId(1L);
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWaterConsumptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterConsumptionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WaterConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDataRecordTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        waterConsumption.setDataRecordTime(null);

        // Create the WaterConsumption, which fails.
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        restWaterConsumptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterConsumptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        waterConsumption.setPeriodStart(null);

        // Create the WaterConsumption, which fails.
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        restWaterConsumptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterConsumptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodEndIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        waterConsumption.setPeriodEnd(null);

        // Create the WaterConsumption, which fails.
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        restWaterConsumptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterConsumptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkConsumptionM3IsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        waterConsumption.setConsumptionM3(null);

        // Create the WaterConsumption, which fails.
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        restWaterConsumptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterConsumptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRecordQualityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        waterConsumption.setRecordQuality(null);

        // Create the WaterConsumption, which fails.
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        restWaterConsumptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterConsumptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWaterConsumptions() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList
        restWaterConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(waterConsumption.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].previousReading").value(hasItem(sameNumber(DEFAULT_PREVIOUS_READING))))
            .andExpect(jsonPath("$.[*].currentReading").value(hasItem(sameNumber(DEFAULT_CURRENT_READING))))
            .andExpect(jsonPath("$.[*].consumptionM3").value(hasItem(sameNumber(DEFAULT_CONSUMPTION_M_3))))
            .andExpect(jsonPath("$.[*].recordQuality").value(hasItem(DEFAULT_RECORD_QUALITY.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWaterConsumptionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(waterConsumptionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWaterConsumptionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(waterConsumptionServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWaterConsumptionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(waterConsumptionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWaterConsumptionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(waterConsumptionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWaterConsumption() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get the waterConsumption
        restWaterConsumptionMockMvc
            .perform(get(ENTITY_API_URL_ID, waterConsumption.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(waterConsumption.getId().intValue()))
            .andExpect(jsonPath("$.dataRecordTime").value(sameInstant(DEFAULT_DATA_RECORD_TIME)))
            .andExpect(jsonPath("$.periodStart").value(sameInstant(DEFAULT_PERIOD_START)))
            .andExpect(jsonPath("$.periodEnd").value(sameInstant(DEFAULT_PERIOD_END)))
            .andExpect(jsonPath("$.previousReading").value(sameNumber(DEFAULT_PREVIOUS_READING)))
            .andExpect(jsonPath("$.currentReading").value(sameNumber(DEFAULT_CURRENT_READING)))
            .andExpect(jsonPath("$.consumptionM3").value(sameNumber(DEFAULT_CONSUMPTION_M_3)))
            .andExpect(jsonPath("$.recordQuality").value(DEFAULT_RECORD_QUALITY.toString()))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWaterConsumptionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        Long id = waterConsumption.getId();

        defaultWaterConsumptionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWaterConsumptionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWaterConsumptionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where dataRecordTime equals to
        defaultWaterConsumptionFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where dataRecordTime in
        defaultWaterConsumptionFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where dataRecordTime is not null
        defaultWaterConsumptionFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where dataRecordTime is greater than or equal to
        defaultWaterConsumptionFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where dataRecordTime is less than or equal to
        defaultWaterConsumptionFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where dataRecordTime is less than
        defaultWaterConsumptionFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where dataRecordTime is greater than
        defaultWaterConsumptionFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodStart equals to
        defaultWaterConsumptionFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodStart in
        defaultWaterConsumptionFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodStart is not null
        defaultWaterConsumptionFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodStart is greater than or equal to
        defaultWaterConsumptionFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodStart is less than or equal to
        defaultWaterConsumptionFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodStart is less than
        defaultWaterConsumptionFiltering("periodStart.lessThan=" + UPDATED_PERIOD_START, "periodStart.lessThan=" + DEFAULT_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodStart is greater than
        defaultWaterConsumptionFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodEnd equals to
        defaultWaterConsumptionFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodEnd in
        defaultWaterConsumptionFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodEnd is not null
        defaultWaterConsumptionFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodEnd is greater than or equal to
        defaultWaterConsumptionFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodEnd is less than or equal to
        defaultWaterConsumptionFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodEnd is less than
        defaultWaterConsumptionFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where periodEnd is greater than
        defaultWaterConsumptionFiltering("periodEnd.greaterThan=" + SMALLER_PERIOD_END, "periodEnd.greaterThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPreviousReadingIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where previousReading equals to
        defaultWaterConsumptionFiltering(
            "previousReading.equals=" + DEFAULT_PREVIOUS_READING,
            "previousReading.equals=" + UPDATED_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPreviousReadingIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where previousReading in
        defaultWaterConsumptionFiltering(
            "previousReading.in=" + DEFAULT_PREVIOUS_READING + "," + UPDATED_PREVIOUS_READING,
            "previousReading.in=" + UPDATED_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPreviousReadingIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where previousReading is not null
        defaultWaterConsumptionFiltering("previousReading.specified=true", "previousReading.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPreviousReadingIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where previousReading is greater than or equal to
        defaultWaterConsumptionFiltering(
            "previousReading.greaterThanOrEqual=" + DEFAULT_PREVIOUS_READING,
            "previousReading.greaterThanOrEqual=" + UPDATED_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPreviousReadingIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where previousReading is less than or equal to
        defaultWaterConsumptionFiltering(
            "previousReading.lessThanOrEqual=" + DEFAULT_PREVIOUS_READING,
            "previousReading.lessThanOrEqual=" + SMALLER_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPreviousReadingIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where previousReading is less than
        defaultWaterConsumptionFiltering(
            "previousReading.lessThan=" + UPDATED_PREVIOUS_READING,
            "previousReading.lessThan=" + DEFAULT_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByPreviousReadingIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where previousReading is greater than
        defaultWaterConsumptionFiltering(
            "previousReading.greaterThan=" + SMALLER_PREVIOUS_READING,
            "previousReading.greaterThan=" + DEFAULT_PREVIOUS_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCurrentReadingIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where currentReading equals to
        defaultWaterConsumptionFiltering(
            "currentReading.equals=" + DEFAULT_CURRENT_READING,
            "currentReading.equals=" + UPDATED_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCurrentReadingIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where currentReading in
        defaultWaterConsumptionFiltering(
            "currentReading.in=" + DEFAULT_CURRENT_READING + "," + UPDATED_CURRENT_READING,
            "currentReading.in=" + UPDATED_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCurrentReadingIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where currentReading is not null
        defaultWaterConsumptionFiltering("currentReading.specified=true", "currentReading.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCurrentReadingIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where currentReading is greater than or equal to
        defaultWaterConsumptionFiltering(
            "currentReading.greaterThanOrEqual=" + DEFAULT_CURRENT_READING,
            "currentReading.greaterThanOrEqual=" + UPDATED_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCurrentReadingIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where currentReading is less than or equal to
        defaultWaterConsumptionFiltering(
            "currentReading.lessThanOrEqual=" + DEFAULT_CURRENT_READING,
            "currentReading.lessThanOrEqual=" + SMALLER_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCurrentReadingIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where currentReading is less than
        defaultWaterConsumptionFiltering(
            "currentReading.lessThan=" + UPDATED_CURRENT_READING,
            "currentReading.lessThan=" + DEFAULT_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCurrentReadingIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where currentReading is greater than
        defaultWaterConsumptionFiltering(
            "currentReading.greaterThan=" + SMALLER_CURRENT_READING,
            "currentReading.greaterThan=" + DEFAULT_CURRENT_READING
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByConsumptionM3IsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where consumptionM3 equals to
        defaultWaterConsumptionFiltering(
            "consumptionM3.equals=" + DEFAULT_CONSUMPTION_M_3,
            "consumptionM3.equals=" + UPDATED_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByConsumptionM3IsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where consumptionM3 in
        defaultWaterConsumptionFiltering(
            "consumptionM3.in=" + DEFAULT_CONSUMPTION_M_3 + "," + UPDATED_CONSUMPTION_M_3,
            "consumptionM3.in=" + UPDATED_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByConsumptionM3IsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where consumptionM3 is not null
        defaultWaterConsumptionFiltering("consumptionM3.specified=true", "consumptionM3.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByConsumptionM3IsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where consumptionM3 is greater than or equal to
        defaultWaterConsumptionFiltering(
            "consumptionM3.greaterThanOrEqual=" + DEFAULT_CONSUMPTION_M_3,
            "consumptionM3.greaterThanOrEqual=" + UPDATED_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByConsumptionM3IsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where consumptionM3 is less than or equal to
        defaultWaterConsumptionFiltering(
            "consumptionM3.lessThanOrEqual=" + DEFAULT_CONSUMPTION_M_3,
            "consumptionM3.lessThanOrEqual=" + SMALLER_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByConsumptionM3IsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where consumptionM3 is less than
        defaultWaterConsumptionFiltering(
            "consumptionM3.lessThan=" + UPDATED_CONSUMPTION_M_3,
            "consumptionM3.lessThan=" + DEFAULT_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByConsumptionM3IsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where consumptionM3 is greater than
        defaultWaterConsumptionFiltering(
            "consumptionM3.greaterThan=" + SMALLER_CONSUMPTION_M_3,
            "consumptionM3.greaterThan=" + DEFAULT_CONSUMPTION_M_3
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByRecordQualityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where recordQuality equals to
        defaultWaterConsumptionFiltering(
            "recordQuality.equals=" + DEFAULT_RECORD_QUALITY,
            "recordQuality.equals=" + UPDATED_RECORD_QUALITY
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByRecordQualityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where recordQuality in
        defaultWaterConsumptionFiltering(
            "recordQuality.in=" + DEFAULT_RECORD_QUALITY + "," + UPDATED_RECORD_QUALITY,
            "recordQuality.in=" + UPDATED_RECORD_QUALITY
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByRecordQualityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where recordQuality is not null
        defaultWaterConsumptionFiltering("recordQuality.specified=true", "recordQuality.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where memo equals to
        defaultWaterConsumptionFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where memo in
        defaultWaterConsumptionFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where memo is not null
        defaultWaterConsumptionFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where memo contains
        defaultWaterConsumptionFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where memo does not contain
        defaultWaterConsumptionFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where createdBy equals to
        defaultWaterConsumptionFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where createdBy in
        defaultWaterConsumptionFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where createdBy is not null
        defaultWaterConsumptionFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where createdBy contains
        defaultWaterConsumptionFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where createdBy does not contain
        defaultWaterConsumptionFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where createdDate equals to
        defaultWaterConsumptionFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where createdDate in
        defaultWaterConsumptionFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where createdDate is not null
        defaultWaterConsumptionFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where lastModifiedBy equals to
        defaultWaterConsumptionFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where lastModifiedBy in
        defaultWaterConsumptionFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where lastModifiedBy is not null
        defaultWaterConsumptionFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where lastModifiedBy contains
        defaultWaterConsumptionFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where lastModifiedBy does not contain
        defaultWaterConsumptionFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where lastModifiedDate equals to
        defaultWaterConsumptionFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where lastModifiedDate in
        defaultWaterConsumptionFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        // Get all the waterConsumptionList where lastModifiedDate is not null
        defaultWaterConsumptionFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByMeterIsEqualToSomething() throws Exception {
        UtilityMeter meter;
        if (TestUtil.findAll(em, UtilityMeter.class).isEmpty()) {
            waterConsumptionRepository.saveAndFlush(waterConsumption);
            meter = UtilityMeterResourceIT.createEntity(em);
        } else {
            meter = TestUtil.findAll(em, UtilityMeter.class).getFirst();
        }
        em.persist(meter);
        em.flush();
        waterConsumption.setMeter(meter);
        waterConsumptionRepository.saveAndFlush(waterConsumption);
        Long meterId = meter.getId();
        // Get all the waterConsumptionList where meter equals to meterId
        defaultWaterConsumptionShouldBeFound("meterId.equals=" + meterId);

        // Get all the waterConsumptionList where meter equals to (meterId + 1)
        defaultWaterConsumptionShouldNotBeFound("meterId.equals=" + (meterId + 1));
    }

    @Test
    @Transactional
    void getAllWaterConsumptionsByUnitIsEqualToSomething() throws Exception {
        UnitOfMeasure unit;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            waterConsumptionRepository.saveAndFlush(waterConsumption);
            unit = UnitOfMeasureResourceIT.createEntity();
        } else {
            unit = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(unit);
        em.flush();
        waterConsumption.setUnit(unit);
        waterConsumptionRepository.saveAndFlush(waterConsumption);
        Long unitId = unit.getId();
        // Get all the waterConsumptionList where unit equals to unitId
        defaultWaterConsumptionShouldBeFound("unitId.equals=" + unitId);

        // Get all the waterConsumptionList where unit equals to (unitId + 1)
        defaultWaterConsumptionShouldNotBeFound("unitId.equals=" + (unitId + 1));
    }

    private void defaultWaterConsumptionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWaterConsumptionShouldBeFound(shouldBeFound);
        defaultWaterConsumptionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWaterConsumptionShouldBeFound(String filter) throws Exception {
        restWaterConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(waterConsumption.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].previousReading").value(hasItem(sameNumber(DEFAULT_PREVIOUS_READING))))
            .andExpect(jsonPath("$.[*].currentReading").value(hasItem(sameNumber(DEFAULT_CURRENT_READING))))
            .andExpect(jsonPath("$.[*].consumptionM3").value(hasItem(sameNumber(DEFAULT_CONSUMPTION_M_3))))
            .andExpect(jsonPath("$.[*].recordQuality").value(hasItem(DEFAULT_RECORD_QUALITY.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWaterConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWaterConsumptionShouldNotBeFound(String filter) throws Exception {
        restWaterConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWaterConsumptionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWaterConsumption() throws Exception {
        // Get the waterConsumption
        restWaterConsumptionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWaterConsumption() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the waterConsumption
        WaterConsumption updatedWaterConsumption = waterConsumptionRepository.findById(waterConsumption.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWaterConsumption are not directly saved in db
        em.detach(updatedWaterConsumption);
        updatedWaterConsumption
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .previousReading(UPDATED_PREVIOUS_READING)
            .currentReading(UPDATED_CURRENT_READING)
            .consumptionM3(UPDATED_CONSUMPTION_M_3)
            .recordQuality(UPDATED_RECORD_QUALITY)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(updatedWaterConsumption);

        restWaterConsumptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, waterConsumptionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(waterConsumptionDTO))
            )
            .andExpect(status().isOk());

        // Validate the WaterConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWaterConsumptionToMatchAllProperties(updatedWaterConsumption);
    }

    @Test
    @Transactional
    void putNonExistingWaterConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterConsumption.setId(longCount.incrementAndGet());

        // Create the WaterConsumption
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWaterConsumptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, waterConsumptionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(waterConsumptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WaterConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWaterConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterConsumption.setId(longCount.incrementAndGet());

        // Create the WaterConsumption
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWaterConsumptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(waterConsumptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WaterConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWaterConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterConsumption.setId(longCount.incrementAndGet());

        // Create the WaterConsumption
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWaterConsumptionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(waterConsumptionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WaterConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWaterConsumptionWithPatch() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the waterConsumption using partial update
        WaterConsumption partialUpdatedWaterConsumption = new WaterConsumption();
        partialUpdatedWaterConsumption.setId(waterConsumption.getId());

        partialUpdatedWaterConsumption
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .periodEnd(UPDATED_PERIOD_END)
            .previousReading(UPDATED_PREVIOUS_READING)
            .currentReading(UPDATED_CURRENT_READING)
            .recordQuality(UPDATED_RECORD_QUALITY)
            .memo(UPDATED_MEMO);

        restWaterConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWaterConsumption.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWaterConsumption))
            )
            .andExpect(status().isOk());

        // Validate the WaterConsumption in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWaterConsumptionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWaterConsumption, waterConsumption),
            getPersistedWaterConsumption(waterConsumption)
        );
    }

    @Test
    @Transactional
    void fullUpdateWaterConsumptionWithPatch() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the waterConsumption using partial update
        WaterConsumption partialUpdatedWaterConsumption = new WaterConsumption();
        partialUpdatedWaterConsumption.setId(waterConsumption.getId());

        partialUpdatedWaterConsumption
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .previousReading(UPDATED_PREVIOUS_READING)
            .currentReading(UPDATED_CURRENT_READING)
            .consumptionM3(UPDATED_CONSUMPTION_M_3)
            .recordQuality(UPDATED_RECORD_QUALITY)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWaterConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWaterConsumption.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWaterConsumption))
            )
            .andExpect(status().isOk());

        // Validate the WaterConsumption in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWaterConsumptionUpdatableFieldsEquals(
            partialUpdatedWaterConsumption,
            getPersistedWaterConsumption(partialUpdatedWaterConsumption)
        );
    }

    @Test
    @Transactional
    void patchNonExistingWaterConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterConsumption.setId(longCount.incrementAndGet());

        // Create the WaterConsumption
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWaterConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, waterConsumptionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(waterConsumptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WaterConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWaterConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterConsumption.setId(longCount.incrementAndGet());

        // Create the WaterConsumption
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWaterConsumptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(waterConsumptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WaterConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWaterConsumption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        waterConsumption.setId(longCount.incrementAndGet());

        // Create the WaterConsumption
        WaterConsumptionDTO waterConsumptionDTO = waterConsumptionMapper.toDto(waterConsumption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWaterConsumptionMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(waterConsumptionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WaterConsumption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWaterConsumption() throws Exception {
        // Initialize the database
        insertedWaterConsumption = waterConsumptionRepository.saveAndFlush(waterConsumption);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the waterConsumption
        restWaterConsumptionMockMvc
            .perform(delete(ENTITY_API_URL_ID, waterConsumption.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return waterConsumptionRepository.count();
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

    protected WaterConsumption getPersistedWaterConsumption(WaterConsumption waterConsumption) {
        return waterConsumptionRepository.findById(waterConsumption.getId()).orElseThrow();
    }

    protected void assertPersistedWaterConsumptionToMatchAllProperties(WaterConsumption expectedWaterConsumption) {
        assertWaterConsumptionAllPropertiesEquals(expectedWaterConsumption, getPersistedWaterConsumption(expectedWaterConsumption));
    }

    protected void assertPersistedWaterConsumptionToMatchUpdatableProperties(WaterConsumption expectedWaterConsumption) {
        assertWaterConsumptionAllUpdatablePropertiesEquals(
            expectedWaterConsumption,
            getPersistedWaterConsumption(expectedWaterConsumption)
        );
    }
}
