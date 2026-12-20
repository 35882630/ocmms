package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.RfidReadRecordAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AccessControlDoor;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.RfidReadRecord;
import com.ocmms.cmms.domain.RfidReaderTerminal;
import com.ocmms.cmms.domain.RfidTag;
import com.ocmms.cmms.domain.Warehouse;
import com.ocmms.cmms.domain.enumeration.RfidEventType;
import com.ocmms.cmms.domain.enumeration.RfidProcessingStatus;
import com.ocmms.cmms.domain.enumeration.RfidTrackingStatus;
import com.ocmms.cmms.repository.RfidReadRecordRepository;
import com.ocmms.cmms.service.RfidReadRecordService;
import com.ocmms.cmms.service.dto.RfidReadRecordDTO;
import com.ocmms.cmms.service.mapper.RfidReadRecordMapper;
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
 * Integration tests for the {@link RfidReadRecordResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RfidReadRecordResourceIT {

    private static final String DEFAULT_SOURCE_EVENT_ID = "AAAAAAAAAA";
    private static final String UPDATED_SOURCE_EVENT_ID = "BBBBBBBBBB";

    private static final String DEFAULT_TAG_UID = "AAAAAAAAAA";
    private static final String UPDATED_TAG_UID = "BBBBBBBBBB";

    private static final RfidEventType DEFAULT_EVENT_TYPE = RfidEventType.INVENTORY;
    private static final RfidEventType UPDATED_EVENT_TYPE = RfidEventType.ENTER;

    private static final ZonedDateTime DEFAULT_READ_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_READ_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_READ_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_RECEIVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RECEIVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_RECEIVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Integer DEFAULT_ANTENNA_NUMBER = 1;
    private static final Integer UPDATED_ANTENNA_NUMBER = 2;
    private static final Integer SMALLER_ANTENNA_NUMBER = 1 - 1;

    private static final Integer DEFAULT_SIGNAL_STRENGTH = 1;
    private static final Integer UPDATED_SIGNAL_STRENGTH = 2;
    private static final Integer SMALLER_SIGNAL_STRENGTH = 1 - 1;

    private static final BigDecimal DEFAULT_FREQUENCY_MHZ = new BigDecimal(1);
    private static final BigDecimal UPDATED_FREQUENCY_MHZ = new BigDecimal(2);
    private static final BigDecimal SMALLER_FREQUENCY_MHZ = new BigDecimal(1 - 1);

    private static final String DEFAULT_RAW_PAYLOAD = "AAAAAAAAAA";
    private static final String UPDATED_RAW_PAYLOAD = "BBBBBBBBBB";

    private static final RfidProcessingStatus DEFAULT_PROCESSING_STATUS = RfidProcessingStatus.RECEIVED;
    private static final RfidProcessingStatus UPDATED_PROCESSING_STATUS = RfidProcessingStatus.PROCESSED;

    private static final String DEFAULT_PROCESSING_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_PROCESSING_MESSAGE = "BBBBBBBBBB";

    private static final RfidTrackingStatus DEFAULT_TRACKING_STATUS_SNAPSHOT = RfidTrackingStatus.UNKNOWN;
    private static final RfidTrackingStatus UPDATED_TRACKING_STATUS_SNAPSHOT = RfidTrackingStatus.IN_STOCK;

    private static final String DEFAULT_LOCATION_NAME_AT_READ = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION_NAME_AT_READ = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/rfid-read-records";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RfidReadRecordRepository rfidReadRecordRepository;

    @Mock
    private RfidReadRecordRepository rfidReadRecordRepositoryMock;

    @Autowired
    private RfidReadRecordMapper rfidReadRecordMapper;

    @Mock
    private RfidReadRecordService rfidReadRecordServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRfidReadRecordMockMvc;

    private RfidReadRecord rfidReadRecord;

    private RfidReadRecord insertedRfidReadRecord;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RfidReadRecord createEntity(EntityManager em) {
        RfidReadRecord rfidReadRecord = new RfidReadRecord()
            .sourceEventId(DEFAULT_SOURCE_EVENT_ID)
            .tagUid(DEFAULT_TAG_UID)
            .eventType(DEFAULT_EVENT_TYPE)
            .readAt(DEFAULT_READ_AT)
            .receivedAt(DEFAULT_RECEIVED_AT)
            .antennaNumber(DEFAULT_ANTENNA_NUMBER)
            .signalStrength(DEFAULT_SIGNAL_STRENGTH)
            .frequencyMhz(DEFAULT_FREQUENCY_MHZ)
            .rawPayload(DEFAULT_RAW_PAYLOAD)
            .processingStatus(DEFAULT_PROCESSING_STATUS)
            .processingMessage(DEFAULT_PROCESSING_MESSAGE)
            .trackingStatusSnapshot(DEFAULT_TRACKING_STATUS_SNAPSHOT)
            .locationNameAtRead(DEFAULT_LOCATION_NAME_AT_READ)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        RfidReaderTerminal rfidReaderTerminal;
        if (TestUtil.findAll(em, RfidReaderTerminal.class).isEmpty()) {
            rfidReaderTerminal = RfidReaderTerminalResourceIT.createEntity();
            em.persist(rfidReaderTerminal);
            em.flush();
        } else {
            rfidReaderTerminal = TestUtil.findAll(em, RfidReaderTerminal.class).getFirst();
        }
        rfidReadRecord.setTerminal(rfidReaderTerminal);
        return rfidReadRecord;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RfidReadRecord createUpdatedEntity(EntityManager em) {
        RfidReadRecord updatedRfidReadRecord = new RfidReadRecord()
            .sourceEventId(UPDATED_SOURCE_EVENT_ID)
            .tagUid(UPDATED_TAG_UID)
            .eventType(UPDATED_EVENT_TYPE)
            .readAt(UPDATED_READ_AT)
            .receivedAt(UPDATED_RECEIVED_AT)
            .antennaNumber(UPDATED_ANTENNA_NUMBER)
            .signalStrength(UPDATED_SIGNAL_STRENGTH)
            .frequencyMhz(UPDATED_FREQUENCY_MHZ)
            .rawPayload(UPDATED_RAW_PAYLOAD)
            .processingStatus(UPDATED_PROCESSING_STATUS)
            .processingMessage(UPDATED_PROCESSING_MESSAGE)
            .trackingStatusSnapshot(UPDATED_TRACKING_STATUS_SNAPSHOT)
            .locationNameAtRead(UPDATED_LOCATION_NAME_AT_READ)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        RfidReaderTerminal rfidReaderTerminal;
        if (TestUtil.findAll(em, RfidReaderTerminal.class).isEmpty()) {
            rfidReaderTerminal = RfidReaderTerminalResourceIT.createUpdatedEntity();
            em.persist(rfidReaderTerminal);
            em.flush();
        } else {
            rfidReaderTerminal = TestUtil.findAll(em, RfidReaderTerminal.class).getFirst();
        }
        updatedRfidReadRecord.setTerminal(rfidReaderTerminal);
        return updatedRfidReadRecord;
    }

    @BeforeEach
    void initTest() {
        rfidReadRecord = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedRfidReadRecord != null) {
            rfidReadRecordRepository.delete(insertedRfidReadRecord);
            insertedRfidReadRecord = null;
        }
    }

    @Test
    @Transactional
    void createRfidReadRecord() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RfidReadRecord
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);
        var returnedRfidReadRecordDTO = om.readValue(
            restRfidReadRecordMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReadRecordDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RfidReadRecordDTO.class
        );

        // Validate the RfidReadRecord in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRfidReadRecord = rfidReadRecordMapper.toEntity(returnedRfidReadRecordDTO);
        assertRfidReadRecordUpdatableFieldsEquals(returnedRfidReadRecord, getPersistedRfidReadRecord(returnedRfidReadRecord));

        insertedRfidReadRecord = returnedRfidReadRecord;
    }

    @Test
    @Transactional
    void createRfidReadRecordWithExistingId() throws Exception {
        // Create the RfidReadRecord with an existing ID
        rfidReadRecord.setId(1L);
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRfidReadRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReadRecordDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RfidReadRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTagUidIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReadRecord.setTagUid(null);

        // Create the RfidReadRecord, which fails.
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        restRfidReadRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReadRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEventTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReadRecord.setEventType(null);

        // Create the RfidReadRecord, which fails.
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        restRfidReadRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReadRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReadAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReadRecord.setReadAt(null);

        // Create the RfidReadRecord, which fails.
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        restRfidReadRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReadRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReceivedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReadRecord.setReceivedAt(null);

        // Create the RfidReadRecord, which fails.
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        restRfidReadRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReadRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkProcessingStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidReadRecord.setProcessingStatus(null);

        // Create the RfidReadRecord, which fails.
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        restRfidReadRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReadRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRfidReadRecords() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList
        restRfidReadRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rfidReadRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].sourceEventId").value(hasItem(DEFAULT_SOURCE_EVENT_ID)))
            .andExpect(jsonPath("$.[*].tagUid").value(hasItem(DEFAULT_TAG_UID)))
            .andExpect(jsonPath("$.[*].eventType").value(hasItem(DEFAULT_EVENT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].readAt").value(hasItem(sameInstant(DEFAULT_READ_AT))))
            .andExpect(jsonPath("$.[*].receivedAt").value(hasItem(sameInstant(DEFAULT_RECEIVED_AT))))
            .andExpect(jsonPath("$.[*].antennaNumber").value(hasItem(DEFAULT_ANTENNA_NUMBER)))
            .andExpect(jsonPath("$.[*].signalStrength").value(hasItem(DEFAULT_SIGNAL_STRENGTH)))
            .andExpect(jsonPath("$.[*].frequencyMhz").value(hasItem(sameNumber(DEFAULT_FREQUENCY_MHZ))))
            .andExpect(jsonPath("$.[*].rawPayload").value(hasItem(DEFAULT_RAW_PAYLOAD)))
            .andExpect(jsonPath("$.[*].processingStatus").value(hasItem(DEFAULT_PROCESSING_STATUS.toString())))
            .andExpect(jsonPath("$.[*].processingMessage").value(hasItem(DEFAULT_PROCESSING_MESSAGE)))
            .andExpect(jsonPath("$.[*].trackingStatusSnapshot").value(hasItem(DEFAULT_TRACKING_STATUS_SNAPSHOT.toString())))
            .andExpect(jsonPath("$.[*].locationNameAtRead").value(hasItem(DEFAULT_LOCATION_NAME_AT_READ)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRfidReadRecordsWithEagerRelationshipsIsEnabled() throws Exception {
        when(rfidReadRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRfidReadRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(rfidReadRecordServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRfidReadRecordsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(rfidReadRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRfidReadRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(rfidReadRecordRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRfidReadRecord() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get the rfidReadRecord
        restRfidReadRecordMockMvc
            .perform(get(ENTITY_API_URL_ID, rfidReadRecord.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(rfidReadRecord.getId().intValue()))
            .andExpect(jsonPath("$.sourceEventId").value(DEFAULT_SOURCE_EVENT_ID))
            .andExpect(jsonPath("$.tagUid").value(DEFAULT_TAG_UID))
            .andExpect(jsonPath("$.eventType").value(DEFAULT_EVENT_TYPE.toString()))
            .andExpect(jsonPath("$.readAt").value(sameInstant(DEFAULT_READ_AT)))
            .andExpect(jsonPath("$.receivedAt").value(sameInstant(DEFAULT_RECEIVED_AT)))
            .andExpect(jsonPath("$.antennaNumber").value(DEFAULT_ANTENNA_NUMBER))
            .andExpect(jsonPath("$.signalStrength").value(DEFAULT_SIGNAL_STRENGTH))
            .andExpect(jsonPath("$.frequencyMhz").value(sameNumber(DEFAULT_FREQUENCY_MHZ)))
            .andExpect(jsonPath("$.rawPayload").value(DEFAULT_RAW_PAYLOAD))
            .andExpect(jsonPath("$.processingStatus").value(DEFAULT_PROCESSING_STATUS.toString()))
            .andExpect(jsonPath("$.processingMessage").value(DEFAULT_PROCESSING_MESSAGE))
            .andExpect(jsonPath("$.trackingStatusSnapshot").value(DEFAULT_TRACKING_STATUS_SNAPSHOT.toString()))
            .andExpect(jsonPath("$.locationNameAtRead").value(DEFAULT_LOCATION_NAME_AT_READ))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getRfidReadRecordsByIdFiltering() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        Long id = rfidReadRecord.getId();

        defaultRfidReadRecordFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultRfidReadRecordFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultRfidReadRecordFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySourceEventIdIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where sourceEventId equals to
        defaultRfidReadRecordFiltering(
            "sourceEventId.equals=" + DEFAULT_SOURCE_EVENT_ID,
            "sourceEventId.equals=" + UPDATED_SOURCE_EVENT_ID
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySourceEventIdIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where sourceEventId in
        defaultRfidReadRecordFiltering(
            "sourceEventId.in=" + DEFAULT_SOURCE_EVENT_ID + "," + UPDATED_SOURCE_EVENT_ID,
            "sourceEventId.in=" + UPDATED_SOURCE_EVENT_ID
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySourceEventIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where sourceEventId is not null
        defaultRfidReadRecordFiltering("sourceEventId.specified=true", "sourceEventId.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySourceEventIdContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where sourceEventId contains
        defaultRfidReadRecordFiltering(
            "sourceEventId.contains=" + DEFAULT_SOURCE_EVENT_ID,
            "sourceEventId.contains=" + UPDATED_SOURCE_EVENT_ID
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySourceEventIdNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where sourceEventId does not contain
        defaultRfidReadRecordFiltering(
            "sourceEventId.doesNotContain=" + UPDATED_SOURCE_EVENT_ID,
            "sourceEventId.doesNotContain=" + DEFAULT_SOURCE_EVENT_ID
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTagUidIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where tagUid equals to
        defaultRfidReadRecordFiltering("tagUid.equals=" + DEFAULT_TAG_UID, "tagUid.equals=" + UPDATED_TAG_UID);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTagUidIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where tagUid in
        defaultRfidReadRecordFiltering("tagUid.in=" + DEFAULT_TAG_UID + "," + UPDATED_TAG_UID, "tagUid.in=" + UPDATED_TAG_UID);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTagUidIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where tagUid is not null
        defaultRfidReadRecordFiltering("tagUid.specified=true", "tagUid.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTagUidContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where tagUid contains
        defaultRfidReadRecordFiltering("tagUid.contains=" + DEFAULT_TAG_UID, "tagUid.contains=" + UPDATED_TAG_UID);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTagUidNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where tagUid does not contain
        defaultRfidReadRecordFiltering("tagUid.doesNotContain=" + UPDATED_TAG_UID, "tagUid.doesNotContain=" + DEFAULT_TAG_UID);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByEventTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where eventType equals to
        defaultRfidReadRecordFiltering("eventType.equals=" + DEFAULT_EVENT_TYPE, "eventType.equals=" + UPDATED_EVENT_TYPE);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByEventTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where eventType in
        defaultRfidReadRecordFiltering(
            "eventType.in=" + DEFAULT_EVENT_TYPE + "," + UPDATED_EVENT_TYPE,
            "eventType.in=" + UPDATED_EVENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByEventTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where eventType is not null
        defaultRfidReadRecordFiltering("eventType.specified=true", "eventType.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReadAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where readAt equals to
        defaultRfidReadRecordFiltering("readAt.equals=" + DEFAULT_READ_AT, "readAt.equals=" + UPDATED_READ_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReadAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where readAt in
        defaultRfidReadRecordFiltering("readAt.in=" + DEFAULT_READ_AT + "," + UPDATED_READ_AT, "readAt.in=" + UPDATED_READ_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReadAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where readAt is not null
        defaultRfidReadRecordFiltering("readAt.specified=true", "readAt.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReadAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where readAt is greater than or equal to
        defaultRfidReadRecordFiltering("readAt.greaterThanOrEqual=" + DEFAULT_READ_AT, "readAt.greaterThanOrEqual=" + UPDATED_READ_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReadAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where readAt is less than or equal to
        defaultRfidReadRecordFiltering("readAt.lessThanOrEqual=" + DEFAULT_READ_AT, "readAt.lessThanOrEqual=" + SMALLER_READ_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReadAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where readAt is less than
        defaultRfidReadRecordFiltering("readAt.lessThan=" + UPDATED_READ_AT, "readAt.lessThan=" + DEFAULT_READ_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReadAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where readAt is greater than
        defaultRfidReadRecordFiltering("readAt.greaterThan=" + SMALLER_READ_AT, "readAt.greaterThan=" + DEFAULT_READ_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReceivedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where receivedAt equals to
        defaultRfidReadRecordFiltering("receivedAt.equals=" + DEFAULT_RECEIVED_AT, "receivedAt.equals=" + UPDATED_RECEIVED_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReceivedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where receivedAt in
        defaultRfidReadRecordFiltering(
            "receivedAt.in=" + DEFAULT_RECEIVED_AT + "," + UPDATED_RECEIVED_AT,
            "receivedAt.in=" + UPDATED_RECEIVED_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReceivedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where receivedAt is not null
        defaultRfidReadRecordFiltering("receivedAt.specified=true", "receivedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReceivedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where receivedAt is greater than or equal to
        defaultRfidReadRecordFiltering(
            "receivedAt.greaterThanOrEqual=" + DEFAULT_RECEIVED_AT,
            "receivedAt.greaterThanOrEqual=" + UPDATED_RECEIVED_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReceivedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where receivedAt is less than or equal to
        defaultRfidReadRecordFiltering(
            "receivedAt.lessThanOrEqual=" + DEFAULT_RECEIVED_AT,
            "receivedAt.lessThanOrEqual=" + SMALLER_RECEIVED_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReceivedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where receivedAt is less than
        defaultRfidReadRecordFiltering("receivedAt.lessThan=" + UPDATED_RECEIVED_AT, "receivedAt.lessThan=" + DEFAULT_RECEIVED_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByReceivedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where receivedAt is greater than
        defaultRfidReadRecordFiltering("receivedAt.greaterThan=" + SMALLER_RECEIVED_AT, "receivedAt.greaterThan=" + DEFAULT_RECEIVED_AT);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByAntennaNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where antennaNumber equals to
        defaultRfidReadRecordFiltering("antennaNumber.equals=" + DEFAULT_ANTENNA_NUMBER, "antennaNumber.equals=" + UPDATED_ANTENNA_NUMBER);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByAntennaNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where antennaNumber in
        defaultRfidReadRecordFiltering(
            "antennaNumber.in=" + DEFAULT_ANTENNA_NUMBER + "," + UPDATED_ANTENNA_NUMBER,
            "antennaNumber.in=" + UPDATED_ANTENNA_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByAntennaNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where antennaNumber is not null
        defaultRfidReadRecordFiltering("antennaNumber.specified=true", "antennaNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByAntennaNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where antennaNumber is greater than or equal to
        defaultRfidReadRecordFiltering(
            "antennaNumber.greaterThanOrEqual=" + DEFAULT_ANTENNA_NUMBER,
            "antennaNumber.greaterThanOrEqual=" + UPDATED_ANTENNA_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByAntennaNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where antennaNumber is less than or equal to
        defaultRfidReadRecordFiltering(
            "antennaNumber.lessThanOrEqual=" + DEFAULT_ANTENNA_NUMBER,
            "antennaNumber.lessThanOrEqual=" + SMALLER_ANTENNA_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByAntennaNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where antennaNumber is less than
        defaultRfidReadRecordFiltering(
            "antennaNumber.lessThan=" + UPDATED_ANTENNA_NUMBER,
            "antennaNumber.lessThan=" + DEFAULT_ANTENNA_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByAntennaNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where antennaNumber is greater than
        defaultRfidReadRecordFiltering(
            "antennaNumber.greaterThan=" + SMALLER_ANTENNA_NUMBER,
            "antennaNumber.greaterThan=" + DEFAULT_ANTENNA_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySignalStrengthIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where signalStrength equals to
        defaultRfidReadRecordFiltering(
            "signalStrength.equals=" + DEFAULT_SIGNAL_STRENGTH,
            "signalStrength.equals=" + UPDATED_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySignalStrengthIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where signalStrength in
        defaultRfidReadRecordFiltering(
            "signalStrength.in=" + DEFAULT_SIGNAL_STRENGTH + "," + UPDATED_SIGNAL_STRENGTH,
            "signalStrength.in=" + UPDATED_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySignalStrengthIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where signalStrength is not null
        defaultRfidReadRecordFiltering("signalStrength.specified=true", "signalStrength.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySignalStrengthIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where signalStrength is greater than or equal to
        defaultRfidReadRecordFiltering(
            "signalStrength.greaterThanOrEqual=" + DEFAULT_SIGNAL_STRENGTH,
            "signalStrength.greaterThanOrEqual=" + UPDATED_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySignalStrengthIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where signalStrength is less than or equal to
        defaultRfidReadRecordFiltering(
            "signalStrength.lessThanOrEqual=" + DEFAULT_SIGNAL_STRENGTH,
            "signalStrength.lessThanOrEqual=" + SMALLER_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySignalStrengthIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where signalStrength is less than
        defaultRfidReadRecordFiltering(
            "signalStrength.lessThan=" + UPDATED_SIGNAL_STRENGTH,
            "signalStrength.lessThan=" + DEFAULT_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsBySignalStrengthIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where signalStrength is greater than
        defaultRfidReadRecordFiltering(
            "signalStrength.greaterThan=" + SMALLER_SIGNAL_STRENGTH,
            "signalStrength.greaterThan=" + DEFAULT_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByFrequencyMhzIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where frequencyMhz equals to
        defaultRfidReadRecordFiltering("frequencyMhz.equals=" + DEFAULT_FREQUENCY_MHZ, "frequencyMhz.equals=" + UPDATED_FREQUENCY_MHZ);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByFrequencyMhzIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where frequencyMhz in
        defaultRfidReadRecordFiltering(
            "frequencyMhz.in=" + DEFAULT_FREQUENCY_MHZ + "," + UPDATED_FREQUENCY_MHZ,
            "frequencyMhz.in=" + UPDATED_FREQUENCY_MHZ
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByFrequencyMhzIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where frequencyMhz is not null
        defaultRfidReadRecordFiltering("frequencyMhz.specified=true", "frequencyMhz.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByFrequencyMhzIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where frequencyMhz is greater than or equal to
        defaultRfidReadRecordFiltering(
            "frequencyMhz.greaterThanOrEqual=" + DEFAULT_FREQUENCY_MHZ,
            "frequencyMhz.greaterThanOrEqual=" + UPDATED_FREQUENCY_MHZ
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByFrequencyMhzIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where frequencyMhz is less than or equal to
        defaultRfidReadRecordFiltering(
            "frequencyMhz.lessThanOrEqual=" + DEFAULT_FREQUENCY_MHZ,
            "frequencyMhz.lessThanOrEqual=" + SMALLER_FREQUENCY_MHZ
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByFrequencyMhzIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where frequencyMhz is less than
        defaultRfidReadRecordFiltering("frequencyMhz.lessThan=" + UPDATED_FREQUENCY_MHZ, "frequencyMhz.lessThan=" + DEFAULT_FREQUENCY_MHZ);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByFrequencyMhzIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where frequencyMhz is greater than
        defaultRfidReadRecordFiltering(
            "frequencyMhz.greaterThan=" + SMALLER_FREQUENCY_MHZ,
            "frequencyMhz.greaterThan=" + DEFAULT_FREQUENCY_MHZ
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByProcessingStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where processingStatus equals to
        defaultRfidReadRecordFiltering(
            "processingStatus.equals=" + DEFAULT_PROCESSING_STATUS,
            "processingStatus.equals=" + UPDATED_PROCESSING_STATUS
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByProcessingStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where processingStatus in
        defaultRfidReadRecordFiltering(
            "processingStatus.in=" + DEFAULT_PROCESSING_STATUS + "," + UPDATED_PROCESSING_STATUS,
            "processingStatus.in=" + UPDATED_PROCESSING_STATUS
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByProcessingStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where processingStatus is not null
        defaultRfidReadRecordFiltering("processingStatus.specified=true", "processingStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByProcessingMessageIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where processingMessage equals to
        defaultRfidReadRecordFiltering(
            "processingMessage.equals=" + DEFAULT_PROCESSING_MESSAGE,
            "processingMessage.equals=" + UPDATED_PROCESSING_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByProcessingMessageIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where processingMessage in
        defaultRfidReadRecordFiltering(
            "processingMessage.in=" + DEFAULT_PROCESSING_MESSAGE + "," + UPDATED_PROCESSING_MESSAGE,
            "processingMessage.in=" + UPDATED_PROCESSING_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByProcessingMessageIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where processingMessage is not null
        defaultRfidReadRecordFiltering("processingMessage.specified=true", "processingMessage.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByProcessingMessageContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where processingMessage contains
        defaultRfidReadRecordFiltering(
            "processingMessage.contains=" + DEFAULT_PROCESSING_MESSAGE,
            "processingMessage.contains=" + UPDATED_PROCESSING_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByProcessingMessageNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where processingMessage does not contain
        defaultRfidReadRecordFiltering(
            "processingMessage.doesNotContain=" + UPDATED_PROCESSING_MESSAGE,
            "processingMessage.doesNotContain=" + DEFAULT_PROCESSING_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTrackingStatusSnapshotIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where trackingStatusSnapshot equals to
        defaultRfidReadRecordFiltering(
            "trackingStatusSnapshot.equals=" + DEFAULT_TRACKING_STATUS_SNAPSHOT,
            "trackingStatusSnapshot.equals=" + UPDATED_TRACKING_STATUS_SNAPSHOT
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTrackingStatusSnapshotIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where trackingStatusSnapshot in
        defaultRfidReadRecordFiltering(
            "trackingStatusSnapshot.in=" + DEFAULT_TRACKING_STATUS_SNAPSHOT + "," + UPDATED_TRACKING_STATUS_SNAPSHOT,
            "trackingStatusSnapshot.in=" + UPDATED_TRACKING_STATUS_SNAPSHOT
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTrackingStatusSnapshotIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where trackingStatusSnapshot is not null
        defaultRfidReadRecordFiltering("trackingStatusSnapshot.specified=true", "trackingStatusSnapshot.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLocationNameAtReadIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where locationNameAtRead equals to
        defaultRfidReadRecordFiltering(
            "locationNameAtRead.equals=" + DEFAULT_LOCATION_NAME_AT_READ,
            "locationNameAtRead.equals=" + UPDATED_LOCATION_NAME_AT_READ
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLocationNameAtReadIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where locationNameAtRead in
        defaultRfidReadRecordFiltering(
            "locationNameAtRead.in=" + DEFAULT_LOCATION_NAME_AT_READ + "," + UPDATED_LOCATION_NAME_AT_READ,
            "locationNameAtRead.in=" + UPDATED_LOCATION_NAME_AT_READ
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLocationNameAtReadIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where locationNameAtRead is not null
        defaultRfidReadRecordFiltering("locationNameAtRead.specified=true", "locationNameAtRead.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLocationNameAtReadContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where locationNameAtRead contains
        defaultRfidReadRecordFiltering(
            "locationNameAtRead.contains=" + DEFAULT_LOCATION_NAME_AT_READ,
            "locationNameAtRead.contains=" + UPDATED_LOCATION_NAME_AT_READ
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLocationNameAtReadNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where locationNameAtRead does not contain
        defaultRfidReadRecordFiltering(
            "locationNameAtRead.doesNotContain=" + UPDATED_LOCATION_NAME_AT_READ,
            "locationNameAtRead.doesNotContain=" + DEFAULT_LOCATION_NAME_AT_READ
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where createdBy equals to
        defaultRfidReadRecordFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where createdBy in
        defaultRfidReadRecordFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where createdBy is not null
        defaultRfidReadRecordFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where createdBy contains
        defaultRfidReadRecordFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where createdBy does not contain
        defaultRfidReadRecordFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where createdDate equals to
        defaultRfidReadRecordFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where createdDate in
        defaultRfidReadRecordFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where createdDate is not null
        defaultRfidReadRecordFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where lastModifiedBy equals to
        defaultRfidReadRecordFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where lastModifiedBy in
        defaultRfidReadRecordFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where lastModifiedBy is not null
        defaultRfidReadRecordFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where lastModifiedBy contains
        defaultRfidReadRecordFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where lastModifiedBy does not contain
        defaultRfidReadRecordFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where lastModifiedDate equals to
        defaultRfidReadRecordFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where lastModifiedDate in
        defaultRfidReadRecordFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        // Get all the rfidReadRecordList where lastModifiedDate is not null
        defaultRfidReadRecordFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByRfidTagIsEqualToSomething() throws Exception {
        RfidTag rfidTag;
        if (TestUtil.findAll(em, RfidTag.class).isEmpty()) {
            rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
            rfidTag = RfidTagResourceIT.createEntity();
        } else {
            rfidTag = TestUtil.findAll(em, RfidTag.class).getFirst();
        }
        em.persist(rfidTag);
        em.flush();
        rfidReadRecord.setRfidTag(rfidTag);
        rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
        Long rfidTagId = rfidTag.getId();
        // Get all the rfidReadRecordList where rfidTag equals to rfidTagId
        defaultRfidReadRecordShouldBeFound("rfidTagId.equals=" + rfidTagId);

        // Get all the rfidReadRecordList where rfidTag equals to (rfidTagId + 1)
        defaultRfidReadRecordShouldNotBeFound("rfidTagId.equals=" + (rfidTagId + 1));
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByFunctionalLocationAtReadIsEqualToSomething() throws Exception {
        FunctionalLocation functionalLocationAtRead;
        if (TestUtil.findAll(em, FunctionalLocation.class).isEmpty()) {
            rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
            functionalLocationAtRead = FunctionalLocationResourceIT.createEntity();
        } else {
            functionalLocationAtRead = TestUtil.findAll(em, FunctionalLocation.class).getFirst();
        }
        em.persist(functionalLocationAtRead);
        em.flush();
        rfidReadRecord.setFunctionalLocationAtRead(functionalLocationAtRead);
        rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
        Long functionalLocationAtReadId = functionalLocationAtRead.getId();
        // Get all the rfidReadRecordList where functionalLocationAtRead equals to functionalLocationAtReadId
        defaultRfidReadRecordShouldBeFound("functionalLocationAtReadId.equals=" + functionalLocationAtReadId);

        // Get all the rfidReadRecordList where functionalLocationAtRead equals to (functionalLocationAtReadId + 1)
        defaultRfidReadRecordShouldNotBeFound("functionalLocationAtReadId.equals=" + (functionalLocationAtReadId + 1));
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByWarehouseAtReadIsEqualToSomething() throws Exception {
        Warehouse warehouseAtRead;
        if (TestUtil.findAll(em, Warehouse.class).isEmpty()) {
            rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
            warehouseAtRead = WarehouseResourceIT.createEntity();
        } else {
            warehouseAtRead = TestUtil.findAll(em, Warehouse.class).getFirst();
        }
        em.persist(warehouseAtRead);
        em.flush();
        rfidReadRecord.setWarehouseAtRead(warehouseAtRead);
        rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
        Long warehouseAtReadId = warehouseAtRead.getId();
        // Get all the rfidReadRecordList where warehouseAtRead equals to warehouseAtReadId
        defaultRfidReadRecordShouldBeFound("warehouseAtReadId.equals=" + warehouseAtReadId);

        // Get all the rfidReadRecordList where warehouseAtRead equals to (warehouseAtReadId + 1)
        defaultRfidReadRecordShouldNotBeFound("warehouseAtReadId.equals=" + (warehouseAtReadId + 1));
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByTerminalIsEqualToSomething() throws Exception {
        RfidReaderTerminal terminal;
        if (TestUtil.findAll(em, RfidReaderTerminal.class).isEmpty()) {
            rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
            terminal = RfidReaderTerminalResourceIT.createEntity();
        } else {
            terminal = TestUtil.findAll(em, RfidReaderTerminal.class).getFirst();
        }
        em.persist(terminal);
        em.flush();
        rfidReadRecord.setTerminal(terminal);
        rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
        Long terminalId = terminal.getId();
        // Get all the rfidReadRecordList where terminal equals to terminalId
        defaultRfidReadRecordShouldBeFound("terminalId.equals=" + terminalId);

        // Get all the rfidReadRecordList where terminal equals to (terminalId + 1)
        defaultRfidReadRecordShouldNotBeFound("terminalId.equals=" + (terminalId + 1));
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByEquipmentIsEqualToSomething() throws Exception {
        Equipment equipment;
        if (TestUtil.findAll(em, Equipment.class).isEmpty()) {
            rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
            equipment = EquipmentResourceIT.createEntity();
        } else {
            equipment = TestUtil.findAll(em, Equipment.class).getFirst();
        }
        em.persist(equipment);
        em.flush();
        rfidReadRecord.setEquipment(equipment);
        rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
        Long equipmentId = equipment.getId();
        // Get all the rfidReadRecordList where equipment equals to equipmentId
        defaultRfidReadRecordShouldBeFound("equipmentId.equals=" + equipmentId);

        // Get all the rfidReadRecordList where equipment equals to (equipmentId + 1)
        defaultRfidReadRecordShouldNotBeFound("equipmentId.equals=" + (equipmentId + 1));
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByMemberIsEqualToSomething() throws Exception {
        OrganizationMember member;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
            member = OrganizationMemberResourceIT.createEntity();
        } else {
            member = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(member);
        em.flush();
        rfidReadRecord.setMember(member);
        rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
        Long memberId = member.getId();
        // Get all the rfidReadRecordList where member equals to memberId
        defaultRfidReadRecordShouldBeFound("memberId.equals=" + memberId);

        // Get all the rfidReadRecordList where member equals to (memberId + 1)
        defaultRfidReadRecordShouldNotBeFound("memberId.equals=" + (memberId + 1));
    }

    @Test
    @Transactional
    void getAllRfidReadRecordsByAccessControlDoorIsEqualToSomething() throws Exception {
        AccessControlDoor accessControlDoor;
        if (TestUtil.findAll(em, AccessControlDoor.class).isEmpty()) {
            rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
            accessControlDoor = AccessControlDoorResourceIT.createEntity();
        } else {
            accessControlDoor = TestUtil.findAll(em, AccessControlDoor.class).getFirst();
        }
        em.persist(accessControlDoor);
        em.flush();
        rfidReadRecord.setAccessControlDoor(accessControlDoor);
        rfidReadRecordRepository.saveAndFlush(rfidReadRecord);
        Long accessControlDoorId = accessControlDoor.getId();
        // Get all the rfidReadRecordList where accessControlDoor equals to accessControlDoorId
        defaultRfidReadRecordShouldBeFound("accessControlDoorId.equals=" + accessControlDoorId);

        // Get all the rfidReadRecordList where accessControlDoor equals to (accessControlDoorId + 1)
        defaultRfidReadRecordShouldNotBeFound("accessControlDoorId.equals=" + (accessControlDoorId + 1));
    }

    private void defaultRfidReadRecordFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultRfidReadRecordShouldBeFound(shouldBeFound);
        defaultRfidReadRecordShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRfidReadRecordShouldBeFound(String filter) throws Exception {
        restRfidReadRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rfidReadRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].sourceEventId").value(hasItem(DEFAULT_SOURCE_EVENT_ID)))
            .andExpect(jsonPath("$.[*].tagUid").value(hasItem(DEFAULT_TAG_UID)))
            .andExpect(jsonPath("$.[*].eventType").value(hasItem(DEFAULT_EVENT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].readAt").value(hasItem(sameInstant(DEFAULT_READ_AT))))
            .andExpect(jsonPath("$.[*].receivedAt").value(hasItem(sameInstant(DEFAULT_RECEIVED_AT))))
            .andExpect(jsonPath("$.[*].antennaNumber").value(hasItem(DEFAULT_ANTENNA_NUMBER)))
            .andExpect(jsonPath("$.[*].signalStrength").value(hasItem(DEFAULT_SIGNAL_STRENGTH)))
            .andExpect(jsonPath("$.[*].frequencyMhz").value(hasItem(sameNumber(DEFAULT_FREQUENCY_MHZ))))
            .andExpect(jsonPath("$.[*].rawPayload").value(hasItem(DEFAULT_RAW_PAYLOAD)))
            .andExpect(jsonPath("$.[*].processingStatus").value(hasItem(DEFAULT_PROCESSING_STATUS.toString())))
            .andExpect(jsonPath("$.[*].processingMessage").value(hasItem(DEFAULT_PROCESSING_MESSAGE)))
            .andExpect(jsonPath("$.[*].trackingStatusSnapshot").value(hasItem(DEFAULT_TRACKING_STATUS_SNAPSHOT.toString())))
            .andExpect(jsonPath("$.[*].locationNameAtRead").value(hasItem(DEFAULT_LOCATION_NAME_AT_READ)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restRfidReadRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRfidReadRecordShouldNotBeFound(String filter) throws Exception {
        restRfidReadRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRfidReadRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRfidReadRecord() throws Exception {
        // Get the rfidReadRecord
        restRfidReadRecordMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRfidReadRecord() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidReadRecord
        RfidReadRecord updatedRfidReadRecord = rfidReadRecordRepository.findById(rfidReadRecord.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRfidReadRecord are not directly saved in db
        em.detach(updatedRfidReadRecord);
        updatedRfidReadRecord
            .sourceEventId(UPDATED_SOURCE_EVENT_ID)
            .tagUid(UPDATED_TAG_UID)
            .eventType(UPDATED_EVENT_TYPE)
            .readAt(UPDATED_READ_AT)
            .receivedAt(UPDATED_RECEIVED_AT)
            .antennaNumber(UPDATED_ANTENNA_NUMBER)
            .signalStrength(UPDATED_SIGNAL_STRENGTH)
            .frequencyMhz(UPDATED_FREQUENCY_MHZ)
            .rawPayload(UPDATED_RAW_PAYLOAD)
            .processingStatus(UPDATED_PROCESSING_STATUS)
            .processingMessage(UPDATED_PROCESSING_MESSAGE)
            .trackingStatusSnapshot(UPDATED_TRACKING_STATUS_SNAPSHOT)
            .locationNameAtRead(UPDATED_LOCATION_NAME_AT_READ)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(updatedRfidReadRecord);

        restRfidReadRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rfidReadRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rfidReadRecordDTO))
            )
            .andExpect(status().isOk());

        // Validate the RfidReadRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRfidReadRecordToMatchAllProperties(updatedRfidReadRecord);
    }

    @Test
    @Transactional
    void putNonExistingRfidReadRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReadRecord.setId(longCount.incrementAndGet());

        // Create the RfidReadRecord
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRfidReadRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rfidReadRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rfidReadRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidReadRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRfidReadRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReadRecord.setId(longCount.incrementAndGet());

        // Create the RfidReadRecord
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidReadRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rfidReadRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidReadRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRfidReadRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReadRecord.setId(longCount.incrementAndGet());

        // Create the RfidReadRecord
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidReadRecordMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidReadRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RfidReadRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRfidReadRecordWithPatch() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidReadRecord using partial update
        RfidReadRecord partialUpdatedRfidReadRecord = new RfidReadRecord();
        partialUpdatedRfidReadRecord.setId(rfidReadRecord.getId());

        partialUpdatedRfidReadRecord
            .tagUid(UPDATED_TAG_UID)
            .eventType(UPDATED_EVENT_TYPE)
            .readAt(UPDATED_READ_AT)
            .signalStrength(UPDATED_SIGNAL_STRENGTH)
            .rawPayload(UPDATED_RAW_PAYLOAD)
            .locationNameAtRead(UPDATED_LOCATION_NAME_AT_READ)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restRfidReadRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRfidReadRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRfidReadRecord))
            )
            .andExpect(status().isOk());

        // Validate the RfidReadRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRfidReadRecordUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRfidReadRecord, rfidReadRecord),
            getPersistedRfidReadRecord(rfidReadRecord)
        );
    }

    @Test
    @Transactional
    void fullUpdateRfidReadRecordWithPatch() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidReadRecord using partial update
        RfidReadRecord partialUpdatedRfidReadRecord = new RfidReadRecord();
        partialUpdatedRfidReadRecord.setId(rfidReadRecord.getId());

        partialUpdatedRfidReadRecord
            .sourceEventId(UPDATED_SOURCE_EVENT_ID)
            .tagUid(UPDATED_TAG_UID)
            .eventType(UPDATED_EVENT_TYPE)
            .readAt(UPDATED_READ_AT)
            .receivedAt(UPDATED_RECEIVED_AT)
            .antennaNumber(UPDATED_ANTENNA_NUMBER)
            .signalStrength(UPDATED_SIGNAL_STRENGTH)
            .frequencyMhz(UPDATED_FREQUENCY_MHZ)
            .rawPayload(UPDATED_RAW_PAYLOAD)
            .processingStatus(UPDATED_PROCESSING_STATUS)
            .processingMessage(UPDATED_PROCESSING_MESSAGE)
            .trackingStatusSnapshot(UPDATED_TRACKING_STATUS_SNAPSHOT)
            .locationNameAtRead(UPDATED_LOCATION_NAME_AT_READ)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restRfidReadRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRfidReadRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRfidReadRecord))
            )
            .andExpect(status().isOk());

        // Validate the RfidReadRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRfidReadRecordUpdatableFieldsEquals(partialUpdatedRfidReadRecord, getPersistedRfidReadRecord(partialUpdatedRfidReadRecord));
    }

    @Test
    @Transactional
    void patchNonExistingRfidReadRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReadRecord.setId(longCount.incrementAndGet());

        // Create the RfidReadRecord
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRfidReadRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, rfidReadRecordDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rfidReadRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidReadRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRfidReadRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReadRecord.setId(longCount.incrementAndGet());

        // Create the RfidReadRecord
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidReadRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rfidReadRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidReadRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRfidReadRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidReadRecord.setId(longCount.incrementAndGet());

        // Create the RfidReadRecord
        RfidReadRecordDTO rfidReadRecordDTO = rfidReadRecordMapper.toDto(rfidReadRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidReadRecordMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(rfidReadRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RfidReadRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRfidReadRecord() throws Exception {
        // Initialize the database
        insertedRfidReadRecord = rfidReadRecordRepository.saveAndFlush(rfidReadRecord);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the rfidReadRecord
        restRfidReadRecordMockMvc
            .perform(delete(ENTITY_API_URL_ID, rfidReadRecord.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return rfidReadRecordRepository.count();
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

    protected RfidReadRecord getPersistedRfidReadRecord(RfidReadRecord rfidReadRecord) {
        return rfidReadRecordRepository.findById(rfidReadRecord.getId()).orElseThrow();
    }

    protected void assertPersistedRfidReadRecordToMatchAllProperties(RfidReadRecord expectedRfidReadRecord) {
        assertRfidReadRecordAllPropertiesEquals(expectedRfidReadRecord, getPersistedRfidReadRecord(expectedRfidReadRecord));
    }

    protected void assertPersistedRfidReadRecordToMatchUpdatableProperties(RfidReadRecord expectedRfidReadRecord) {
        assertRfidReadRecordAllUpdatablePropertiesEquals(expectedRfidReadRecord, getPersistedRfidReadRecord(expectedRfidReadRecord));
    }
}
