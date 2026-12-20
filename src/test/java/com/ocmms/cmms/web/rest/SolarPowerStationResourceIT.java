package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SolarPowerStationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SolarPowerStation;
import com.ocmms.cmms.domain.enumeration.SolarStationStatus;
import com.ocmms.cmms.repository.SolarPowerStationRepository;
import com.ocmms.cmms.service.dto.SolarPowerStationDTO;
import com.ocmms.cmms.service.mapper.SolarPowerStationMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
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
 * Integration tests for the {@link SolarPowerStationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class SolarPowerStationResourceIT {

    private static final String DEFAULT_STATION_CODE = "AAAAAAAAAA";
    private static final String UPDATED_STATION_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_LATITUDE = new BigDecimal(1);
    private static final BigDecimal UPDATED_LATITUDE = new BigDecimal(2);
    private static final BigDecimal SMALLER_LATITUDE = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_LONGITUDE = new BigDecimal(1);
    private static final BigDecimal UPDATED_LONGITUDE = new BigDecimal(2);
    private static final BigDecimal SMALLER_LONGITUDE = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_RATED_AC_CAPACITY_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_RATED_AC_CAPACITY_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_RATED_AC_CAPACITY_KW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_INSTALLED_DC_CAPACITY_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_INSTALLED_DC_CAPACITY_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_INSTALLED_DC_CAPACITY_KW = new BigDecimal(1 - 1);

    private static final LocalDate DEFAULT_COMMISSIONED_AT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_COMMISSIONED_AT = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_COMMISSIONED_AT = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_TIMEZONE = "AAAAAAAAAA";
    private static final String UPDATED_TIMEZONE = "BBBBBBBBBB";

    private static final SolarStationStatus DEFAULT_STATUS = SolarStationStatus.ACTIVE;
    private static final SolarStationStatus UPDATED_STATUS = SolarStationStatus.INACTIVE;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/solar-power-stations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarPowerStationRepository solarPowerStationRepository;

    @Autowired
    private SolarPowerStationMapper solarPowerStationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarPowerStationMockMvc;

    private SolarPowerStation solarPowerStation;

    private SolarPowerStation insertedSolarPowerStation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarPowerStation createEntity() {
        return new SolarPowerStation()
            .stationCode(DEFAULT_STATION_CODE)
            .name(DEFAULT_NAME)
            .location(DEFAULT_LOCATION)
            .latitude(DEFAULT_LATITUDE)
            .longitude(DEFAULT_LONGITUDE)
            .ratedAcCapacityKw(DEFAULT_RATED_AC_CAPACITY_KW)
            .installedDcCapacityKw(DEFAULT_INSTALLED_DC_CAPACITY_KW)
            .commissionedAt(DEFAULT_COMMISSIONED_AT)
            .timezone(DEFAULT_TIMEZONE)
            .status(DEFAULT_STATUS)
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
    public static SolarPowerStation createUpdatedEntity() {
        return new SolarPowerStation()
            .stationCode(UPDATED_STATION_CODE)
            .name(UPDATED_NAME)
            .location(UPDATED_LOCATION)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE)
            .ratedAcCapacityKw(UPDATED_RATED_AC_CAPACITY_KW)
            .installedDcCapacityKw(UPDATED_INSTALLED_DC_CAPACITY_KW)
            .commissionedAt(UPDATED_COMMISSIONED_AT)
            .timezone(UPDATED_TIMEZONE)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        solarPowerStation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarPowerStation != null) {
            solarPowerStationRepository.delete(insertedSolarPowerStation);
            insertedSolarPowerStation = null;
        }
    }

    @Test
    @Transactional
    void createSolarPowerStation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarPowerStation
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);
        var returnedSolarPowerStationDTO = om.readValue(
            restSolarPowerStationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPowerStationDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarPowerStationDTO.class
        );

        // Validate the SolarPowerStation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSolarPowerStation = solarPowerStationMapper.toEntity(returnedSolarPowerStationDTO);
        assertSolarPowerStationUpdatableFieldsEquals(returnedSolarPowerStation, getPersistedSolarPowerStation(returnedSolarPowerStation));

        insertedSolarPowerStation = returnedSolarPowerStation;
    }

    @Test
    @Transactional
    void createSolarPowerStationWithExistingId() throws Exception {
        // Create the SolarPowerStation with an existing ID
        solarPowerStation.setId(1L);
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarPowerStationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPowerStationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SolarPowerStation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStationCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarPowerStation.setStationCode(null);

        // Create the SolarPowerStation, which fails.
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        restSolarPowerStationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPowerStationDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarPowerStation.setName(null);

        // Create the SolarPowerStation, which fails.
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        restSolarPowerStationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPowerStationDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRatedAcCapacityKwIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarPowerStation.setRatedAcCapacityKw(null);

        // Create the SolarPowerStation, which fails.
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        restSolarPowerStationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPowerStationDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInstalledDcCapacityKwIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarPowerStation.setInstalledDcCapacityKw(null);

        // Create the SolarPowerStation, which fails.
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        restSolarPowerStationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPowerStationDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarPowerStation.setStatus(null);

        // Create the SolarPowerStation, which fails.
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        restSolarPowerStationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPowerStationDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSolarPowerStations() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList
        restSolarPowerStationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarPowerStation.getId().intValue())))
            .andExpect(jsonPath("$.[*].stationCode").value(hasItem(DEFAULT_STATION_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].latitude").value(hasItem(sameNumber(DEFAULT_LATITUDE))))
            .andExpect(jsonPath("$.[*].longitude").value(hasItem(sameNumber(DEFAULT_LONGITUDE))))
            .andExpect(jsonPath("$.[*].ratedAcCapacityKw").value(hasItem(sameNumber(DEFAULT_RATED_AC_CAPACITY_KW))))
            .andExpect(jsonPath("$.[*].installedDcCapacityKw").value(hasItem(sameNumber(DEFAULT_INSTALLED_DC_CAPACITY_KW))))
            .andExpect(jsonPath("$.[*].commissionedAt").value(hasItem(DEFAULT_COMMISSIONED_AT.toString())))
            .andExpect(jsonPath("$.[*].timezone").value(hasItem(DEFAULT_TIMEZONE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getSolarPowerStation() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get the solarPowerStation
        restSolarPowerStationMockMvc
            .perform(get(ENTITY_API_URL_ID, solarPowerStation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarPowerStation.getId().intValue()))
            .andExpect(jsonPath("$.stationCode").value(DEFAULT_STATION_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.location").value(DEFAULT_LOCATION))
            .andExpect(jsonPath("$.latitude").value(sameNumber(DEFAULT_LATITUDE)))
            .andExpect(jsonPath("$.longitude").value(sameNumber(DEFAULT_LONGITUDE)))
            .andExpect(jsonPath("$.ratedAcCapacityKw").value(sameNumber(DEFAULT_RATED_AC_CAPACITY_KW)))
            .andExpect(jsonPath("$.installedDcCapacityKw").value(sameNumber(DEFAULT_INSTALLED_DC_CAPACITY_KW)))
            .andExpect(jsonPath("$.commissionedAt").value(DEFAULT_COMMISSIONED_AT.toString()))
            .andExpect(jsonPath("$.timezone").value(DEFAULT_TIMEZONE))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getSolarPowerStationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        Long id = solarPowerStation.getId();

        defaultSolarPowerStationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultSolarPowerStationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultSolarPowerStationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByStationCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where stationCode equals to
        defaultSolarPowerStationFiltering("stationCode.equals=" + DEFAULT_STATION_CODE, "stationCode.equals=" + UPDATED_STATION_CODE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByStationCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where stationCode in
        defaultSolarPowerStationFiltering(
            "stationCode.in=" + DEFAULT_STATION_CODE + "," + UPDATED_STATION_CODE,
            "stationCode.in=" + UPDATED_STATION_CODE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByStationCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where stationCode is not null
        defaultSolarPowerStationFiltering("stationCode.specified=true", "stationCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByStationCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where stationCode contains
        defaultSolarPowerStationFiltering("stationCode.contains=" + DEFAULT_STATION_CODE, "stationCode.contains=" + UPDATED_STATION_CODE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByStationCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where stationCode does not contain
        defaultSolarPowerStationFiltering(
            "stationCode.doesNotContain=" + UPDATED_STATION_CODE,
            "stationCode.doesNotContain=" + DEFAULT_STATION_CODE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where name equals to
        defaultSolarPowerStationFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where name in
        defaultSolarPowerStationFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where name is not null
        defaultSolarPowerStationFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where name contains
        defaultSolarPowerStationFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where name does not contain
        defaultSolarPowerStationFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where location equals to
        defaultSolarPowerStationFiltering("location.equals=" + DEFAULT_LOCATION, "location.equals=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where location in
        defaultSolarPowerStationFiltering("location.in=" + DEFAULT_LOCATION + "," + UPDATED_LOCATION, "location.in=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where location is not null
        defaultSolarPowerStationFiltering("location.specified=true", "location.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where location contains
        defaultSolarPowerStationFiltering("location.contains=" + DEFAULT_LOCATION, "location.contains=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where location does not contain
        defaultSolarPowerStationFiltering("location.doesNotContain=" + UPDATED_LOCATION, "location.doesNotContain=" + DEFAULT_LOCATION);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLatitudeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where latitude equals to
        defaultSolarPowerStationFiltering("latitude.equals=" + DEFAULT_LATITUDE, "latitude.equals=" + UPDATED_LATITUDE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLatitudeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where latitude in
        defaultSolarPowerStationFiltering("latitude.in=" + DEFAULT_LATITUDE + "," + UPDATED_LATITUDE, "latitude.in=" + UPDATED_LATITUDE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLatitudeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where latitude is not null
        defaultSolarPowerStationFiltering("latitude.specified=true", "latitude.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLatitudeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where latitude is greater than or equal to
        defaultSolarPowerStationFiltering(
            "latitude.greaterThanOrEqual=" + DEFAULT_LATITUDE,
            "latitude.greaterThanOrEqual=" + UPDATED_LATITUDE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLatitudeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where latitude is less than or equal to
        defaultSolarPowerStationFiltering("latitude.lessThanOrEqual=" + DEFAULT_LATITUDE, "latitude.lessThanOrEqual=" + SMALLER_LATITUDE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLatitudeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where latitude is less than
        defaultSolarPowerStationFiltering("latitude.lessThan=" + UPDATED_LATITUDE, "latitude.lessThan=" + DEFAULT_LATITUDE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLatitudeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where latitude is greater than
        defaultSolarPowerStationFiltering("latitude.greaterThan=" + SMALLER_LATITUDE, "latitude.greaterThan=" + DEFAULT_LATITUDE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLongitudeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where longitude equals to
        defaultSolarPowerStationFiltering("longitude.equals=" + DEFAULT_LONGITUDE, "longitude.equals=" + UPDATED_LONGITUDE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLongitudeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where longitude in
        defaultSolarPowerStationFiltering(
            "longitude.in=" + DEFAULT_LONGITUDE + "," + UPDATED_LONGITUDE,
            "longitude.in=" + UPDATED_LONGITUDE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLongitudeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where longitude is not null
        defaultSolarPowerStationFiltering("longitude.specified=true", "longitude.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLongitudeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where longitude is greater than or equal to
        defaultSolarPowerStationFiltering(
            "longitude.greaterThanOrEqual=" + DEFAULT_LONGITUDE,
            "longitude.greaterThanOrEqual=" + UPDATED_LONGITUDE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLongitudeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where longitude is less than or equal to
        defaultSolarPowerStationFiltering(
            "longitude.lessThanOrEqual=" + DEFAULT_LONGITUDE,
            "longitude.lessThanOrEqual=" + SMALLER_LONGITUDE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLongitudeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where longitude is less than
        defaultSolarPowerStationFiltering("longitude.lessThan=" + UPDATED_LONGITUDE, "longitude.lessThan=" + DEFAULT_LONGITUDE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLongitudeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where longitude is greater than
        defaultSolarPowerStationFiltering("longitude.greaterThan=" + SMALLER_LONGITUDE, "longitude.greaterThan=" + DEFAULT_LONGITUDE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByRatedAcCapacityKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where ratedAcCapacityKw equals to
        defaultSolarPowerStationFiltering(
            "ratedAcCapacityKw.equals=" + DEFAULT_RATED_AC_CAPACITY_KW,
            "ratedAcCapacityKw.equals=" + UPDATED_RATED_AC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByRatedAcCapacityKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where ratedAcCapacityKw in
        defaultSolarPowerStationFiltering(
            "ratedAcCapacityKw.in=" + DEFAULT_RATED_AC_CAPACITY_KW + "," + UPDATED_RATED_AC_CAPACITY_KW,
            "ratedAcCapacityKw.in=" + UPDATED_RATED_AC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByRatedAcCapacityKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where ratedAcCapacityKw is not null
        defaultSolarPowerStationFiltering("ratedAcCapacityKw.specified=true", "ratedAcCapacityKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByRatedAcCapacityKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where ratedAcCapacityKw is greater than or equal to
        defaultSolarPowerStationFiltering(
            "ratedAcCapacityKw.greaterThanOrEqual=" + DEFAULT_RATED_AC_CAPACITY_KW,
            "ratedAcCapacityKw.greaterThanOrEqual=" + UPDATED_RATED_AC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByRatedAcCapacityKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where ratedAcCapacityKw is less than or equal to
        defaultSolarPowerStationFiltering(
            "ratedAcCapacityKw.lessThanOrEqual=" + DEFAULT_RATED_AC_CAPACITY_KW,
            "ratedAcCapacityKw.lessThanOrEqual=" + SMALLER_RATED_AC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByRatedAcCapacityKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where ratedAcCapacityKw is less than
        defaultSolarPowerStationFiltering(
            "ratedAcCapacityKw.lessThan=" + UPDATED_RATED_AC_CAPACITY_KW,
            "ratedAcCapacityKw.lessThan=" + DEFAULT_RATED_AC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByRatedAcCapacityKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where ratedAcCapacityKw is greater than
        defaultSolarPowerStationFiltering(
            "ratedAcCapacityKw.greaterThan=" + SMALLER_RATED_AC_CAPACITY_KW,
            "ratedAcCapacityKw.greaterThan=" + DEFAULT_RATED_AC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByInstalledDcCapacityKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where installedDcCapacityKw equals to
        defaultSolarPowerStationFiltering(
            "installedDcCapacityKw.equals=" + DEFAULT_INSTALLED_DC_CAPACITY_KW,
            "installedDcCapacityKw.equals=" + UPDATED_INSTALLED_DC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByInstalledDcCapacityKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where installedDcCapacityKw in
        defaultSolarPowerStationFiltering(
            "installedDcCapacityKw.in=" + DEFAULT_INSTALLED_DC_CAPACITY_KW + "," + UPDATED_INSTALLED_DC_CAPACITY_KW,
            "installedDcCapacityKw.in=" + UPDATED_INSTALLED_DC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByInstalledDcCapacityKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where installedDcCapacityKw is not null
        defaultSolarPowerStationFiltering("installedDcCapacityKw.specified=true", "installedDcCapacityKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByInstalledDcCapacityKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where installedDcCapacityKw is greater than or equal to
        defaultSolarPowerStationFiltering(
            "installedDcCapacityKw.greaterThanOrEqual=" + DEFAULT_INSTALLED_DC_CAPACITY_KW,
            "installedDcCapacityKw.greaterThanOrEqual=" + UPDATED_INSTALLED_DC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByInstalledDcCapacityKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where installedDcCapacityKw is less than or equal to
        defaultSolarPowerStationFiltering(
            "installedDcCapacityKw.lessThanOrEqual=" + DEFAULT_INSTALLED_DC_CAPACITY_KW,
            "installedDcCapacityKw.lessThanOrEqual=" + SMALLER_INSTALLED_DC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByInstalledDcCapacityKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where installedDcCapacityKw is less than
        defaultSolarPowerStationFiltering(
            "installedDcCapacityKw.lessThan=" + UPDATED_INSTALLED_DC_CAPACITY_KW,
            "installedDcCapacityKw.lessThan=" + DEFAULT_INSTALLED_DC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByInstalledDcCapacityKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where installedDcCapacityKw is greater than
        defaultSolarPowerStationFiltering(
            "installedDcCapacityKw.greaterThan=" + SMALLER_INSTALLED_DC_CAPACITY_KW,
            "installedDcCapacityKw.greaterThan=" + DEFAULT_INSTALLED_DC_CAPACITY_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCommissionedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where commissionedAt equals to
        defaultSolarPowerStationFiltering(
            "commissionedAt.equals=" + DEFAULT_COMMISSIONED_AT,
            "commissionedAt.equals=" + UPDATED_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCommissionedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where commissionedAt in
        defaultSolarPowerStationFiltering(
            "commissionedAt.in=" + DEFAULT_COMMISSIONED_AT + "," + UPDATED_COMMISSIONED_AT,
            "commissionedAt.in=" + UPDATED_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCommissionedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where commissionedAt is not null
        defaultSolarPowerStationFiltering("commissionedAt.specified=true", "commissionedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCommissionedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where commissionedAt is greater than or equal to
        defaultSolarPowerStationFiltering(
            "commissionedAt.greaterThanOrEqual=" + DEFAULT_COMMISSIONED_AT,
            "commissionedAt.greaterThanOrEqual=" + UPDATED_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCommissionedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where commissionedAt is less than or equal to
        defaultSolarPowerStationFiltering(
            "commissionedAt.lessThanOrEqual=" + DEFAULT_COMMISSIONED_AT,
            "commissionedAt.lessThanOrEqual=" + SMALLER_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCommissionedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where commissionedAt is less than
        defaultSolarPowerStationFiltering(
            "commissionedAt.lessThan=" + UPDATED_COMMISSIONED_AT,
            "commissionedAt.lessThan=" + DEFAULT_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCommissionedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where commissionedAt is greater than
        defaultSolarPowerStationFiltering(
            "commissionedAt.greaterThan=" + SMALLER_COMMISSIONED_AT,
            "commissionedAt.greaterThan=" + DEFAULT_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByTimezoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where timezone equals to
        defaultSolarPowerStationFiltering("timezone.equals=" + DEFAULT_TIMEZONE, "timezone.equals=" + UPDATED_TIMEZONE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByTimezoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where timezone in
        defaultSolarPowerStationFiltering("timezone.in=" + DEFAULT_TIMEZONE + "," + UPDATED_TIMEZONE, "timezone.in=" + UPDATED_TIMEZONE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByTimezoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where timezone is not null
        defaultSolarPowerStationFiltering("timezone.specified=true", "timezone.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByTimezoneContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where timezone contains
        defaultSolarPowerStationFiltering("timezone.contains=" + DEFAULT_TIMEZONE, "timezone.contains=" + UPDATED_TIMEZONE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByTimezoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where timezone does not contain
        defaultSolarPowerStationFiltering("timezone.doesNotContain=" + UPDATED_TIMEZONE, "timezone.doesNotContain=" + DEFAULT_TIMEZONE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where status equals to
        defaultSolarPowerStationFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where status in
        defaultSolarPowerStationFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where status is not null
        defaultSolarPowerStationFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where createdBy equals to
        defaultSolarPowerStationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where createdBy in
        defaultSolarPowerStationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where createdBy is not null
        defaultSolarPowerStationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where createdBy contains
        defaultSolarPowerStationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where createdBy does not contain
        defaultSolarPowerStationFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where createdDate equals to
        defaultSolarPowerStationFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where createdDate in
        defaultSolarPowerStationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where createdDate is not null
        defaultSolarPowerStationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where lastModifiedBy equals to
        defaultSolarPowerStationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where lastModifiedBy in
        defaultSolarPowerStationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where lastModifiedBy is not null
        defaultSolarPowerStationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where lastModifiedBy contains
        defaultSolarPowerStationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where lastModifiedBy does not contain
        defaultSolarPowerStationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where lastModifiedDate equals to
        defaultSolarPowerStationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where lastModifiedDate in
        defaultSolarPowerStationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarPowerStationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        // Get all the solarPowerStationList where lastModifiedDate is not null
        defaultSolarPowerStationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultSolarPowerStationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultSolarPowerStationShouldBeFound(shouldBeFound);
        defaultSolarPowerStationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSolarPowerStationShouldBeFound(String filter) throws Exception {
        restSolarPowerStationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarPowerStation.getId().intValue())))
            .andExpect(jsonPath("$.[*].stationCode").value(hasItem(DEFAULT_STATION_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].latitude").value(hasItem(sameNumber(DEFAULT_LATITUDE))))
            .andExpect(jsonPath("$.[*].longitude").value(hasItem(sameNumber(DEFAULT_LONGITUDE))))
            .andExpect(jsonPath("$.[*].ratedAcCapacityKw").value(hasItem(sameNumber(DEFAULT_RATED_AC_CAPACITY_KW))))
            .andExpect(jsonPath("$.[*].installedDcCapacityKw").value(hasItem(sameNumber(DEFAULT_INSTALLED_DC_CAPACITY_KW))))
            .andExpect(jsonPath("$.[*].commissionedAt").value(hasItem(DEFAULT_COMMISSIONED_AT.toString())))
            .andExpect(jsonPath("$.[*].timezone").value(hasItem(DEFAULT_TIMEZONE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restSolarPowerStationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSolarPowerStationShouldNotBeFound(String filter) throws Exception {
        restSolarPowerStationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSolarPowerStationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSolarPowerStation() throws Exception {
        // Get the solarPowerStation
        restSolarPowerStationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarPowerStation() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarPowerStation
        SolarPowerStation updatedSolarPowerStation = solarPowerStationRepository.findById(solarPowerStation.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSolarPowerStation are not directly saved in db
        em.detach(updatedSolarPowerStation);
        updatedSolarPowerStation
            .stationCode(UPDATED_STATION_CODE)
            .name(UPDATED_NAME)
            .location(UPDATED_LOCATION)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE)
            .ratedAcCapacityKw(UPDATED_RATED_AC_CAPACITY_KW)
            .installedDcCapacityKw(UPDATED_INSTALLED_DC_CAPACITY_KW)
            .commissionedAt(UPDATED_COMMISSIONED_AT)
            .timezone(UPDATED_TIMEZONE)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(updatedSolarPowerStation);

        restSolarPowerStationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarPowerStationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarPowerStationDTO))
            )
            .andExpect(status().isOk());

        // Validate the SolarPowerStation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarPowerStationToMatchAllProperties(updatedSolarPowerStation);
    }

    @Test
    @Transactional
    void putNonExistingSolarPowerStation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPowerStation.setId(longCount.incrementAndGet());

        // Create the SolarPowerStation
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarPowerStationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarPowerStationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarPowerStationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarPowerStation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarPowerStation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPowerStation.setId(longCount.incrementAndGet());

        // Create the SolarPowerStation
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarPowerStationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarPowerStationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarPowerStation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarPowerStation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPowerStation.setId(longCount.incrementAndGet());

        // Create the SolarPowerStation
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarPowerStationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPowerStationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarPowerStation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarPowerStationWithPatch() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarPowerStation using partial update
        SolarPowerStation partialUpdatedSolarPowerStation = new SolarPowerStation();
        partialUpdatedSolarPowerStation.setId(solarPowerStation.getId());

        partialUpdatedSolarPowerStation
            .longitude(UPDATED_LONGITUDE)
            .ratedAcCapacityKw(UPDATED_RATED_AC_CAPACITY_KW)
            .installedDcCapacityKw(UPDATED_INSTALLED_DC_CAPACITY_KW)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarPowerStationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarPowerStation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarPowerStation))
            )
            .andExpect(status().isOk());

        // Validate the SolarPowerStation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarPowerStationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarPowerStation, solarPowerStation),
            getPersistedSolarPowerStation(solarPowerStation)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarPowerStationWithPatch() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarPowerStation using partial update
        SolarPowerStation partialUpdatedSolarPowerStation = new SolarPowerStation();
        partialUpdatedSolarPowerStation.setId(solarPowerStation.getId());

        partialUpdatedSolarPowerStation
            .stationCode(UPDATED_STATION_CODE)
            .name(UPDATED_NAME)
            .location(UPDATED_LOCATION)
            .latitude(UPDATED_LATITUDE)
            .longitude(UPDATED_LONGITUDE)
            .ratedAcCapacityKw(UPDATED_RATED_AC_CAPACITY_KW)
            .installedDcCapacityKw(UPDATED_INSTALLED_DC_CAPACITY_KW)
            .commissionedAt(UPDATED_COMMISSIONED_AT)
            .timezone(UPDATED_TIMEZONE)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarPowerStationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarPowerStation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarPowerStation))
            )
            .andExpect(status().isOk());

        // Validate the SolarPowerStation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarPowerStationUpdatableFieldsEquals(
            partialUpdatedSolarPowerStation,
            getPersistedSolarPowerStation(partialUpdatedSolarPowerStation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSolarPowerStation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPowerStation.setId(longCount.incrementAndGet());

        // Create the SolarPowerStation
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarPowerStationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarPowerStationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarPowerStationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarPowerStation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarPowerStation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPowerStation.setId(longCount.incrementAndGet());

        // Create the SolarPowerStation
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarPowerStationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarPowerStationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarPowerStation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarPowerStation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPowerStation.setId(longCount.incrementAndGet());

        // Create the SolarPowerStation
        SolarPowerStationDTO solarPowerStationDTO = solarPowerStationMapper.toDto(solarPowerStation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarPowerStationMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(solarPowerStationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarPowerStation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarPowerStation() throws Exception {
        // Initialize the database
        insertedSolarPowerStation = solarPowerStationRepository.saveAndFlush(solarPowerStation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarPowerStation
        restSolarPowerStationMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarPowerStation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarPowerStationRepository.count();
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

    protected SolarPowerStation getPersistedSolarPowerStation(SolarPowerStation solarPowerStation) {
        return solarPowerStationRepository.findById(solarPowerStation.getId()).orElseThrow();
    }

    protected void assertPersistedSolarPowerStationToMatchAllProperties(SolarPowerStation expectedSolarPowerStation) {
        assertSolarPowerStationAllPropertiesEquals(expectedSolarPowerStation, getPersistedSolarPowerStation(expectedSolarPowerStation));
    }

    protected void assertPersistedSolarPowerStationToMatchUpdatableProperties(SolarPowerStation expectedSolarPowerStation) {
        assertSolarPowerStationAllUpdatablePropertiesEquals(
            expectedSolarPowerStation,
            getPersistedSolarPowerStation(expectedSolarPowerStation)
        );
    }
}
