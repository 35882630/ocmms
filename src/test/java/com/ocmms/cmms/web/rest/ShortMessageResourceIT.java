package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ShortMessageAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ShortMessage;
import com.ocmms.cmms.domain.enumeration.MessageType;
import com.ocmms.cmms.repository.ShortMessageRepository;
import com.ocmms.cmms.service.ShortMessageService;
import com.ocmms.cmms.service.dto.ShortMessageDTO;
import com.ocmms.cmms.service.mapper.ShortMessageMapper;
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
 * Integration tests for the {@link ShortMessageResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ShortMessageResourceIT {

    private static final String DEFAULT_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_MESSAGE = "BBBBBBBBBB";

    private static final MessageType DEFAULT_MESSAGE_TYPE = MessageType.ALARM;
    private static final MessageType UPDATED_MESSAGE_TYPE = MessageType.NOTICE;

    private static final Boolean DEFAULT_ENABLED = false;
    private static final Boolean UPDATED_ENABLED = true;

    private static final ZonedDateTime DEFAULT_START_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_START_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_START_DAY = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_END_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_END_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_END_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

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

    private static final String ENTITY_API_URL = "/api/short-messages";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ShortMessageRepository shortMessageRepository;

    @Mock
    private ShortMessageRepository shortMessageRepositoryMock;

    @Autowired
    private ShortMessageMapper shortMessageMapper;

    @Mock
    private ShortMessageService shortMessageServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restShortMessageMockMvc;

    private ShortMessage shortMessage;

    private ShortMessage insertedShortMessage;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ShortMessage createEntity() {
        return new ShortMessage()
            .message(DEFAULT_MESSAGE)
            .messageType(DEFAULT_MESSAGE_TYPE)
            .enabled(DEFAULT_ENABLED)
            .startDay(DEFAULT_START_DAY)
            .endDate(DEFAULT_END_DATE)
            .memo(DEFAULT_MEMO)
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
    public static ShortMessage createUpdatedEntity() {
        return new ShortMessage()
            .message(UPDATED_MESSAGE)
            .messageType(UPDATED_MESSAGE_TYPE)
            .enabled(UPDATED_ENABLED)
            .startDay(UPDATED_START_DAY)
            .endDate(UPDATED_END_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        shortMessage = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedShortMessage != null) {
            shortMessageRepository.delete(insertedShortMessage);
            insertedShortMessage = null;
        }
    }

    @Test
    @Transactional
    void createShortMessage() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ShortMessage
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(shortMessage);
        var returnedShortMessageDTO = om.readValue(
            restShortMessageMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shortMessageDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ShortMessageDTO.class
        );

        // Validate the ShortMessage in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedShortMessage = shortMessageMapper.toEntity(returnedShortMessageDTO);
        assertShortMessageUpdatableFieldsEquals(returnedShortMessage, getPersistedShortMessage(returnedShortMessage));

        insertedShortMessage = returnedShortMessage;
    }

    @Test
    @Transactional
    void createShortMessageWithExistingId() throws Exception {
        // Create the ShortMessage with an existing ID
        shortMessage.setId(1L);
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(shortMessage);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restShortMessageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shortMessageDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ShortMessage in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllShortMessages() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList
        restShortMessageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(shortMessage.getId().intValue())))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].messageType").value(hasItem(DEFAULT_MESSAGE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].startDay").value(hasItem(sameInstant(DEFAULT_START_DAY))))
            .andExpect(jsonPath("$.[*].endDate").value(hasItem(sameInstant(DEFAULT_END_DATE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllShortMessagesWithEagerRelationshipsIsEnabled() throws Exception {
        when(shortMessageServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restShortMessageMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(shortMessageServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllShortMessagesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(shortMessageServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restShortMessageMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(shortMessageRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getShortMessage() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get the shortMessage
        restShortMessageMockMvc
            .perform(get(ENTITY_API_URL_ID, shortMessage.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(shortMessage.getId().intValue()))
            .andExpect(jsonPath("$.message").value(DEFAULT_MESSAGE))
            .andExpect(jsonPath("$.messageType").value(DEFAULT_MESSAGE_TYPE.toString()))
            .andExpect(jsonPath("$.enabled").value(DEFAULT_ENABLED))
            .andExpect(jsonPath("$.startDay").value(sameInstant(DEFAULT_START_DAY)))
            .andExpect(jsonPath("$.endDate").value(sameInstant(DEFAULT_END_DATE)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getShortMessagesByIdFiltering() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        Long id = shortMessage.getId();

        defaultShortMessageFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultShortMessageFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultShortMessageFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMessageIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where message equals to
        defaultShortMessageFiltering("message.equals=" + DEFAULT_MESSAGE, "message.equals=" + UPDATED_MESSAGE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMessageIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where message in
        defaultShortMessageFiltering("message.in=" + DEFAULT_MESSAGE + "," + UPDATED_MESSAGE, "message.in=" + UPDATED_MESSAGE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMessageIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where message is not null
        defaultShortMessageFiltering("message.specified=true", "message.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByMessageContainsSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where message contains
        defaultShortMessageFiltering("message.contains=" + DEFAULT_MESSAGE, "message.contains=" + UPDATED_MESSAGE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMessageNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where message does not contain
        defaultShortMessageFiltering("message.doesNotContain=" + UPDATED_MESSAGE, "message.doesNotContain=" + DEFAULT_MESSAGE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMessageTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where messageType equals to
        defaultShortMessageFiltering("messageType.equals=" + DEFAULT_MESSAGE_TYPE, "messageType.equals=" + UPDATED_MESSAGE_TYPE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMessageTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where messageType in
        defaultShortMessageFiltering(
            "messageType.in=" + DEFAULT_MESSAGE_TYPE + "," + UPDATED_MESSAGE_TYPE,
            "messageType.in=" + UPDATED_MESSAGE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByMessageTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where messageType is not null
        defaultShortMessageFiltering("messageType.specified=true", "messageType.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByEnabledIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where enabled equals to
        defaultShortMessageFiltering("enabled.equals=" + DEFAULT_ENABLED, "enabled.equals=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllShortMessagesByEnabledIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where enabled in
        defaultShortMessageFiltering("enabled.in=" + DEFAULT_ENABLED + "," + UPDATED_ENABLED, "enabled.in=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllShortMessagesByEnabledIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where enabled is not null
        defaultShortMessageFiltering("enabled.specified=true", "enabled.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByStartDayIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where startDay equals to
        defaultShortMessageFiltering("startDay.equals=" + DEFAULT_START_DAY, "startDay.equals=" + UPDATED_START_DAY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByStartDayIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where startDay in
        defaultShortMessageFiltering("startDay.in=" + DEFAULT_START_DAY + "," + UPDATED_START_DAY, "startDay.in=" + UPDATED_START_DAY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByStartDayIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where startDay is not null
        defaultShortMessageFiltering("startDay.specified=true", "startDay.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByStartDayIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where startDay is greater than or equal to
        defaultShortMessageFiltering(
            "startDay.greaterThanOrEqual=" + DEFAULT_START_DAY,
            "startDay.greaterThanOrEqual=" + UPDATED_START_DAY
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByStartDayIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where startDay is less than or equal to
        defaultShortMessageFiltering("startDay.lessThanOrEqual=" + DEFAULT_START_DAY, "startDay.lessThanOrEqual=" + SMALLER_START_DAY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByStartDayIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where startDay is less than
        defaultShortMessageFiltering("startDay.lessThan=" + UPDATED_START_DAY, "startDay.lessThan=" + DEFAULT_START_DAY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByStartDayIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where startDay is greater than
        defaultShortMessageFiltering("startDay.greaterThan=" + SMALLER_START_DAY, "startDay.greaterThan=" + DEFAULT_START_DAY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByEndDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where endDate equals to
        defaultShortMessageFiltering("endDate.equals=" + DEFAULT_END_DATE, "endDate.equals=" + UPDATED_END_DATE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByEndDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where endDate in
        defaultShortMessageFiltering("endDate.in=" + DEFAULT_END_DATE + "," + UPDATED_END_DATE, "endDate.in=" + UPDATED_END_DATE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByEndDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where endDate is not null
        defaultShortMessageFiltering("endDate.specified=true", "endDate.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByEndDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where endDate is greater than or equal to
        defaultShortMessageFiltering("endDate.greaterThanOrEqual=" + DEFAULT_END_DATE, "endDate.greaterThanOrEqual=" + UPDATED_END_DATE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByEndDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where endDate is less than or equal to
        defaultShortMessageFiltering("endDate.lessThanOrEqual=" + DEFAULT_END_DATE, "endDate.lessThanOrEqual=" + SMALLER_END_DATE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByEndDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where endDate is less than
        defaultShortMessageFiltering("endDate.lessThan=" + UPDATED_END_DATE, "endDate.lessThan=" + DEFAULT_END_DATE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByEndDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where endDate is greater than
        defaultShortMessageFiltering("endDate.greaterThan=" + SMALLER_END_DATE, "endDate.greaterThan=" + DEFAULT_END_DATE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where memo equals to
        defaultShortMessageFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where memo in
        defaultShortMessageFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where memo is not null
        defaultShortMessageFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where memo contains
        defaultShortMessageFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllShortMessagesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where memo does not contain
        defaultShortMessageFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllShortMessagesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where createdBy equals to
        defaultShortMessageFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where createdBy in
        defaultShortMessageFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where createdBy is not null
        defaultShortMessageFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where createdBy contains
        defaultShortMessageFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where createdBy does not contain
        defaultShortMessageFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllShortMessagesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where createdDate equals to
        defaultShortMessageFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllShortMessagesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where createdDate in
        defaultShortMessageFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where createdDate is not null
        defaultShortMessageFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where lastModifiedBy equals to
        defaultShortMessageFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where lastModifiedBy in
        defaultShortMessageFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where lastModifiedBy is not null
        defaultShortMessageFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where lastModifiedBy contains
        defaultShortMessageFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where lastModifiedBy does not contain
        defaultShortMessageFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where lastModifiedDate equals to
        defaultShortMessageFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where lastModifiedDate in
        defaultShortMessageFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllShortMessagesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        // Get all the shortMessageList where lastModifiedDate is not null
        defaultShortMessageFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllShortMessagesBySubmitterIsEqualToSomething() throws Exception {
        OrganizationMember submitter;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            shortMessageRepository.saveAndFlush(shortMessage);
            submitter = OrganizationMemberResourceIT.createEntity();
        } else {
            submitter = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(submitter);
        em.flush();
        shortMessage.setSubmitter(submitter);
        shortMessageRepository.saveAndFlush(shortMessage);
        Long submitterId = submitter.getId();
        // Get all the shortMessageList where submitter equals to submitterId
        defaultShortMessageShouldBeFound("submitterId.equals=" + submitterId);

        // Get all the shortMessageList where submitter equals to (submitterId + 1)
        defaultShortMessageShouldNotBeFound("submitterId.equals=" + (submitterId + 1));
    }

    @Test
    @Transactional
    void getAllShortMessagesByApproverIsEqualToSomething() throws Exception {
        OrganizationMember approver;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            shortMessageRepository.saveAndFlush(shortMessage);
            approver = OrganizationMemberResourceIT.createEntity();
        } else {
            approver = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approver);
        em.flush();
        shortMessage.setApprover(approver);
        shortMessageRepository.saveAndFlush(shortMessage);
        Long approverId = approver.getId();
        // Get all the shortMessageList where approver equals to approverId
        defaultShortMessageShouldBeFound("approverId.equals=" + approverId);

        // Get all the shortMessageList where approver equals to (approverId + 1)
        defaultShortMessageShouldNotBeFound("approverId.equals=" + (approverId + 1));
    }

    private void defaultShortMessageFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultShortMessageShouldBeFound(shouldBeFound);
        defaultShortMessageShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultShortMessageShouldBeFound(String filter) throws Exception {
        restShortMessageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(shortMessage.getId().intValue())))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].messageType").value(hasItem(DEFAULT_MESSAGE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].startDay").value(hasItem(sameInstant(DEFAULT_START_DAY))))
            .andExpect(jsonPath("$.[*].endDate").value(hasItem(sameInstant(DEFAULT_END_DATE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restShortMessageMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultShortMessageShouldNotBeFound(String filter) throws Exception {
        restShortMessageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restShortMessageMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingShortMessage() throws Exception {
        // Get the shortMessage
        restShortMessageMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingShortMessage() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shortMessage
        ShortMessage updatedShortMessage = shortMessageRepository.findById(shortMessage.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedShortMessage are not directly saved in db
        em.detach(updatedShortMessage);
        updatedShortMessage
            .message(UPDATED_MESSAGE)
            .messageType(UPDATED_MESSAGE_TYPE)
            .enabled(UPDATED_ENABLED)
            .startDay(UPDATED_START_DAY)
            .endDate(UPDATED_END_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(updatedShortMessage);

        restShortMessageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, shortMessageDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(shortMessageDTO))
            )
            .andExpect(status().isOk());

        // Validate the ShortMessage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedShortMessageToMatchAllProperties(updatedShortMessage);
    }

    @Test
    @Transactional
    void putNonExistingShortMessage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shortMessage.setId(longCount.incrementAndGet());

        // Create the ShortMessage
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(shortMessage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restShortMessageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, shortMessageDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(shortMessageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ShortMessage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchShortMessage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shortMessage.setId(longCount.incrementAndGet());

        // Create the ShortMessage
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(shortMessage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShortMessageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(shortMessageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ShortMessage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamShortMessage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shortMessage.setId(longCount.incrementAndGet());

        // Create the ShortMessage
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(shortMessage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShortMessageMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shortMessageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ShortMessage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateShortMessageWithPatch() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shortMessage using partial update
        ShortMessage partialUpdatedShortMessage = new ShortMessage();
        partialUpdatedShortMessage.setId(shortMessage.getId());

        partialUpdatedShortMessage.startDay(UPDATED_START_DAY).lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restShortMessageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedShortMessage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedShortMessage))
            )
            .andExpect(status().isOk());

        // Validate the ShortMessage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertShortMessageUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedShortMessage, shortMessage),
            getPersistedShortMessage(shortMessage)
        );
    }

    @Test
    @Transactional
    void fullUpdateShortMessageWithPatch() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shortMessage using partial update
        ShortMessage partialUpdatedShortMessage = new ShortMessage();
        partialUpdatedShortMessage.setId(shortMessage.getId());

        partialUpdatedShortMessage
            .message(UPDATED_MESSAGE)
            .messageType(UPDATED_MESSAGE_TYPE)
            .enabled(UPDATED_ENABLED)
            .startDay(UPDATED_START_DAY)
            .endDate(UPDATED_END_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restShortMessageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedShortMessage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedShortMessage))
            )
            .andExpect(status().isOk());

        // Validate the ShortMessage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertShortMessageUpdatableFieldsEquals(partialUpdatedShortMessage, getPersistedShortMessage(partialUpdatedShortMessage));
    }

    @Test
    @Transactional
    void patchNonExistingShortMessage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shortMessage.setId(longCount.incrementAndGet());

        // Create the ShortMessage
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(shortMessage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restShortMessageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, shortMessageDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(shortMessageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ShortMessage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchShortMessage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shortMessage.setId(longCount.incrementAndGet());

        // Create the ShortMessage
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(shortMessage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShortMessageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(shortMessageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ShortMessage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamShortMessage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shortMessage.setId(longCount.incrementAndGet());

        // Create the ShortMessage
        ShortMessageDTO shortMessageDTO = shortMessageMapper.toDto(shortMessage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShortMessageMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(shortMessageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ShortMessage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteShortMessage() throws Exception {
        // Initialize the database
        insertedShortMessage = shortMessageRepository.saveAndFlush(shortMessage);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the shortMessage
        restShortMessageMockMvc
            .perform(delete(ENTITY_API_URL_ID, shortMessage.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return shortMessageRepository.count();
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

    protected ShortMessage getPersistedShortMessage(ShortMessage shortMessage) {
        return shortMessageRepository.findById(shortMessage.getId()).orElseThrow();
    }

    protected void assertPersistedShortMessageToMatchAllProperties(ShortMessage expectedShortMessage) {
        assertShortMessageAllPropertiesEquals(expectedShortMessage, getPersistedShortMessage(expectedShortMessage));
    }

    protected void assertPersistedShortMessageToMatchUpdatableProperties(ShortMessage expectedShortMessage) {
        assertShortMessageAllUpdatablePropertiesEquals(expectedShortMessage, getPersistedShortMessage(expectedShortMessage));
    }
}
