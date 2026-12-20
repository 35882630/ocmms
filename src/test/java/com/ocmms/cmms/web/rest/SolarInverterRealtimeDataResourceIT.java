package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SolarInverterRealtimeDataAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.domain.SolarInverterRealtimeData;
import com.ocmms.cmms.domain.enumeration.SolarCommunicationStatus;
import com.ocmms.cmms.domain.enumeration.SolarOperationState;
import com.ocmms.cmms.repository.SolarInverterRealtimeDataRepository;
import com.ocmms.cmms.service.SolarInverterRealtimeDataService;
import com.ocmms.cmms.service.dto.SolarInverterRealtimeDataDTO;
import com.ocmms.cmms.service.mapper.SolarInverterRealtimeDataMapper;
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
 * Integration tests for the {@link SolarInverterRealtimeDataResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class SolarInverterRealtimeDataResourceIT {

    private static final ZonedDateTime DEFAULT_SAMPLED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_SAMPLED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_RECEIVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RECEIVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_DC_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_DC_POWER_KW = new BigDecimal(2);

    private static final BigDecimal DEFAULT_AC_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_AC_POWER_KW = new BigDecimal(2);

    private static final BigDecimal DEFAULT_DAILY_ENERGY_KWH = new BigDecimal(1);
    private static final BigDecimal UPDATED_DAILY_ENERGY_KWH = new BigDecimal(2);

    private static final BigDecimal DEFAULT_TOTAL_ENERGY_KWH = new BigDecimal(1);
    private static final BigDecimal UPDATED_TOTAL_ENERGY_KWH = new BigDecimal(2);

    private static final BigDecimal DEFAULT_IRRADIANCE_WM_2 = new BigDecimal(1);
    private static final BigDecimal UPDATED_IRRADIANCE_WM_2 = new BigDecimal(2);

    private static final BigDecimal DEFAULT_MODULE_TEMPERATURE_C = new BigDecimal(1);
    private static final BigDecimal UPDATED_MODULE_TEMPERATURE_C = new BigDecimal(2);

    private static final BigDecimal DEFAULT_AMBIENT_TEMPERATURE_C = new BigDecimal(1);
    private static final BigDecimal UPDATED_AMBIENT_TEMPERATURE_C = new BigDecimal(2);

    private static final BigDecimal DEFAULT_GRID_VOLTAGE_V = new BigDecimal(1);
    private static final BigDecimal UPDATED_GRID_VOLTAGE_V = new BigDecimal(2);

    private static final BigDecimal DEFAULT_GRID_FREQUENCY_HZ = new BigDecimal(1);
    private static final BigDecimal UPDATED_GRID_FREQUENCY_HZ = new BigDecimal(2);

    private static final BigDecimal DEFAULT_POWER_FACTOR = new BigDecimal(1);
    private static final BigDecimal UPDATED_POWER_FACTOR = new BigDecimal(2);

    private static final BigDecimal DEFAULT_CONVERSION_EFFICIENCY_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_CONVERSION_EFFICIENCY_PCT = new BigDecimal(2);

    private static final BigDecimal DEFAULT_PERFORMANCE_RATIO_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_PERFORMANCE_RATIO_PCT = new BigDecimal(2);

    private static final BigDecimal DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT = new BigDecimal(1);
    private static final BigDecimal UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT = new BigDecimal(2);

    private static final SolarOperationState DEFAULT_OPERATION_STATE = SolarOperationState.RUNNING;
    private static final SolarOperationState UPDATED_OPERATION_STATE = SolarOperationState.STANDBY;

    private static final SolarCommunicationStatus DEFAULT_COMMUNICATION_STATUS = SolarCommunicationStatus.ONLINE;
    private static final SolarCommunicationStatus UPDATED_COMMUNICATION_STATUS = SolarCommunicationStatus.DELAYED;

    private static final String DEFAULT_FAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_FAULT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DATA_QUALITY = "AAAAAAAAAA";
    private static final String UPDATED_DATA_QUALITY = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/solar-inverter-realtime-data";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarInverterRealtimeDataRepository solarInverterRealtimeDataRepository;

    @Mock
    private SolarInverterRealtimeDataRepository solarInverterRealtimeDataRepositoryMock;

    @Autowired
    private SolarInverterRealtimeDataMapper solarInverterRealtimeDataMapper;

    @Mock
    private SolarInverterRealtimeDataService solarInverterRealtimeDataServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarInverterRealtimeDataMockMvc;

    private SolarInverterRealtimeData solarInverterRealtimeData;

    private SolarInverterRealtimeData insertedSolarInverterRealtimeData;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarInverterRealtimeData createEntity(EntityManager em) {
        SolarInverterRealtimeData solarInverterRealtimeData = new SolarInverterRealtimeData()
            .sampledAt(DEFAULT_SAMPLED_AT)
            .receivedAt(DEFAULT_RECEIVED_AT)
            .dcPowerKw(DEFAULT_DC_POWER_KW)
            .acPowerKw(DEFAULT_AC_POWER_KW)
            .dailyEnergyKwh(DEFAULT_DAILY_ENERGY_KWH)
            .totalEnergyKwh(DEFAULT_TOTAL_ENERGY_KWH)
            .irradianceWm2(DEFAULT_IRRADIANCE_WM_2)
            .moduleTemperatureC(DEFAULT_MODULE_TEMPERATURE_C)
            .ambientTemperatureC(DEFAULT_AMBIENT_TEMPERATURE_C)
            .gridVoltageV(DEFAULT_GRID_VOLTAGE_V)
            .gridFrequencyHz(DEFAULT_GRID_FREQUENCY_HZ)
            .powerFactor(DEFAULT_POWER_FACTOR)
            .conversionEfficiencyPct(DEFAULT_CONVERSION_EFFICIENCY_PCT)
            .performanceRatioPct(DEFAULT_PERFORMANCE_RATIO_PCT)
            .installedDcCapacityKwSnapshot(DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)
            .operationState(DEFAULT_OPERATION_STATE)
            .communicationStatus(DEFAULT_COMMUNICATION_STATUS)
            .faultCode(DEFAULT_FAULT_CODE)
            .dataQuality(DEFAULT_DATA_QUALITY)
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
        solarInverterRealtimeData.setInverter(solarInverter);
        return solarInverterRealtimeData;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarInverterRealtimeData createUpdatedEntity(EntityManager em) {
        SolarInverterRealtimeData updatedSolarInverterRealtimeData = new SolarInverterRealtimeData()
            .sampledAt(UPDATED_SAMPLED_AT)
            .receivedAt(UPDATED_RECEIVED_AT)
            .dcPowerKw(UPDATED_DC_POWER_KW)
            .acPowerKw(UPDATED_AC_POWER_KW)
            .dailyEnergyKwh(UPDATED_DAILY_ENERGY_KWH)
            .totalEnergyKwh(UPDATED_TOTAL_ENERGY_KWH)
            .irradianceWm2(UPDATED_IRRADIANCE_WM_2)
            .moduleTemperatureC(UPDATED_MODULE_TEMPERATURE_C)
            .ambientTemperatureC(UPDATED_AMBIENT_TEMPERATURE_C)
            .gridVoltageV(UPDATED_GRID_VOLTAGE_V)
            .gridFrequencyHz(UPDATED_GRID_FREQUENCY_HZ)
            .powerFactor(UPDATED_POWER_FACTOR)
            .conversionEfficiencyPct(UPDATED_CONVERSION_EFFICIENCY_PCT)
            .performanceRatioPct(UPDATED_PERFORMANCE_RATIO_PCT)
            .installedDcCapacityKwSnapshot(UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)
            .operationState(UPDATED_OPERATION_STATE)
            .communicationStatus(UPDATED_COMMUNICATION_STATUS)
            .faultCode(UPDATED_FAULT_CODE)
            .dataQuality(UPDATED_DATA_QUALITY)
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
        updatedSolarInverterRealtimeData.setInverter(solarInverter);
        return updatedSolarInverterRealtimeData;
    }

    @BeforeEach
    void initTest() {
        solarInverterRealtimeData = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarInverterRealtimeData != null) {
            solarInverterRealtimeDataRepository.delete(insertedSolarInverterRealtimeData);
            insertedSolarInverterRealtimeData = null;
        }
    }

    @Test
    @Transactional
    void createSolarInverterRealtimeData() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarInverterRealtimeData
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);
        var returnedSolarInverterRealtimeDataDTO = om.readValue(
            restSolarInverterRealtimeDataMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarInverterRealtimeDataDTO.class
        );

        // Validate the SolarInverterRealtimeData in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSolarInverterRealtimeData = solarInverterRealtimeDataMapper.toEntity(returnedSolarInverterRealtimeDataDTO);
        assertSolarInverterRealtimeDataUpdatableFieldsEquals(
            returnedSolarInverterRealtimeData,
            getPersistedSolarInverterRealtimeData(returnedSolarInverterRealtimeData)
        );

        insertedSolarInverterRealtimeData = returnedSolarInverterRealtimeData;
    }

    @Test
    @Transactional
    void createSolarInverterRealtimeDataWithExistingId() throws Exception {
        // Create the SolarInverterRealtimeData with an existing ID
        solarInverterRealtimeData.setId(1L);
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarInverterRealtimeDataMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverterRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSampledAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarInverterRealtimeData.setSampledAt(null);

        // Create the SolarInverterRealtimeData, which fails.
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        restSolarInverterRealtimeDataMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReceivedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarInverterRealtimeData.setReceivedAt(null);

        // Create the SolarInverterRealtimeData, which fails.
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        restSolarInverterRealtimeDataMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkOperationStateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarInverterRealtimeData.setOperationState(null);

        // Create the SolarInverterRealtimeData, which fails.
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        restSolarInverterRealtimeDataMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCommunicationStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarInverterRealtimeData.setCommunicationStatus(null);

        // Create the SolarInverterRealtimeData, which fails.
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        restSolarInverterRealtimeDataMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSolarInverterRealtimeDatas() throws Exception {
        // Initialize the database
        insertedSolarInverterRealtimeData = solarInverterRealtimeDataRepository.saveAndFlush(solarInverterRealtimeData);

        // Get all the solarInverterRealtimeDataList
        restSolarInverterRealtimeDataMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarInverterRealtimeData.getId().intValue())))
            .andExpect(jsonPath("$.[*].sampledAt").value(hasItem(sameInstant(DEFAULT_SAMPLED_AT))))
            .andExpect(jsonPath("$.[*].receivedAt").value(hasItem(sameInstant(DEFAULT_RECEIVED_AT))))
            .andExpect(jsonPath("$.[*].dcPowerKw").value(hasItem(sameNumber(DEFAULT_DC_POWER_KW))))
            .andExpect(jsonPath("$.[*].acPowerKw").value(hasItem(sameNumber(DEFAULT_AC_POWER_KW))))
            .andExpect(jsonPath("$.[*].dailyEnergyKwh").value(hasItem(sameNumber(DEFAULT_DAILY_ENERGY_KWH))))
            .andExpect(jsonPath("$.[*].totalEnergyKwh").value(hasItem(sameNumber(DEFAULT_TOTAL_ENERGY_KWH))))
            .andExpect(jsonPath("$.[*].irradianceWm2").value(hasItem(sameNumber(DEFAULT_IRRADIANCE_WM_2))))
            .andExpect(jsonPath("$.[*].moduleTemperatureC").value(hasItem(sameNumber(DEFAULT_MODULE_TEMPERATURE_C))))
            .andExpect(jsonPath("$.[*].ambientTemperatureC").value(hasItem(sameNumber(DEFAULT_AMBIENT_TEMPERATURE_C))))
            .andExpect(jsonPath("$.[*].gridVoltageV").value(hasItem(sameNumber(DEFAULT_GRID_VOLTAGE_V))))
            .andExpect(jsonPath("$.[*].gridFrequencyHz").value(hasItem(sameNumber(DEFAULT_GRID_FREQUENCY_HZ))))
            .andExpect(jsonPath("$.[*].powerFactor").value(hasItem(sameNumber(DEFAULT_POWER_FACTOR))))
            .andExpect(jsonPath("$.[*].conversionEfficiencyPct").value(hasItem(sameNumber(DEFAULT_CONVERSION_EFFICIENCY_PCT))))
            .andExpect(jsonPath("$.[*].performanceRatioPct").value(hasItem(sameNumber(DEFAULT_PERFORMANCE_RATIO_PCT))))
            .andExpect(
                jsonPath("$.[*].installedDcCapacityKwSnapshot").value(hasItem(sameNumber(DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)))
            )
            .andExpect(jsonPath("$.[*].operationState").value(hasItem(DEFAULT_OPERATION_STATE.toString())))
            .andExpect(jsonPath("$.[*].communicationStatus").value(hasItem(DEFAULT_COMMUNICATION_STATUS.toString())))
            .andExpect(jsonPath("$.[*].faultCode").value(hasItem(DEFAULT_FAULT_CODE)))
            .andExpect(jsonPath("$.[*].dataQuality").value(hasItem(DEFAULT_DATA_QUALITY)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarInverterRealtimeDatasWithEagerRelationshipsIsEnabled() throws Exception {
        when(solarInverterRealtimeDataServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarInverterRealtimeDataMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(solarInverterRealtimeDataServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarInverterRealtimeDatasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(solarInverterRealtimeDataServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarInverterRealtimeDataMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(solarInverterRealtimeDataRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getSolarInverterRealtimeData() throws Exception {
        // Initialize the database
        insertedSolarInverterRealtimeData = solarInverterRealtimeDataRepository.saveAndFlush(solarInverterRealtimeData);

        // Get the solarInverterRealtimeData
        restSolarInverterRealtimeDataMockMvc
            .perform(get(ENTITY_API_URL_ID, solarInverterRealtimeData.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarInverterRealtimeData.getId().intValue()))
            .andExpect(jsonPath("$.sampledAt").value(sameInstant(DEFAULT_SAMPLED_AT)))
            .andExpect(jsonPath("$.receivedAt").value(sameInstant(DEFAULT_RECEIVED_AT)))
            .andExpect(jsonPath("$.dcPowerKw").value(sameNumber(DEFAULT_DC_POWER_KW)))
            .andExpect(jsonPath("$.acPowerKw").value(sameNumber(DEFAULT_AC_POWER_KW)))
            .andExpect(jsonPath("$.dailyEnergyKwh").value(sameNumber(DEFAULT_DAILY_ENERGY_KWH)))
            .andExpect(jsonPath("$.totalEnergyKwh").value(sameNumber(DEFAULT_TOTAL_ENERGY_KWH)))
            .andExpect(jsonPath("$.irradianceWm2").value(sameNumber(DEFAULT_IRRADIANCE_WM_2)))
            .andExpect(jsonPath("$.moduleTemperatureC").value(sameNumber(DEFAULT_MODULE_TEMPERATURE_C)))
            .andExpect(jsonPath("$.ambientTemperatureC").value(sameNumber(DEFAULT_AMBIENT_TEMPERATURE_C)))
            .andExpect(jsonPath("$.gridVoltageV").value(sameNumber(DEFAULT_GRID_VOLTAGE_V)))
            .andExpect(jsonPath("$.gridFrequencyHz").value(sameNumber(DEFAULT_GRID_FREQUENCY_HZ)))
            .andExpect(jsonPath("$.powerFactor").value(sameNumber(DEFAULT_POWER_FACTOR)))
            .andExpect(jsonPath("$.conversionEfficiencyPct").value(sameNumber(DEFAULT_CONVERSION_EFFICIENCY_PCT)))
            .andExpect(jsonPath("$.performanceRatioPct").value(sameNumber(DEFAULT_PERFORMANCE_RATIO_PCT)))
            .andExpect(jsonPath("$.installedDcCapacityKwSnapshot").value(sameNumber(DEFAULT_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)))
            .andExpect(jsonPath("$.operationState").value(DEFAULT_OPERATION_STATE.toString()))
            .andExpect(jsonPath("$.communicationStatus").value(DEFAULT_COMMUNICATION_STATUS.toString()))
            .andExpect(jsonPath("$.faultCode").value(DEFAULT_FAULT_CODE))
            .andExpect(jsonPath("$.dataQuality").value(DEFAULT_DATA_QUALITY))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingSolarInverterRealtimeData() throws Exception {
        // Get the solarInverterRealtimeData
        restSolarInverterRealtimeDataMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarInverterRealtimeData() throws Exception {
        // Initialize the database
        insertedSolarInverterRealtimeData = solarInverterRealtimeDataRepository.saveAndFlush(solarInverterRealtimeData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarInverterRealtimeData
        SolarInverterRealtimeData updatedSolarInverterRealtimeData = solarInverterRealtimeDataRepository
            .findById(solarInverterRealtimeData.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedSolarInverterRealtimeData are not directly saved in db
        em.detach(updatedSolarInverterRealtimeData);
        updatedSolarInverterRealtimeData
            .sampledAt(UPDATED_SAMPLED_AT)
            .receivedAt(UPDATED_RECEIVED_AT)
            .dcPowerKw(UPDATED_DC_POWER_KW)
            .acPowerKw(UPDATED_AC_POWER_KW)
            .dailyEnergyKwh(UPDATED_DAILY_ENERGY_KWH)
            .totalEnergyKwh(UPDATED_TOTAL_ENERGY_KWH)
            .irradianceWm2(UPDATED_IRRADIANCE_WM_2)
            .moduleTemperatureC(UPDATED_MODULE_TEMPERATURE_C)
            .ambientTemperatureC(UPDATED_AMBIENT_TEMPERATURE_C)
            .gridVoltageV(UPDATED_GRID_VOLTAGE_V)
            .gridFrequencyHz(UPDATED_GRID_FREQUENCY_HZ)
            .powerFactor(UPDATED_POWER_FACTOR)
            .conversionEfficiencyPct(UPDATED_CONVERSION_EFFICIENCY_PCT)
            .performanceRatioPct(UPDATED_PERFORMANCE_RATIO_PCT)
            .installedDcCapacityKwSnapshot(UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)
            .operationState(UPDATED_OPERATION_STATE)
            .communicationStatus(UPDATED_COMMUNICATION_STATUS)
            .faultCode(UPDATED_FAULT_CODE)
            .dataQuality(UPDATED_DATA_QUALITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(updatedSolarInverterRealtimeData);

        restSolarInverterRealtimeDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarInverterRealtimeDataDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isOk());

        // Validate the SolarInverterRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarInverterRealtimeDataToMatchAllProperties(updatedSolarInverterRealtimeData);
    }

    @Test
    @Transactional
    void putNonExistingSolarInverterRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverterRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarInverterRealtimeData
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarInverterRealtimeDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarInverterRealtimeDataDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverterRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarInverterRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverterRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarInverterRealtimeData
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarInverterRealtimeDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverterRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarInverterRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverterRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarInverterRealtimeData
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarInverterRealtimeDataMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarInverterRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarInverterRealtimeDataWithPatch() throws Exception {
        // Initialize the database
        insertedSolarInverterRealtimeData = solarInverterRealtimeDataRepository.saveAndFlush(solarInverterRealtimeData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarInverterRealtimeData using partial update
        SolarInverterRealtimeData partialUpdatedSolarInverterRealtimeData = new SolarInverterRealtimeData();
        partialUpdatedSolarInverterRealtimeData.setId(solarInverterRealtimeData.getId());

        partialUpdatedSolarInverterRealtimeData
            .receivedAt(UPDATED_RECEIVED_AT)
            .dcPowerKw(UPDATED_DC_POWER_KW)
            .irradianceWm2(UPDATED_IRRADIANCE_WM_2)
            .moduleTemperatureC(UPDATED_MODULE_TEMPERATURE_C)
            .gridVoltageV(UPDATED_GRID_VOLTAGE_V)
            .gridFrequencyHz(UPDATED_GRID_FREQUENCY_HZ)
            .conversionEfficiencyPct(UPDATED_CONVERSION_EFFICIENCY_PCT)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restSolarInverterRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarInverterRealtimeData.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarInverterRealtimeData))
            )
            .andExpect(status().isOk());

        // Validate the SolarInverterRealtimeData in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarInverterRealtimeDataUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarInverterRealtimeData, solarInverterRealtimeData),
            getPersistedSolarInverterRealtimeData(solarInverterRealtimeData)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarInverterRealtimeDataWithPatch() throws Exception {
        // Initialize the database
        insertedSolarInverterRealtimeData = solarInverterRealtimeDataRepository.saveAndFlush(solarInverterRealtimeData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarInverterRealtimeData using partial update
        SolarInverterRealtimeData partialUpdatedSolarInverterRealtimeData = new SolarInverterRealtimeData();
        partialUpdatedSolarInverterRealtimeData.setId(solarInverterRealtimeData.getId());

        partialUpdatedSolarInverterRealtimeData
            .sampledAt(UPDATED_SAMPLED_AT)
            .receivedAt(UPDATED_RECEIVED_AT)
            .dcPowerKw(UPDATED_DC_POWER_KW)
            .acPowerKw(UPDATED_AC_POWER_KW)
            .dailyEnergyKwh(UPDATED_DAILY_ENERGY_KWH)
            .totalEnergyKwh(UPDATED_TOTAL_ENERGY_KWH)
            .irradianceWm2(UPDATED_IRRADIANCE_WM_2)
            .moduleTemperatureC(UPDATED_MODULE_TEMPERATURE_C)
            .ambientTemperatureC(UPDATED_AMBIENT_TEMPERATURE_C)
            .gridVoltageV(UPDATED_GRID_VOLTAGE_V)
            .gridFrequencyHz(UPDATED_GRID_FREQUENCY_HZ)
            .powerFactor(UPDATED_POWER_FACTOR)
            .conversionEfficiencyPct(UPDATED_CONVERSION_EFFICIENCY_PCT)
            .performanceRatioPct(UPDATED_PERFORMANCE_RATIO_PCT)
            .installedDcCapacityKwSnapshot(UPDATED_INSTALLED_DC_CAPACITY_KW_SNAPSHOT)
            .operationState(UPDATED_OPERATION_STATE)
            .communicationStatus(UPDATED_COMMUNICATION_STATUS)
            .faultCode(UPDATED_FAULT_CODE)
            .dataQuality(UPDATED_DATA_QUALITY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarInverterRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarInverterRealtimeData.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarInverterRealtimeData))
            )
            .andExpect(status().isOk());

        // Validate the SolarInverterRealtimeData in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarInverterRealtimeDataUpdatableFieldsEquals(
            partialUpdatedSolarInverterRealtimeData,
            getPersistedSolarInverterRealtimeData(partialUpdatedSolarInverterRealtimeData)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSolarInverterRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverterRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarInverterRealtimeData
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarInverterRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarInverterRealtimeDataDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverterRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarInverterRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverterRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarInverterRealtimeData
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarInverterRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverterRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarInverterRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverterRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarInverterRealtimeData
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarInverterRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarInverterRealtimeDataDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarInverterRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarInverterRealtimeData() throws Exception {
        // Initialize the database
        insertedSolarInverterRealtimeData = solarInverterRealtimeDataRepository.saveAndFlush(solarInverterRealtimeData);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarInverterRealtimeData
        restSolarInverterRealtimeDataMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarInverterRealtimeData.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarInverterRealtimeDataRepository.count();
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

    protected SolarInverterRealtimeData getPersistedSolarInverterRealtimeData(SolarInverterRealtimeData solarInverterRealtimeData) {
        return solarInverterRealtimeDataRepository.findById(solarInverterRealtimeData.getId()).orElseThrow();
    }

    protected void assertPersistedSolarInverterRealtimeDataToMatchAllProperties(
        SolarInverterRealtimeData expectedSolarInverterRealtimeData
    ) {
        assertSolarInverterRealtimeDataAllPropertiesEquals(
            expectedSolarInverterRealtimeData,
            getPersistedSolarInverterRealtimeData(expectedSolarInverterRealtimeData)
        );
    }

    protected void assertPersistedSolarInverterRealtimeDataToMatchUpdatableProperties(
        SolarInverterRealtimeData expectedSolarInverterRealtimeData
    ) {
        assertSolarInverterRealtimeDataAllUpdatablePropertiesEquals(
            expectedSolarInverterRealtimeData,
            getPersistedSolarInverterRealtimeData(expectedSolarInverterRealtimeData)
        );
    }
}
