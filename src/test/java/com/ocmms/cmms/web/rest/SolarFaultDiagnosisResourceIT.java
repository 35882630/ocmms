package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SolarFaultDiagnosisAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SolarDcArray;
import com.ocmms.cmms.domain.SolarFaultDiagnosis;
import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.domain.enumeration.SolarAlarmSeverity;
import com.ocmms.cmms.domain.enumeration.SolarDiagnosisStatus;
import com.ocmms.cmms.domain.enumeration.SolarDiagnosisType;
import com.ocmms.cmms.repository.SolarFaultDiagnosisRepository;
import com.ocmms.cmms.service.SolarFaultDiagnosisService;
import com.ocmms.cmms.service.dto.SolarFaultDiagnosisDTO;
import com.ocmms.cmms.service.mapper.SolarFaultDiagnosisMapper;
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
 * Integration tests for the {@link SolarFaultDiagnosisResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class SolarFaultDiagnosisResourceIT {

    private static final SolarDiagnosisType DEFAULT_DIAGNOSIS_TYPE = SolarDiagnosisType.LOW_OUTPUT;
    private static final SolarDiagnosisType UPDATED_DIAGNOSIS_TYPE = SolarDiagnosisType.LOW_PERFORMANCE_RATIO;

    private static final SolarAlarmSeverity DEFAULT_SEVERITY = SolarAlarmSeverity.INFO;
    private static final SolarAlarmSeverity UPDATED_SEVERITY = SolarAlarmSeverity.WARNING;

    private static final SolarDiagnosisStatus DEFAULT_STATUS = SolarDiagnosisStatus.OPEN;
    private static final SolarDiagnosisStatus UPDATED_STATUS = SolarDiagnosisStatus.ACKNOWLEDGED;

    private static final ZonedDateTime DEFAULT_DETECTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_DETECTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_DETECTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_LAST_DETECTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_LAST_DETECTED_AT = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_LAST_DETECTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_RESOLVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RESOLVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_RESOLVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_EXPECTED_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_EXPECTED_POWER_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_EXPECTED_POWER_KW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_MEASURED_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_MEASURED_POWER_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_MEASURED_POWER_KW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_DEVIATION_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_DEVIATION_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_DEVIATION_PCT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_BASELINE_PERFORMANCE_RATIO_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_BASELINE_PERFORMANCE_RATIO_PCT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_OBSERVED_PERFORMANCE_RATIO_PCT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_CONFIDENCE_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_CONFIDENCE_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_CONFIDENCE_PCT = new BigDecimal(1 - 1);

    private static final String DEFAULT_SUMMARY = "AAAAAAAAAA";
    private static final String UPDATED_SUMMARY = "BBBBBBBBBB";

    private static final String DEFAULT_RECOMMENDATION = "AAAAAAAAAA";
    private static final String UPDATED_RECOMMENDATION = "BBBBBBBBBB";

    private static final String DEFAULT_EVIDENCE = "AAAAAAAAAA";
    private static final String UPDATED_EVIDENCE = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/solar-fault-diagnoses";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarFaultDiagnosisRepository solarFaultDiagnosisRepository;

    @Mock
    private SolarFaultDiagnosisRepository solarFaultDiagnosisRepositoryMock;

    @Autowired
    private SolarFaultDiagnosisMapper solarFaultDiagnosisMapper;

    @Mock
    private SolarFaultDiagnosisService solarFaultDiagnosisServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarFaultDiagnosisMockMvc;

    private SolarFaultDiagnosis solarFaultDiagnosis;

    private SolarFaultDiagnosis insertedSolarFaultDiagnosis;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarFaultDiagnosis createEntity(EntityManager em) {
        SolarFaultDiagnosis solarFaultDiagnosis = new SolarFaultDiagnosis()
            .diagnosisType(DEFAULT_DIAGNOSIS_TYPE)
            .severity(DEFAULT_SEVERITY)
            .status(DEFAULT_STATUS)
            .detectedAt(DEFAULT_DETECTED_AT)
            .lastDetectedAt(DEFAULT_LAST_DETECTED_AT)
            .resolvedAt(DEFAULT_RESOLVED_AT)
            .expectedPowerKw(DEFAULT_EXPECTED_POWER_KW)
            .measuredPowerKw(DEFAULT_MEASURED_POWER_KW)
            .deviationPct(DEFAULT_DEVIATION_PCT)
            .baselinePerformanceRatioPct(DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT)
            .observedPerformanceRatioPct(DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT)
            .confidencePct(DEFAULT_CONFIDENCE_PCT)
            .summary(DEFAULT_SUMMARY)
            .recommendation(DEFAULT_RECOMMENDATION)
            .evidence(DEFAULT_EVIDENCE)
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
        solarFaultDiagnosis.setInverter(solarInverter);
        return solarFaultDiagnosis;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarFaultDiagnosis createUpdatedEntity(EntityManager em) {
        SolarFaultDiagnosis updatedSolarFaultDiagnosis = new SolarFaultDiagnosis()
            .diagnosisType(UPDATED_DIAGNOSIS_TYPE)
            .severity(UPDATED_SEVERITY)
            .status(UPDATED_STATUS)
            .detectedAt(UPDATED_DETECTED_AT)
            .lastDetectedAt(UPDATED_LAST_DETECTED_AT)
            .resolvedAt(UPDATED_RESOLVED_AT)
            .expectedPowerKw(UPDATED_EXPECTED_POWER_KW)
            .measuredPowerKw(UPDATED_MEASURED_POWER_KW)
            .deviationPct(UPDATED_DEVIATION_PCT)
            .baselinePerformanceRatioPct(UPDATED_BASELINE_PERFORMANCE_RATIO_PCT)
            .observedPerformanceRatioPct(UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT)
            .confidencePct(UPDATED_CONFIDENCE_PCT)
            .summary(UPDATED_SUMMARY)
            .recommendation(UPDATED_RECOMMENDATION)
            .evidence(UPDATED_EVIDENCE)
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
        updatedSolarFaultDiagnosis.setInverter(solarInverter);
        return updatedSolarFaultDiagnosis;
    }

    @BeforeEach
    void initTest() {
        solarFaultDiagnosis = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarFaultDiagnosis != null) {
            solarFaultDiagnosisRepository.delete(insertedSolarFaultDiagnosis);
            insertedSolarFaultDiagnosis = null;
        }
    }

    @Test
    @Transactional
    void createSolarFaultDiagnosis() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarFaultDiagnosis
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);
        var returnedSolarFaultDiagnosisDTO = om.readValue(
            restSolarFaultDiagnosisMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarFaultDiagnosisDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarFaultDiagnosisDTO.class
        );

        // Validate the SolarFaultDiagnosis in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSolarFaultDiagnosis = solarFaultDiagnosisMapper.toEntity(returnedSolarFaultDiagnosisDTO);
        assertSolarFaultDiagnosisUpdatableFieldsEquals(
            returnedSolarFaultDiagnosis,
            getPersistedSolarFaultDiagnosis(returnedSolarFaultDiagnosis)
        );

        insertedSolarFaultDiagnosis = returnedSolarFaultDiagnosis;
    }

    @Test
    @Transactional
    void createSolarFaultDiagnosisWithExistingId() throws Exception {
        // Create the SolarFaultDiagnosis with an existing ID
        solarFaultDiagnosis.setId(1L);
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarFaultDiagnosisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarFaultDiagnosisDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SolarFaultDiagnosis in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDiagnosisTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarFaultDiagnosis.setDiagnosisType(null);

        // Create the SolarFaultDiagnosis, which fails.
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        restSolarFaultDiagnosisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarFaultDiagnosisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSeverityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarFaultDiagnosis.setSeverity(null);

        // Create the SolarFaultDiagnosis, which fails.
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        restSolarFaultDiagnosisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarFaultDiagnosisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarFaultDiagnosis.setStatus(null);

        // Create the SolarFaultDiagnosis, which fails.
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        restSolarFaultDiagnosisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarFaultDiagnosisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDetectedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarFaultDiagnosis.setDetectedAt(null);

        // Create the SolarFaultDiagnosis, which fails.
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        restSolarFaultDiagnosisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarFaultDiagnosisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSummaryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarFaultDiagnosis.setSummary(null);

        // Create the SolarFaultDiagnosis, which fails.
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        restSolarFaultDiagnosisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarFaultDiagnosisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnoses() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList
        restSolarFaultDiagnosisMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarFaultDiagnosis.getId().intValue())))
            .andExpect(jsonPath("$.[*].diagnosisType").value(hasItem(DEFAULT_DIAGNOSIS_TYPE.toString())))
            .andExpect(jsonPath("$.[*].severity").value(hasItem(DEFAULT_SEVERITY.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].detectedAt").value(hasItem(sameInstant(DEFAULT_DETECTED_AT))))
            .andExpect(jsonPath("$.[*].lastDetectedAt").value(hasItem(sameInstant(DEFAULT_LAST_DETECTED_AT))))
            .andExpect(jsonPath("$.[*].resolvedAt").value(hasItem(sameInstant(DEFAULT_RESOLVED_AT))))
            .andExpect(jsonPath("$.[*].expectedPowerKw").value(hasItem(sameNumber(DEFAULT_EXPECTED_POWER_KW))))
            .andExpect(jsonPath("$.[*].measuredPowerKw").value(hasItem(sameNumber(DEFAULT_MEASURED_POWER_KW))))
            .andExpect(jsonPath("$.[*].deviationPct").value(hasItem(sameNumber(DEFAULT_DEVIATION_PCT))))
            .andExpect(jsonPath("$.[*].baselinePerformanceRatioPct").value(hasItem(sameNumber(DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT))))
            .andExpect(jsonPath("$.[*].observedPerformanceRatioPct").value(hasItem(sameNumber(DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT))))
            .andExpect(jsonPath("$.[*].confidencePct").value(hasItem(sameNumber(DEFAULT_CONFIDENCE_PCT))))
            .andExpect(jsonPath("$.[*].summary").value(hasItem(DEFAULT_SUMMARY)))
            .andExpect(jsonPath("$.[*].recommendation").value(hasItem(DEFAULT_RECOMMENDATION)))
            .andExpect(jsonPath("$.[*].evidence").value(hasItem(DEFAULT_EVIDENCE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarFaultDiagnosesWithEagerRelationshipsIsEnabled() throws Exception {
        when(solarFaultDiagnosisServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarFaultDiagnosisMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(solarFaultDiagnosisServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarFaultDiagnosesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(solarFaultDiagnosisServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarFaultDiagnosisMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(solarFaultDiagnosisRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getSolarFaultDiagnosis() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get the solarFaultDiagnosis
        restSolarFaultDiagnosisMockMvc
            .perform(get(ENTITY_API_URL_ID, solarFaultDiagnosis.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarFaultDiagnosis.getId().intValue()))
            .andExpect(jsonPath("$.diagnosisType").value(DEFAULT_DIAGNOSIS_TYPE.toString()))
            .andExpect(jsonPath("$.severity").value(DEFAULT_SEVERITY.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.detectedAt").value(sameInstant(DEFAULT_DETECTED_AT)))
            .andExpect(jsonPath("$.lastDetectedAt").value(sameInstant(DEFAULT_LAST_DETECTED_AT)))
            .andExpect(jsonPath("$.resolvedAt").value(sameInstant(DEFAULT_RESOLVED_AT)))
            .andExpect(jsonPath("$.expectedPowerKw").value(sameNumber(DEFAULT_EXPECTED_POWER_KW)))
            .andExpect(jsonPath("$.measuredPowerKw").value(sameNumber(DEFAULT_MEASURED_POWER_KW)))
            .andExpect(jsonPath("$.deviationPct").value(sameNumber(DEFAULT_DEVIATION_PCT)))
            .andExpect(jsonPath("$.baselinePerformanceRatioPct").value(sameNumber(DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT)))
            .andExpect(jsonPath("$.observedPerformanceRatioPct").value(sameNumber(DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT)))
            .andExpect(jsonPath("$.confidencePct").value(sameNumber(DEFAULT_CONFIDENCE_PCT)))
            .andExpect(jsonPath("$.summary").value(DEFAULT_SUMMARY))
            .andExpect(jsonPath("$.recommendation").value(DEFAULT_RECOMMENDATION))
            .andExpect(jsonPath("$.evidence").value(DEFAULT_EVIDENCE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getSolarFaultDiagnosesByIdFiltering() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        Long id = solarFaultDiagnosis.getId();

        defaultSolarFaultDiagnosisFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultSolarFaultDiagnosisFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultSolarFaultDiagnosisFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDiagnosisTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where diagnosisType equals to
        defaultSolarFaultDiagnosisFiltering(
            "diagnosisType.equals=" + DEFAULT_DIAGNOSIS_TYPE,
            "diagnosisType.equals=" + UPDATED_DIAGNOSIS_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDiagnosisTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where diagnosisType in
        defaultSolarFaultDiagnosisFiltering(
            "diagnosisType.in=" + DEFAULT_DIAGNOSIS_TYPE + "," + UPDATED_DIAGNOSIS_TYPE,
            "diagnosisType.in=" + UPDATED_DIAGNOSIS_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDiagnosisTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where diagnosisType is not null
        defaultSolarFaultDiagnosisFiltering("diagnosisType.specified=true", "diagnosisType.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesBySeverityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where severity equals to
        defaultSolarFaultDiagnosisFiltering("severity.equals=" + DEFAULT_SEVERITY, "severity.equals=" + UPDATED_SEVERITY);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesBySeverityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where severity in
        defaultSolarFaultDiagnosisFiltering("severity.in=" + DEFAULT_SEVERITY + "," + UPDATED_SEVERITY, "severity.in=" + UPDATED_SEVERITY);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesBySeverityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where severity is not null
        defaultSolarFaultDiagnosisFiltering("severity.specified=true", "severity.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where status equals to
        defaultSolarFaultDiagnosisFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where status in
        defaultSolarFaultDiagnosisFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where status is not null
        defaultSolarFaultDiagnosisFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDetectedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where detectedAt equals to
        defaultSolarFaultDiagnosisFiltering("detectedAt.equals=" + DEFAULT_DETECTED_AT, "detectedAt.equals=" + UPDATED_DETECTED_AT);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDetectedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where detectedAt in
        defaultSolarFaultDiagnosisFiltering(
            "detectedAt.in=" + DEFAULT_DETECTED_AT + "," + UPDATED_DETECTED_AT,
            "detectedAt.in=" + UPDATED_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDetectedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where detectedAt is not null
        defaultSolarFaultDiagnosisFiltering("detectedAt.specified=true", "detectedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDetectedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where detectedAt is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "detectedAt.greaterThanOrEqual=" + DEFAULT_DETECTED_AT,
            "detectedAt.greaterThanOrEqual=" + UPDATED_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDetectedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where detectedAt is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "detectedAt.lessThanOrEqual=" + DEFAULT_DETECTED_AT,
            "detectedAt.lessThanOrEqual=" + SMALLER_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDetectedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where detectedAt is less than
        defaultSolarFaultDiagnosisFiltering("detectedAt.lessThan=" + UPDATED_DETECTED_AT, "detectedAt.lessThan=" + DEFAULT_DETECTED_AT);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDetectedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where detectedAt is greater than
        defaultSolarFaultDiagnosisFiltering(
            "detectedAt.greaterThan=" + SMALLER_DETECTED_AT,
            "detectedAt.greaterThan=" + DEFAULT_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastDetectedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastDetectedAt equals to
        defaultSolarFaultDiagnosisFiltering(
            "lastDetectedAt.equals=" + DEFAULT_LAST_DETECTED_AT,
            "lastDetectedAt.equals=" + UPDATED_LAST_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastDetectedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastDetectedAt in
        defaultSolarFaultDiagnosisFiltering(
            "lastDetectedAt.in=" + DEFAULT_LAST_DETECTED_AT + "," + UPDATED_LAST_DETECTED_AT,
            "lastDetectedAt.in=" + UPDATED_LAST_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastDetectedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastDetectedAt is not null
        defaultSolarFaultDiagnosisFiltering("lastDetectedAt.specified=true", "lastDetectedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastDetectedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastDetectedAt is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "lastDetectedAt.greaterThanOrEqual=" + DEFAULT_LAST_DETECTED_AT,
            "lastDetectedAt.greaterThanOrEqual=" + UPDATED_LAST_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastDetectedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastDetectedAt is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "lastDetectedAt.lessThanOrEqual=" + DEFAULT_LAST_DETECTED_AT,
            "lastDetectedAt.lessThanOrEqual=" + SMALLER_LAST_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastDetectedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastDetectedAt is less than
        defaultSolarFaultDiagnosisFiltering(
            "lastDetectedAt.lessThan=" + UPDATED_LAST_DETECTED_AT,
            "lastDetectedAt.lessThan=" + DEFAULT_LAST_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastDetectedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastDetectedAt is greater than
        defaultSolarFaultDiagnosisFiltering(
            "lastDetectedAt.greaterThan=" + SMALLER_LAST_DETECTED_AT,
            "lastDetectedAt.greaterThan=" + DEFAULT_LAST_DETECTED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByResolvedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where resolvedAt equals to
        defaultSolarFaultDiagnosisFiltering("resolvedAt.equals=" + DEFAULT_RESOLVED_AT, "resolvedAt.equals=" + UPDATED_RESOLVED_AT);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByResolvedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where resolvedAt in
        defaultSolarFaultDiagnosisFiltering(
            "resolvedAt.in=" + DEFAULT_RESOLVED_AT + "," + UPDATED_RESOLVED_AT,
            "resolvedAt.in=" + UPDATED_RESOLVED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByResolvedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where resolvedAt is not null
        defaultSolarFaultDiagnosisFiltering("resolvedAt.specified=true", "resolvedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByResolvedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where resolvedAt is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "resolvedAt.greaterThanOrEqual=" + DEFAULT_RESOLVED_AT,
            "resolvedAt.greaterThanOrEqual=" + UPDATED_RESOLVED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByResolvedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where resolvedAt is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "resolvedAt.lessThanOrEqual=" + DEFAULT_RESOLVED_AT,
            "resolvedAt.lessThanOrEqual=" + SMALLER_RESOLVED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByResolvedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where resolvedAt is less than
        defaultSolarFaultDiagnosisFiltering("resolvedAt.lessThan=" + UPDATED_RESOLVED_AT, "resolvedAt.lessThan=" + DEFAULT_RESOLVED_AT);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByResolvedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where resolvedAt is greater than
        defaultSolarFaultDiagnosisFiltering(
            "resolvedAt.greaterThan=" + SMALLER_RESOLVED_AT,
            "resolvedAt.greaterThan=" + DEFAULT_RESOLVED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByExpectedPowerKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where expectedPowerKw equals to
        defaultSolarFaultDiagnosisFiltering(
            "expectedPowerKw.equals=" + DEFAULT_EXPECTED_POWER_KW,
            "expectedPowerKw.equals=" + UPDATED_EXPECTED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByExpectedPowerKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where expectedPowerKw in
        defaultSolarFaultDiagnosisFiltering(
            "expectedPowerKw.in=" + DEFAULT_EXPECTED_POWER_KW + "," + UPDATED_EXPECTED_POWER_KW,
            "expectedPowerKw.in=" + UPDATED_EXPECTED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByExpectedPowerKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where expectedPowerKw is not null
        defaultSolarFaultDiagnosisFiltering("expectedPowerKw.specified=true", "expectedPowerKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByExpectedPowerKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where expectedPowerKw is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "expectedPowerKw.greaterThanOrEqual=" + DEFAULT_EXPECTED_POWER_KW,
            "expectedPowerKw.greaterThanOrEqual=" + UPDATED_EXPECTED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByExpectedPowerKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where expectedPowerKw is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "expectedPowerKw.lessThanOrEqual=" + DEFAULT_EXPECTED_POWER_KW,
            "expectedPowerKw.lessThanOrEqual=" + SMALLER_EXPECTED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByExpectedPowerKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where expectedPowerKw is less than
        defaultSolarFaultDiagnosisFiltering(
            "expectedPowerKw.lessThan=" + UPDATED_EXPECTED_POWER_KW,
            "expectedPowerKw.lessThan=" + DEFAULT_EXPECTED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByExpectedPowerKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where expectedPowerKw is greater than
        defaultSolarFaultDiagnosisFiltering(
            "expectedPowerKw.greaterThan=" + SMALLER_EXPECTED_POWER_KW,
            "expectedPowerKw.greaterThan=" + DEFAULT_EXPECTED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByMeasuredPowerKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where measuredPowerKw equals to
        defaultSolarFaultDiagnosisFiltering(
            "measuredPowerKw.equals=" + DEFAULT_MEASURED_POWER_KW,
            "measuredPowerKw.equals=" + UPDATED_MEASURED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByMeasuredPowerKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where measuredPowerKw in
        defaultSolarFaultDiagnosisFiltering(
            "measuredPowerKw.in=" + DEFAULT_MEASURED_POWER_KW + "," + UPDATED_MEASURED_POWER_KW,
            "measuredPowerKw.in=" + UPDATED_MEASURED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByMeasuredPowerKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where measuredPowerKw is not null
        defaultSolarFaultDiagnosisFiltering("measuredPowerKw.specified=true", "measuredPowerKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByMeasuredPowerKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where measuredPowerKw is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "measuredPowerKw.greaterThanOrEqual=" + DEFAULT_MEASURED_POWER_KW,
            "measuredPowerKw.greaterThanOrEqual=" + UPDATED_MEASURED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByMeasuredPowerKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where measuredPowerKw is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "measuredPowerKw.lessThanOrEqual=" + DEFAULT_MEASURED_POWER_KW,
            "measuredPowerKw.lessThanOrEqual=" + SMALLER_MEASURED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByMeasuredPowerKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where measuredPowerKw is less than
        defaultSolarFaultDiagnosisFiltering(
            "measuredPowerKw.lessThan=" + UPDATED_MEASURED_POWER_KW,
            "measuredPowerKw.lessThan=" + DEFAULT_MEASURED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByMeasuredPowerKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where measuredPowerKw is greater than
        defaultSolarFaultDiagnosisFiltering(
            "measuredPowerKw.greaterThan=" + SMALLER_MEASURED_POWER_KW,
            "measuredPowerKw.greaterThan=" + DEFAULT_MEASURED_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDeviationPctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where deviationPct equals to
        defaultSolarFaultDiagnosisFiltering("deviationPct.equals=" + DEFAULT_DEVIATION_PCT, "deviationPct.equals=" + UPDATED_DEVIATION_PCT);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDeviationPctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where deviationPct in
        defaultSolarFaultDiagnosisFiltering(
            "deviationPct.in=" + DEFAULT_DEVIATION_PCT + "," + UPDATED_DEVIATION_PCT,
            "deviationPct.in=" + UPDATED_DEVIATION_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDeviationPctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where deviationPct is not null
        defaultSolarFaultDiagnosisFiltering("deviationPct.specified=true", "deviationPct.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDeviationPctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where deviationPct is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "deviationPct.greaterThanOrEqual=" + DEFAULT_DEVIATION_PCT,
            "deviationPct.greaterThanOrEqual=" + UPDATED_DEVIATION_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDeviationPctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where deviationPct is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "deviationPct.lessThanOrEqual=" + DEFAULT_DEVIATION_PCT,
            "deviationPct.lessThanOrEqual=" + SMALLER_DEVIATION_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDeviationPctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where deviationPct is less than
        defaultSolarFaultDiagnosisFiltering(
            "deviationPct.lessThan=" + UPDATED_DEVIATION_PCT,
            "deviationPct.lessThan=" + DEFAULT_DEVIATION_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDeviationPctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where deviationPct is greater than
        defaultSolarFaultDiagnosisFiltering(
            "deviationPct.greaterThan=" + SMALLER_DEVIATION_PCT,
            "deviationPct.greaterThan=" + DEFAULT_DEVIATION_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByBaselinePerformanceRatioPctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where baselinePerformanceRatioPct equals to
        defaultSolarFaultDiagnosisFiltering(
            "baselinePerformanceRatioPct.equals=" + DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT,
            "baselinePerformanceRatioPct.equals=" + UPDATED_BASELINE_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByBaselinePerformanceRatioPctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where baselinePerformanceRatioPct in
        defaultSolarFaultDiagnosisFiltering(
            "baselinePerformanceRatioPct.in=" + DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT + "," + UPDATED_BASELINE_PERFORMANCE_RATIO_PCT,
            "baselinePerformanceRatioPct.in=" + UPDATED_BASELINE_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByBaselinePerformanceRatioPctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where baselinePerformanceRatioPct is not null
        defaultSolarFaultDiagnosisFiltering("baselinePerformanceRatioPct.specified=true", "baselinePerformanceRatioPct.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByBaselinePerformanceRatioPctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where baselinePerformanceRatioPct is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "baselinePerformanceRatioPct.greaterThanOrEqual=" + DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT,
            "baselinePerformanceRatioPct.greaterThanOrEqual=" + UPDATED_BASELINE_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByBaselinePerformanceRatioPctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where baselinePerformanceRatioPct is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "baselinePerformanceRatioPct.lessThanOrEqual=" + DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT,
            "baselinePerformanceRatioPct.lessThanOrEqual=" + SMALLER_BASELINE_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByBaselinePerformanceRatioPctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where baselinePerformanceRatioPct is less than
        defaultSolarFaultDiagnosisFiltering(
            "baselinePerformanceRatioPct.lessThan=" + UPDATED_BASELINE_PERFORMANCE_RATIO_PCT,
            "baselinePerformanceRatioPct.lessThan=" + DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByBaselinePerformanceRatioPctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where baselinePerformanceRatioPct is greater than
        defaultSolarFaultDiagnosisFiltering(
            "baselinePerformanceRatioPct.greaterThan=" + SMALLER_BASELINE_PERFORMANCE_RATIO_PCT,
            "baselinePerformanceRatioPct.greaterThan=" + DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByObservedPerformanceRatioPctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where observedPerformanceRatioPct equals to
        defaultSolarFaultDiagnosisFiltering(
            "observedPerformanceRatioPct.equals=" + DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT,
            "observedPerformanceRatioPct.equals=" + UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByObservedPerformanceRatioPctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where observedPerformanceRatioPct in
        defaultSolarFaultDiagnosisFiltering(
            "observedPerformanceRatioPct.in=" + DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT + "," + UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT,
            "observedPerformanceRatioPct.in=" + UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByObservedPerformanceRatioPctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where observedPerformanceRatioPct is not null
        defaultSolarFaultDiagnosisFiltering("observedPerformanceRatioPct.specified=true", "observedPerformanceRatioPct.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByObservedPerformanceRatioPctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where observedPerformanceRatioPct is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "observedPerformanceRatioPct.greaterThanOrEqual=" + DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT,
            "observedPerformanceRatioPct.greaterThanOrEqual=" + UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByObservedPerformanceRatioPctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where observedPerformanceRatioPct is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "observedPerformanceRatioPct.lessThanOrEqual=" + DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT,
            "observedPerformanceRatioPct.lessThanOrEqual=" + SMALLER_OBSERVED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByObservedPerformanceRatioPctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where observedPerformanceRatioPct is less than
        defaultSolarFaultDiagnosisFiltering(
            "observedPerformanceRatioPct.lessThan=" + UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT,
            "observedPerformanceRatioPct.lessThan=" + DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByObservedPerformanceRatioPctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where observedPerformanceRatioPct is greater than
        defaultSolarFaultDiagnosisFiltering(
            "observedPerformanceRatioPct.greaterThan=" + SMALLER_OBSERVED_PERFORMANCE_RATIO_PCT,
            "observedPerformanceRatioPct.greaterThan=" + DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByConfidencePctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where confidencePct equals to
        defaultSolarFaultDiagnosisFiltering(
            "confidencePct.equals=" + DEFAULT_CONFIDENCE_PCT,
            "confidencePct.equals=" + UPDATED_CONFIDENCE_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByConfidencePctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where confidencePct in
        defaultSolarFaultDiagnosisFiltering(
            "confidencePct.in=" + DEFAULT_CONFIDENCE_PCT + "," + UPDATED_CONFIDENCE_PCT,
            "confidencePct.in=" + UPDATED_CONFIDENCE_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByConfidencePctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where confidencePct is not null
        defaultSolarFaultDiagnosisFiltering("confidencePct.specified=true", "confidencePct.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByConfidencePctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where confidencePct is greater than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "confidencePct.greaterThanOrEqual=" + DEFAULT_CONFIDENCE_PCT,
            "confidencePct.greaterThanOrEqual=" + UPDATED_CONFIDENCE_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByConfidencePctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where confidencePct is less than or equal to
        defaultSolarFaultDiagnosisFiltering(
            "confidencePct.lessThanOrEqual=" + DEFAULT_CONFIDENCE_PCT,
            "confidencePct.lessThanOrEqual=" + SMALLER_CONFIDENCE_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByConfidencePctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where confidencePct is less than
        defaultSolarFaultDiagnosisFiltering(
            "confidencePct.lessThan=" + UPDATED_CONFIDENCE_PCT,
            "confidencePct.lessThan=" + DEFAULT_CONFIDENCE_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByConfidencePctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where confidencePct is greater than
        defaultSolarFaultDiagnosisFiltering(
            "confidencePct.greaterThan=" + SMALLER_CONFIDENCE_PCT,
            "confidencePct.greaterThan=" + DEFAULT_CONFIDENCE_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesBySummaryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where summary equals to
        defaultSolarFaultDiagnosisFiltering("summary.equals=" + DEFAULT_SUMMARY, "summary.equals=" + UPDATED_SUMMARY);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesBySummaryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where summary in
        defaultSolarFaultDiagnosisFiltering("summary.in=" + DEFAULT_SUMMARY + "," + UPDATED_SUMMARY, "summary.in=" + UPDATED_SUMMARY);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesBySummaryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where summary is not null
        defaultSolarFaultDiagnosisFiltering("summary.specified=true", "summary.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesBySummaryContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where summary contains
        defaultSolarFaultDiagnosisFiltering("summary.contains=" + DEFAULT_SUMMARY, "summary.contains=" + UPDATED_SUMMARY);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesBySummaryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where summary does not contain
        defaultSolarFaultDiagnosisFiltering("summary.doesNotContain=" + UPDATED_SUMMARY, "summary.doesNotContain=" + DEFAULT_SUMMARY);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByRecommendationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where recommendation equals to
        defaultSolarFaultDiagnosisFiltering(
            "recommendation.equals=" + DEFAULT_RECOMMENDATION,
            "recommendation.equals=" + UPDATED_RECOMMENDATION
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByRecommendationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where recommendation in
        defaultSolarFaultDiagnosisFiltering(
            "recommendation.in=" + DEFAULT_RECOMMENDATION + "," + UPDATED_RECOMMENDATION,
            "recommendation.in=" + UPDATED_RECOMMENDATION
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByRecommendationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where recommendation is not null
        defaultSolarFaultDiagnosisFiltering("recommendation.specified=true", "recommendation.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByRecommendationContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where recommendation contains
        defaultSolarFaultDiagnosisFiltering(
            "recommendation.contains=" + DEFAULT_RECOMMENDATION,
            "recommendation.contains=" + UPDATED_RECOMMENDATION
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByRecommendationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where recommendation does not contain
        defaultSolarFaultDiagnosisFiltering(
            "recommendation.doesNotContain=" + UPDATED_RECOMMENDATION,
            "recommendation.doesNotContain=" + DEFAULT_RECOMMENDATION
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where createdBy equals to
        defaultSolarFaultDiagnosisFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where createdBy in
        defaultSolarFaultDiagnosisFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where createdBy is not null
        defaultSolarFaultDiagnosisFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where createdBy contains
        defaultSolarFaultDiagnosisFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where createdBy does not contain
        defaultSolarFaultDiagnosisFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where createdDate equals to
        defaultSolarFaultDiagnosisFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where createdDate in
        defaultSolarFaultDiagnosisFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where createdDate is not null
        defaultSolarFaultDiagnosisFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastModifiedBy equals to
        defaultSolarFaultDiagnosisFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastModifiedBy in
        defaultSolarFaultDiagnosisFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastModifiedBy is not null
        defaultSolarFaultDiagnosisFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastModifiedBy contains
        defaultSolarFaultDiagnosisFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastModifiedBy does not contain
        defaultSolarFaultDiagnosisFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastModifiedDate equals to
        defaultSolarFaultDiagnosisFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastModifiedDate in
        defaultSolarFaultDiagnosisFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        // Get all the solarFaultDiagnosisList where lastModifiedDate is not null
        defaultSolarFaultDiagnosisFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByInverterIsEqualToSomething() throws Exception {
        SolarInverter inverter;
        if (TestUtil.findAll(em, SolarInverter.class).isEmpty()) {
            solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);
            inverter = SolarInverterResourceIT.createEntity(em);
        } else {
            inverter = TestUtil.findAll(em, SolarInverter.class).getFirst();
        }
        em.persist(inverter);
        em.flush();
        solarFaultDiagnosis.setInverter(inverter);
        solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);
        Long inverterId = inverter.getId();
        // Get all the solarFaultDiagnosisList where inverter equals to inverterId
        defaultSolarFaultDiagnosisShouldBeFound("inverterId.equals=" + inverterId);

        // Get all the solarFaultDiagnosisList where inverter equals to (inverterId + 1)
        defaultSolarFaultDiagnosisShouldNotBeFound("inverterId.equals=" + (inverterId + 1));
    }

    @Test
    @Transactional
    void getAllSolarFaultDiagnosesByDcArrayIsEqualToSomething() throws Exception {
        SolarDcArray dcArray;
        if (TestUtil.findAll(em, SolarDcArray.class).isEmpty()) {
            solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);
            dcArray = SolarDcArrayResourceIT.createEntity(em);
        } else {
            dcArray = TestUtil.findAll(em, SolarDcArray.class).getFirst();
        }
        em.persist(dcArray);
        em.flush();
        solarFaultDiagnosis.setDcArray(dcArray);
        solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);
        Long dcArrayId = dcArray.getId();
        // Get all the solarFaultDiagnosisList where dcArray equals to dcArrayId
        defaultSolarFaultDiagnosisShouldBeFound("dcArrayId.equals=" + dcArrayId);

        // Get all the solarFaultDiagnosisList where dcArray equals to (dcArrayId + 1)
        defaultSolarFaultDiagnosisShouldNotBeFound("dcArrayId.equals=" + (dcArrayId + 1));
    }

    private void defaultSolarFaultDiagnosisFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultSolarFaultDiagnosisShouldBeFound(shouldBeFound);
        defaultSolarFaultDiagnosisShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSolarFaultDiagnosisShouldBeFound(String filter) throws Exception {
        restSolarFaultDiagnosisMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarFaultDiagnosis.getId().intValue())))
            .andExpect(jsonPath("$.[*].diagnosisType").value(hasItem(DEFAULT_DIAGNOSIS_TYPE.toString())))
            .andExpect(jsonPath("$.[*].severity").value(hasItem(DEFAULT_SEVERITY.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].detectedAt").value(hasItem(sameInstant(DEFAULT_DETECTED_AT))))
            .andExpect(jsonPath("$.[*].lastDetectedAt").value(hasItem(sameInstant(DEFAULT_LAST_DETECTED_AT))))
            .andExpect(jsonPath("$.[*].resolvedAt").value(hasItem(sameInstant(DEFAULT_RESOLVED_AT))))
            .andExpect(jsonPath("$.[*].expectedPowerKw").value(hasItem(sameNumber(DEFAULT_EXPECTED_POWER_KW))))
            .andExpect(jsonPath("$.[*].measuredPowerKw").value(hasItem(sameNumber(DEFAULT_MEASURED_POWER_KW))))
            .andExpect(jsonPath("$.[*].deviationPct").value(hasItem(sameNumber(DEFAULT_DEVIATION_PCT))))
            .andExpect(jsonPath("$.[*].baselinePerformanceRatioPct").value(hasItem(sameNumber(DEFAULT_BASELINE_PERFORMANCE_RATIO_PCT))))
            .andExpect(jsonPath("$.[*].observedPerformanceRatioPct").value(hasItem(sameNumber(DEFAULT_OBSERVED_PERFORMANCE_RATIO_PCT))))
            .andExpect(jsonPath("$.[*].confidencePct").value(hasItem(sameNumber(DEFAULT_CONFIDENCE_PCT))))
            .andExpect(jsonPath("$.[*].summary").value(hasItem(DEFAULT_SUMMARY)))
            .andExpect(jsonPath("$.[*].recommendation").value(hasItem(DEFAULT_RECOMMENDATION)))
            .andExpect(jsonPath("$.[*].evidence").value(hasItem(DEFAULT_EVIDENCE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restSolarFaultDiagnosisMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSolarFaultDiagnosisShouldNotBeFound(String filter) throws Exception {
        restSolarFaultDiagnosisMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSolarFaultDiagnosisMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSolarFaultDiagnosis() throws Exception {
        // Get the solarFaultDiagnosis
        restSolarFaultDiagnosisMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarFaultDiagnosis() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarFaultDiagnosis
        SolarFaultDiagnosis updatedSolarFaultDiagnosis = solarFaultDiagnosisRepository.findById(solarFaultDiagnosis.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSolarFaultDiagnosis are not directly saved in db
        em.detach(updatedSolarFaultDiagnosis);
        updatedSolarFaultDiagnosis
            .diagnosisType(UPDATED_DIAGNOSIS_TYPE)
            .severity(UPDATED_SEVERITY)
            .status(UPDATED_STATUS)
            .detectedAt(UPDATED_DETECTED_AT)
            .lastDetectedAt(UPDATED_LAST_DETECTED_AT)
            .resolvedAt(UPDATED_RESOLVED_AT)
            .expectedPowerKw(UPDATED_EXPECTED_POWER_KW)
            .measuredPowerKw(UPDATED_MEASURED_POWER_KW)
            .deviationPct(UPDATED_DEVIATION_PCT)
            .baselinePerformanceRatioPct(UPDATED_BASELINE_PERFORMANCE_RATIO_PCT)
            .observedPerformanceRatioPct(UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT)
            .confidencePct(UPDATED_CONFIDENCE_PCT)
            .summary(UPDATED_SUMMARY)
            .recommendation(UPDATED_RECOMMENDATION)
            .evidence(UPDATED_EVIDENCE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(updatedSolarFaultDiagnosis);

        restSolarFaultDiagnosisMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarFaultDiagnosisDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarFaultDiagnosisDTO))
            )
            .andExpect(status().isOk());

        // Validate the SolarFaultDiagnosis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarFaultDiagnosisToMatchAllProperties(updatedSolarFaultDiagnosis);
    }

    @Test
    @Transactional
    void putNonExistingSolarFaultDiagnosis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarFaultDiagnosis.setId(longCount.incrementAndGet());

        // Create the SolarFaultDiagnosis
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarFaultDiagnosisMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarFaultDiagnosisDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarFaultDiagnosisDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarFaultDiagnosis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarFaultDiagnosis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarFaultDiagnosis.setId(longCount.incrementAndGet());

        // Create the SolarFaultDiagnosis
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarFaultDiagnosisMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarFaultDiagnosisDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarFaultDiagnosis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarFaultDiagnosis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarFaultDiagnosis.setId(longCount.incrementAndGet());

        // Create the SolarFaultDiagnosis
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarFaultDiagnosisMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarFaultDiagnosisDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarFaultDiagnosis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarFaultDiagnosisWithPatch() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarFaultDiagnosis using partial update
        SolarFaultDiagnosis partialUpdatedSolarFaultDiagnosis = new SolarFaultDiagnosis();
        partialUpdatedSolarFaultDiagnosis.setId(solarFaultDiagnosis.getId());

        partialUpdatedSolarFaultDiagnosis
            .detectedAt(UPDATED_DETECTED_AT)
            .resolvedAt(UPDATED_RESOLVED_AT)
            .deviationPct(UPDATED_DEVIATION_PCT)
            .observedPerformanceRatioPct(UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restSolarFaultDiagnosisMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarFaultDiagnosis.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarFaultDiagnosis))
            )
            .andExpect(status().isOk());

        // Validate the SolarFaultDiagnosis in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarFaultDiagnosisUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarFaultDiagnosis, solarFaultDiagnosis),
            getPersistedSolarFaultDiagnosis(solarFaultDiagnosis)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarFaultDiagnosisWithPatch() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarFaultDiagnosis using partial update
        SolarFaultDiagnosis partialUpdatedSolarFaultDiagnosis = new SolarFaultDiagnosis();
        partialUpdatedSolarFaultDiagnosis.setId(solarFaultDiagnosis.getId());

        partialUpdatedSolarFaultDiagnosis
            .diagnosisType(UPDATED_DIAGNOSIS_TYPE)
            .severity(UPDATED_SEVERITY)
            .status(UPDATED_STATUS)
            .detectedAt(UPDATED_DETECTED_AT)
            .lastDetectedAt(UPDATED_LAST_DETECTED_AT)
            .resolvedAt(UPDATED_RESOLVED_AT)
            .expectedPowerKw(UPDATED_EXPECTED_POWER_KW)
            .measuredPowerKw(UPDATED_MEASURED_POWER_KW)
            .deviationPct(UPDATED_DEVIATION_PCT)
            .baselinePerformanceRatioPct(UPDATED_BASELINE_PERFORMANCE_RATIO_PCT)
            .observedPerformanceRatioPct(UPDATED_OBSERVED_PERFORMANCE_RATIO_PCT)
            .confidencePct(UPDATED_CONFIDENCE_PCT)
            .summary(UPDATED_SUMMARY)
            .recommendation(UPDATED_RECOMMENDATION)
            .evidence(UPDATED_EVIDENCE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarFaultDiagnosisMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarFaultDiagnosis.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarFaultDiagnosis))
            )
            .andExpect(status().isOk());

        // Validate the SolarFaultDiagnosis in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarFaultDiagnosisUpdatableFieldsEquals(
            partialUpdatedSolarFaultDiagnosis,
            getPersistedSolarFaultDiagnosis(partialUpdatedSolarFaultDiagnosis)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSolarFaultDiagnosis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarFaultDiagnosis.setId(longCount.incrementAndGet());

        // Create the SolarFaultDiagnosis
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarFaultDiagnosisMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarFaultDiagnosisDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarFaultDiagnosisDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarFaultDiagnosis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarFaultDiagnosis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarFaultDiagnosis.setId(longCount.incrementAndGet());

        // Create the SolarFaultDiagnosis
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarFaultDiagnosisMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarFaultDiagnosisDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarFaultDiagnosis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarFaultDiagnosis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarFaultDiagnosis.setId(longCount.incrementAndGet());

        // Create the SolarFaultDiagnosis
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarFaultDiagnosisMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(solarFaultDiagnosisDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarFaultDiagnosis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarFaultDiagnosis() throws Exception {
        // Initialize the database
        insertedSolarFaultDiagnosis = solarFaultDiagnosisRepository.saveAndFlush(solarFaultDiagnosis);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarFaultDiagnosis
        restSolarFaultDiagnosisMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarFaultDiagnosis.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarFaultDiagnosisRepository.count();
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

    protected SolarFaultDiagnosis getPersistedSolarFaultDiagnosis(SolarFaultDiagnosis solarFaultDiagnosis) {
        return solarFaultDiagnosisRepository.findById(solarFaultDiagnosis.getId()).orElseThrow();
    }

    protected void assertPersistedSolarFaultDiagnosisToMatchAllProperties(SolarFaultDiagnosis expectedSolarFaultDiagnosis) {
        assertSolarFaultDiagnosisAllPropertiesEquals(
            expectedSolarFaultDiagnosis,
            getPersistedSolarFaultDiagnosis(expectedSolarFaultDiagnosis)
        );
    }

    protected void assertPersistedSolarFaultDiagnosisToMatchUpdatableProperties(SolarFaultDiagnosis expectedSolarFaultDiagnosis) {
        assertSolarFaultDiagnosisAllUpdatablePropertiesEquals(
            expectedSolarFaultDiagnosis,
            getPersistedSolarFaultDiagnosis(expectedSolarFaultDiagnosis)
        );
    }
}
