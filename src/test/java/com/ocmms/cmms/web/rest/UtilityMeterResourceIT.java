package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.UtilityMeterAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.domain.enumeration.MeterReadingMode;
import com.ocmms.cmms.domain.enumeration.UtilityType;
import com.ocmms.cmms.repository.UtilityMeterRepository;
import com.ocmms.cmms.service.UtilityMeterService;
import com.ocmms.cmms.service.dto.UtilityMeterDTO;
import com.ocmms.cmms.service.mapper.UtilityMeterMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link UtilityMeterResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class UtilityMeterResourceIT {

    private static final String DEFAULT_METER_CODE = "AAAAAAAAAA";
    private static final String UPDATED_METER_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final UtilityType DEFAULT_UTILITY_TYPE = UtilityType.ELECTRICITY;
    private static final UtilityType UPDATED_UTILITY_TYPE = UtilityType.WATER;

    private static final String DEFAULT_SERIAL_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_SERIAL_NUMBER = "BBBBBBBBBB";

    private static final MeterReadingMode DEFAULT_READING_MODE = MeterReadingMode.CUMULATIVE;
    private static final MeterReadingMode UPDATED_READING_MODE = MeterReadingMode.INTERVAL;

    private static final BigDecimal DEFAULT_MULTIPLIER = new BigDecimal(1);
    private static final BigDecimal UPDATED_MULTIPLIER = new BigDecimal(2);
    private static final BigDecimal SMALLER_MULTIPLIER = new BigDecimal(1 - 1);

    private static final LocalDate DEFAULT_INSTALLATION_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INSTALLATION_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_INSTALLATION_DATE = LocalDate.ofEpochDay(-1L);

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final ZonedDateTime DEFAULT_LAST_READING_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_LAST_READING_AT = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_LAST_READING_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/utility-meters";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private UtilityMeterRepository utilityMeterRepository;

    @Mock
    private UtilityMeterRepository utilityMeterRepositoryMock;

    @Autowired
    private UtilityMeterMapper utilityMeterMapper;

    @Mock
    private UtilityMeterService utilityMeterServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restUtilityMeterMockMvc;

    private UtilityMeter utilityMeter;

    private UtilityMeter insertedUtilityMeter;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UtilityMeter createEntity(EntityManager em) {
        UtilityMeter utilityMeter = new UtilityMeter()
            .meterCode(DEFAULT_METER_CODE)
            .name(DEFAULT_NAME)
            .utilityType(DEFAULT_UTILITY_TYPE)
            .serialNumber(DEFAULT_SERIAL_NUMBER)
            .readingMode(DEFAULT_READING_MODE)
            .multiplier(DEFAULT_MULTIPLIER)
            .installationDate(DEFAULT_INSTALLATION_DATE)
            .active(DEFAULT_ACTIVE)
            .lastReadingAt(DEFAULT_LAST_READING_AT)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        UnitOfMeasure unitOfMeasure;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            unitOfMeasure = UnitOfMeasureResourceIT.createEntity();
            em.persist(unitOfMeasure);
            em.flush();
        } else {
            unitOfMeasure = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        utilityMeter.setUnit(unitOfMeasure);
        return utilityMeter;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UtilityMeter createUpdatedEntity(EntityManager em) {
        UtilityMeter updatedUtilityMeter = new UtilityMeter()
            .meterCode(UPDATED_METER_CODE)
            .name(UPDATED_NAME)
            .utilityType(UPDATED_UTILITY_TYPE)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .readingMode(UPDATED_READING_MODE)
            .multiplier(UPDATED_MULTIPLIER)
            .installationDate(UPDATED_INSTALLATION_DATE)
            .active(UPDATED_ACTIVE)
            .lastReadingAt(UPDATED_LAST_READING_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        UnitOfMeasure unitOfMeasure;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            unitOfMeasure = UnitOfMeasureResourceIT.createUpdatedEntity();
            em.persist(unitOfMeasure);
            em.flush();
        } else {
            unitOfMeasure = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        updatedUtilityMeter.setUnit(unitOfMeasure);
        return updatedUtilityMeter;
    }

    @BeforeEach
    void initTest() {
        utilityMeter = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedUtilityMeter != null) {
            utilityMeterRepository.delete(insertedUtilityMeter);
            insertedUtilityMeter = null;
        }
    }

    @Test
    @Transactional
    void createUtilityMeter() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the UtilityMeter
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);
        var returnedUtilityMeterDTO = om.readValue(
            restUtilityMeterMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            UtilityMeterDTO.class
        );

        // Validate the UtilityMeter in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedUtilityMeter = utilityMeterMapper.toEntity(returnedUtilityMeterDTO);
        assertUtilityMeterUpdatableFieldsEquals(returnedUtilityMeter, getPersistedUtilityMeter(returnedUtilityMeter));

        insertedUtilityMeter = returnedUtilityMeter;
    }

    @Test
    @Transactional
    void createUtilityMeterWithExistingId() throws Exception {
        // Create the UtilityMeter with an existing ID
        utilityMeter.setId(1L);
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restUtilityMeterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isBadRequest());

        // Validate the UtilityMeter in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkMeterCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityMeter.setMeterCode(null);

        // Create the UtilityMeter, which fails.
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        restUtilityMeterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityMeter.setName(null);

        // Create the UtilityMeter, which fails.
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        restUtilityMeterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUtilityTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityMeter.setUtilityType(null);

        // Create the UtilityMeter, which fails.
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        restUtilityMeterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReadingModeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityMeter.setReadingMode(null);

        // Create the UtilityMeter, which fails.
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        restUtilityMeterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMultiplierIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityMeter.setMultiplier(null);

        // Create the UtilityMeter, which fails.
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        restUtilityMeterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActiveIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityMeter.setActive(null);

        // Create the UtilityMeter, which fails.
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        restUtilityMeterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllUtilityMeters() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList
        restUtilityMeterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(utilityMeter.getId().intValue())))
            .andExpect(jsonPath("$.[*].meterCode").value(hasItem(DEFAULT_METER_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].utilityType").value(hasItem(DEFAULT_UTILITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].readingMode").value(hasItem(DEFAULT_READING_MODE.toString())))
            .andExpect(jsonPath("$.[*].multiplier").value(hasItem(sameNumber(DEFAULT_MULTIPLIER))))
            .andExpect(jsonPath("$.[*].installationDate").value(hasItem(DEFAULT_INSTALLATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].lastReadingAt").value(hasItem(sameInstant(DEFAULT_LAST_READING_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllUtilityMetersWithEagerRelationshipsIsEnabled() throws Exception {
        when(utilityMeterServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restUtilityMeterMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(utilityMeterServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllUtilityMetersWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(utilityMeterServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restUtilityMeterMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(utilityMeterRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getUtilityMeter() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get the utilityMeter
        restUtilityMeterMockMvc
            .perform(get(ENTITY_API_URL_ID, utilityMeter.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(utilityMeter.getId().intValue()))
            .andExpect(jsonPath("$.meterCode").value(DEFAULT_METER_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.utilityType").value(DEFAULT_UTILITY_TYPE.toString()))
            .andExpect(jsonPath("$.serialNumber").value(DEFAULT_SERIAL_NUMBER))
            .andExpect(jsonPath("$.readingMode").value(DEFAULT_READING_MODE.toString()))
            .andExpect(jsonPath("$.multiplier").value(sameNumber(DEFAULT_MULTIPLIER)))
            .andExpect(jsonPath("$.installationDate").value(DEFAULT_INSTALLATION_DATE.toString()))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE))
            .andExpect(jsonPath("$.lastReadingAt").value(sameInstant(DEFAULT_LAST_READING_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getUtilityMetersByIdFiltering() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        Long id = utilityMeter.getId();

        defaultUtilityMeterFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultUtilityMeterFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultUtilityMeterFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMeterCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where meterCode equals to
        defaultUtilityMeterFiltering("meterCode.equals=" + DEFAULT_METER_CODE, "meterCode.equals=" + UPDATED_METER_CODE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMeterCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where meterCode in
        defaultUtilityMeterFiltering("meterCode.in=" + DEFAULT_METER_CODE + "," + UPDATED_METER_CODE, "meterCode.in=" + UPDATED_METER_CODE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMeterCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where meterCode is not null
        defaultUtilityMeterFiltering("meterCode.specified=true", "meterCode.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMeterCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where meterCode contains
        defaultUtilityMeterFiltering("meterCode.contains=" + DEFAULT_METER_CODE, "meterCode.contains=" + UPDATED_METER_CODE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMeterCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where meterCode does not contain
        defaultUtilityMeterFiltering("meterCode.doesNotContain=" + UPDATED_METER_CODE, "meterCode.doesNotContain=" + DEFAULT_METER_CODE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where name equals to
        defaultUtilityMeterFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where name in
        defaultUtilityMeterFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where name is not null
        defaultUtilityMeterFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where name contains
        defaultUtilityMeterFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where name does not contain
        defaultUtilityMeterFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByUtilityTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where utilityType equals to
        defaultUtilityMeterFiltering("utilityType.equals=" + DEFAULT_UTILITY_TYPE, "utilityType.equals=" + UPDATED_UTILITY_TYPE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByUtilityTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where utilityType in
        defaultUtilityMeterFiltering(
            "utilityType.in=" + DEFAULT_UTILITY_TYPE + "," + UPDATED_UTILITY_TYPE,
            "utilityType.in=" + UPDATED_UTILITY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByUtilityTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where utilityType is not null
        defaultUtilityMeterFiltering("utilityType.specified=true", "utilityType.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersBySerialNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where serialNumber equals to
        defaultUtilityMeterFiltering("serialNumber.equals=" + DEFAULT_SERIAL_NUMBER, "serialNumber.equals=" + UPDATED_SERIAL_NUMBER);
    }

    @Test
    @Transactional
    void getAllUtilityMetersBySerialNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where serialNumber in
        defaultUtilityMeterFiltering(
            "serialNumber.in=" + DEFAULT_SERIAL_NUMBER + "," + UPDATED_SERIAL_NUMBER,
            "serialNumber.in=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersBySerialNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where serialNumber is not null
        defaultUtilityMeterFiltering("serialNumber.specified=true", "serialNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersBySerialNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where serialNumber contains
        defaultUtilityMeterFiltering("serialNumber.contains=" + DEFAULT_SERIAL_NUMBER, "serialNumber.contains=" + UPDATED_SERIAL_NUMBER);
    }

    @Test
    @Transactional
    void getAllUtilityMetersBySerialNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where serialNumber does not contain
        defaultUtilityMeterFiltering(
            "serialNumber.doesNotContain=" + UPDATED_SERIAL_NUMBER,
            "serialNumber.doesNotContain=" + DEFAULT_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByReadingModeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where readingMode equals to
        defaultUtilityMeterFiltering("readingMode.equals=" + DEFAULT_READING_MODE, "readingMode.equals=" + UPDATED_READING_MODE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByReadingModeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where readingMode in
        defaultUtilityMeterFiltering(
            "readingMode.in=" + DEFAULT_READING_MODE + "," + UPDATED_READING_MODE,
            "readingMode.in=" + UPDATED_READING_MODE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByReadingModeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where readingMode is not null
        defaultUtilityMeterFiltering("readingMode.specified=true", "readingMode.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMultiplierIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where multiplier equals to
        defaultUtilityMeterFiltering("multiplier.equals=" + DEFAULT_MULTIPLIER, "multiplier.equals=" + UPDATED_MULTIPLIER);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMultiplierIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where multiplier in
        defaultUtilityMeterFiltering(
            "multiplier.in=" + DEFAULT_MULTIPLIER + "," + UPDATED_MULTIPLIER,
            "multiplier.in=" + UPDATED_MULTIPLIER
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMultiplierIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where multiplier is not null
        defaultUtilityMeterFiltering("multiplier.specified=true", "multiplier.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMultiplierIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where multiplier is greater than or equal to
        defaultUtilityMeterFiltering(
            "multiplier.greaterThanOrEqual=" + DEFAULT_MULTIPLIER,
            "multiplier.greaterThanOrEqual=" + UPDATED_MULTIPLIER
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMultiplierIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where multiplier is less than or equal to
        defaultUtilityMeterFiltering(
            "multiplier.lessThanOrEqual=" + DEFAULT_MULTIPLIER,
            "multiplier.lessThanOrEqual=" + SMALLER_MULTIPLIER
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMultiplierIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where multiplier is less than
        defaultUtilityMeterFiltering("multiplier.lessThan=" + UPDATED_MULTIPLIER, "multiplier.lessThan=" + DEFAULT_MULTIPLIER);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByMultiplierIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where multiplier is greater than
        defaultUtilityMeterFiltering("multiplier.greaterThan=" + SMALLER_MULTIPLIER, "multiplier.greaterThan=" + DEFAULT_MULTIPLIER);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByInstallationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where installationDate equals to
        defaultUtilityMeterFiltering(
            "installationDate.equals=" + DEFAULT_INSTALLATION_DATE,
            "installationDate.equals=" + UPDATED_INSTALLATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByInstallationDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where installationDate in
        defaultUtilityMeterFiltering(
            "installationDate.in=" + DEFAULT_INSTALLATION_DATE + "," + UPDATED_INSTALLATION_DATE,
            "installationDate.in=" + UPDATED_INSTALLATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByInstallationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where installationDate is not null
        defaultUtilityMeterFiltering("installationDate.specified=true", "installationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByInstallationDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where installationDate is greater than or equal to
        defaultUtilityMeterFiltering(
            "installationDate.greaterThanOrEqual=" + DEFAULT_INSTALLATION_DATE,
            "installationDate.greaterThanOrEqual=" + UPDATED_INSTALLATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByInstallationDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where installationDate is less than or equal to
        defaultUtilityMeterFiltering(
            "installationDate.lessThanOrEqual=" + DEFAULT_INSTALLATION_DATE,
            "installationDate.lessThanOrEqual=" + SMALLER_INSTALLATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByInstallationDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where installationDate is less than
        defaultUtilityMeterFiltering(
            "installationDate.lessThan=" + UPDATED_INSTALLATION_DATE,
            "installationDate.lessThan=" + DEFAULT_INSTALLATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByInstallationDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where installationDate is greater than
        defaultUtilityMeterFiltering(
            "installationDate.greaterThan=" + SMALLER_INSTALLATION_DATE,
            "installationDate.greaterThan=" + DEFAULT_INSTALLATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByActiveIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where active equals to
        defaultUtilityMeterFiltering("active.equals=" + DEFAULT_ACTIVE, "active.equals=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByActiveIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where active in
        defaultUtilityMeterFiltering("active.in=" + DEFAULT_ACTIVE + "," + UPDATED_ACTIVE, "active.in=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByActiveIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where active is not null
        defaultUtilityMeterFiltering("active.specified=true", "active.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastReadingAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastReadingAt equals to
        defaultUtilityMeterFiltering("lastReadingAt.equals=" + DEFAULT_LAST_READING_AT, "lastReadingAt.equals=" + UPDATED_LAST_READING_AT);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastReadingAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastReadingAt in
        defaultUtilityMeterFiltering(
            "lastReadingAt.in=" + DEFAULT_LAST_READING_AT + "," + UPDATED_LAST_READING_AT,
            "lastReadingAt.in=" + UPDATED_LAST_READING_AT
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastReadingAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastReadingAt is not null
        defaultUtilityMeterFiltering("lastReadingAt.specified=true", "lastReadingAt.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastReadingAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastReadingAt is greater than or equal to
        defaultUtilityMeterFiltering(
            "lastReadingAt.greaterThanOrEqual=" + DEFAULT_LAST_READING_AT,
            "lastReadingAt.greaterThanOrEqual=" + UPDATED_LAST_READING_AT
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastReadingAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastReadingAt is less than or equal to
        defaultUtilityMeterFiltering(
            "lastReadingAt.lessThanOrEqual=" + DEFAULT_LAST_READING_AT,
            "lastReadingAt.lessThanOrEqual=" + SMALLER_LAST_READING_AT
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastReadingAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastReadingAt is less than
        defaultUtilityMeterFiltering(
            "lastReadingAt.lessThan=" + UPDATED_LAST_READING_AT,
            "lastReadingAt.lessThan=" + DEFAULT_LAST_READING_AT
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastReadingAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastReadingAt is greater than
        defaultUtilityMeterFiltering(
            "lastReadingAt.greaterThan=" + SMALLER_LAST_READING_AT,
            "lastReadingAt.greaterThan=" + DEFAULT_LAST_READING_AT
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where createdBy equals to
        defaultUtilityMeterFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where createdBy in
        defaultUtilityMeterFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where createdBy is not null
        defaultUtilityMeterFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where createdBy contains
        defaultUtilityMeterFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where createdBy does not contain
        defaultUtilityMeterFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where createdDate equals to
        defaultUtilityMeterFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllUtilityMetersByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where createdDate in
        defaultUtilityMeterFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where createdDate is not null
        defaultUtilityMeterFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastModifiedBy equals to
        defaultUtilityMeterFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastModifiedBy in
        defaultUtilityMeterFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastModifiedBy is not null
        defaultUtilityMeterFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastModifiedBy contains
        defaultUtilityMeterFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastModifiedBy does not contain
        defaultUtilityMeterFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastModifiedDate equals to
        defaultUtilityMeterFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastModifiedDate in
        defaultUtilityMeterFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityMetersByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        // Get all the utilityMeterList where lastModifiedDate is not null
        defaultUtilityMeterFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityMetersByUnitIsEqualToSomething() throws Exception {
        UnitOfMeasure unit;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            utilityMeterRepository.saveAndFlush(utilityMeter);
            unit = UnitOfMeasureResourceIT.createEntity();
        } else {
            unit = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(unit);
        em.flush();
        utilityMeter.setUnit(unit);
        utilityMeterRepository.saveAndFlush(utilityMeter);
        Long unitId = unit.getId();
        // Get all the utilityMeterList where unit equals to unitId
        defaultUtilityMeterShouldBeFound("unitId.equals=" + unitId);

        // Get all the utilityMeterList where unit equals to (unitId + 1)
        defaultUtilityMeterShouldNotBeFound("unitId.equals=" + (unitId + 1));
    }

    @Test
    @Transactional
    void getAllUtilityMetersByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            utilityMeterRepository.saveAndFlush(utilityMeter);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        utilityMeter.setPlantSection(plantSection);
        utilityMeterRepository.saveAndFlush(utilityMeter);
        Long plantSectionId = plantSection.getId();
        // Get all the utilityMeterList where plantSection equals to plantSectionId
        defaultUtilityMeterShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the utilityMeterList where plantSection equals to (plantSectionId + 1)
        defaultUtilityMeterShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    @Test
    @Transactional
    void getAllUtilityMetersByFunctionalLocationIsEqualToSomething() throws Exception {
        FunctionalLocation functionalLocation;
        if (TestUtil.findAll(em, FunctionalLocation.class).isEmpty()) {
            utilityMeterRepository.saveAndFlush(utilityMeter);
            functionalLocation = FunctionalLocationResourceIT.createEntity();
        } else {
            functionalLocation = TestUtil.findAll(em, FunctionalLocation.class).getFirst();
        }
        em.persist(functionalLocation);
        em.flush();
        utilityMeter.setFunctionalLocation(functionalLocation);
        utilityMeterRepository.saveAndFlush(utilityMeter);
        Long functionalLocationId = functionalLocation.getId();
        // Get all the utilityMeterList where functionalLocation equals to functionalLocationId
        defaultUtilityMeterShouldBeFound("functionalLocationId.equals=" + functionalLocationId);

        // Get all the utilityMeterList where functionalLocation equals to (functionalLocationId + 1)
        defaultUtilityMeterShouldNotBeFound("functionalLocationId.equals=" + (functionalLocationId + 1));
    }

    private void defaultUtilityMeterFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultUtilityMeterShouldBeFound(shouldBeFound);
        defaultUtilityMeterShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultUtilityMeterShouldBeFound(String filter) throws Exception {
        restUtilityMeterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(utilityMeter.getId().intValue())))
            .andExpect(jsonPath("$.[*].meterCode").value(hasItem(DEFAULT_METER_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].utilityType").value(hasItem(DEFAULT_UTILITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].readingMode").value(hasItem(DEFAULT_READING_MODE.toString())))
            .andExpect(jsonPath("$.[*].multiplier").value(hasItem(sameNumber(DEFAULT_MULTIPLIER))))
            .andExpect(jsonPath("$.[*].installationDate").value(hasItem(DEFAULT_INSTALLATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].lastReadingAt").value(hasItem(sameInstant(DEFAULT_LAST_READING_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restUtilityMeterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultUtilityMeterShouldNotBeFound(String filter) throws Exception {
        restUtilityMeterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restUtilityMeterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingUtilityMeter() throws Exception {
        // Get the utilityMeter
        restUtilityMeterMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingUtilityMeter() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilityMeter
        UtilityMeter updatedUtilityMeter = utilityMeterRepository.findById(utilityMeter.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedUtilityMeter are not directly saved in db
        em.detach(updatedUtilityMeter);
        updatedUtilityMeter
            .meterCode(UPDATED_METER_CODE)
            .name(UPDATED_NAME)
            .utilityType(UPDATED_UTILITY_TYPE)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .readingMode(UPDATED_READING_MODE)
            .multiplier(UPDATED_MULTIPLIER)
            .installationDate(UPDATED_INSTALLATION_DATE)
            .active(UPDATED_ACTIVE)
            .lastReadingAt(UPDATED_LAST_READING_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(updatedUtilityMeter);

        restUtilityMeterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, utilityMeterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(utilityMeterDTO))
            )
            .andExpect(status().isOk());

        // Validate the UtilityMeter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedUtilityMeterToMatchAllProperties(updatedUtilityMeter);
    }

    @Test
    @Transactional
    void putNonExistingUtilityMeter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityMeter.setId(longCount.incrementAndGet());

        // Create the UtilityMeter
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUtilityMeterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, utilityMeterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(utilityMeterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UtilityMeter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchUtilityMeter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityMeter.setId(longCount.incrementAndGet());

        // Create the UtilityMeter
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilityMeterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(utilityMeterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UtilityMeter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamUtilityMeter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityMeter.setId(longCount.incrementAndGet());

        // Create the UtilityMeter
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilityMeterMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UtilityMeter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateUtilityMeterWithPatch() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilityMeter using partial update
        UtilityMeter partialUpdatedUtilityMeter = new UtilityMeter();
        partialUpdatedUtilityMeter.setId(utilityMeter.getId());

        partialUpdatedUtilityMeter
            .name(UPDATED_NAME)
            .readingMode(UPDATED_READING_MODE)
            .installationDate(UPDATED_INSTALLATION_DATE)
            .active(UPDATED_ACTIVE);

        restUtilityMeterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUtilityMeter.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUtilityMeter))
            )
            .andExpect(status().isOk());

        // Validate the UtilityMeter in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUtilityMeterUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedUtilityMeter, utilityMeter),
            getPersistedUtilityMeter(utilityMeter)
        );
    }

    @Test
    @Transactional
    void fullUpdateUtilityMeterWithPatch() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilityMeter using partial update
        UtilityMeter partialUpdatedUtilityMeter = new UtilityMeter();
        partialUpdatedUtilityMeter.setId(utilityMeter.getId());

        partialUpdatedUtilityMeter
            .meterCode(UPDATED_METER_CODE)
            .name(UPDATED_NAME)
            .utilityType(UPDATED_UTILITY_TYPE)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .readingMode(UPDATED_READING_MODE)
            .multiplier(UPDATED_MULTIPLIER)
            .installationDate(UPDATED_INSTALLATION_DATE)
            .active(UPDATED_ACTIVE)
            .lastReadingAt(UPDATED_LAST_READING_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restUtilityMeterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUtilityMeter.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUtilityMeter))
            )
            .andExpect(status().isOk());

        // Validate the UtilityMeter in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUtilityMeterUpdatableFieldsEquals(partialUpdatedUtilityMeter, getPersistedUtilityMeter(partialUpdatedUtilityMeter));
    }

    @Test
    @Transactional
    void patchNonExistingUtilityMeter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityMeter.setId(longCount.incrementAndGet());

        // Create the UtilityMeter
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUtilityMeterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, utilityMeterDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(utilityMeterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UtilityMeter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchUtilityMeter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityMeter.setId(longCount.incrementAndGet());

        // Create the UtilityMeter
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilityMeterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(utilityMeterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UtilityMeter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamUtilityMeter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityMeter.setId(longCount.incrementAndGet());

        // Create the UtilityMeter
        UtilityMeterDTO utilityMeterDTO = utilityMeterMapper.toDto(utilityMeter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilityMeterMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(utilityMeterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UtilityMeter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteUtilityMeter() throws Exception {
        // Initialize the database
        insertedUtilityMeter = utilityMeterRepository.saveAndFlush(utilityMeter);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the utilityMeter
        restUtilityMeterMockMvc
            .perform(delete(ENTITY_API_URL_ID, utilityMeter.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return utilityMeterRepository.count();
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

    protected UtilityMeter getPersistedUtilityMeter(UtilityMeter utilityMeter) {
        return utilityMeterRepository.findById(utilityMeter.getId()).orElseThrow();
    }

    protected void assertPersistedUtilityMeterToMatchAllProperties(UtilityMeter expectedUtilityMeter) {
        assertUtilityMeterAllPropertiesEquals(expectedUtilityMeter, getPersistedUtilityMeter(expectedUtilityMeter));
    }

    protected void assertPersistedUtilityMeterToMatchUpdatableProperties(UtilityMeter expectedUtilityMeter) {
        assertUtilityMeterAllUpdatablePropertiesEquals(expectedUtilityMeter, getPersistedUtilityMeter(expectedUtilityMeter));
    }
}
