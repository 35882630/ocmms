package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.RfidReaderTerminalAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.RfidReaderTerminal;
import com.ocmms.cmms.domain.Warehouse;
import com.ocmms.cmms.domain.enumeration.RfidProtocol;
import com.ocmms.cmms.domain.enumeration.RfidTerminalType;
import com.ocmms.cmms.repository.RfidReaderTerminalRepository;
import com.ocmms.cmms.service.RfidReaderTerminalService;
import com.ocmms.cmms.service.dto.RfidReaderTerminalDTO;
import com.ocmms.cmms.service.mapper.RfidReaderTerminalMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link RfidReaderTerminalResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RfidReaderTerminalResourceIT {

    private static final String DEFAULT_TERMINAL_CODE = "AAAAAAAAAA";
    private static final String UPDATED_TERMINAL_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_MANUFACTURER = "AAAAAAAAAA";
    private static final String UPDATED_MANUFACTURER = "BBBBBBBBBB";

    private static final String DEFAULT_MODEL = "AAAAAAAAAA";
    private static final String UPDATED_MODEL = "BBBBBBBBBB";

    private static final String DEFAULT_SERIAL_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_SERIAL_NUMBER = "BBBBBBBBBB";

    private static final RfidTerminalType DEFAULT_TERMINAL_TYPE = RfidTerminalType.FIXED;
    private static final RfidTerminalType UPDATED_TERMINAL_TYPE = RfidTerminalType.HANDHELD;

    private static final RfidProtocol DEFAULT_PROTOCOL = RfidProtocol.HTTP;
    private static final RfidProtocol UPDATED_PROTOCOL = RfidProtocol.MQTT;

    private static final String DEFAULT_ENDPOINT_URL = "AAAAAAAAAA";
    private static final String UPDATED_ENDPOINT_URL = "BBBBBBBBBB";

    private static final String DEFAULT_CREDENTIAL_REFERENCE = "AAAAAAAAAA";
    private static final String UPDATED_CREDENTIAL_REFERENCE = "BBBBBBBBBB";

    private static final String DEFAULT_DECODER_KEY = "AAAAAAAAAA";
    private static final String UPDATED_DECODER_KEY = "BBBBBBBBBB";

    private static final String DEFAULT_CONFIGURATION = "AAAAAAAAAA";
    private static final String UPDATED_CONFIGURATION = "BBBBBBBBBB";

    private static final Integer DEFAULT_ANTENNA_COUNT = 1;
    private static final Integer UPDATED_ANTENNA_COUNT = 2;
    private static final Integer SMALLER_ANTENNA_COUNT = 1 - 1;

    private static final String DEFAULT_FIRMWARE_VERSION = "AAAAAAAAAA";
    private static final String UPDATED_FIRMWARE_VERSION = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ENABLED = false;
    private static final Boolean UPDATED_ENABLED = true;

    private static final ZonedDateTime DEFAULT_LAST_HEARTBEAT_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_LAST_HEARTBEAT_AT = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_LAST_HEARTBEAT_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/rfid-reader-terminals";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RfidReaderTerminalRepository rfidReaderTerminalRepository;

    @Mock
    private RfidReaderTerminalRepository rfidReaderTerminalRepositoryMock;

    @Autowired
    private RfidReaderTerminalMapper rfidReaderTerminalMapper;

    @Mock
    private RfidReaderTerminalService rfidReaderTerminalServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRfidReaderTerminalMockMvc;

    private RfidReaderTerminal rfidReaderTerminal;

    private RfidReaderTerminal insertedRfidReaderTerminal;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RfidReaderTerminal createEntity() {
        return new RfidReaderTerminal()
            .terminalCode(DEFAULT_TERMINAL_CODE)
            .name(DEFAULT_NAME)
            .manufacturer(DEFAULT_MANUFACTURER)
            .model(DEFAULT_MODEL)
            .serialNumber(DEFAULT_SERIAL_NUMBER)
            .terminalType(DEFAULT_TERMINAL_TYPE)
            .protocol(DEFAULT_PROTOCOL)
            .endpointUrl(DEFAULT_ENDPOINT_URL)
            .credentialReference(DEFAULT_CREDENTIAL_REFERENCE)
            .decoderKey(DEFAULT_DECODER_KEY)
            .configuration(DEFAULT_CONFIGURATION)
            .antennaCount(DEFAULT_ANTENNA_COUNT)
            .firmwareVersion(DEFAULT_FIRMWARE_VERSION)
            .enabled(DEFAULT_ENABLED)
            .lastHeartbeatAt(DEFAULT_LAST_HEARTBEAT_AT)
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
    public static RfidReaderTerminal createUpdatedEntity() {
        return new RfidReaderTerminal()
            .terminalCode(UPDATED_TERMINAL_CODE)
            .name(UPDATED_NAME)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .terminalType(UPDATED_TERMINAL_TYPE)
            .protocol(UPDATED_PROTOCOL)
            .endpointUrl(UPDATED_ENDPOINT_URL)
            .credentialReference(UPDATED_CREDENTIAL_REFERENCE)
            .decoderKey(UPDATED_DECODER_KEY)
            .configuration(UPDATED_CONFIGURATION)
            .antennaCount(UPDATED_ANTENNA_COUNT)
            .firmwareVersion(UPDATED_FIRMWARE_VERSION)
            .enabled(UPDATED_ENABLED)
            .lastHeartbeatAt(UPDATED_LAST_HEARTBEAT_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        rfidReaderTerminal = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedRfidReaderTerminal != null) {
            rfidReaderTerminalRepository.delete(insertedRfidReaderTerminal);
            insertedRfidReaderTerminal = null;
        }
    }

    @Test
    @Transactional
    void createRfidReaderTerminal() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RfidReaderTerminal
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);
        var returnedRfidReaderTerminalDTO = om.readValue(
            restRfidReaderTerminalMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RfidReaderTerminalDTO.class
        );

        // Validate the RfidReaderTerminal in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRfidReaderTerminal = rfidReaderTerminalMapper.toEntity(returnedRfidReaderTerminalDTO);
        assertRfidReaderTerminalUpdatableFieldsEquals(
            returnedRfidReaderTerminal,
            getPersistedRfidReaderTerminal(returnedRfidReaderTerminal)
        );

        insertedRfidReaderTerminal = returnedRfidReaderTerminal;
    }

    @Test
    @Transactional
    void createRfidReaderTerminalWithExistingId() throws Exception {
        // Create the RfidReaderTerminal with an existing ID
        rfidReaderTerminal.setId(1L);
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRfidReaderTerminalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RfidReaderTerminal in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTerminalCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReaderTerminal.setTerminalCode(null);

        // Create the RfidReaderTerminal, which fails.
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        restRfidReaderTerminalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReaderTerminal.setName(null);

        // Create the RfidReaderTerminal, which fails.
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        restRfidReaderTerminalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTerminalTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReaderTerminal.setTerminalType(null);

        // Create the RfidReaderTerminal, which fails.
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        restRfidReaderTerminalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkProtocolIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReaderTerminal.setProtocol(null);

        // Create the RfidReaderTerminal, which fails.
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        restRfidReaderTerminalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEnabledIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReaderTerminal.setEnabled(null);

        // Create the RfidReaderTerminal, which fails.
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        restRfidReaderTerminalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminals() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList
        restRfidReaderTerminalMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rfidReaderTerminal.getId().intValue())))
            .andExpect(jsonPath("$.[*].terminalCode").value(hasItem(DEFAULT_TERMINAL_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].manufacturer").value(hasItem(DEFAULT_MANUFACTURER)))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].terminalType").value(hasItem(DEFAULT_TERMINAL_TYPE.toString())))
            .andExpect(jsonPath("$.[*].protocol").value(hasItem(DEFAULT_PROTOCOL.toString())))
            .andExpect(jsonPath("$.[*].endpointUrl").value(hasItem(DEFAULT_ENDPOINT_URL)))
            .andExpect(jsonPath("$.[*].credentialReference").value(hasItem(DEFAULT_CREDENTIAL_REFERENCE)))
            .andExpect(jsonPath("$.[*].decoderKey").value(hasItem(DEFAULT_DECODER_KEY)))
            .andExpect(jsonPath("$.[*].configuration").value(hasItem(DEFAULT_CONFIGURATION)))
            .andExpect(jsonPath("$.[*].antennaCount").value(hasItem(DEFAULT_ANTENNA_COUNT)))
            .andExpect(jsonPath("$.[*].firmwareVersion").value(hasItem(DEFAULT_FIRMWARE_VERSION)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].lastHeartbeatAt").value(hasItem(sameInstant(DEFAULT_LAST_HEARTBEAT_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRfidReaderTerminalsWithEagerRelationshipsIsEnabled() throws Exception {
        when(rfidReaderTerminalServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRfidReaderTerminalMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(rfidReaderTerminalServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRfidReaderTerminalsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(rfidReaderTerminalServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRfidReaderTerminalMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(rfidReaderTerminalRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRfidReaderTerminal() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get the rfidReaderTerminal
        restRfidReaderTerminalMockMvc
            .perform(get(ENTITY_API_URL_ID, rfidReaderTerminal.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(rfidReaderTerminal.getId().intValue()))
            .andExpect(jsonPath("$.terminalCode").value(DEFAULT_TERMINAL_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.manufacturer").value(DEFAULT_MANUFACTURER))
            .andExpect(jsonPath("$.model").value(DEFAULT_MODEL))
            .andExpect(jsonPath("$.serialNumber").value(DEFAULT_SERIAL_NUMBER))
            .andExpect(jsonPath("$.terminalType").value(DEFAULT_TERMINAL_TYPE.toString()))
            .andExpect(jsonPath("$.protocol").value(DEFAULT_PROTOCOL.toString()))
            .andExpect(jsonPath("$.endpointUrl").value(DEFAULT_ENDPOINT_URL))
            .andExpect(jsonPath("$.credentialReference").value(DEFAULT_CREDENTIAL_REFERENCE))
            .andExpect(jsonPath("$.decoderKey").value(DEFAULT_DECODER_KEY))
            .andExpect(jsonPath("$.configuration").value(DEFAULT_CONFIGURATION))
            .andExpect(jsonPath("$.antennaCount").value(DEFAULT_ANTENNA_COUNT))
            .andExpect(jsonPath("$.firmwareVersion").value(DEFAULT_FIRMWARE_VERSION))
            .andExpect(jsonPath("$.enabled").value(DEFAULT_ENABLED))
            .andExpect(jsonPath("$.lastHeartbeatAt").value(sameInstant(DEFAULT_LAST_HEARTBEAT_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getRfidReaderTerminalsByIdFiltering() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        Long id = rfidReaderTerminal.getId();

        defaultRfidReaderTerminalFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultRfidReaderTerminalFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultRfidReaderTerminalFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByTerminalCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where terminalCode equals to
        defaultRfidReaderTerminalFiltering("terminalCode.equals=" + DEFAULT_TERMINAL_CODE, "terminalCode.equals=" + UPDATED_TERMINAL_CODE);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByTerminalCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where terminalCode in
        defaultRfidReaderTerminalFiltering(
            "terminalCode.in=" + DEFAULT_TERMINAL_CODE + "," + UPDATED_TERMINAL_CODE,
            "terminalCode.in=" + UPDATED_TERMINAL_CODE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByTerminalCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where terminalCode is not null
        defaultRfidReaderTerminalFiltering("terminalCode.specified=true", "terminalCode.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByTerminalCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where terminalCode contains
        defaultRfidReaderTerminalFiltering(
            "terminalCode.contains=" + DEFAULT_TERMINAL_CODE,
            "terminalCode.contains=" + UPDATED_TERMINAL_CODE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByTerminalCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where terminalCode does not contain
        defaultRfidReaderTerminalFiltering(
            "terminalCode.doesNotContain=" + UPDATED_TERMINAL_CODE,
            "terminalCode.doesNotContain=" + DEFAULT_TERMINAL_CODE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where name equals to
        defaultRfidReaderTerminalFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where name in
        defaultRfidReaderTerminalFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where name is not null
        defaultRfidReaderTerminalFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where name contains
        defaultRfidReaderTerminalFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where name does not contain
        defaultRfidReaderTerminalFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByManufacturerIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where manufacturer equals to
        defaultRfidReaderTerminalFiltering("manufacturer.equals=" + DEFAULT_MANUFACTURER, "manufacturer.equals=" + UPDATED_MANUFACTURER);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByManufacturerIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where manufacturer in
        defaultRfidReaderTerminalFiltering(
            "manufacturer.in=" + DEFAULT_MANUFACTURER + "," + UPDATED_MANUFACTURER,
            "manufacturer.in=" + UPDATED_MANUFACTURER
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByManufacturerIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where manufacturer is not null
        defaultRfidReaderTerminalFiltering("manufacturer.specified=true", "manufacturer.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByManufacturerContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where manufacturer contains
        defaultRfidReaderTerminalFiltering(
            "manufacturer.contains=" + DEFAULT_MANUFACTURER,
            "manufacturer.contains=" + UPDATED_MANUFACTURER
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByManufacturerNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where manufacturer does not contain
        defaultRfidReaderTerminalFiltering(
            "manufacturer.doesNotContain=" + UPDATED_MANUFACTURER,
            "manufacturer.doesNotContain=" + DEFAULT_MANUFACTURER
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByModelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where model equals to
        defaultRfidReaderTerminalFiltering("model.equals=" + DEFAULT_MODEL, "model.equals=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByModelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where model in
        defaultRfidReaderTerminalFiltering("model.in=" + DEFAULT_MODEL + "," + UPDATED_MODEL, "model.in=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByModelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where model is not null
        defaultRfidReaderTerminalFiltering("model.specified=true", "model.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByModelContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where model contains
        defaultRfidReaderTerminalFiltering("model.contains=" + DEFAULT_MODEL, "model.contains=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByModelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where model does not contain
        defaultRfidReaderTerminalFiltering("model.doesNotContain=" + UPDATED_MODEL, "model.doesNotContain=" + DEFAULT_MODEL);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsBySerialNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where serialNumber equals to
        defaultRfidReaderTerminalFiltering("serialNumber.equals=" + DEFAULT_SERIAL_NUMBER, "serialNumber.equals=" + UPDATED_SERIAL_NUMBER);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsBySerialNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where serialNumber in
        defaultRfidReaderTerminalFiltering(
            "serialNumber.in=" + DEFAULT_SERIAL_NUMBER + "," + UPDATED_SERIAL_NUMBER,
            "serialNumber.in=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsBySerialNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where serialNumber is not null
        defaultRfidReaderTerminalFiltering("serialNumber.specified=true", "serialNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsBySerialNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where serialNumber contains
        defaultRfidReaderTerminalFiltering(
            "serialNumber.contains=" + DEFAULT_SERIAL_NUMBER,
            "serialNumber.contains=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsBySerialNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where serialNumber does not contain
        defaultRfidReaderTerminalFiltering(
            "serialNumber.doesNotContain=" + UPDATED_SERIAL_NUMBER,
            "serialNumber.doesNotContain=" + DEFAULT_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByTerminalTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where terminalType equals to
        defaultRfidReaderTerminalFiltering("terminalType.equals=" + DEFAULT_TERMINAL_TYPE, "terminalType.equals=" + UPDATED_TERMINAL_TYPE);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByTerminalTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where terminalType in
        defaultRfidReaderTerminalFiltering(
            "terminalType.in=" + DEFAULT_TERMINAL_TYPE + "," + UPDATED_TERMINAL_TYPE,
            "terminalType.in=" + UPDATED_TERMINAL_TYPE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByTerminalTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where terminalType is not null
        defaultRfidReaderTerminalFiltering("terminalType.specified=true", "terminalType.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByProtocolIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where protocol equals to
        defaultRfidReaderTerminalFiltering("protocol.equals=" + DEFAULT_PROTOCOL, "protocol.equals=" + UPDATED_PROTOCOL);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByProtocolIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where protocol in
        defaultRfidReaderTerminalFiltering("protocol.in=" + DEFAULT_PROTOCOL + "," + UPDATED_PROTOCOL, "protocol.in=" + UPDATED_PROTOCOL);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByProtocolIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where protocol is not null
        defaultRfidReaderTerminalFiltering("protocol.specified=true", "protocol.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByEndpointUrlIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where endpointUrl equals to
        defaultRfidReaderTerminalFiltering("endpointUrl.equals=" + DEFAULT_ENDPOINT_URL, "endpointUrl.equals=" + UPDATED_ENDPOINT_URL);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByEndpointUrlIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where endpointUrl in
        defaultRfidReaderTerminalFiltering(
            "endpointUrl.in=" + DEFAULT_ENDPOINT_URL + "," + UPDATED_ENDPOINT_URL,
            "endpointUrl.in=" + UPDATED_ENDPOINT_URL
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByEndpointUrlIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where endpointUrl is not null
        defaultRfidReaderTerminalFiltering("endpointUrl.specified=true", "endpointUrl.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByEndpointUrlContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where endpointUrl contains
        defaultRfidReaderTerminalFiltering("endpointUrl.contains=" + DEFAULT_ENDPOINT_URL, "endpointUrl.contains=" + UPDATED_ENDPOINT_URL);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByEndpointUrlNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where endpointUrl does not contain
        defaultRfidReaderTerminalFiltering(
            "endpointUrl.doesNotContain=" + UPDATED_ENDPOINT_URL,
            "endpointUrl.doesNotContain=" + DEFAULT_ENDPOINT_URL
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCredentialReferenceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where credentialReference equals to
        defaultRfidReaderTerminalFiltering(
            "credentialReference.equals=" + DEFAULT_CREDENTIAL_REFERENCE,
            "credentialReference.equals=" + UPDATED_CREDENTIAL_REFERENCE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCredentialReferenceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where credentialReference in
        defaultRfidReaderTerminalFiltering(
            "credentialReference.in=" + DEFAULT_CREDENTIAL_REFERENCE + "," + UPDATED_CREDENTIAL_REFERENCE,
            "credentialReference.in=" + UPDATED_CREDENTIAL_REFERENCE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCredentialReferenceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where credentialReference is not null
        defaultRfidReaderTerminalFiltering("credentialReference.specified=true", "credentialReference.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCredentialReferenceContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where credentialReference contains
        defaultRfidReaderTerminalFiltering(
            "credentialReference.contains=" + DEFAULT_CREDENTIAL_REFERENCE,
            "credentialReference.contains=" + UPDATED_CREDENTIAL_REFERENCE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCredentialReferenceNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where credentialReference does not contain
        defaultRfidReaderTerminalFiltering(
            "credentialReference.doesNotContain=" + UPDATED_CREDENTIAL_REFERENCE,
            "credentialReference.doesNotContain=" + DEFAULT_CREDENTIAL_REFERENCE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByDecoderKeyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where decoderKey equals to
        defaultRfidReaderTerminalFiltering("decoderKey.equals=" + DEFAULT_DECODER_KEY, "decoderKey.equals=" + UPDATED_DECODER_KEY);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByDecoderKeyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where decoderKey in
        defaultRfidReaderTerminalFiltering(
            "decoderKey.in=" + DEFAULT_DECODER_KEY + "," + UPDATED_DECODER_KEY,
            "decoderKey.in=" + UPDATED_DECODER_KEY
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByDecoderKeyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where decoderKey is not null
        defaultRfidReaderTerminalFiltering("decoderKey.specified=true", "decoderKey.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByDecoderKeyContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where decoderKey contains
        defaultRfidReaderTerminalFiltering("decoderKey.contains=" + DEFAULT_DECODER_KEY, "decoderKey.contains=" + UPDATED_DECODER_KEY);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByDecoderKeyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where decoderKey does not contain
        defaultRfidReaderTerminalFiltering(
            "decoderKey.doesNotContain=" + UPDATED_DECODER_KEY,
            "decoderKey.doesNotContain=" + DEFAULT_DECODER_KEY
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByConfigurationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where configuration equals to
        defaultRfidReaderTerminalFiltering(
            "configuration.equals=" + DEFAULT_CONFIGURATION,
            "configuration.equals=" + UPDATED_CONFIGURATION
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByConfigurationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where configuration in
        defaultRfidReaderTerminalFiltering(
            "configuration.in=" + DEFAULT_CONFIGURATION + "," + UPDATED_CONFIGURATION,
            "configuration.in=" + UPDATED_CONFIGURATION
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByConfigurationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where configuration is not null
        defaultRfidReaderTerminalFiltering("configuration.specified=true", "configuration.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByConfigurationContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where configuration contains
        defaultRfidReaderTerminalFiltering(
            "configuration.contains=" + DEFAULT_CONFIGURATION,
            "configuration.contains=" + UPDATED_CONFIGURATION
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByConfigurationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where configuration does not contain
        defaultRfidReaderTerminalFiltering(
            "configuration.doesNotContain=" + UPDATED_CONFIGURATION,
            "configuration.doesNotContain=" + DEFAULT_CONFIGURATION
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByAntennaCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where antennaCount equals to
        defaultRfidReaderTerminalFiltering("antennaCount.equals=" + DEFAULT_ANTENNA_COUNT, "antennaCount.equals=" + UPDATED_ANTENNA_COUNT);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByAntennaCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where antennaCount in
        defaultRfidReaderTerminalFiltering(
            "antennaCount.in=" + DEFAULT_ANTENNA_COUNT + "," + UPDATED_ANTENNA_COUNT,
            "antennaCount.in=" + UPDATED_ANTENNA_COUNT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByAntennaCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where antennaCount is not null
        defaultRfidReaderTerminalFiltering("antennaCount.specified=true", "antennaCount.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByAntennaCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where antennaCount is greater than or equal to
        defaultRfidReaderTerminalFiltering(
            "antennaCount.greaterThanOrEqual=" + DEFAULT_ANTENNA_COUNT,
            "antennaCount.greaterThanOrEqual=" + UPDATED_ANTENNA_COUNT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByAntennaCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where antennaCount is less than or equal to
        defaultRfidReaderTerminalFiltering(
            "antennaCount.lessThanOrEqual=" + DEFAULT_ANTENNA_COUNT,
            "antennaCount.lessThanOrEqual=" + SMALLER_ANTENNA_COUNT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByAntennaCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where antennaCount is less than
        defaultRfidReaderTerminalFiltering(
            "antennaCount.lessThan=" + UPDATED_ANTENNA_COUNT,
            "antennaCount.lessThan=" + DEFAULT_ANTENNA_COUNT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByAntennaCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where antennaCount is greater than
        defaultRfidReaderTerminalFiltering(
            "antennaCount.greaterThan=" + SMALLER_ANTENNA_COUNT,
            "antennaCount.greaterThan=" + DEFAULT_ANTENNA_COUNT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByFirmwareVersionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where firmwareVersion equals to
        defaultRfidReaderTerminalFiltering(
            "firmwareVersion.equals=" + DEFAULT_FIRMWARE_VERSION,
            "firmwareVersion.equals=" + UPDATED_FIRMWARE_VERSION
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByFirmwareVersionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where firmwareVersion in
        defaultRfidReaderTerminalFiltering(
            "firmwareVersion.in=" + DEFAULT_FIRMWARE_VERSION + "," + UPDATED_FIRMWARE_VERSION,
            "firmwareVersion.in=" + UPDATED_FIRMWARE_VERSION
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByFirmwareVersionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where firmwareVersion is not null
        defaultRfidReaderTerminalFiltering("firmwareVersion.specified=true", "firmwareVersion.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByFirmwareVersionContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where firmwareVersion contains
        defaultRfidReaderTerminalFiltering(
            "firmwareVersion.contains=" + DEFAULT_FIRMWARE_VERSION,
            "firmwareVersion.contains=" + UPDATED_FIRMWARE_VERSION
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByFirmwareVersionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where firmwareVersion does not contain
        defaultRfidReaderTerminalFiltering(
            "firmwareVersion.doesNotContain=" + UPDATED_FIRMWARE_VERSION,
            "firmwareVersion.doesNotContain=" + DEFAULT_FIRMWARE_VERSION
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByEnabledIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where enabled equals to
        defaultRfidReaderTerminalFiltering("enabled.equals=" + DEFAULT_ENABLED, "enabled.equals=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByEnabledIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where enabled in
        defaultRfidReaderTerminalFiltering("enabled.in=" + DEFAULT_ENABLED + "," + UPDATED_ENABLED, "enabled.in=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByEnabledIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where enabled is not null
        defaultRfidReaderTerminalFiltering("enabled.specified=true", "enabled.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastHeartbeatAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastHeartbeatAt equals to
        defaultRfidReaderTerminalFiltering(
            "lastHeartbeatAt.equals=" + DEFAULT_LAST_HEARTBEAT_AT,
            "lastHeartbeatAt.equals=" + UPDATED_LAST_HEARTBEAT_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastHeartbeatAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastHeartbeatAt in
        defaultRfidReaderTerminalFiltering(
            "lastHeartbeatAt.in=" + DEFAULT_LAST_HEARTBEAT_AT + "," + UPDATED_LAST_HEARTBEAT_AT,
            "lastHeartbeatAt.in=" + UPDATED_LAST_HEARTBEAT_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastHeartbeatAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastHeartbeatAt is not null
        defaultRfidReaderTerminalFiltering("lastHeartbeatAt.specified=true", "lastHeartbeatAt.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastHeartbeatAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastHeartbeatAt is greater than or equal to
        defaultRfidReaderTerminalFiltering(
            "lastHeartbeatAt.greaterThanOrEqual=" + DEFAULT_LAST_HEARTBEAT_AT,
            "lastHeartbeatAt.greaterThanOrEqual=" + UPDATED_LAST_HEARTBEAT_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastHeartbeatAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastHeartbeatAt is less than or equal to
        defaultRfidReaderTerminalFiltering(
            "lastHeartbeatAt.lessThanOrEqual=" + DEFAULT_LAST_HEARTBEAT_AT,
            "lastHeartbeatAt.lessThanOrEqual=" + SMALLER_LAST_HEARTBEAT_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastHeartbeatAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastHeartbeatAt is less than
        defaultRfidReaderTerminalFiltering(
            "lastHeartbeatAt.lessThan=" + UPDATED_LAST_HEARTBEAT_AT,
            "lastHeartbeatAt.lessThan=" + DEFAULT_LAST_HEARTBEAT_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastHeartbeatAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastHeartbeatAt is greater than
        defaultRfidReaderTerminalFiltering(
            "lastHeartbeatAt.greaterThan=" + SMALLER_LAST_HEARTBEAT_AT,
            "lastHeartbeatAt.greaterThan=" + DEFAULT_LAST_HEARTBEAT_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where createdBy equals to
        defaultRfidReaderTerminalFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where createdBy in
        defaultRfidReaderTerminalFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where createdBy is not null
        defaultRfidReaderTerminalFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where createdBy contains
        defaultRfidReaderTerminalFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where createdBy does not contain
        defaultRfidReaderTerminalFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where createdDate equals to
        defaultRfidReaderTerminalFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where createdDate in
        defaultRfidReaderTerminalFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where createdDate is not null
        defaultRfidReaderTerminalFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastModifiedBy equals to
        defaultRfidReaderTerminalFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastModifiedBy in
        defaultRfidReaderTerminalFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastModifiedBy is not null
        defaultRfidReaderTerminalFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastModifiedBy contains
        defaultRfidReaderTerminalFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastModifiedBy does not contain
        defaultRfidReaderTerminalFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastModifiedDate equals to
        defaultRfidReaderTerminalFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastModifiedDate in
        defaultRfidReaderTerminalFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        // Get all the rfidReaderTerminalList where lastModifiedDate is not null
        defaultRfidReaderTerminalFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByWarehouseIsEqualToSomething() throws Exception {
        Warehouse warehouse;
        if (TestUtil.findAll(em, Warehouse.class).isEmpty()) {
            rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);
            warehouse = WarehouseResourceIT.createEntity();
        } else {
            warehouse = TestUtil.findAll(em, Warehouse.class).getFirst();
        }
        em.persist(warehouse);
        em.flush();
        rfidReaderTerminal.setWarehouse(warehouse);
        rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);
        Long warehouseId = warehouse.getId();
        // Get all the rfidReaderTerminalList where warehouse equals to warehouseId
        defaultRfidReaderTerminalShouldBeFound("warehouseId.equals=" + warehouseId);

        // Get all the rfidReaderTerminalList where warehouse equals to (warehouseId + 1)
        defaultRfidReaderTerminalShouldNotBeFound("warehouseId.equals=" + (warehouseId + 1));
    }

    @Test
    @Transactional
    void getAllRfidReaderTerminalsByFunctionalLocationIsEqualToSomething() throws Exception {
        FunctionalLocation functionalLocation;
        if (TestUtil.findAll(em, FunctionalLocation.class).isEmpty()) {
            rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);
            functionalLocation = FunctionalLocationResourceIT.createEntity();
        } else {
            functionalLocation = TestUtil.findAll(em, FunctionalLocation.class).getFirst();
        }
        em.persist(functionalLocation);
        em.flush();
        rfidReaderTerminal.setFunctionalLocation(functionalLocation);
        rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);
        Long functionalLocationId = functionalLocation.getId();
        // Get all the rfidReaderTerminalList where functionalLocation equals to functionalLocationId
        defaultRfidReaderTerminalShouldBeFound("functionalLocationId.equals=" + functionalLocationId);

        // Get all the rfidReaderTerminalList where functionalLocation equals to (functionalLocationId + 1)
        defaultRfidReaderTerminalShouldNotBeFound("functionalLocationId.equals=" + (functionalLocationId + 1));
    }

    private void defaultRfidReaderTerminalFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultRfidReaderTerminalShouldBeFound(shouldBeFound);
        defaultRfidReaderTerminalShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRfidReaderTerminalShouldBeFound(String filter) throws Exception {
        restRfidReaderTerminalMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rfidReaderTerminal.getId().intValue())))
            .andExpect(jsonPath("$.[*].terminalCode").value(hasItem(DEFAULT_TERMINAL_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].manufacturer").value(hasItem(DEFAULT_MANUFACTURER)))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].terminalType").value(hasItem(DEFAULT_TERMINAL_TYPE.toString())))
            .andExpect(jsonPath("$.[*].protocol").value(hasItem(DEFAULT_PROTOCOL.toString())))
            .andExpect(jsonPath("$.[*].endpointUrl").value(hasItem(DEFAULT_ENDPOINT_URL)))
            .andExpect(jsonPath("$.[*].credentialReference").value(hasItem(DEFAULT_CREDENTIAL_REFERENCE)))
            .andExpect(jsonPath("$.[*].decoderKey").value(hasItem(DEFAULT_DECODER_KEY)))
            .andExpect(jsonPath("$.[*].configuration").value(hasItem(DEFAULT_CONFIGURATION)))
            .andExpect(jsonPath("$.[*].antennaCount").value(hasItem(DEFAULT_ANTENNA_COUNT)))
            .andExpect(jsonPath("$.[*].firmwareVersion").value(hasItem(DEFAULT_FIRMWARE_VERSION)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].lastHeartbeatAt").value(hasItem(sameInstant(DEFAULT_LAST_HEARTBEAT_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restRfidReaderTerminalMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRfidReaderTerminalShouldNotBeFound(String filter) throws Exception {
        restRfidReaderTerminalMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRfidReaderTerminalMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRfidReaderTerminal() throws Exception {
        // Get the rfidReaderTerminal
        restRfidReaderTerminalMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRfidReaderTerminal() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidReaderTerminal
        RfidReaderTerminal updatedRfidReaderTerminal = rfidReaderTerminalRepository.findById(rfidReaderTerminal.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRfidReaderTerminal are not directly saved in db
        em.detach(updatedRfidReaderTerminal);
        updatedRfidReaderTerminal
            .terminalCode(UPDATED_TERMINAL_CODE)
            .name(UPDATED_NAME)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .terminalType(UPDATED_TERMINAL_TYPE)
            .protocol(UPDATED_PROTOCOL)
            .endpointUrl(UPDATED_ENDPOINT_URL)
            .credentialReference(UPDATED_CREDENTIAL_REFERENCE)
            .decoderKey(UPDATED_DECODER_KEY)
            .configuration(UPDATED_CONFIGURATION)
            .antennaCount(UPDATED_ANTENNA_COUNT)
            .firmwareVersion(UPDATED_FIRMWARE_VERSION)
            .enabled(UPDATED_ENABLED)
            .lastHeartbeatAt(UPDATED_LAST_HEARTBEAT_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(updatedRfidReaderTerminal);

        restRfidReaderTerminalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rfidReaderTerminalDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rfidReaderTerminalDTO))
            )
            .andExpect(status().isOk());

        // Validate the RfidReaderTerminal in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRfidReaderTerminalToMatchAllProperties(updatedRfidReaderTerminal);
    }

    @Test
    @Transactional
    void putNonExistingRfidReaderTerminal() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReaderTerminal.setId(longCount.incrementAndGet());

        // Create the RfidReaderTerminal
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRfidReaderTerminalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rfidReaderTerminalDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rfidReaderTerminalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidReaderTerminal in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRfidReaderTerminal() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReaderTerminal.setId(longCount.incrementAndGet());

        // Create the RfidReaderTerminal
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidReaderTerminalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rfidReaderTerminalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidReaderTerminal in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRfidReaderTerminal() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReaderTerminal.setId(longCount.incrementAndGet());

        // Create the RfidReaderTerminal
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidReaderTerminalMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RfidReaderTerminal in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRfidReaderTerminalWithPatch() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidReaderTerminal using partial update
        RfidReaderTerminal partialUpdatedRfidReaderTerminal = new RfidReaderTerminal();
        partialUpdatedRfidReaderTerminal.setId(rfidReaderTerminal.getId());

        partialUpdatedRfidReaderTerminal
            .name(UPDATED_NAME)
            .manufacturer(UPDATED_MANUFACTURER)
            .protocol(UPDATED_PROTOCOL)
            .endpointUrl(UPDATED_ENDPOINT_URL)
            .configuration(UPDATED_CONFIGURATION)
            .antennaCount(UPDATED_ANTENNA_COUNT)
            .enabled(UPDATED_ENABLED)
            .createdBy(UPDATED_CREATED_BY);

        restRfidReaderTerminalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRfidReaderTerminal.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRfidReaderTerminal))
            )
            .andExpect(status().isOk());

        // Validate the RfidReaderTerminal in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRfidReaderTerminalUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRfidReaderTerminal, rfidReaderTerminal),
            getPersistedRfidReaderTerminal(rfidReaderTerminal)
        );
    }

    @Test
    @Transactional
    void fullUpdateRfidReaderTerminalWithPatch() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidReaderTerminal using partial update
        RfidReaderTerminal partialUpdatedRfidReaderTerminal = new RfidReaderTerminal();
        partialUpdatedRfidReaderTerminal.setId(rfidReaderTerminal.getId());

        partialUpdatedRfidReaderTerminal
            .terminalCode(UPDATED_TERMINAL_CODE)
            .name(UPDATED_NAME)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .terminalType(UPDATED_TERMINAL_TYPE)
            .protocol(UPDATED_PROTOCOL)
            .endpointUrl(UPDATED_ENDPOINT_URL)
            .credentialReference(UPDATED_CREDENTIAL_REFERENCE)
            .decoderKey(UPDATED_DECODER_KEY)
            .configuration(UPDATED_CONFIGURATION)
            .antennaCount(UPDATED_ANTENNA_COUNT)
            .firmwareVersion(UPDATED_FIRMWARE_VERSION)
            .enabled(UPDATED_ENABLED)
            .lastHeartbeatAt(UPDATED_LAST_HEARTBEAT_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restRfidReaderTerminalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRfidReaderTerminal.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRfidReaderTerminal))
            )
            .andExpect(status().isOk());

        // Validate the RfidReaderTerminal in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRfidReaderTerminalUpdatableFieldsEquals(
            partialUpdatedRfidReaderTerminal,
            getPersistedRfidReaderTerminal(partialUpdatedRfidReaderTerminal)
        );
    }

    @Test
    @Transactional
    void patchNonExistingRfidReaderTerminal() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReaderTerminal.setId(longCount.incrementAndGet());

        // Create the RfidReaderTerminal
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRfidReaderTerminalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, rfidReaderTerminalDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rfidReaderTerminalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidReaderTerminal in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRfidReaderTerminal() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReaderTerminal.setId(longCount.incrementAndGet());

        // Create the RfidReaderTerminal
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidReaderTerminalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rfidReaderTerminalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidReaderTerminal in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRfidReaderTerminal() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReaderTerminal.setId(longCount.incrementAndGet());

        // Create the RfidReaderTerminal
        RfidReaderTerminalDTO rfidReaderTerminalDTO = rfidReaderTerminalMapper.toDto(rfidReaderTerminal);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidReaderTerminalMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(rfidReaderTerminalDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RfidReaderTerminal in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRfidReaderTerminal() throws Exception {
        // Initialize the database
        insertedRfidReaderTerminal = rfidReaderTerminalRepository.saveAndFlush(rfidReaderTerminal);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the rfidReaderTerminal
        restRfidReaderTerminalMockMvc
            .perform(delete(ENTITY_API_URL_ID, rfidReaderTerminal.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return rfidReaderTerminalRepository.count();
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

    protected RfidReaderTerminal getPersistedRfidReaderTerminal(RfidReaderTerminal rfidReaderTerminal) {
        return rfidReaderTerminalRepository.findById(rfidReaderTerminal.getId()).orElseThrow();
    }

    protected void assertPersistedRfidReaderTerminalToMatchAllProperties(RfidReaderTerminal expectedRfidReaderTerminal) {
        assertRfidReaderTerminalAllPropertiesEquals(expectedRfidReaderTerminal, getPersistedRfidReaderTerminal(expectedRfidReaderTerminal));
    }

    protected void assertPersistedRfidReaderTerminalToMatchUpdatableProperties(RfidReaderTerminal expectedRfidReaderTerminal) {
        assertRfidReaderTerminalAllUpdatablePropertiesEquals(
            expectedRfidReaderTerminal,
            getPersistedRfidReaderTerminal(expectedRfidReaderTerminal)
        );
    }
}
