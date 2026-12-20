package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SolarInverterAsserts.*;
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
import com.ocmms.cmms.domain.SolarPowerStation;
import com.ocmms.cmms.domain.enumeration.SolarInverterStatus;
import com.ocmms.cmms.repository.SolarInverterRepository;
import com.ocmms.cmms.service.SolarInverterService;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
import com.ocmms.cmms.service.mapper.SolarInverterMapper;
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
 * Integration tests for the {@link SolarInverterResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class SolarInverterResourceIT {

    private static final String DEFAULT_INVERTER_CODE = "AAAAAAAAAA";
    private static final String UPDATED_INVERTER_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_SERIAL_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_SERIAL_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_MANUFACTURER = "AAAAAAAAAA";
    private static final String UPDATED_MANUFACTURER = "BBBBBBBBBB";

    private static final String DEFAULT_MODEL = "AAAAAAAAAA";
    private static final String UPDATED_MODEL = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_RATED_AC_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_RATED_AC_POWER_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_RATED_AC_POWER_KW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_MAX_DC_INPUT_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_MAX_DC_INPUT_POWER_KW = new BigDecimal(2);
    private static final BigDecimal SMALLER_MAX_DC_INPUT_POWER_KW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_RATED_EFFICIENCY_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_RATED_EFFICIENCY_PCT = new BigDecimal(2);
    private static final BigDecimal SMALLER_RATED_EFFICIENCY_PCT = new BigDecimal(1 - 1);

    private static final Integer DEFAULT_MPPT_COUNT = 1;
    private static final Integer UPDATED_MPPT_COUNT = 2;
    private static final Integer SMALLER_MPPT_COUNT = 1 - 1;

    private static final LocalDate DEFAULT_COMMISSIONED_AT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_COMMISSIONED_AT = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_COMMISSIONED_AT = LocalDate.ofEpochDay(-1L);

    private static final SolarInverterStatus DEFAULT_STATUS = SolarInverterStatus.ONLINE;
    private static final SolarInverterStatus UPDATED_STATUS = SolarInverterStatus.OFFLINE;

    private static final ZonedDateTime DEFAULT_LAST_COMMUNICATION_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_LAST_COMMUNICATION_AT = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_LAST_COMMUNICATION_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/solar-inverters";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarInverterRepository solarInverterRepository;

    @Mock
    private SolarInverterRepository solarInverterRepositoryMock;

    @Autowired
    private SolarInverterMapper solarInverterMapper;

    @Mock
    private SolarInverterService solarInverterServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarInverterMockMvc;

    private SolarInverter solarInverter;

    private SolarInverter insertedSolarInverter;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarInverter createEntity(EntityManager em) {
        SolarInverter solarInverter = new SolarInverter()
            .inverterCode(DEFAULT_INVERTER_CODE)
            .serialNumber(DEFAULT_SERIAL_NUMBER)
            .manufacturer(DEFAULT_MANUFACTURER)
            .model(DEFAULT_MODEL)
            .ratedAcPowerKw(DEFAULT_RATED_AC_POWER_KW)
            .maxDcInputPowerKw(DEFAULT_MAX_DC_INPUT_POWER_KW)
            .ratedEfficiencyPct(DEFAULT_RATED_EFFICIENCY_PCT)
            .mpptCount(DEFAULT_MPPT_COUNT)
            .commissionedAt(DEFAULT_COMMISSIONED_AT)
            .status(DEFAULT_STATUS)
            .lastCommunicationAt(DEFAULT_LAST_COMMUNICATION_AT)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        SolarPowerStation solarPowerStation;
        if (TestUtil.findAll(em, SolarPowerStation.class).isEmpty()) {
            solarPowerStation = SolarPowerStationResourceIT.createEntity();
            em.persist(solarPowerStation);
            em.flush();
        } else {
            solarPowerStation = TestUtil.findAll(em, SolarPowerStation.class).getFirst();
        }
        solarInverter.setStation(solarPowerStation);
        return solarInverter;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarInverter createUpdatedEntity(EntityManager em) {
        SolarInverter updatedSolarInverter = new SolarInverter()
            .inverterCode(UPDATED_INVERTER_CODE)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .ratedAcPowerKw(UPDATED_RATED_AC_POWER_KW)
            .maxDcInputPowerKw(UPDATED_MAX_DC_INPUT_POWER_KW)
            .ratedEfficiencyPct(UPDATED_RATED_EFFICIENCY_PCT)
            .mpptCount(UPDATED_MPPT_COUNT)
            .commissionedAt(UPDATED_COMMISSIONED_AT)
            .status(UPDATED_STATUS)
            .lastCommunicationAt(UPDATED_LAST_COMMUNICATION_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        SolarPowerStation solarPowerStation;
        if (TestUtil.findAll(em, SolarPowerStation.class).isEmpty()) {
            solarPowerStation = SolarPowerStationResourceIT.createUpdatedEntity();
            em.persist(solarPowerStation);
            em.flush();
        } else {
            solarPowerStation = TestUtil.findAll(em, SolarPowerStation.class).getFirst();
        }
        updatedSolarInverter.setStation(solarPowerStation);
        return updatedSolarInverter;
    }

    @BeforeEach
    void initTest() {
        solarInverter = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarInverter != null) {
            solarInverterRepository.delete(insertedSolarInverter);
            insertedSolarInverter = null;
        }
    }

    @Test
    @Transactional
    void createSolarInverter() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarInverter
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);
        var returnedSolarInverterDTO = om.readValue(
            restSolarInverterMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarInverterDTO.class
        );

        // Validate the SolarInverter in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSolarInverter = solarInverterMapper.toEntity(returnedSolarInverterDTO);
        assertSolarInverterUpdatableFieldsEquals(returnedSolarInverter, getPersistedSolarInverter(returnedSolarInverter));

        insertedSolarInverter = returnedSolarInverter;
    }

    @Test
    @Transactional
    void createSolarInverterWithExistingId() throws Exception {
        // Create the SolarInverter with an existing ID
        solarInverter.setId(1L);
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarInverterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SolarInverter in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkInverterCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarInverter.setInverterCode(null);

        // Create the SolarInverter, which fails.
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        restSolarInverterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRatedAcPowerKwIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarInverter.setRatedAcPowerKw(null);

        // Create the SolarInverter, which fails.
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        restSolarInverterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarInverter.setStatus(null);

        // Create the SolarInverter, which fails.
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        restSolarInverterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSolarInverters() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList
        restSolarInverterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarInverter.getId().intValue())))
            .andExpect(jsonPath("$.[*].inverterCode").value(hasItem(DEFAULT_INVERTER_CODE)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].manufacturer").value(hasItem(DEFAULT_MANUFACTURER)))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL)))
            .andExpect(jsonPath("$.[*].ratedAcPowerKw").value(hasItem(sameNumber(DEFAULT_RATED_AC_POWER_KW))))
            .andExpect(jsonPath("$.[*].maxDcInputPowerKw").value(hasItem(sameNumber(DEFAULT_MAX_DC_INPUT_POWER_KW))))
            .andExpect(jsonPath("$.[*].ratedEfficiencyPct").value(hasItem(sameNumber(DEFAULT_RATED_EFFICIENCY_PCT))))
            .andExpect(jsonPath("$.[*].mpptCount").value(hasItem(DEFAULT_MPPT_COUNT)))
            .andExpect(jsonPath("$.[*].commissionedAt").value(hasItem(DEFAULT_COMMISSIONED_AT.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].lastCommunicationAt").value(hasItem(sameInstant(DEFAULT_LAST_COMMUNICATION_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarInvertersWithEagerRelationshipsIsEnabled() throws Exception {
        when(solarInverterServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarInverterMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(solarInverterServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarInvertersWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(solarInverterServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarInverterMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(solarInverterRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getSolarInverter() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get the solarInverter
        restSolarInverterMockMvc
            .perform(get(ENTITY_API_URL_ID, solarInverter.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarInverter.getId().intValue()))
            .andExpect(jsonPath("$.inverterCode").value(DEFAULT_INVERTER_CODE))
            .andExpect(jsonPath("$.serialNumber").value(DEFAULT_SERIAL_NUMBER))
            .andExpect(jsonPath("$.manufacturer").value(DEFAULT_MANUFACTURER))
            .andExpect(jsonPath("$.model").value(DEFAULT_MODEL))
            .andExpect(jsonPath("$.ratedAcPowerKw").value(sameNumber(DEFAULT_RATED_AC_POWER_KW)))
            .andExpect(jsonPath("$.maxDcInputPowerKw").value(sameNumber(DEFAULT_MAX_DC_INPUT_POWER_KW)))
            .andExpect(jsonPath("$.ratedEfficiencyPct").value(sameNumber(DEFAULT_RATED_EFFICIENCY_PCT)))
            .andExpect(jsonPath("$.mpptCount").value(DEFAULT_MPPT_COUNT))
            .andExpect(jsonPath("$.commissionedAt").value(DEFAULT_COMMISSIONED_AT.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.lastCommunicationAt").value(sameInstant(DEFAULT_LAST_COMMUNICATION_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getSolarInvertersByIdFiltering() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        Long id = solarInverter.getId();

        defaultSolarInverterFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultSolarInverterFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultSolarInverterFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByInverterCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where inverterCode equals to
        defaultSolarInverterFiltering("inverterCode.equals=" + DEFAULT_INVERTER_CODE, "inverterCode.equals=" + UPDATED_INVERTER_CODE);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByInverterCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where inverterCode in
        defaultSolarInverterFiltering(
            "inverterCode.in=" + DEFAULT_INVERTER_CODE + "," + UPDATED_INVERTER_CODE,
            "inverterCode.in=" + UPDATED_INVERTER_CODE
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByInverterCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where inverterCode is not null
        defaultSolarInverterFiltering("inverterCode.specified=true", "inverterCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByInverterCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where inverterCode contains
        defaultSolarInverterFiltering("inverterCode.contains=" + DEFAULT_INVERTER_CODE, "inverterCode.contains=" + UPDATED_INVERTER_CODE);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByInverterCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where inverterCode does not contain
        defaultSolarInverterFiltering(
            "inverterCode.doesNotContain=" + UPDATED_INVERTER_CODE,
            "inverterCode.doesNotContain=" + DEFAULT_INVERTER_CODE
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersBySerialNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where serialNumber equals to
        defaultSolarInverterFiltering("serialNumber.equals=" + DEFAULT_SERIAL_NUMBER, "serialNumber.equals=" + UPDATED_SERIAL_NUMBER);
    }

    @Test
    @Transactional
    void getAllSolarInvertersBySerialNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where serialNumber in
        defaultSolarInverterFiltering(
            "serialNumber.in=" + DEFAULT_SERIAL_NUMBER + "," + UPDATED_SERIAL_NUMBER,
            "serialNumber.in=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersBySerialNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where serialNumber is not null
        defaultSolarInverterFiltering("serialNumber.specified=true", "serialNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersBySerialNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where serialNumber contains
        defaultSolarInverterFiltering("serialNumber.contains=" + DEFAULT_SERIAL_NUMBER, "serialNumber.contains=" + UPDATED_SERIAL_NUMBER);
    }

    @Test
    @Transactional
    void getAllSolarInvertersBySerialNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where serialNumber does not contain
        defaultSolarInverterFiltering(
            "serialNumber.doesNotContain=" + UPDATED_SERIAL_NUMBER,
            "serialNumber.doesNotContain=" + DEFAULT_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByManufacturerIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where manufacturer equals to
        defaultSolarInverterFiltering("manufacturer.equals=" + DEFAULT_MANUFACTURER, "manufacturer.equals=" + UPDATED_MANUFACTURER);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByManufacturerIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where manufacturer in
        defaultSolarInverterFiltering(
            "manufacturer.in=" + DEFAULT_MANUFACTURER + "," + UPDATED_MANUFACTURER,
            "manufacturer.in=" + UPDATED_MANUFACTURER
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByManufacturerIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where manufacturer is not null
        defaultSolarInverterFiltering("manufacturer.specified=true", "manufacturer.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByManufacturerContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where manufacturer contains
        defaultSolarInverterFiltering("manufacturer.contains=" + DEFAULT_MANUFACTURER, "manufacturer.contains=" + UPDATED_MANUFACTURER);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByManufacturerNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where manufacturer does not contain
        defaultSolarInverterFiltering(
            "manufacturer.doesNotContain=" + UPDATED_MANUFACTURER,
            "manufacturer.doesNotContain=" + DEFAULT_MANUFACTURER
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByModelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where model equals to
        defaultSolarInverterFiltering("model.equals=" + DEFAULT_MODEL, "model.equals=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByModelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where model in
        defaultSolarInverterFiltering("model.in=" + DEFAULT_MODEL + "," + UPDATED_MODEL, "model.in=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByModelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where model is not null
        defaultSolarInverterFiltering("model.specified=true", "model.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByModelContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where model contains
        defaultSolarInverterFiltering("model.contains=" + DEFAULT_MODEL, "model.contains=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByModelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where model does not contain
        defaultSolarInverterFiltering("model.doesNotContain=" + UPDATED_MODEL, "model.doesNotContain=" + DEFAULT_MODEL);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedAcPowerKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedAcPowerKw equals to
        defaultSolarInverterFiltering(
            "ratedAcPowerKw.equals=" + DEFAULT_RATED_AC_POWER_KW,
            "ratedAcPowerKw.equals=" + UPDATED_RATED_AC_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedAcPowerKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedAcPowerKw in
        defaultSolarInverterFiltering(
            "ratedAcPowerKw.in=" + DEFAULT_RATED_AC_POWER_KW + "," + UPDATED_RATED_AC_POWER_KW,
            "ratedAcPowerKw.in=" + UPDATED_RATED_AC_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedAcPowerKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedAcPowerKw is not null
        defaultSolarInverterFiltering("ratedAcPowerKw.specified=true", "ratedAcPowerKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedAcPowerKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedAcPowerKw is greater than or equal to
        defaultSolarInverterFiltering(
            "ratedAcPowerKw.greaterThanOrEqual=" + DEFAULT_RATED_AC_POWER_KW,
            "ratedAcPowerKw.greaterThanOrEqual=" + UPDATED_RATED_AC_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedAcPowerKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedAcPowerKw is less than or equal to
        defaultSolarInverterFiltering(
            "ratedAcPowerKw.lessThanOrEqual=" + DEFAULT_RATED_AC_POWER_KW,
            "ratedAcPowerKw.lessThanOrEqual=" + SMALLER_RATED_AC_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedAcPowerKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedAcPowerKw is less than
        defaultSolarInverterFiltering(
            "ratedAcPowerKw.lessThan=" + UPDATED_RATED_AC_POWER_KW,
            "ratedAcPowerKw.lessThan=" + DEFAULT_RATED_AC_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedAcPowerKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedAcPowerKw is greater than
        defaultSolarInverterFiltering(
            "ratedAcPowerKw.greaterThan=" + SMALLER_RATED_AC_POWER_KW,
            "ratedAcPowerKw.greaterThan=" + DEFAULT_RATED_AC_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMaxDcInputPowerKwIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where maxDcInputPowerKw equals to
        defaultSolarInverterFiltering(
            "maxDcInputPowerKw.equals=" + DEFAULT_MAX_DC_INPUT_POWER_KW,
            "maxDcInputPowerKw.equals=" + UPDATED_MAX_DC_INPUT_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMaxDcInputPowerKwIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where maxDcInputPowerKw in
        defaultSolarInverterFiltering(
            "maxDcInputPowerKw.in=" + DEFAULT_MAX_DC_INPUT_POWER_KW + "," + UPDATED_MAX_DC_INPUT_POWER_KW,
            "maxDcInputPowerKw.in=" + UPDATED_MAX_DC_INPUT_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMaxDcInputPowerKwIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where maxDcInputPowerKw is not null
        defaultSolarInverterFiltering("maxDcInputPowerKw.specified=true", "maxDcInputPowerKw.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMaxDcInputPowerKwIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where maxDcInputPowerKw is greater than or equal to
        defaultSolarInverterFiltering(
            "maxDcInputPowerKw.greaterThanOrEqual=" + DEFAULT_MAX_DC_INPUT_POWER_KW,
            "maxDcInputPowerKw.greaterThanOrEqual=" + UPDATED_MAX_DC_INPUT_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMaxDcInputPowerKwIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where maxDcInputPowerKw is less than or equal to
        defaultSolarInverterFiltering(
            "maxDcInputPowerKw.lessThanOrEqual=" + DEFAULT_MAX_DC_INPUT_POWER_KW,
            "maxDcInputPowerKw.lessThanOrEqual=" + SMALLER_MAX_DC_INPUT_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMaxDcInputPowerKwIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where maxDcInputPowerKw is less than
        defaultSolarInverterFiltering(
            "maxDcInputPowerKw.lessThan=" + UPDATED_MAX_DC_INPUT_POWER_KW,
            "maxDcInputPowerKw.lessThan=" + DEFAULT_MAX_DC_INPUT_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMaxDcInputPowerKwIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where maxDcInputPowerKw is greater than
        defaultSolarInverterFiltering(
            "maxDcInputPowerKw.greaterThan=" + SMALLER_MAX_DC_INPUT_POWER_KW,
            "maxDcInputPowerKw.greaterThan=" + DEFAULT_MAX_DC_INPUT_POWER_KW
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedEfficiencyPctIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedEfficiencyPct equals to
        defaultSolarInverterFiltering(
            "ratedEfficiencyPct.equals=" + DEFAULT_RATED_EFFICIENCY_PCT,
            "ratedEfficiencyPct.equals=" + UPDATED_RATED_EFFICIENCY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedEfficiencyPctIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedEfficiencyPct in
        defaultSolarInverterFiltering(
            "ratedEfficiencyPct.in=" + DEFAULT_RATED_EFFICIENCY_PCT + "," + UPDATED_RATED_EFFICIENCY_PCT,
            "ratedEfficiencyPct.in=" + UPDATED_RATED_EFFICIENCY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedEfficiencyPctIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedEfficiencyPct is not null
        defaultSolarInverterFiltering("ratedEfficiencyPct.specified=true", "ratedEfficiencyPct.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedEfficiencyPctIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedEfficiencyPct is greater than or equal to
        defaultSolarInverterFiltering(
            "ratedEfficiencyPct.greaterThanOrEqual=" + DEFAULT_RATED_EFFICIENCY_PCT,
            "ratedEfficiencyPct.greaterThanOrEqual=" + UPDATED_RATED_EFFICIENCY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedEfficiencyPctIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedEfficiencyPct is less than or equal to
        defaultSolarInverterFiltering(
            "ratedEfficiencyPct.lessThanOrEqual=" + DEFAULT_RATED_EFFICIENCY_PCT,
            "ratedEfficiencyPct.lessThanOrEqual=" + SMALLER_RATED_EFFICIENCY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedEfficiencyPctIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedEfficiencyPct is less than
        defaultSolarInverterFiltering(
            "ratedEfficiencyPct.lessThan=" + UPDATED_RATED_EFFICIENCY_PCT,
            "ratedEfficiencyPct.lessThan=" + DEFAULT_RATED_EFFICIENCY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByRatedEfficiencyPctIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where ratedEfficiencyPct is greater than
        defaultSolarInverterFiltering(
            "ratedEfficiencyPct.greaterThan=" + SMALLER_RATED_EFFICIENCY_PCT,
            "ratedEfficiencyPct.greaterThan=" + DEFAULT_RATED_EFFICIENCY_PCT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMpptCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where mpptCount equals to
        defaultSolarInverterFiltering("mpptCount.equals=" + DEFAULT_MPPT_COUNT, "mpptCount.equals=" + UPDATED_MPPT_COUNT);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMpptCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where mpptCount in
        defaultSolarInverterFiltering(
            "mpptCount.in=" + DEFAULT_MPPT_COUNT + "," + UPDATED_MPPT_COUNT,
            "mpptCount.in=" + UPDATED_MPPT_COUNT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMpptCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where mpptCount is not null
        defaultSolarInverterFiltering("mpptCount.specified=true", "mpptCount.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMpptCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where mpptCount is greater than or equal to
        defaultSolarInverterFiltering(
            "mpptCount.greaterThanOrEqual=" + DEFAULT_MPPT_COUNT,
            "mpptCount.greaterThanOrEqual=" + UPDATED_MPPT_COUNT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMpptCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where mpptCount is less than or equal to
        defaultSolarInverterFiltering("mpptCount.lessThanOrEqual=" + DEFAULT_MPPT_COUNT, "mpptCount.lessThanOrEqual=" + SMALLER_MPPT_COUNT);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMpptCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where mpptCount is less than
        defaultSolarInverterFiltering("mpptCount.lessThan=" + UPDATED_MPPT_COUNT, "mpptCount.lessThan=" + DEFAULT_MPPT_COUNT);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByMpptCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where mpptCount is greater than
        defaultSolarInverterFiltering("mpptCount.greaterThan=" + SMALLER_MPPT_COUNT, "mpptCount.greaterThan=" + DEFAULT_MPPT_COUNT);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCommissionedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where commissionedAt equals to
        defaultSolarInverterFiltering(
            "commissionedAt.equals=" + DEFAULT_COMMISSIONED_AT,
            "commissionedAt.equals=" + UPDATED_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCommissionedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where commissionedAt in
        defaultSolarInverterFiltering(
            "commissionedAt.in=" + DEFAULT_COMMISSIONED_AT + "," + UPDATED_COMMISSIONED_AT,
            "commissionedAt.in=" + UPDATED_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCommissionedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where commissionedAt is not null
        defaultSolarInverterFiltering("commissionedAt.specified=true", "commissionedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCommissionedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where commissionedAt is greater than or equal to
        defaultSolarInverterFiltering(
            "commissionedAt.greaterThanOrEqual=" + DEFAULT_COMMISSIONED_AT,
            "commissionedAt.greaterThanOrEqual=" + UPDATED_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCommissionedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where commissionedAt is less than or equal to
        defaultSolarInverterFiltering(
            "commissionedAt.lessThanOrEqual=" + DEFAULT_COMMISSIONED_AT,
            "commissionedAt.lessThanOrEqual=" + SMALLER_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCommissionedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where commissionedAt is less than
        defaultSolarInverterFiltering(
            "commissionedAt.lessThan=" + UPDATED_COMMISSIONED_AT,
            "commissionedAt.lessThan=" + DEFAULT_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCommissionedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where commissionedAt is greater than
        defaultSolarInverterFiltering(
            "commissionedAt.greaterThan=" + SMALLER_COMMISSIONED_AT,
            "commissionedAt.greaterThan=" + DEFAULT_COMMISSIONED_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where status equals to
        defaultSolarInverterFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where status in
        defaultSolarInverterFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where status is not null
        defaultSolarInverterFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastCommunicationAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastCommunicationAt equals to
        defaultSolarInverterFiltering(
            "lastCommunicationAt.equals=" + DEFAULT_LAST_COMMUNICATION_AT,
            "lastCommunicationAt.equals=" + UPDATED_LAST_COMMUNICATION_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastCommunicationAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastCommunicationAt in
        defaultSolarInverterFiltering(
            "lastCommunicationAt.in=" + DEFAULT_LAST_COMMUNICATION_AT + "," + UPDATED_LAST_COMMUNICATION_AT,
            "lastCommunicationAt.in=" + UPDATED_LAST_COMMUNICATION_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastCommunicationAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastCommunicationAt is not null
        defaultSolarInverterFiltering("lastCommunicationAt.specified=true", "lastCommunicationAt.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastCommunicationAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastCommunicationAt is greater than or equal to
        defaultSolarInverterFiltering(
            "lastCommunicationAt.greaterThanOrEqual=" + DEFAULT_LAST_COMMUNICATION_AT,
            "lastCommunicationAt.greaterThanOrEqual=" + UPDATED_LAST_COMMUNICATION_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastCommunicationAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastCommunicationAt is less than or equal to
        defaultSolarInverterFiltering(
            "lastCommunicationAt.lessThanOrEqual=" + DEFAULT_LAST_COMMUNICATION_AT,
            "lastCommunicationAt.lessThanOrEqual=" + SMALLER_LAST_COMMUNICATION_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastCommunicationAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastCommunicationAt is less than
        defaultSolarInverterFiltering(
            "lastCommunicationAt.lessThan=" + UPDATED_LAST_COMMUNICATION_AT,
            "lastCommunicationAt.lessThan=" + DEFAULT_LAST_COMMUNICATION_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastCommunicationAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastCommunicationAt is greater than
        defaultSolarInverterFiltering(
            "lastCommunicationAt.greaterThan=" + SMALLER_LAST_COMMUNICATION_AT,
            "lastCommunicationAt.greaterThan=" + DEFAULT_LAST_COMMUNICATION_AT
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where createdBy equals to
        defaultSolarInverterFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where createdBy in
        defaultSolarInverterFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where createdBy is not null
        defaultSolarInverterFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where createdBy contains
        defaultSolarInverterFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where createdBy does not contain
        defaultSolarInverterFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where createdDate equals to
        defaultSolarInverterFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where createdDate in
        defaultSolarInverterFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where createdDate is not null
        defaultSolarInverterFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastModifiedBy equals to
        defaultSolarInverterFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastModifiedBy in
        defaultSolarInverterFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastModifiedBy is not null
        defaultSolarInverterFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastModifiedBy contains
        defaultSolarInverterFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastModifiedBy does not contain
        defaultSolarInverterFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastModifiedDate equals to
        defaultSolarInverterFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastModifiedDate in
        defaultSolarInverterFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSolarInvertersByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        // Get all the solarInverterList where lastModifiedDate is not null
        defaultSolarInverterFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSolarInvertersByStationIsEqualToSomething() throws Exception {
        SolarPowerStation station;
        if (TestUtil.findAll(em, SolarPowerStation.class).isEmpty()) {
            solarInverterRepository.saveAndFlush(solarInverter);
            station = SolarPowerStationResourceIT.createEntity();
        } else {
            station = TestUtil.findAll(em, SolarPowerStation.class).getFirst();
        }
        em.persist(station);
        em.flush();
        solarInverter.setStation(station);
        solarInverterRepository.saveAndFlush(solarInverter);
        Long stationId = station.getId();
        // Get all the solarInverterList where station equals to stationId
        defaultSolarInverterShouldBeFound("stationId.equals=" + stationId);

        // Get all the solarInverterList where station equals to (stationId + 1)
        defaultSolarInverterShouldNotBeFound("stationId.equals=" + (stationId + 1));
    }

    private void defaultSolarInverterFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultSolarInverterShouldBeFound(shouldBeFound);
        defaultSolarInverterShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSolarInverterShouldBeFound(String filter) throws Exception {
        restSolarInverterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarInverter.getId().intValue())))
            .andExpect(jsonPath("$.[*].inverterCode").value(hasItem(DEFAULT_INVERTER_CODE)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].manufacturer").value(hasItem(DEFAULT_MANUFACTURER)))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL)))
            .andExpect(jsonPath("$.[*].ratedAcPowerKw").value(hasItem(sameNumber(DEFAULT_RATED_AC_POWER_KW))))
            .andExpect(jsonPath("$.[*].maxDcInputPowerKw").value(hasItem(sameNumber(DEFAULT_MAX_DC_INPUT_POWER_KW))))
            .andExpect(jsonPath("$.[*].ratedEfficiencyPct").value(hasItem(sameNumber(DEFAULT_RATED_EFFICIENCY_PCT))))
            .andExpect(jsonPath("$.[*].mpptCount").value(hasItem(DEFAULT_MPPT_COUNT)))
            .andExpect(jsonPath("$.[*].commissionedAt").value(hasItem(DEFAULT_COMMISSIONED_AT.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].lastCommunicationAt").value(hasItem(sameInstant(DEFAULT_LAST_COMMUNICATION_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restSolarInverterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSolarInverterShouldNotBeFound(String filter) throws Exception {
        restSolarInverterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSolarInverterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSolarInverter() throws Exception {
        // Get the solarInverter
        restSolarInverterMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarInverter() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarInverter
        SolarInverter updatedSolarInverter = solarInverterRepository.findById(solarInverter.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSolarInverter are not directly saved in db
        em.detach(updatedSolarInverter);
        updatedSolarInverter
            .inverterCode(UPDATED_INVERTER_CODE)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .ratedAcPowerKw(UPDATED_RATED_AC_POWER_KW)
            .maxDcInputPowerKw(UPDATED_MAX_DC_INPUT_POWER_KW)
            .ratedEfficiencyPct(UPDATED_RATED_EFFICIENCY_PCT)
            .mpptCount(UPDATED_MPPT_COUNT)
            .commissionedAt(UPDATED_COMMISSIONED_AT)
            .status(UPDATED_STATUS)
            .lastCommunicationAt(UPDATED_LAST_COMMUNICATION_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(updatedSolarInverter);

        restSolarInverterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarInverterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarInverterDTO))
            )
            .andExpect(status().isOk());

        // Validate the SolarInverter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarInverterToMatchAllProperties(updatedSolarInverter);
    }

    @Test
    @Transactional
    void putNonExistingSolarInverter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverter.setId(longCount.incrementAndGet());

        // Create the SolarInverter
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarInverterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarInverterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarInverterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarInverter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverter.setId(longCount.incrementAndGet());

        // Create the SolarInverter
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarInverterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarInverterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarInverter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverter.setId(longCount.incrementAndGet());

        // Create the SolarInverter
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarInverterMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarInverterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarInverter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarInverterWithPatch() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarInverter using partial update
        SolarInverter partialUpdatedSolarInverter = new SolarInverter();
        partialUpdatedSolarInverter.setId(solarInverter.getId());

        partialUpdatedSolarInverter
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .ratedEfficiencyPct(UPDATED_RATED_EFFICIENCY_PCT)
            .mpptCount(UPDATED_MPPT_COUNT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarInverterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarInverter.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarInverter))
            )
            .andExpect(status().isOk());

        // Validate the SolarInverter in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarInverterUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarInverter, solarInverter),
            getPersistedSolarInverter(solarInverter)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarInverterWithPatch() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarInverter using partial update
        SolarInverter partialUpdatedSolarInverter = new SolarInverter();
        partialUpdatedSolarInverter.setId(solarInverter.getId());

        partialUpdatedSolarInverter
            .inverterCode(UPDATED_INVERTER_CODE)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .ratedAcPowerKw(UPDATED_RATED_AC_POWER_KW)
            .maxDcInputPowerKw(UPDATED_MAX_DC_INPUT_POWER_KW)
            .ratedEfficiencyPct(UPDATED_RATED_EFFICIENCY_PCT)
            .mpptCount(UPDATED_MPPT_COUNT)
            .commissionedAt(UPDATED_COMMISSIONED_AT)
            .status(UPDATED_STATUS)
            .lastCommunicationAt(UPDATED_LAST_COMMUNICATION_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarInverterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarInverter.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarInverter))
            )
            .andExpect(status().isOk());

        // Validate the SolarInverter in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarInverterUpdatableFieldsEquals(partialUpdatedSolarInverter, getPersistedSolarInverter(partialUpdatedSolarInverter));
    }

    @Test
    @Transactional
    void patchNonExistingSolarInverter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverter.setId(longCount.incrementAndGet());

        // Create the SolarInverter
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarInverterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarInverterDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarInverterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarInverter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverter.setId(longCount.incrementAndGet());

        // Create the SolarInverter
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarInverterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarInverterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarInverter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarInverter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarInverter.setId(longCount.incrementAndGet());

        // Create the SolarInverter
        SolarInverterDTO solarInverterDTO = solarInverterMapper.toDto(solarInverter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarInverterMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(solarInverterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarInverter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarInverter() throws Exception {
        // Initialize the database
        insertedSolarInverter = solarInverterRepository.saveAndFlush(solarInverter);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarInverter
        restSolarInverterMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarInverter.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarInverterRepository.count();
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

    protected SolarInverter getPersistedSolarInverter(SolarInverter solarInverter) {
        return solarInverterRepository.findById(solarInverter.getId()).orElseThrow();
    }

    protected void assertPersistedSolarInverterToMatchAllProperties(SolarInverter expectedSolarInverter) {
        assertSolarInverterAllPropertiesEquals(expectedSolarInverter, getPersistedSolarInverter(expectedSolarInverter));
    }

    protected void assertPersistedSolarInverterToMatchUpdatableProperties(SolarInverter expectedSolarInverter) {
        assertSolarInverterAllUpdatablePropertiesEquals(expectedSolarInverter, getPersistedSolarInverter(expectedSolarInverter));
    }
}
