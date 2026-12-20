package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DoorAccessEventAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DoorAccessEvent;
import com.ocmms.cmms.repository.DoorAccessEventRepository;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import com.ocmms.cmms.service.mapper.DoorAccessEventMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
 * Integration tests for the {@link DoorAccessEventResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DoorAccessEventResourceIT {

    private static final String DEFAULT_EVENT_ID = "AAAAAAAAAA";
    private static final String UPDATED_EVENT_ID = "BBBBBBBBBB";

    private static final String DEFAULT_EVENT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_EVENT_NAME = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_EVENT_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_EVENT_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_EVENT_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_PERSON_ID = "AAAAAAAAAA";
    private static final String UPDATED_PERSON_ID = "BBBBBBBBBB";

    private static final String DEFAULT_CARD_NO = "AAAAAAAAAA";
    private static final String UPDATED_CARD_NO = "BBBBBBBBBB";

    private static final String DEFAULT_PERSON_NAME = "AAAAAAAAAA";
    private static final String UPDATED_PERSON_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_ORG_INDEX_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ORG_INDEX_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_ORG_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ORG_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DOOR_NAME = "AAAAAAAAAA";
    private static final String UPDATED_DOOR_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DOOR_INDEX_CODE = "AAAAAAAAAA";
    private static final String UPDATED_DOOR_INDEX_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DOOR_REGION_INDEX_CODE = "AAAAAAAAAA";
    private static final String UPDATED_DOOR_REGION_INDEX_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_EVENT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_EVENT_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_READER_DEV_INDEX_CODE = "AAAAAAAAAA";
    private static final String UPDATED_READER_DEV_INDEX_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_READER_DEV_NAME = "AAAAAAAAAA";
    private static final String UPDATED_READER_DEV_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DEV_INDEX_CODE = "AAAAAAAAAA";
    private static final String UPDATED_DEV_INDEX_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_JOB_NO = "AAAAAAAAAA";
    private static final String UPDATED_JOB_NO = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ALARM = false;
    private static final Boolean UPDATED_ALARM = true;

    private static final ZonedDateTime DEFAULT_RECEIVE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RECEIVE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_RECEIVE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Boolean DEFAULT_EVENT_ALARM = false;
    private static final Boolean UPDATED_EVENT_ALARM = true;

    private static final String DEFAULT_IN_AND_OUT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_IN_AND_OUT_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/door-access-events";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DoorAccessEventRepository doorAccessEventRepository;

    @Autowired
    private DoorAccessEventMapper doorAccessEventMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDoorAccessEventMockMvc;

    private DoorAccessEvent doorAccessEvent;

    private DoorAccessEvent insertedDoorAccessEvent;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DoorAccessEvent createEntity() {
        return new DoorAccessEvent()
            .eventId(DEFAULT_EVENT_ID)
            .eventName(DEFAULT_EVENT_NAME)
            .eventTime(DEFAULT_EVENT_TIME)
            .personId(DEFAULT_PERSON_ID)
            .cardNo(DEFAULT_CARD_NO)
            .personName(DEFAULT_PERSON_NAME)
            .orgIndexCode(DEFAULT_ORG_INDEX_CODE)
            .orgName(DEFAULT_ORG_NAME)
            .doorName(DEFAULT_DOOR_NAME)
            .doorIndexCode(DEFAULT_DOOR_INDEX_CODE)
            .doorRegionIndexCode(DEFAULT_DOOR_REGION_INDEX_CODE)
            .eventType(DEFAULT_EVENT_TYPE)
            .readerDevIndexCode(DEFAULT_READER_DEV_INDEX_CODE)
            .readerDevName(DEFAULT_READER_DEV_NAME)
            .devIndexCode(DEFAULT_DEV_INDEX_CODE)
            .jobNo(DEFAULT_JOB_NO)
            .alarm(DEFAULT_ALARM)
            .receiveTime(DEFAULT_RECEIVE_TIME)
            .eventAlarm(DEFAULT_EVENT_ALARM)
            .inAndOutType(DEFAULT_IN_AND_OUT_TYPE)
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
    public static DoorAccessEvent createUpdatedEntity() {
        return new DoorAccessEvent()
            .eventId(UPDATED_EVENT_ID)
            .eventName(UPDATED_EVENT_NAME)
            .eventTime(UPDATED_EVENT_TIME)
            .personId(UPDATED_PERSON_ID)
            .cardNo(UPDATED_CARD_NO)
            .personName(UPDATED_PERSON_NAME)
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgName(UPDATED_ORG_NAME)
            .doorName(UPDATED_DOOR_NAME)
            .doorIndexCode(UPDATED_DOOR_INDEX_CODE)
            .doorRegionIndexCode(UPDATED_DOOR_REGION_INDEX_CODE)
            .eventType(UPDATED_EVENT_TYPE)
            .readerDevIndexCode(UPDATED_READER_DEV_INDEX_CODE)
            .readerDevName(UPDATED_READER_DEV_NAME)
            .devIndexCode(UPDATED_DEV_INDEX_CODE)
            .jobNo(UPDATED_JOB_NO)
            .alarm(UPDATED_ALARM)
            .receiveTime(UPDATED_RECEIVE_TIME)
            .eventAlarm(UPDATED_EVENT_ALARM)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        doorAccessEvent = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDoorAccessEvent != null) {
            doorAccessEventRepository.delete(insertedDoorAccessEvent);
            insertedDoorAccessEvent = null;
        }
    }

    @Test
    @Transactional
    void createDoorAccessEvent() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DoorAccessEvent
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(doorAccessEvent);
        var returnedDoorAccessEventDTO = om.readValue(
            restDoorAccessEventMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(doorAccessEventDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DoorAccessEventDTO.class
        );

        // Validate the DoorAccessEvent in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDoorAccessEvent = doorAccessEventMapper.toEntity(returnedDoorAccessEventDTO);
        assertDoorAccessEventUpdatableFieldsEquals(returnedDoorAccessEvent, getPersistedDoorAccessEvent(returnedDoorAccessEvent));

        insertedDoorAccessEvent = returnedDoorAccessEvent;
    }

    @Test
    @Transactional
    void createDoorAccessEventWithExistingId() throws Exception {
        // Create the DoorAccessEvent with an existing ID
        doorAccessEvent.setId(1L);
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(doorAccessEvent);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDoorAccessEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(doorAccessEventDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DoorAccessEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDoorAccessEvents() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList
        restDoorAccessEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(doorAccessEvent.getId().intValue())))
            .andExpect(jsonPath("$.[*].eventId").value(hasItem(DEFAULT_EVENT_ID)))
            .andExpect(jsonPath("$.[*].eventName").value(hasItem(DEFAULT_EVENT_NAME)))
            .andExpect(jsonPath("$.[*].eventTime").value(hasItem(sameInstant(DEFAULT_EVENT_TIME))))
            .andExpect(jsonPath("$.[*].personId").value(hasItem(DEFAULT_PERSON_ID)))
            .andExpect(jsonPath("$.[*].cardNo").value(hasItem(DEFAULT_CARD_NO)))
            .andExpect(jsonPath("$.[*].personName").value(hasItem(DEFAULT_PERSON_NAME)))
            .andExpect(jsonPath("$.[*].orgIndexCode").value(hasItem(DEFAULT_ORG_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].orgName").value(hasItem(DEFAULT_ORG_NAME)))
            .andExpect(jsonPath("$.[*].doorName").value(hasItem(DEFAULT_DOOR_NAME)))
            .andExpect(jsonPath("$.[*].doorIndexCode").value(hasItem(DEFAULT_DOOR_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].doorRegionIndexCode").value(hasItem(DEFAULT_DOOR_REGION_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].eventType").value(hasItem(DEFAULT_EVENT_TYPE)))
            .andExpect(jsonPath("$.[*].readerDevIndexCode").value(hasItem(DEFAULT_READER_DEV_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].readerDevName").value(hasItem(DEFAULT_READER_DEV_NAME)))
            .andExpect(jsonPath("$.[*].devIndexCode").value(hasItem(DEFAULT_DEV_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].jobNo").value(hasItem(DEFAULT_JOB_NO)))
            .andExpect(jsonPath("$.[*].alarm").value(hasItem(DEFAULT_ALARM)))
            .andExpect(jsonPath("$.[*].receiveTime").value(hasItem(sameInstant(DEFAULT_RECEIVE_TIME))))
            .andExpect(jsonPath("$.[*].eventAlarm").value(hasItem(DEFAULT_EVENT_ALARM)))
            .andExpect(jsonPath("$.[*].inAndOutType").value(hasItem(DEFAULT_IN_AND_OUT_TYPE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getDoorAccessEvent() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get the doorAccessEvent
        restDoorAccessEventMockMvc
            .perform(get(ENTITY_API_URL_ID, doorAccessEvent.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(doorAccessEvent.getId().intValue()))
            .andExpect(jsonPath("$.eventId").value(DEFAULT_EVENT_ID))
            .andExpect(jsonPath("$.eventName").value(DEFAULT_EVENT_NAME))
            .andExpect(jsonPath("$.eventTime").value(sameInstant(DEFAULT_EVENT_TIME)))
            .andExpect(jsonPath("$.personId").value(DEFAULT_PERSON_ID))
            .andExpect(jsonPath("$.cardNo").value(DEFAULT_CARD_NO))
            .andExpect(jsonPath("$.personName").value(DEFAULT_PERSON_NAME))
            .andExpect(jsonPath("$.orgIndexCode").value(DEFAULT_ORG_INDEX_CODE))
            .andExpect(jsonPath("$.orgName").value(DEFAULT_ORG_NAME))
            .andExpect(jsonPath("$.doorName").value(DEFAULT_DOOR_NAME))
            .andExpect(jsonPath("$.doorIndexCode").value(DEFAULT_DOOR_INDEX_CODE))
            .andExpect(jsonPath("$.doorRegionIndexCode").value(DEFAULT_DOOR_REGION_INDEX_CODE))
            .andExpect(jsonPath("$.eventType").value(DEFAULT_EVENT_TYPE))
            .andExpect(jsonPath("$.readerDevIndexCode").value(DEFAULT_READER_DEV_INDEX_CODE))
            .andExpect(jsonPath("$.readerDevName").value(DEFAULT_READER_DEV_NAME))
            .andExpect(jsonPath("$.devIndexCode").value(DEFAULT_DEV_INDEX_CODE))
            .andExpect(jsonPath("$.jobNo").value(DEFAULT_JOB_NO))
            .andExpect(jsonPath("$.alarm").value(DEFAULT_ALARM))
            .andExpect(jsonPath("$.receiveTime").value(sameInstant(DEFAULT_RECEIVE_TIME)))
            .andExpect(jsonPath("$.eventAlarm").value(DEFAULT_EVENT_ALARM))
            .andExpect(jsonPath("$.inAndOutType").value(DEFAULT_IN_AND_OUT_TYPE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getDoorAccessEventsByIdFiltering() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        Long id = doorAccessEvent.getId();

        defaultDoorAccessEventFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDoorAccessEventFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDoorAccessEventFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventIdIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventId equals to
        defaultDoorAccessEventFiltering("eventId.equals=" + DEFAULT_EVENT_ID, "eventId.equals=" + UPDATED_EVENT_ID);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventIdIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventId in
        defaultDoorAccessEventFiltering("eventId.in=" + DEFAULT_EVENT_ID + "," + UPDATED_EVENT_ID, "eventId.in=" + UPDATED_EVENT_ID);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventId is not null
        defaultDoorAccessEventFiltering("eventId.specified=true", "eventId.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventIdContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventId contains
        defaultDoorAccessEventFiltering("eventId.contains=" + DEFAULT_EVENT_ID, "eventId.contains=" + UPDATED_EVENT_ID);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventIdNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventId does not contain
        defaultDoorAccessEventFiltering("eventId.doesNotContain=" + UPDATED_EVENT_ID, "eventId.doesNotContain=" + DEFAULT_EVENT_ID);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventName equals to
        defaultDoorAccessEventFiltering("eventName.equals=" + DEFAULT_EVENT_NAME, "eventName.equals=" + UPDATED_EVENT_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventName in
        defaultDoorAccessEventFiltering(
            "eventName.in=" + DEFAULT_EVENT_NAME + "," + UPDATED_EVENT_NAME,
            "eventName.in=" + UPDATED_EVENT_NAME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventName is not null
        defaultDoorAccessEventFiltering("eventName.specified=true", "eventName.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventNameContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventName contains
        defaultDoorAccessEventFiltering("eventName.contains=" + DEFAULT_EVENT_NAME, "eventName.contains=" + UPDATED_EVENT_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventName does not contain
        defaultDoorAccessEventFiltering("eventName.doesNotContain=" + UPDATED_EVENT_NAME, "eventName.doesNotContain=" + DEFAULT_EVENT_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventTime equals to
        defaultDoorAccessEventFiltering("eventTime.equals=" + DEFAULT_EVENT_TIME, "eventTime.equals=" + UPDATED_EVENT_TIME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventTime in
        defaultDoorAccessEventFiltering(
            "eventTime.in=" + DEFAULT_EVENT_TIME + "," + UPDATED_EVENT_TIME,
            "eventTime.in=" + UPDATED_EVENT_TIME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventTime is not null
        defaultDoorAccessEventFiltering("eventTime.specified=true", "eventTime.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventTime is greater than or equal to
        defaultDoorAccessEventFiltering(
            "eventTime.greaterThanOrEqual=" + DEFAULT_EVENT_TIME,
            "eventTime.greaterThanOrEqual=" + UPDATED_EVENT_TIME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventTime is less than or equal to
        defaultDoorAccessEventFiltering(
            "eventTime.lessThanOrEqual=" + DEFAULT_EVENT_TIME,
            "eventTime.lessThanOrEqual=" + SMALLER_EVENT_TIME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventTime is less than
        defaultDoorAccessEventFiltering("eventTime.lessThan=" + UPDATED_EVENT_TIME, "eventTime.lessThan=" + DEFAULT_EVENT_TIME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventTime is greater than
        defaultDoorAccessEventFiltering("eventTime.greaterThan=" + SMALLER_EVENT_TIME, "eventTime.greaterThan=" + DEFAULT_EVENT_TIME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonIdIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personId equals to
        defaultDoorAccessEventFiltering("personId.equals=" + DEFAULT_PERSON_ID, "personId.equals=" + UPDATED_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonIdIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personId in
        defaultDoorAccessEventFiltering("personId.in=" + DEFAULT_PERSON_ID + "," + UPDATED_PERSON_ID, "personId.in=" + UPDATED_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personId is not null
        defaultDoorAccessEventFiltering("personId.specified=true", "personId.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonIdContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personId contains
        defaultDoorAccessEventFiltering("personId.contains=" + DEFAULT_PERSON_ID, "personId.contains=" + UPDATED_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonIdNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personId does not contain
        defaultDoorAccessEventFiltering("personId.doesNotContain=" + UPDATED_PERSON_ID, "personId.doesNotContain=" + DEFAULT_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCardNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where cardNo equals to
        defaultDoorAccessEventFiltering("cardNo.equals=" + DEFAULT_CARD_NO, "cardNo.equals=" + UPDATED_CARD_NO);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCardNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where cardNo in
        defaultDoorAccessEventFiltering("cardNo.in=" + DEFAULT_CARD_NO + "," + UPDATED_CARD_NO, "cardNo.in=" + UPDATED_CARD_NO);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCardNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where cardNo is not null
        defaultDoorAccessEventFiltering("cardNo.specified=true", "cardNo.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCardNoContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where cardNo contains
        defaultDoorAccessEventFiltering("cardNo.contains=" + DEFAULT_CARD_NO, "cardNo.contains=" + UPDATED_CARD_NO);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCardNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where cardNo does not contain
        defaultDoorAccessEventFiltering("cardNo.doesNotContain=" + UPDATED_CARD_NO, "cardNo.doesNotContain=" + DEFAULT_CARD_NO);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personName equals to
        defaultDoorAccessEventFiltering("personName.equals=" + DEFAULT_PERSON_NAME, "personName.equals=" + UPDATED_PERSON_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personName in
        defaultDoorAccessEventFiltering(
            "personName.in=" + DEFAULT_PERSON_NAME + "," + UPDATED_PERSON_NAME,
            "personName.in=" + UPDATED_PERSON_NAME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personName is not null
        defaultDoorAccessEventFiltering("personName.specified=true", "personName.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonNameContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personName contains
        defaultDoorAccessEventFiltering("personName.contains=" + DEFAULT_PERSON_NAME, "personName.contains=" + UPDATED_PERSON_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByPersonNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where personName does not contain
        defaultDoorAccessEventFiltering(
            "personName.doesNotContain=" + UPDATED_PERSON_NAME,
            "personName.doesNotContain=" + DEFAULT_PERSON_NAME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgIndexCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgIndexCode equals to
        defaultDoorAccessEventFiltering("orgIndexCode.equals=" + DEFAULT_ORG_INDEX_CODE, "orgIndexCode.equals=" + UPDATED_ORG_INDEX_CODE);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgIndexCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgIndexCode in
        defaultDoorAccessEventFiltering(
            "orgIndexCode.in=" + DEFAULT_ORG_INDEX_CODE + "," + UPDATED_ORG_INDEX_CODE,
            "orgIndexCode.in=" + UPDATED_ORG_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgIndexCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgIndexCode is not null
        defaultDoorAccessEventFiltering("orgIndexCode.specified=true", "orgIndexCode.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgIndexCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgIndexCode contains
        defaultDoorAccessEventFiltering(
            "orgIndexCode.contains=" + DEFAULT_ORG_INDEX_CODE,
            "orgIndexCode.contains=" + UPDATED_ORG_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgIndexCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgIndexCode does not contain
        defaultDoorAccessEventFiltering(
            "orgIndexCode.doesNotContain=" + UPDATED_ORG_INDEX_CODE,
            "orgIndexCode.doesNotContain=" + DEFAULT_ORG_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgName equals to
        defaultDoorAccessEventFiltering("orgName.equals=" + DEFAULT_ORG_NAME, "orgName.equals=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgName in
        defaultDoorAccessEventFiltering("orgName.in=" + DEFAULT_ORG_NAME + "," + UPDATED_ORG_NAME, "orgName.in=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgName is not null
        defaultDoorAccessEventFiltering("orgName.specified=true", "orgName.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgNameContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgName contains
        defaultDoorAccessEventFiltering("orgName.contains=" + DEFAULT_ORG_NAME, "orgName.contains=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByOrgNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where orgName does not contain
        defaultDoorAccessEventFiltering("orgName.doesNotContain=" + UPDATED_ORG_NAME, "orgName.doesNotContain=" + DEFAULT_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorName equals to
        defaultDoorAccessEventFiltering("doorName.equals=" + DEFAULT_DOOR_NAME, "doorName.equals=" + UPDATED_DOOR_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorName in
        defaultDoorAccessEventFiltering("doorName.in=" + DEFAULT_DOOR_NAME + "," + UPDATED_DOOR_NAME, "doorName.in=" + UPDATED_DOOR_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorName is not null
        defaultDoorAccessEventFiltering("doorName.specified=true", "doorName.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorNameContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorName contains
        defaultDoorAccessEventFiltering("doorName.contains=" + DEFAULT_DOOR_NAME, "doorName.contains=" + UPDATED_DOOR_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorName does not contain
        defaultDoorAccessEventFiltering("doorName.doesNotContain=" + UPDATED_DOOR_NAME, "doorName.doesNotContain=" + DEFAULT_DOOR_NAME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorIndexCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorIndexCode equals to
        defaultDoorAccessEventFiltering(
            "doorIndexCode.equals=" + DEFAULT_DOOR_INDEX_CODE,
            "doorIndexCode.equals=" + UPDATED_DOOR_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorIndexCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorIndexCode in
        defaultDoorAccessEventFiltering(
            "doorIndexCode.in=" + DEFAULT_DOOR_INDEX_CODE + "," + UPDATED_DOOR_INDEX_CODE,
            "doorIndexCode.in=" + UPDATED_DOOR_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorIndexCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorIndexCode is not null
        defaultDoorAccessEventFiltering("doorIndexCode.specified=true", "doorIndexCode.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorIndexCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorIndexCode contains
        defaultDoorAccessEventFiltering(
            "doorIndexCode.contains=" + DEFAULT_DOOR_INDEX_CODE,
            "doorIndexCode.contains=" + UPDATED_DOOR_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorIndexCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorIndexCode does not contain
        defaultDoorAccessEventFiltering(
            "doorIndexCode.doesNotContain=" + UPDATED_DOOR_INDEX_CODE,
            "doorIndexCode.doesNotContain=" + DEFAULT_DOOR_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorRegionIndexCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorRegionIndexCode equals to
        defaultDoorAccessEventFiltering(
            "doorRegionIndexCode.equals=" + DEFAULT_DOOR_REGION_INDEX_CODE,
            "doorRegionIndexCode.equals=" + UPDATED_DOOR_REGION_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorRegionIndexCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorRegionIndexCode in
        defaultDoorAccessEventFiltering(
            "doorRegionIndexCode.in=" + DEFAULT_DOOR_REGION_INDEX_CODE + "," + UPDATED_DOOR_REGION_INDEX_CODE,
            "doorRegionIndexCode.in=" + UPDATED_DOOR_REGION_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorRegionIndexCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorRegionIndexCode is not null
        defaultDoorAccessEventFiltering("doorRegionIndexCode.specified=true", "doorRegionIndexCode.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorRegionIndexCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorRegionIndexCode contains
        defaultDoorAccessEventFiltering(
            "doorRegionIndexCode.contains=" + DEFAULT_DOOR_REGION_INDEX_CODE,
            "doorRegionIndexCode.contains=" + UPDATED_DOOR_REGION_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDoorRegionIndexCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where doorRegionIndexCode does not contain
        defaultDoorAccessEventFiltering(
            "doorRegionIndexCode.doesNotContain=" + UPDATED_DOOR_REGION_INDEX_CODE,
            "doorRegionIndexCode.doesNotContain=" + DEFAULT_DOOR_REGION_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventType equals to
        defaultDoorAccessEventFiltering("eventType.equals=" + DEFAULT_EVENT_TYPE, "eventType.equals=" + UPDATED_EVENT_TYPE);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventType in
        defaultDoorAccessEventFiltering(
            "eventType.in=" + DEFAULT_EVENT_TYPE + "," + UPDATED_EVENT_TYPE,
            "eventType.in=" + UPDATED_EVENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventType is not null
        defaultDoorAccessEventFiltering("eventType.specified=true", "eventType.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventType contains
        defaultDoorAccessEventFiltering("eventType.contains=" + DEFAULT_EVENT_TYPE, "eventType.contains=" + UPDATED_EVENT_TYPE);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventType does not contain
        defaultDoorAccessEventFiltering("eventType.doesNotContain=" + UPDATED_EVENT_TYPE, "eventType.doesNotContain=" + DEFAULT_EVENT_TYPE);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevIndexCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevIndexCode equals to
        defaultDoorAccessEventFiltering(
            "readerDevIndexCode.equals=" + DEFAULT_READER_DEV_INDEX_CODE,
            "readerDevIndexCode.equals=" + UPDATED_READER_DEV_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevIndexCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevIndexCode in
        defaultDoorAccessEventFiltering(
            "readerDevIndexCode.in=" + DEFAULT_READER_DEV_INDEX_CODE + "," + UPDATED_READER_DEV_INDEX_CODE,
            "readerDevIndexCode.in=" + UPDATED_READER_DEV_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevIndexCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevIndexCode is not null
        defaultDoorAccessEventFiltering("readerDevIndexCode.specified=true", "readerDevIndexCode.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevIndexCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevIndexCode contains
        defaultDoorAccessEventFiltering(
            "readerDevIndexCode.contains=" + DEFAULT_READER_DEV_INDEX_CODE,
            "readerDevIndexCode.contains=" + UPDATED_READER_DEV_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevIndexCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevIndexCode does not contain
        defaultDoorAccessEventFiltering(
            "readerDevIndexCode.doesNotContain=" + UPDATED_READER_DEV_INDEX_CODE,
            "readerDevIndexCode.doesNotContain=" + DEFAULT_READER_DEV_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevName equals to
        defaultDoorAccessEventFiltering(
            "readerDevName.equals=" + DEFAULT_READER_DEV_NAME,
            "readerDevName.equals=" + UPDATED_READER_DEV_NAME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevName in
        defaultDoorAccessEventFiltering(
            "readerDevName.in=" + DEFAULT_READER_DEV_NAME + "," + UPDATED_READER_DEV_NAME,
            "readerDevName.in=" + UPDATED_READER_DEV_NAME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevName is not null
        defaultDoorAccessEventFiltering("readerDevName.specified=true", "readerDevName.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevNameContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevName contains
        defaultDoorAccessEventFiltering(
            "readerDevName.contains=" + DEFAULT_READER_DEV_NAME,
            "readerDevName.contains=" + UPDATED_READER_DEV_NAME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReaderDevNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where readerDevName does not contain
        defaultDoorAccessEventFiltering(
            "readerDevName.doesNotContain=" + UPDATED_READER_DEV_NAME,
            "readerDevName.doesNotContain=" + DEFAULT_READER_DEV_NAME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDevIndexCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where devIndexCode equals to
        defaultDoorAccessEventFiltering("devIndexCode.equals=" + DEFAULT_DEV_INDEX_CODE, "devIndexCode.equals=" + UPDATED_DEV_INDEX_CODE);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDevIndexCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where devIndexCode in
        defaultDoorAccessEventFiltering(
            "devIndexCode.in=" + DEFAULT_DEV_INDEX_CODE + "," + UPDATED_DEV_INDEX_CODE,
            "devIndexCode.in=" + UPDATED_DEV_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDevIndexCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where devIndexCode is not null
        defaultDoorAccessEventFiltering("devIndexCode.specified=true", "devIndexCode.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDevIndexCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where devIndexCode contains
        defaultDoorAccessEventFiltering(
            "devIndexCode.contains=" + DEFAULT_DEV_INDEX_CODE,
            "devIndexCode.contains=" + UPDATED_DEV_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByDevIndexCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where devIndexCode does not contain
        defaultDoorAccessEventFiltering(
            "devIndexCode.doesNotContain=" + UPDATED_DEV_INDEX_CODE,
            "devIndexCode.doesNotContain=" + DEFAULT_DEV_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByJobNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where jobNo equals to
        defaultDoorAccessEventFiltering("jobNo.equals=" + DEFAULT_JOB_NO, "jobNo.equals=" + UPDATED_JOB_NO);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByJobNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where jobNo in
        defaultDoorAccessEventFiltering("jobNo.in=" + DEFAULT_JOB_NO + "," + UPDATED_JOB_NO, "jobNo.in=" + UPDATED_JOB_NO);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByJobNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where jobNo is not null
        defaultDoorAccessEventFiltering("jobNo.specified=true", "jobNo.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByJobNoContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where jobNo contains
        defaultDoorAccessEventFiltering("jobNo.contains=" + DEFAULT_JOB_NO, "jobNo.contains=" + UPDATED_JOB_NO);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByJobNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where jobNo does not contain
        defaultDoorAccessEventFiltering("jobNo.doesNotContain=" + UPDATED_JOB_NO, "jobNo.doesNotContain=" + DEFAULT_JOB_NO);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByAlarmIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where alarm equals to
        defaultDoorAccessEventFiltering("alarm.equals=" + DEFAULT_ALARM, "alarm.equals=" + UPDATED_ALARM);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByAlarmIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where alarm in
        defaultDoorAccessEventFiltering("alarm.in=" + DEFAULT_ALARM + "," + UPDATED_ALARM, "alarm.in=" + UPDATED_ALARM);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByAlarmIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where alarm is not null
        defaultDoorAccessEventFiltering("alarm.specified=true", "alarm.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReceiveTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where receiveTime equals to
        defaultDoorAccessEventFiltering("receiveTime.equals=" + DEFAULT_RECEIVE_TIME, "receiveTime.equals=" + UPDATED_RECEIVE_TIME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReceiveTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where receiveTime in
        defaultDoorAccessEventFiltering(
            "receiveTime.in=" + DEFAULT_RECEIVE_TIME + "," + UPDATED_RECEIVE_TIME,
            "receiveTime.in=" + UPDATED_RECEIVE_TIME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReceiveTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where receiveTime is not null
        defaultDoorAccessEventFiltering("receiveTime.specified=true", "receiveTime.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReceiveTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where receiveTime is greater than or equal to
        defaultDoorAccessEventFiltering(
            "receiveTime.greaterThanOrEqual=" + DEFAULT_RECEIVE_TIME,
            "receiveTime.greaterThanOrEqual=" + UPDATED_RECEIVE_TIME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReceiveTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where receiveTime is less than or equal to
        defaultDoorAccessEventFiltering(
            "receiveTime.lessThanOrEqual=" + DEFAULT_RECEIVE_TIME,
            "receiveTime.lessThanOrEqual=" + SMALLER_RECEIVE_TIME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReceiveTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where receiveTime is less than
        defaultDoorAccessEventFiltering("receiveTime.lessThan=" + UPDATED_RECEIVE_TIME, "receiveTime.lessThan=" + DEFAULT_RECEIVE_TIME);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByReceiveTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where receiveTime is greater than
        defaultDoorAccessEventFiltering(
            "receiveTime.greaterThan=" + SMALLER_RECEIVE_TIME,
            "receiveTime.greaterThan=" + DEFAULT_RECEIVE_TIME
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventAlarmIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventAlarm equals to
        defaultDoorAccessEventFiltering("eventAlarm.equals=" + DEFAULT_EVENT_ALARM, "eventAlarm.equals=" + UPDATED_EVENT_ALARM);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventAlarmIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventAlarm in
        defaultDoorAccessEventFiltering(
            "eventAlarm.in=" + DEFAULT_EVENT_ALARM + "," + UPDATED_EVENT_ALARM,
            "eventAlarm.in=" + UPDATED_EVENT_ALARM
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByEventAlarmIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where eventAlarm is not null
        defaultDoorAccessEventFiltering("eventAlarm.specified=true", "eventAlarm.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByInAndOutTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where inAndOutType equals to
        defaultDoorAccessEventFiltering("inAndOutType.equals=" + DEFAULT_IN_AND_OUT_TYPE, "inAndOutType.equals=" + UPDATED_IN_AND_OUT_TYPE);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByInAndOutTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where inAndOutType in
        defaultDoorAccessEventFiltering(
            "inAndOutType.in=" + DEFAULT_IN_AND_OUT_TYPE + "," + UPDATED_IN_AND_OUT_TYPE,
            "inAndOutType.in=" + UPDATED_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByInAndOutTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where inAndOutType is not null
        defaultDoorAccessEventFiltering("inAndOutType.specified=true", "inAndOutType.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByInAndOutTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where inAndOutType contains
        defaultDoorAccessEventFiltering(
            "inAndOutType.contains=" + DEFAULT_IN_AND_OUT_TYPE,
            "inAndOutType.contains=" + UPDATED_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByInAndOutTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where inAndOutType does not contain
        defaultDoorAccessEventFiltering(
            "inAndOutType.doesNotContain=" + UPDATED_IN_AND_OUT_TYPE,
            "inAndOutType.doesNotContain=" + DEFAULT_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where createdBy equals to
        defaultDoorAccessEventFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where createdBy in
        defaultDoorAccessEventFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where createdBy is not null
        defaultDoorAccessEventFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where createdBy contains
        defaultDoorAccessEventFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where createdBy does not contain
        defaultDoorAccessEventFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where createdDate equals to
        defaultDoorAccessEventFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where createdDate in
        defaultDoorAccessEventFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where createdDate is not null
        defaultDoorAccessEventFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where lastModifiedBy equals to
        defaultDoorAccessEventFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where lastModifiedBy in
        defaultDoorAccessEventFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where lastModifiedBy is not null
        defaultDoorAccessEventFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where lastModifiedBy contains
        defaultDoorAccessEventFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where lastModifiedBy does not contain
        defaultDoorAccessEventFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where lastModifiedDate equals to
        defaultDoorAccessEventFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where lastModifiedDate in
        defaultDoorAccessEventFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDoorAccessEventsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        // Get all the doorAccessEventList where lastModifiedDate is not null
        defaultDoorAccessEventFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultDoorAccessEventFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDoorAccessEventShouldBeFound(shouldBeFound);
        defaultDoorAccessEventShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDoorAccessEventShouldBeFound(String filter) throws Exception {
        restDoorAccessEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(doorAccessEvent.getId().intValue())))
            .andExpect(jsonPath("$.[*].eventId").value(hasItem(DEFAULT_EVENT_ID)))
            .andExpect(jsonPath("$.[*].eventName").value(hasItem(DEFAULT_EVENT_NAME)))
            .andExpect(jsonPath("$.[*].eventTime").value(hasItem(sameInstant(DEFAULT_EVENT_TIME))))
            .andExpect(jsonPath("$.[*].personId").value(hasItem(DEFAULT_PERSON_ID)))
            .andExpect(jsonPath("$.[*].cardNo").value(hasItem(DEFAULT_CARD_NO)))
            .andExpect(jsonPath("$.[*].personName").value(hasItem(DEFAULT_PERSON_NAME)))
            .andExpect(jsonPath("$.[*].orgIndexCode").value(hasItem(DEFAULT_ORG_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].orgName").value(hasItem(DEFAULT_ORG_NAME)))
            .andExpect(jsonPath("$.[*].doorName").value(hasItem(DEFAULT_DOOR_NAME)))
            .andExpect(jsonPath("$.[*].doorIndexCode").value(hasItem(DEFAULT_DOOR_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].doorRegionIndexCode").value(hasItem(DEFAULT_DOOR_REGION_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].eventType").value(hasItem(DEFAULT_EVENT_TYPE)))
            .andExpect(jsonPath("$.[*].readerDevIndexCode").value(hasItem(DEFAULT_READER_DEV_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].readerDevName").value(hasItem(DEFAULT_READER_DEV_NAME)))
            .andExpect(jsonPath("$.[*].devIndexCode").value(hasItem(DEFAULT_DEV_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].jobNo").value(hasItem(DEFAULT_JOB_NO)))
            .andExpect(jsonPath("$.[*].alarm").value(hasItem(DEFAULT_ALARM)))
            .andExpect(jsonPath("$.[*].receiveTime").value(hasItem(sameInstant(DEFAULT_RECEIVE_TIME))))
            .andExpect(jsonPath("$.[*].eventAlarm").value(hasItem(DEFAULT_EVENT_ALARM)))
            .andExpect(jsonPath("$.[*].inAndOutType").value(hasItem(DEFAULT_IN_AND_OUT_TYPE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restDoorAccessEventMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDoorAccessEventShouldNotBeFound(String filter) throws Exception {
        restDoorAccessEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDoorAccessEventMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDoorAccessEvent() throws Exception {
        // Get the doorAccessEvent
        restDoorAccessEventMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDoorAccessEvent() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the doorAccessEvent
        DoorAccessEvent updatedDoorAccessEvent = doorAccessEventRepository.findById(doorAccessEvent.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDoorAccessEvent are not directly saved in db
        em.detach(updatedDoorAccessEvent);
        updatedDoorAccessEvent
            .eventId(UPDATED_EVENT_ID)
            .eventName(UPDATED_EVENT_NAME)
            .eventTime(UPDATED_EVENT_TIME)
            .personId(UPDATED_PERSON_ID)
            .cardNo(UPDATED_CARD_NO)
            .personName(UPDATED_PERSON_NAME)
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgName(UPDATED_ORG_NAME)
            .doorName(UPDATED_DOOR_NAME)
            .doorIndexCode(UPDATED_DOOR_INDEX_CODE)
            .doorRegionIndexCode(UPDATED_DOOR_REGION_INDEX_CODE)
            .eventType(UPDATED_EVENT_TYPE)
            .readerDevIndexCode(UPDATED_READER_DEV_INDEX_CODE)
            .readerDevName(UPDATED_READER_DEV_NAME)
            .devIndexCode(UPDATED_DEV_INDEX_CODE)
            .jobNo(UPDATED_JOB_NO)
            .alarm(UPDATED_ALARM)
            .receiveTime(UPDATED_RECEIVE_TIME)
            .eventAlarm(UPDATED_EVENT_ALARM)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(updatedDoorAccessEvent);

        restDoorAccessEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, doorAccessEventDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(doorAccessEventDTO))
            )
            .andExpect(status().isOk());

        // Validate the DoorAccessEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDoorAccessEventToMatchAllProperties(updatedDoorAccessEvent);
    }

    @Test
    @Transactional
    void putNonExistingDoorAccessEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        doorAccessEvent.setId(longCount.incrementAndGet());

        // Create the DoorAccessEvent
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(doorAccessEvent);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDoorAccessEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, doorAccessEventDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(doorAccessEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DoorAccessEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDoorAccessEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        doorAccessEvent.setId(longCount.incrementAndGet());

        // Create the DoorAccessEvent
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(doorAccessEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDoorAccessEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(doorAccessEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DoorAccessEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDoorAccessEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        doorAccessEvent.setId(longCount.incrementAndGet());

        // Create the DoorAccessEvent
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(doorAccessEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDoorAccessEventMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(doorAccessEventDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DoorAccessEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDoorAccessEventWithPatch() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the doorAccessEvent using partial update
        DoorAccessEvent partialUpdatedDoorAccessEvent = new DoorAccessEvent();
        partialUpdatedDoorAccessEvent.setId(doorAccessEvent.getId());

        partialUpdatedDoorAccessEvent
            .eventName(UPDATED_EVENT_NAME)
            .eventTime(UPDATED_EVENT_TIME)
            .personId(UPDATED_PERSON_ID)
            .cardNo(UPDATED_CARD_NO)
            .personName(UPDATED_PERSON_NAME)
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .doorName(UPDATED_DOOR_NAME)
            .doorIndexCode(UPDATED_DOOR_INDEX_CODE)
            .doorRegionIndexCode(UPDATED_DOOR_REGION_INDEX_CODE)
            .jobNo(UPDATED_JOB_NO)
            .alarm(UPDATED_ALARM)
            .receiveTime(UPDATED_RECEIVE_TIME)
            .eventAlarm(UPDATED_EVENT_ALARM)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDoorAccessEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDoorAccessEvent.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDoorAccessEvent))
            )
            .andExpect(status().isOk());

        // Validate the DoorAccessEvent in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDoorAccessEventUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDoorAccessEvent, doorAccessEvent),
            getPersistedDoorAccessEvent(doorAccessEvent)
        );
    }

    @Test
    @Transactional
    void fullUpdateDoorAccessEventWithPatch() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the doorAccessEvent using partial update
        DoorAccessEvent partialUpdatedDoorAccessEvent = new DoorAccessEvent();
        partialUpdatedDoorAccessEvent.setId(doorAccessEvent.getId());

        partialUpdatedDoorAccessEvent
            .eventId(UPDATED_EVENT_ID)
            .eventName(UPDATED_EVENT_NAME)
            .eventTime(UPDATED_EVENT_TIME)
            .personId(UPDATED_PERSON_ID)
            .cardNo(UPDATED_CARD_NO)
            .personName(UPDATED_PERSON_NAME)
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgName(UPDATED_ORG_NAME)
            .doorName(UPDATED_DOOR_NAME)
            .doorIndexCode(UPDATED_DOOR_INDEX_CODE)
            .doorRegionIndexCode(UPDATED_DOOR_REGION_INDEX_CODE)
            .eventType(UPDATED_EVENT_TYPE)
            .readerDevIndexCode(UPDATED_READER_DEV_INDEX_CODE)
            .readerDevName(UPDATED_READER_DEV_NAME)
            .devIndexCode(UPDATED_DEV_INDEX_CODE)
            .jobNo(UPDATED_JOB_NO)
            .alarm(UPDATED_ALARM)
            .receiveTime(UPDATED_RECEIVE_TIME)
            .eventAlarm(UPDATED_EVENT_ALARM)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDoorAccessEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDoorAccessEvent.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDoorAccessEvent))
            )
            .andExpect(status().isOk());

        // Validate the DoorAccessEvent in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDoorAccessEventUpdatableFieldsEquals(
            partialUpdatedDoorAccessEvent,
            getPersistedDoorAccessEvent(partialUpdatedDoorAccessEvent)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDoorAccessEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        doorAccessEvent.setId(longCount.incrementAndGet());

        // Create the DoorAccessEvent
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(doorAccessEvent);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDoorAccessEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, doorAccessEventDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(doorAccessEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DoorAccessEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDoorAccessEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        doorAccessEvent.setId(longCount.incrementAndGet());

        // Create the DoorAccessEvent
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(doorAccessEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDoorAccessEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(doorAccessEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DoorAccessEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDoorAccessEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        doorAccessEvent.setId(longCount.incrementAndGet());

        // Create the DoorAccessEvent
        DoorAccessEventDTO doorAccessEventDTO = doorAccessEventMapper.toDto(doorAccessEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDoorAccessEventMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(doorAccessEventDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DoorAccessEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDoorAccessEvent() throws Exception {
        // Initialize the database
        insertedDoorAccessEvent = doorAccessEventRepository.saveAndFlush(doorAccessEvent);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the doorAccessEvent
        restDoorAccessEventMockMvc
            .perform(delete(ENTITY_API_URL_ID, doorAccessEvent.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return doorAccessEventRepository.count();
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

    protected DoorAccessEvent getPersistedDoorAccessEvent(DoorAccessEvent doorAccessEvent) {
        return doorAccessEventRepository.findById(doorAccessEvent.getId()).orElseThrow();
    }

    protected void assertPersistedDoorAccessEventToMatchAllProperties(DoorAccessEvent expectedDoorAccessEvent) {
        assertDoorAccessEventAllPropertiesEquals(expectedDoorAccessEvent, getPersistedDoorAccessEvent(expectedDoorAccessEvent));
    }

    protected void assertPersistedDoorAccessEventToMatchUpdatableProperties(DoorAccessEvent expectedDoorAccessEvent) {
        assertDoorAccessEventAllUpdatablePropertiesEquals(expectedDoorAccessEvent, getPersistedDoorAccessEvent(expectedDoorAccessEvent));
    }
}
