package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SolarGenerationHistoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SolarGenerationHistory;
import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.domain.enumeration.SolarGenerationPeriod;
import com.ocmms.cmms.repository.SolarGenerationHistoryRepository;
import com.ocmms.cmms.service.SolarGenerationHistoryService;
import com.ocmms.cmms.service.dto.SolarGenerationHistoryDTO;
import com.ocmms.cmms.service.mapper.SolarGenerationHistoryMapper;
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
 * Integration tests for the {@link SolarGenerationHistoryResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class SolarGenerationHistoryResourceIT {

    private static final SolarGenerationPeriod DEFAULT_PERIOD_TYPE = SolarGenerationPeriod.FIFTEEN_MINUTES;
    private static final SolarGenerationPeriod UPDATED_PERIOD_TYPE = SolarGenerationPeriod.HOUR;

    private static final ZonedDateTime DEFAULT_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_ENERGY_KWH = new BigDecimal(1);
    private static final BigDecimal UPDATED_ENERGY_KWH = new BigDecimal(2);
    private static final BigDecimal SMALLER_ENERGY_KWH = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_MAX_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_MAX_POWER_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_MAX_POWER_KW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_AVERAGE_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_AVERAGE_POWER_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_AVERAGE_POWER_KW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT = new BigDecimal(1);
    private static final BigDecimal UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT = new BigDecimal(2);
    private static final BigDecimal SMALLER_INSTALLED_DC_CAPACITY_KW_SNAPSHOT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_SPECIFIC_YIELD_KWH_PER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_SPECIFIC_YIELD_KWH_PER_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_SPECIFIC_YIELD_KWH_PER_KW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_PERFORMANCE_RATIO_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_PERFORMANCE_RATIO_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_PERFORMANCE_RATIO_PCT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_AVAILABILITY_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_AVAILABILITY_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_AVAILABILITY_PCT = new BigDecimal(1 - 1);

    private static final Integer DEFAULT_FAULT_COUNT = 1;
    private static final Integer UPDATED_FAULT_COUNT = 2;
    private static final Integer SMALLER_FAULT_COUNT = 1 - 1;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/solar-generation-histories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarGenerationHistoryRepository solarGenerationHistoryRepository;

    @Mock
    private SolarGenerationHistoryRepository solarGenerationHistoryRepositoryMock;

    @Autowired
    private SolarGenerationHistoryMapper solarGenerationHistoryMapper;

    @Mock
    private SolarGenerationHistoryService solarGenerationHistoryServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarGenerationHistoryMockMvc;

    private SolarGenerationHistory solarGenerationHistory;

    private SolarGenerationHistory insertedSolarGenerationHistory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarGenerationHistory createEntity(EntityManager em) {
        SolarGenerationHistory solarGenerationHistory = new SolarGenerationHistory()
            .periodType(DEFAULT_PERIOD_TYPE)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .energyKwh(DEFAULT_ENERGY_KWH)
            .maxPowerKw(DEFAULT_MAX_POWER_KW)
            .averagePowerKw(DEFAULT_AVERAGE_POWER_KW)
            .installedDcCapacityKwSnapshot(DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)
            .specificYieldKwhPerKw(DEFAULT_SPECIFIC_YIELD_KWH_PER_KW)
            .performanceRatioPct(DEFAULT_PERFORMANCE_RATIO_PCT)
            .availabilityPct(DEFAULT_AVAILABILITY_PCT)
            .faultCount(DEFAULT_FAULT_COUNT)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        SolarInverter solarInverter;
        if (TestUtil.findAll(em, SolarInverter.class).isEmpty()) {
            solarInverter = SolarInverterResourceIT.createEntity(em);
            em.persist(solarInverter);
            em.flush();
        } else {
            solarInverter = TestUtil.findAll(em, SolarInverter.class).getFirst();
        }
        solarGenerationHistory.setInverter(solarInverter);
        return solarGenerationHistory;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarGenerationHistory createUpdatedEntity(EntityManager em) {
        SolarGenerationHistory updatedSolarGenerationHistory = new SolarGenerationHistory()
            .periodType(UPDATED_PERIOD_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .energyKwh(UPDATED_ENERGY_KWH)
            .maxPowerKw(UPDATED_MAX_POWER_KW)
            .averagePowerKw(UPDATED_AVERAGE_POWER_KW)
            .installedDcCapacityKwSnapshot(UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)
            .specificYieldKwhPerKw(UPDATED_SPECIFIC_YIELD_KWH_PER_KW)
            .performanceRatioPct(UPDATED_PERFORMANCE_RATIO_PCT)
            .availabilityPct(UPDATED_AVAILABILITY_PCT)
            .faultCount(UPDATED_FAULT_COUNT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        SolarInverter solarInverter;
        if (TestUtil.findAll(em, SolarInverter.class).isEmpty()) {
            solarInverter = SolarInverterResourceIT.createUpdatedEntity(em);
            em.persist(solarInverter);
            em.flush();
        } else {
            solarInverter = TestUtil.findAll(em, SolarInverter.class).getFirst();
        }
        updatedSolarGenerationHistory.setInverter(solarInverter);
        return updatedSolarGenerationHistory;
    }

    @BeforeEach
    void initTest() {
        solarGenerationHistory = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarGenerationHistory != null) {
            solarGenerationHistoryRepository.delete(insertedSolarGenerationHistory);
            insertedSolarGenerationHistory = null;
        }
    }

    @Test
    @Transactional
    void createSolarGenerationHistory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarGenerationHistory
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);
        var returnedSolarGenerationHistoryDTO = om.readValue(
            restSolarGenerationHistoryMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarGenerationHistoryDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarGenerationHistoryDTO.class
        );

        // Validate the SolarGenerationHistory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSolarGenerationHistory = solarGenerationHistoryMapper.toEntity(returnedSolarGenerationHistoryDTO);
        assertSolarGenerationHistoryUpdatableFieldsEquals(
            returnedSolarGenerationHistory,
            getPersistedSolarGenerationHistory(returnedSolarGenerationHistory)
        );

        insertedSolarGenerationHistory = returnedSolarGenerationHistory;
    }

    @Test
    @Transactional
    void createSolarGenerationHistoryWithExistingId() throws Exception {
        // Create the SolarGenerationHistory with an existing ID
        solarGenerationHistory.setId(1L);
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarGenerationHistoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarGenerationHistoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SolarGenerationHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPeriodTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarGenerationHistory.setPeriodType(null);

        // Create the SolarGenerationHistory, which fails.
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        restSolarGenerationHistoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarGenerationHistoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarGenerationHistory.setPeriodStart(null);

        // Create the SolarGenerationHistory, which fails.
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        restSolarGenerationHistoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarGenerationHistoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodEndIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarGenerationHistory.setPeriodEnd(null);

        // Create the SolarGenerationHistory, which fails.
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        restSolarGenerationHistoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarGenerationHistoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEnergyKwhIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarGenerationHistory.setEnergyKwh(null);

        // Create the SolarGenerationHistory, which fails.
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        restSolarGenerationHistoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarGenerationHistoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistories() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList
        restSolarGenerationHistoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarGenerationHistory.getId().intValue())))
            .andExpect(jsonPath("$.[*].periodType").value(hasItem(DEFAULT_PERIOD_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].energyKwh").value(hasItem(sameNumber(DEFAULT_ENERGY_KWH))))
            .andExpect(jsonPath("$.[*].maxPowerKw").value(hasItem(sameNumber(DEFAULT_MAX_POWER_KW))))
            .andExpect(jsonPath("$.[*].averagePowerKw").value(hasItem(sameNumber(DEFAULT_AVERAGE_POWER_KW))))
            .andExpect(
                jsonPath("$.[*].installedDcCapacityKwSnapshot").value(hasItem(sameNumber(DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)))
            )
            .andExpect(jsonPath("$.[*].specificYieldKwhPerKw").value(hasItem(sameNumber(DEFAULT_SPECIFIC_YIELD_KWH_PER_KW))))
            .andExpect(jsonPath("$.[*].performanceRatioPct").value(hasItem(sameNumber(DEFAULT_PERFORMANCE_RATIO_PCT))))
            .andExpect(jsonPath("$.[*].availabilityPct").value(hasItem(sameNumber(DEFAULT_AVAILABILITY_PCT))))
            .andExpect(jsonPath("$.[*].faultCount").value(hasItem(DEFAULT_FAULT_COUNT)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarGenerationHistoriesWithEagerRelationshipsIsEnabled() throws Exception {
        when(solarGenerationHistoryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarGenerationHistoryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(solarGenerationHistoryServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarGenerationHistoriesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(solarGenerationHistoryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarGenerationHistoryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(solarGenerationHistoryRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getSolarGenerationHistory() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get the solarGenerationHistory
        restSolarGenerationHistoryMockMvc
            .perform(get(ENTITY_API_URL_ID, solarGenerationHistory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarGenerationHistory.getId().intValue()))
            .andExpect(jsonPath("$.periodType").value(DEFAULT_PERIOD_TYPE.toString()))
            .andExpect(jsonPath("$.periodStart").value(sameInstant(DEFAULT_PERIOD_START)))
            .andExpect(jsonPath("$.periodEnd").value(sameInstant(DEFAULT_PERIOD_END)))
            .andExpect(jsonPath("$.energyKwh").value(sameNumber(DEFAULT_ENERGY_KWH)))
            .andExpect(jsonPath("$.maxPowerKw").value(sameNumber(DEFAULT_MAX_POWER_KW)))
            .andExpect(jsonPath("$.averagePowerKw").value(sameNumber(DEFAULT_AVERAGE_POWER_KW)))
            .andExpect(jsonPath("$.installedDcCapacityKwSnapshot").value(sameNumber(DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)))
            .andExpect(jsonPath("$.specificYieldKwhPerKw").value(sameNumber(DEFAULT_SPECIFIC_YIELD_KWH_PER_KW)))
            .andExpect(jsonPath("$.performanceRatioPct").value(sameNumber(DEFAULT_PERFORMANCE_RATIO_PCT)))
            .andExpect(jsonPath("$.availabilityPct").value(sameNumber(DEFAULT_AVAILABILITY_PCT)))
            .andExpect(jsonPath("$.faultCount").value(DEFAULT_FAULT_COUNT))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getSolarGenerationHistoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        Long id = solarGenerationHistory.getId();

        defaultSolarGenerationHistoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultSolarGenerationHistoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultSolarGenerationHistoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodType equals to
        defaultSolarGenerationHistoryFiltering("periodType.equals=" + DEFAULT_PERIOD_TYPE, "periodType.equals=" + UPDATED_PERIOD_TYPE);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodType in
        defaultSolarGenerationHistoryFiltering(
            "periodType.in=" + DEFAULT_PERIOD_TYPE + "," + UPDATED_PERIOD_TYPE,
            "periodType.in=" + UPDATED_PERIOD_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodType is not null
        defaultSolarGenerationHistoryFiltering("periodType.specified=true", "periodType.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodStart equals to
        defaultSolarGenerationHistoryFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodStart in
        defaultSolarGenerationHistoryFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodStart is not null
        defaultSolarGenerationHistoryFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodStart is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodStart is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodStart is less than
        defaultSolarGenerationHistoryFiltering(
            "periodStart.lessThan=" + UPDATED_PERIOD_START,
            "periodStart.lessThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodStart is greater than
        defaultSolarGenerationHistoryFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodEnd equals to
        defaultSolarGenerationHistoryFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodEnd in
        defaultSolarGenerationHistoryFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodEnd is not null
        defaultSolarGenerationHistoryFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodEnd is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodEnd is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodEnd is less than
        defaultSolarGenerationHistoryFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where periodEnd is greater than
        defaultSolarGenerationHistoryFiltering(
            "periodEnd.greaterThan=" + SMALLER_PERIOD_END,
            "periodEnd.greaterThan=" + DEFAULT_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByEnergyKwhIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where energyKwh equals to
        defaultSolarGenerationHistoryFiltering("energyKwh.equals=" + DEFAULT_ENERGY_KWH, "energyKwh.equals=" + UPDATED_ENERGY_KWH);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByEnergyKwhIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where energyKwh in
        defaultSolarGenerationHistoryFiltering(
            "energyKwh.in=" + DEFAULT_ENERGY_KWH + "," + UPDATED_ENERGY_KWH,
            "energyKwh.in=" + UPDATED_ENERGY_KWH
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByEnergyKwhIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where energyKwh is not null
        defaultSolarGenerationHistoryFiltering("energyKwh.specified=true", "energyKwh.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByEnergyKwhIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where energyKwh is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "energyKwh.greaterThanOrEqual=" + DEFAULT_ENERGY_KWH,
            "energyKwh.greaterThanOrEqual=" + UPDATED_ENERGY_KWH
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByEnergyKwhIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where energyKwh is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "energyKwh.lessThanOrEqual=" + DEFAULT_ENERGY_KWH,
            "energyKwh.lessThanOrEqual=" + SMALLER_ENERGY_KWH
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByEnergyKwhIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where energyKwh is less than
        defaultSolarGenerationHistoryFiltering("energyKwh.lessThan=" + UPDATED_ENERGY_KWH, "energyKwh.lessThan=" + DEFAULT_ENERGY_KWH);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByEnergyKwhIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where energyKwh is greater than
        defaultSolarGenerationHistoryFiltering(
            "energyKwh.greaterThan=" + SMALLER_ENERGY_KWH,
            "energyKwh.greaterThan=" + DEFAULT_ENERGY_KWH
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByMaxPowerKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where maxPowerKw equals to
        defaultSolarGenerationHistoryFiltering("maxPowerKw.equals=" + DEFAULT_MAX_POWER_KW, "maxPowerKw.equals=" + UPDATED_MAX_POWER_KW);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByMaxPowerKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where maxPowerKw in
        defaultSolarGenerationHistoryFiltering(
            "maxPowerKw.in=" + DEFAULT_MAX_POWER_KW + "," + UPDATED_MAX_POWER_KW,
            "maxPowerKw.in=" + UPDATED_MAX_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByMaxPowerKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where maxPowerKw is not null
        defaultSolarGenerationHistoryFiltering("maxPowerKw.specified=true", "maxPowerKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByMaxPowerKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where maxPowerKw is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "maxPowerKw.greaterThanOrEqual=" + DEFAULT_MAX_POWER_KW,
            "maxPowerKw.greaterThanOrEqual=" + UPDATED_MAX_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByMaxPowerKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where maxPowerKw is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "maxPowerKw.lessThanOrEqual=" + DEFAULT_MAX_POWER_KW,
            "maxPowerKw.lessThanOrEqual=" + SMALLER_MAX_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByMaxPowerKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where maxPowerKw is less than
        defaultSolarGenerationHistoryFiltering(
            "maxPowerKw.lessThan=" + UPDATED_MAX_POWER_KW,
            "maxPowerKw.lessThan=" + DEFAULT_MAX_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByMaxPowerKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where maxPowerKw is greater than
        defaultSolarGenerationHistoryFiltering(
            "maxPowerKw.greaterThan=" + SMALLER_MAX_POWER_KW,
            "maxPowerKw.greaterThan=" + DEFAULT_MAX_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAveragePowerKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where averagePowerKw equals to
        defaultSolarGenerationHistoryFiltering(
            "averagePowerKw.equals=" + DEFAULT_AVERAGE_POWER_KW,
            "averagePowerKw.equals=" + UPDATED_AVERAGE_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAveragePowerKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where averagePowerKw in
        defaultSolarGenerationHistoryFiltering(
            "averagePowerKw.in=" + DEFAULT_AVERAGE_POWER_KW + "," + UPDATED_AVERAGE_POWER_KW,
            "averagePowerKw.in=" + UPDATED_AVERAGE_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAveragePowerKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where averagePowerKw is not null
        defaultSolarGenerationHistoryFiltering("averagePowerKw.specified=true", "averagePowerKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAveragePowerKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where averagePowerKw is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "averagePowerKw.greaterThanOrEqual=" + DEFAULT_AVERAGE_POWER_KW,
            "averagePowerKw.greaterThanOrEqual=" + UPDATED_AVERAGE_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAveragePowerKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where averagePowerKw is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "averagePowerKw.lessThanOrEqual=" + DEFAULT_AVERAGE_POWER_KW,
            "averagePowerKw.lessThanOrEqual=" + SMALLER_AVERAGE_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAveragePowerKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where averagePowerKw is less than
        defaultSolarGenerationHistoryFiltering(
            "averagePowerKw.lessThan=" + UPDATED_AVERAGE_POWER_KW,
            "averagePowerKw.lessThan=" + DEFAULT_AVERAGE_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAveragePowerKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where averagePowerKw is greater than
        defaultSolarGenerationHistoryFiltering(
            "averagePowerKw.greaterThan=" + SMALLER_AVERAGE_POWER_KW,
            "averagePowerKw.greaterThan=" + DEFAULT_AVERAGE_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByInstalledDcCapacityKwSnapshotIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where installedDcCapacityKwSnapshot equals to
        defaultSolarGenerationHistoryFiltering(
            "installedDcCapacityKwSnapshot.equals=" + DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT,
            "installedDcCapacityKwSnapshot.equals=" + UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByInstalledDcCapacityKwSnapshotIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where installedDcCapacityKwSnapshot in
        defaultSolarGenerationHistoryFiltering(
            "installedDcCapacityKwSnapshot.in=" +
                DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT +
                "," +
                UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT,
            "installedDcCapacityKwSnapshot.in=" + UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByInstalledDcCapacityKwSnapshotIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where installedDcCapacityKwSnapshot is not null
        defaultSolarGenerationHistoryFiltering(
            "installedDcCapacityKwSnapshot.specified=true",
            "installedDcCapacityKwSnapshot.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByInstalledDcCapacityKwSnapshotIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where installedDcCapacityKwSnapshot is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "installedDcCapacityKwSnapshot.greaterThanOrEqual=" + DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT,
            "installedDcCapacityKwSnapshot.greaterThanOrEqual=" + UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByInstalledDcCapacityKwSnapshotIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where installedDcCapacityKwSnapshot is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "installedDcCapacityKwSnapshot.lessThanOrEqual=" + DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT,
            "installedDcCapacityKwSnapshot.lessThanOrEqual=" + SMALLER_INSTALLED_DC_CAPACITY_KW_SNAPSHOT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByInstalledDcCapacityKwSnapshotIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where installedDcCapacityKwSnapshot is less than
        defaultSolarGenerationHistoryFiltering(
            "installedDcCapacityKwSnapshot.lessThan=" + UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT,
            "installedDcCapacityKwSnapshot.lessThan=" + DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByInstalledDcCapacityKwSnapshotIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where installedDcCapacityKwSnapshot is greater than
        defaultSolarGenerationHistoryFiltering(
            "installedDcCapacityKwSnapshot.greaterThan=" + SMALLER_INSTALLED_DC_CAPACITY_KW_SNAPSHOT,
            "installedDcCapacityKwSnapshot.greaterThan=" + DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesBySpecificYieldKwhPerKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where specificYieldKwhPerKw equals to
        defaultSolarGenerationHistoryFiltering(
            "specificYieldKwhPerKw.equals=" + DEFAULT_SPECIFIC_YIELD_KWH_PER_KW,
            "specificYieldKwhPerKw.equals=" + UPDATED_SPECIFIC_YIELD_KWH_PER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesBySpecificYieldKwhPerKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where specificYieldKwhPerKw in
        defaultSolarGenerationHistoryFiltering(
            "specificYieldKwhPerKw.in=" + DEFAULT_SPECIFIC_YIELD_KWH_PER_KW + "," + UPDATED_SPECIFIC_YIELD_KWH_PER_KW,
            "specificYieldKwhPerKw.in=" + UPDATED_SPECIFIC_YIELD_KWH_PER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesBySpecificYieldKwhPerKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where specificYieldKwhPerKw is not null
        defaultSolarGenerationHistoryFiltering("specificYieldKwhPerKw.specified=true", "specificYieldKwhPerKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesBySpecificYieldKwhPerKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where specificYieldKwhPerKw is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "specificYieldKwhPerKw.greaterThanOrEqual=" + DEFAULT_SPECIFIC_YIELD_KWH_PER_KW,
            "specificYieldKwhPerKw.greaterThanOrEqual=" + UPDATED_SPECIFIC_YIELD_KWH_PER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesBySpecificYieldKwhPerKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where specificYieldKwhPerKw is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "specificYieldKwhPerKw.lessThanOrEqual=" + DEFAULT_SPECIFIC_YIELD_KWH_PER_KW,
            "specificYieldKwhPerKw.lessThanOrEqual=" + SMALLER_SPECIFIC_YIELD_KWH_PER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesBySpecificYieldKwhPerKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where specificYieldKwhPerKw is less than
        defaultSolarGenerationHistoryFiltering(
            "specificYieldKwhPerKw.lessThan=" + UPDATED_SPECIFIC_YIELD_KWH_PER_KW,
            "specificYieldKwhPerKw.lessThan=" + DEFAULT_SPECIFIC_YIELD_KWH_PER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesBySpecificYieldKwhPerKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where specificYieldKwhPerKw is greater than
        defaultSolarGenerationHistoryFiltering(
            "specificYieldKwhPerKw.greaterThan=" + SMALLER_SPECIFIC_YIELD_KWH_PER_KW,
            "specificYieldKwhPerKw.greaterThan=" + DEFAULT_SPECIFIC_YIELD_KWH_PER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPerformanceRatioPctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where performanceRatioPct equals to
        defaultSolarGenerationHistoryFiltering(
            "performanceRatioPct.equals=" + DEFAULT_PERFORMANCE_RATIO_PCT,
            "performanceRatioPct.equals=" + UPDATED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPerformanceRatioPctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where performanceRatioPct in
        defaultSolarGenerationHistoryFiltering(
            "performanceRatioPct.in=" + DEFAULT_PERFORMANCE_RATIO_PCT + "," + UPDATED_PERFORMANCE_RATIO_PCT,
            "performanceRatioPct.in=" + UPDATED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPerformanceRatioPctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where performanceRatioPct is not null
        defaultSolarGenerationHistoryFiltering("performanceRatioPct.specified=true", "performanceRatioPct.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPerformanceRatioPctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where performanceRatioPct is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "performanceRatioPct.greaterThanOrEqual=" + DEFAULT_PERFORMANCE_RATIO_PCT,
            "performanceRatioPct.greaterThanOrEqual=" + UPDATED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPerformanceRatioPctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where performanceRatioPct is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "performanceRatioPct.lessThanOrEqual=" + DEFAULT_PERFORMANCE_RATIO_PCT,
            "performanceRatioPct.lessThanOrEqual=" + SMALLER_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPerformanceRatioPctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where performanceRatioPct is less than
        defaultSolarGenerationHistoryFiltering(
            "performanceRatioPct.lessThan=" + UPDATED_PERFORMANCE_RATIO_PCT,
            "performanceRatioPct.lessThan=" + DEFAULT_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByPerformanceRatioPctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where performanceRatioPct is greater than
        defaultSolarGenerationHistoryFiltering(
            "performanceRatioPct.greaterThan=" + SMALLER_PERFORMANCE_RATIO_PCT,
            "performanceRatioPct.greaterThan=" + DEFAULT_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAvailabilityPctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where availabilityPct equals to
        defaultSolarGenerationHistoryFiltering(
            "availabilityPct.equals=" + DEFAULT_AVAILABILITY_PCT,
            "availabilityPct.equals=" + UPDATED_AVAILABILITY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAvailabilityPctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where availabilityPct in
        defaultSolarGenerationHistoryFiltering(
            "availabilityPct.in=" + DEFAULT_AVAILABILITY_PCT + "," + UPDATED_AVAILABILITY_PCT,
            "availabilityPct.in=" + UPDATED_AVAILABILITY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAvailabilityPctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where availabilityPct is not null
        defaultSolarGenerationHistoryFiltering("availabilityPct.specified=true", "availabilityPct.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAvailabilityPctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where availabilityPct is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "availabilityPct.greaterThanOrEqual=" + DEFAULT_AVAILABILITY_PCT,
            "availabilityPct.greaterThanOrEqual=" + UPDATED_AVAILABILITY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAvailabilityPctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where availabilityPct is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "availabilityPct.lessThanOrEqual=" + DEFAULT_AVAILABILITY_PCT,
            "availabilityPct.lessThanOrEqual=" + SMALLER_AVAILABILITY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAvailabilityPctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where availabilityPct is less than
        defaultSolarGenerationHistoryFiltering(
            "availabilityPct.lessThan=" + UPDATED_AVAILABILITY_PCT,
            "availabilityPct.lessThan=" + DEFAULT_AVAILABILITY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByAvailabilityPctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where availabilityPct is greater than
        defaultSolarGenerationHistoryFiltering(
            "availabilityPct.greaterThan=" + SMALLER_AVAILABILITY_PCT,
            "availabilityPct.greaterThan=" + DEFAULT_AVAILABILITY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByFaultCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where faultCount equals to
        defaultSolarGenerationHistoryFiltering("faultCount.equals=" + DEFAULT_FAULT_COUNT, "faultCount.equals=" + UPDATED_FAULT_COUNT);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByFaultCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where faultCount in
        defaultSolarGenerationHistoryFiltering(
            "faultCount.in=" + DEFAULT_FAULT_COUNT + "," + UPDATED_FAULT_COUNT,
            "faultCount.in=" + UPDATED_FAULT_COUNT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByFaultCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where faultCount is not null
        defaultSolarGenerationHistoryFiltering("faultCount.specified=true", "faultCount.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByFaultCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where faultCount is greater than or equal to
        defaultSolarGenerationHistoryFiltering(
            "faultCount.greaterThanOrEqual=" + DEFAULT_FAULT_COUNT,
            "faultCount.greaterThanOrEqual=" + UPDATED_FAULT_COUNT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByFaultCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where faultCount is less than or equal to
        defaultSolarGenerationHistoryFiltering(
            "faultCount.lessThanOrEqual=" + DEFAULT_FAULT_COUNT,
            "faultCount.lessThanOrEqual=" + SMALLER_FAULT_COUNT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByFaultCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where faultCount is less than
        defaultSolarGenerationHistoryFiltering("faultCount.lessThan=" + UPDATED_FAULT_COUNT, "faultCount.lessThan=" + DEFAULT_FAULT_COUNT);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByFaultCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where faultCount is greater than
        defaultSolarGenerationHistoryFiltering(
            "faultCount.greaterThan=" + SMALLER_FAULT_COUNT,
            "faultCount.greaterThan=" + DEFAULT_FAULT_COUNT
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where createdBy equals to
        defaultSolarGenerationHistoryFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where createdBy in
        defaultSolarGenerationHistoryFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where createdBy is not null
        defaultSolarGenerationHistoryFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where createdBy contains
        defaultSolarGenerationHistoryFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where createdBy does not contain
        defaultSolarGenerationHistoryFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where createdDate equals to
        defaultSolarGenerationHistoryFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where createdDate in
        defaultSolarGenerationHistoryFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where createdDate is not null
        defaultSolarGenerationHistoryFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where lastModifiedBy equals to
        defaultSolarGenerationHistoryFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where lastModifiedBy in
        defaultSolarGenerationHistoryFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where lastModifiedBy is not null
        defaultSolarGenerationHistoryFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where lastModifiedBy contains
        defaultSolarGenerationHistoryFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where lastModifiedBy does not contain
        defaultSolarGenerationHistoryFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where lastModifiedDate equals to
        defaultSolarGenerationHistoryFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where lastModifiedDate in
        defaultSolarGenerationHistoryFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        // Get all the solarGenerationHistoryList where lastModifiedDate is not null
        defaultSolarGenerationHistoryFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarGenerationHistoriesByInverterIsEqualToSomething() throws Exception {
        SolarInverter inverter;
        if (TestUtil.findAll(em, SolarInverter.class).isEmpty()) {
            solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);
            inverter = SolarInverterResourceIT.createEntity(em);
        } else {
            inverter = TestUtil.findAll(em, SolarInverter.class).getFirst();
        }
        em.persist(inverter);
        em.flush();
        solarGenerationHistory.setInverter(inverter);
        solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);
        Long inverterId = inverter.getId();
        // Get all the solarGenerationHistoryList where inverter equals to inverterId
        defaultSolarGenerationHistoryShouldBeFound("inverterId.equals=" + inverterId);

        // Get all the solarGenerationHistoryList where inverter equals to (inverterId + 1)
        defaultSolarGenerationHistoryShouldNotBeFound("inverterId.equals=" + (inverterId + 1));
    }

    private void defaultSolarGenerationHistoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultSolarGenerationHistoryShouldBeFound(shouldBeFound);
        defaultSolarGenerationHistoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSolarGenerationHistoryShouldBeFound(String filter) throws Exception {
        restSolarGenerationHistoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarGenerationHistory.getId().intValue())))
            .andExpect(jsonPath("$.[*].periodType").value(hasItem(DEFAULT_PERIOD_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].energyKwh").value(hasItem(sameNumber(DEFAULT_ENERGY_KWH))))
            .andExpect(jsonPath("$.[*].maxPowerKw").value(hasItem(sameNumber(DEFAULT_MAX_POWER_KW))))
            .andExpect(jsonPath("$.[*].averagePowerKw").value(hasItem(sameNumber(DEFAULT_AVERAGE_POWER_KW))))
            .andExpect(
                jsonPath("$.[*].installedDcCapacityKwSnapshot").value(hasItem(sameNumber(DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)))
            )
            .andExpect(jsonPath("$.[*].specificYieldKwhPerKw").value(hasItem(sameNumber(DEFAULT_SPECIFIC_YIELD_KWH_PER_KW))))
            .andExpect(jsonPath("$.[*].performanceRatioPct").value(hasItem(sameNumber(DEFAULT_PERFORMANCE_RATIO_PCT))))
            .andExpect(jsonPath("$.[*].availabilityPct").value(hasItem(sameNumber(DEFAULT_AVAILABILITY_PCT))))
            .andExpect(jsonPath("$.[*].faultCount").value(hasItem(DEFAULT_FAULT_COUNT)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restSolarGenerationHistoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSolarGenerationHistoryShouldNotBeFound(String filter) throws Exception {
        restSolarGenerationHistoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSolarGenerationHistoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSolarGenerationHistory() throws Exception {
        // Get the solarGenerationHistory
        restSolarGenerationHistoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarGenerationHistory() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarGenerationHistory
        SolarGenerationHistory updatedSolarGenerationHistory = solarGenerationHistoryRepository
            .findById(solarGenerationHistory.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedSolarGenerationHistory are not directly saved in db
        em.detach(updatedSolarGenerationHistory);
        updatedSolarGenerationHistory
            .periodType(UPDATED_PERIOD_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .energyKwh(UPDATED_ENERGY_KWH)
            .maxPowerKw(UPDATED_MAX_POWER_KW)
            .averagePowerKw(UPDATED_AVERAGE_POWER_KW)
            .installedDcCapacityKwSnapshot(UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)
            .specificYieldKwhPerKw(UPDATED_SPECIFIC_YIELD_KWH_PER_KW)
            .performanceRatioPct(UPDATED_PERFORMANCE_RATIO_PCT)
            .availabilityPct(UPDATED_AVAILABILITY_PCT)
            .faultCount(UPDATED_FAULT_COUNT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(updatedSolarGenerationHistory);

        restSolarGenerationHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarGenerationHistoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarGenerationHistoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the SolarGenerationHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarGenerationHistoryToMatchAllProperties(updatedSolarGenerationHistory);
    }

    @Test
    @Transactional
    void putNonExistingSolarGenerationHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarGenerationHistory.setId(longCount.incrementAndGet());

        // Create the SolarGenerationHistory
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarGenerationHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarGenerationHistoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarGenerationHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarGenerationHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarGenerationHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarGenerationHistory.setId(longCount.incrementAndGet());

        // Create the SolarGenerationHistory
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarGenerationHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarGenerationHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarGenerationHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarGenerationHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarGenerationHistory.setId(longCount.incrementAndGet());

        // Create the SolarGenerationHistory
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarGenerationHistoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarGenerationHistoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarGenerationHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarGenerationHistoryWithPatch() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarGenerationHistory using partial update
        SolarGenerationHistory partialUpdatedSolarGenerationHistory = new SolarGenerationHistory();
        partialUpdatedSolarGenerationHistory.setId(solarGenerationHistory.getId());

        partialUpdatedSolarGenerationHistory
            .periodType(UPDATED_PERIOD_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .maxPowerKw(UPDATED_MAX_POWER_KW)
            .performanceRatioPct(UPDATED_PERFORMANCE_RATIO_PCT)
            .availabilityPct(UPDATED_AVAILABILITY_PCT)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restSolarGenerationHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarGenerationHistory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarGenerationHistory))
            )
            .andExpect(status().isOk());

        // Validate the SolarGenerationHistory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarGenerationHistoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarGenerationHistory, solarGenerationHistory),
            getPersistedSolarGenerationHistory(solarGenerationHistory)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarGenerationHistoryWithPatch() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarGenerationHistory using partial update
        SolarGenerationHistory partialUpdatedSolarGenerationHistory = new SolarGenerationHistory();
        partialUpdatedSolarGenerationHistory.setId(solarGenerationHistory.getId());

        partialUpdatedSolarGenerationHistory
            .periodType(UPDATED_PERIOD_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .energyKwh(UPDATED_ENERGY_KWH)
            .maxPowerKw(UPDATED_MAX_POWER_KW)
            .averagePowerKw(UPDATED_AVERAGE_POWER_KW)
            .installedDcCapacityKwSnapshot(UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)
            .specificYieldKwhPerKw(UPDATED_SPECIFIC_YIELD_KWH_PER_KW)
            .performanceRatioPct(UPDATED_PERFORMANCE_RATIO_PCT)
            .availabilityPct(UPDATED_AVAILABILITY_PCT)
            .faultCount(UPDATED_FAULT_COUNT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarGenerationHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarGenerationHistory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarGenerationHistory))
            )
            .andExpect(status().isOk());

        // Validate the SolarGenerationHistory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarGenerationHistoryUpdatableFieldsEquals(
            partialUpdatedSolarGenerationHistory,
            getPersistedSolarGenerationHistory(partialUpdatedSolarGenerationHistory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSolarGenerationHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarGenerationHistory.setId(longCount.incrementAndGet());

        // Create the SolarGenerationHistory
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarGenerationHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarGenerationHistoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarGenerationHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarGenerationHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarGenerationHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarGenerationHistory.setId(longCount.incrementAndGet());

        // Create the SolarGenerationHistory
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarGenerationHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarGenerationHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarGenerationHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarGenerationHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarGenerationHistory.setId(longCount.incrementAndGet());

        // Create the SolarGenerationHistory
        SolarGenerationHistoryDTO solarGenerationHistoryDTO = solarGenerationHistoryMapper.toDto(solarGenerationHistory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarGenerationHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(solarGenerationHistoryDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarGenerationHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarGenerationHistory() throws Exception {
        // Initialize the database
        insertedSolarGenerationHistory = solarGenerationHistoryRepository.saveAndFlush(solarGenerationHistory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarGenerationHistory
        restSolarGenerationHistoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarGenerationHistory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarGenerationHistoryRepository.count();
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

    protected SolarGenerationHistory getPersistedSolarGenerationHistory(SolarGenerationHistory solarGenerationHistory) {
        return solarGenerationHistoryRepository.findById(solarGenerationHistory.getId()).orElseThrow();
    }

    protected void assertPersistedSolarGenerationHistoryToMatchAllProperties(SolarGenerationHistory expectedSolarGenerationHistory) {
        assertSolarGenerationHistoryAllPropertiesEquals(
            expectedSolarGenerationHistory,
            getPersistedSolarGenerationHistory(expectedSolarGenerationHistory)
        );
    }

    protected void assertPersistedSolarGenerationHistoryToMatchUpdatableProperties(SolarGenerationHistory expectedSolarGenerationHistory) {
        assertSolarGenerationHistoryAllUpdatablePropertiesEquals(
            expectedSolarGenerationHistory,
            getPersistedSolarGenerationHistory(expectedSolarGenerationHistory)
        );
    }
}
