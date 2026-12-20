package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.RfidTagAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.RfidTag;
import com.ocmms.cmms.domain.Warehouse;
import com.ocmms.cmms.domain.enumeration.RfidEventType;
import com.ocmms.cmms.domain.enumeration.RfidGoodsType;
import com.ocmms.cmms.domain.enumeration.RfidTagStatus;
import com.ocmms.cmms.domain.enumeration.RfidTagType;
import com.ocmms.cmms.domain.enumeration.RfidTrackingStatus;
import com.ocmms.cmms.repository.RfidTagRepository;
import com.ocmms.cmms.service.RfidTagService;
import com.ocmms.cmms.service.dto.RfidTagDTO;
import com.ocmms.cmms.service.mapper.RfidTagMapper;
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
 * Integration tests for the {@link RfidTagResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RfidTagResourceIT {

    private static final String DEFAULT_TAG_UID = "AAAAAAAAAA";
    private static final String UPDATED_TAG_UID = "BBBBBBBBBB";

    private static final String DEFAULT_TID = "AAAAAAAAAA";
    private static final String UPDATED_TID = "BBBBBBBBBB";

    private static final RfidTagType DEFAULT_TAG_TYPE = RfidTagType.UHF;
    private static final RfidTagType UPDATED_TAG_TYPE = RfidTagType.HF;

    private static final RfidGoodsType DEFAULT_GOODS_TYPE = RfidGoodsType.MATERIAL;
    private static final RfidGoodsType UPDATED_GOODS_TYPE = RfidGoodsType.EQUIPMENT;

    private static final String DEFAULT_GOODS_CODE = "AAAAAAAAAA";
    private static final String UPDATED_GOODS_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_GOODS_NAME = "AAAAAAAAAA";
    private static final String UPDATED_GOODS_NAME = "BBBBBBBBBB";

    private static final RfidTagStatus DEFAULT_TAG_STATUS = RfidTagStatus.ACTIVE;
    private static final RfidTagStatus UPDATED_TAG_STATUS = RfidTagStatus.INACTIVE;

    private static final RfidTrackingStatus DEFAULT_TRACKING_STATUS = RfidTrackingStatus.UNKNOWN;
    private static final RfidTrackingStatus UPDATED_TRACKING_STATUS = RfidTrackingStatus.IN_STOCK;

    private static final ZonedDateTime DEFAULT_REGISTERED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_REGISTERED_AT = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_REGISTERED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_LAST_SEEN_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_LAST_SEEN_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_LAST_SEEN_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Integer DEFAULT_LAST_SIGNAL_STRENGTH = 1;
    private static final Integer UPDATED_LAST_SIGNAL_STRENGTH = 2;
    private static final Integer SMALLER_LAST_SIGNAL_STRENGTH = 1 - 1;

    private static final RfidEventType DEFAULT_LAST_EVENT_TYPE = RfidEventType.INVENTORY;
    private static final RfidEventType UPDATED_LAST_EVENT_TYPE = RfidEventType.ENTER;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/rfid-tags";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RfidTagRepository rfidTagRepository;

    @Mock
    private RfidTagRepository rfidTagRepositoryMock;

    @Autowired
    private RfidTagMapper rfidTagMapper;

    @Mock
    private RfidTagService rfidTagServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRfidTagMockMvc;

    private RfidTag rfidTag;

    private RfidTag insertedRfidTag;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RfidTag createEntity() {
        return new RfidTag()
            .tagUid(DEFAULT_TAG_UID)
            .tid(DEFAULT_TID)
            .tagType(DEFAULT_TAG_TYPE)
            .goodsType(DEFAULT_GOODS_TYPE)
            .goodsCode(DEFAULT_GOODS_CODE)
            .goodsName(DEFAULT_GOODS_NAME)
            .tagStatus(DEFAULT_TAG_STATUS)
            .trackingStatus(DEFAULT_TRACKING_STATUS)
            .registeredAt(DEFAULT_REGISTERED_AT)
            .lastSeenAt(DEFAULT_LAST_SEEN_AT)
            .lastSignalStrength(DEFAULT_LAST_SIGNAL_STRENGTH)
            .lastEventType(DEFAULT_LAST_EVENT_TYPE)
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
    public static RfidTag createUpdatedEntity() {
        return new RfidTag()
            .tagUid(UPDATED_TAG_UID)
            .tid(UPDATED_TID)
            .tagType(UPDATED_TAG_TYPE)
            .goodsType(UPDATED_GOODS_TYPE)
            .goodsCode(UPDATED_GOODS_CODE)
            .goodsName(UPDATED_GOODS_NAME)
            .tagStatus(UPDATED_TAG_STATUS)
            .trackingStatus(UPDATED_TRACKING_STATUS)
            .registeredAt(UPDATED_REGISTERED_AT)
            .lastSeenAt(UPDATED_LAST_SEEN_AT)
            .lastSignalStrength(UPDATED_LAST_SIGNAL_STRENGTH)
            .lastEventType(UPDATED_LAST_EVENT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        rfidTag = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedRfidTag != null) {
            rfidTagRepository.delete(insertedRfidTag);
            insertedRfidTag = null;
        }
    }

    @Test
    @Transactional
    void createRfidTag() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RfidTag
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);
        var returnedRfidTagDTO = om.readValue(
            restRfidTagMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RfidTagDTO.class
        );

        // Validate the RfidTag in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRfidTag = rfidTagMapper.toEntity(returnedRfidTagDTO);
        assertRfidTagUpdatableFieldsEquals(returnedRfidTag, getPersistedRfidTag(returnedRfidTag));

        insertedRfidTag = returnedRfidTag;
    }

    @Test
    @Transactional
    void createRfidTagWithExistingId() throws Exception {
        // Create the RfidTag with an existing ID
        rfidTag.setId(1L);
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RfidTag in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTagUidIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidTag.setTagUid(null);

        // Create the RfidTag, which fails.
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTagTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidTag.setTagType(null);

        // Create the RfidTag, which fails.
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGoodsTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidTag.setGoodsType(null);

        // Create the RfidTag, which fails.
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGoodsCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidTag.setGoodsCode(null);

        // Create the RfidTag, which fails.
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGoodsNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidTag.setGoodsName(null);

        // Create the RfidTag, which fails.
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTagStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidTag.setTagStatus(null);

        // Create the RfidTag, which fails.
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTrackingStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidTag.setTrackingStatus(null);

        // Create the RfidTag, which fails.
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRegisteredAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rfidTag.setRegisteredAt(null);

        // Create the RfidTag, which fails.
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        restRfidTagMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRfidTags() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList
        restRfidTagMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rfidTag.getId().intValue())))
            .andExpect(jsonPath("$.[*].tagUid").value(hasItem(DEFAULT_TAG_UID)))
            .andExpect(jsonPath("$.[*].tid").value(hasItem(DEFAULT_TID)))
            .andExpect(jsonPath("$.[*].tagType").value(hasItem(DEFAULT_TAG_TYPE.toString())))
            .andExpect(jsonPath("$.[*].goodsType").value(hasItem(DEFAULT_GOODS_TYPE.toString())))
            .andExpect(jsonPath("$.[*].goodsCode").value(hasItem(DEFAULT_GOODS_CODE)))
            .andExpect(jsonPath("$.[*].goodsName").value(hasItem(DEFAULT_GOODS_NAME)))
            .andExpect(jsonPath("$.[*].tagStatus").value(hasItem(DEFAULT_TAG_STATUS.toString())))
            .andExpect(jsonPath("$.[*].trackingStatus").value(hasItem(DEFAULT_TRACKING_STATUS.toString())))
            .andExpect(jsonPath("$.[*].registeredAt").value(hasItem(sameInstant(DEFAULT_REGISTERED_AT))))
            .andExpect(jsonPath("$.[*].lastSeenAt").value(hasItem(sameInstant(DEFAULT_LAST_SEEN_AT))))
            .andExpect(jsonPath("$.[*].lastSignalStrength").value(hasItem(DEFAULT_LAST_SIGNAL_STRENGTH)))
            .andExpect(jsonPath("$.[*].lastEventType").value(hasItem(DEFAULT_LAST_EVENT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRfidTagsWithEagerRelationshipsIsEnabled() throws Exception {
        when(rfidTagServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRfidTagMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(rfidTagServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRfidTagsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(rfidTagServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRfidTagMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(rfidTagRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRfidTag() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get the rfidTag
        restRfidTagMockMvc
            .perform(get(ENTITY_API_URL_ID, rfidTag.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(rfidTag.getId().intValue()))
            .andExpect(jsonPath("$.tagUid").value(DEFAULT_TAG_UID))
            .andExpect(jsonPath("$.tid").value(DEFAULT_TID))
            .andExpect(jsonPath("$.tagType").value(DEFAULT_TAG_TYPE.toString()))
            .andExpect(jsonPath("$.goodsType").value(DEFAULT_GOODS_TYPE.toString()))
            .andExpect(jsonPath("$.goodsCode").value(DEFAULT_GOODS_CODE))
            .andExpect(jsonPath("$.goodsName").value(DEFAULT_GOODS_NAME))
            .andExpect(jsonPath("$.tagStatus").value(DEFAULT_TAG_STATUS.toString()))
            .andExpect(jsonPath("$.trackingStatus").value(DEFAULT_TRACKING_STATUS.toString()))
            .andExpect(jsonPath("$.registeredAt").value(sameInstant(DEFAULT_REGISTERED_AT)))
            .andExpect(jsonPath("$.lastSeenAt").value(sameInstant(DEFAULT_LAST_SEEN_AT)))
            .andExpect(jsonPath("$.lastSignalStrength").value(DEFAULT_LAST_SIGNAL_STRENGTH))
            .andExpect(jsonPath("$.lastEventType").value(DEFAULT_LAST_EVENT_TYPE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getRfidTagsByIdFiltering() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        Long id = rfidTag.getId();

        defaultRfidTagFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultRfidTagFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultRfidTagFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagUidIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagUid equals to
        defaultRfidTagFiltering("tagUid.equals=" + DEFAULT_TAG_UID, "tagUid.equals=" + UPDATED_TAG_UID);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagUidIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagUid in
        defaultRfidTagFiltering("tagUid.in=" + DEFAULT_TAG_UID + "," + UPDATED_TAG_UID, "tagUid.in=" + UPDATED_TAG_UID);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagUidIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagUid is not null
        defaultRfidTagFiltering("tagUid.specified=true", "tagUid.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagUidContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagUid contains
        defaultRfidTagFiltering("tagUid.contains=" + DEFAULT_TAG_UID, "tagUid.contains=" + UPDATED_TAG_UID);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagUidNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagUid does not contain
        defaultRfidTagFiltering("tagUid.doesNotContain=" + UPDATED_TAG_UID, "tagUid.doesNotContain=" + DEFAULT_TAG_UID);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTidIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tid equals to
        defaultRfidTagFiltering("tid.equals=" + DEFAULT_TID, "tid.equals=" + UPDATED_TID);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTidIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tid in
        defaultRfidTagFiltering("tid.in=" + DEFAULT_TID + "," + UPDATED_TID, "tid.in=" + UPDATED_TID);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTidIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tid is not null
        defaultRfidTagFiltering("tid.specified=true", "tid.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByTidContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tid contains
        defaultRfidTagFiltering("tid.contains=" + DEFAULT_TID, "tid.contains=" + UPDATED_TID);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTidNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tid does not contain
        defaultRfidTagFiltering("tid.doesNotContain=" + UPDATED_TID, "tid.doesNotContain=" + DEFAULT_TID);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagType equals to
        defaultRfidTagFiltering("tagType.equals=" + DEFAULT_TAG_TYPE, "tagType.equals=" + UPDATED_TAG_TYPE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagType in
        defaultRfidTagFiltering("tagType.in=" + DEFAULT_TAG_TYPE + "," + UPDATED_TAG_TYPE, "tagType.in=" + UPDATED_TAG_TYPE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagType is not null
        defaultRfidTagFiltering("tagType.specified=true", "tagType.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsType equals to
        defaultRfidTagFiltering("goodsType.equals=" + DEFAULT_GOODS_TYPE, "goodsType.equals=" + UPDATED_GOODS_TYPE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsType in
        defaultRfidTagFiltering("goodsType.in=" + DEFAULT_GOODS_TYPE + "," + UPDATED_GOODS_TYPE, "goodsType.in=" + UPDATED_GOODS_TYPE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsType is not null
        defaultRfidTagFiltering("goodsType.specified=true", "goodsType.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsCode equals to
        defaultRfidTagFiltering("goodsCode.equals=" + DEFAULT_GOODS_CODE, "goodsCode.equals=" + UPDATED_GOODS_CODE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsCode in
        defaultRfidTagFiltering("goodsCode.in=" + DEFAULT_GOODS_CODE + "," + UPDATED_GOODS_CODE, "goodsCode.in=" + UPDATED_GOODS_CODE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsCode is not null
        defaultRfidTagFiltering("goodsCode.specified=true", "goodsCode.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsCode contains
        defaultRfidTagFiltering("goodsCode.contains=" + DEFAULT_GOODS_CODE, "goodsCode.contains=" + UPDATED_GOODS_CODE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsCode does not contain
        defaultRfidTagFiltering("goodsCode.doesNotContain=" + UPDATED_GOODS_CODE, "goodsCode.doesNotContain=" + DEFAULT_GOODS_CODE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsName equals to
        defaultRfidTagFiltering("goodsName.equals=" + DEFAULT_GOODS_NAME, "goodsName.equals=" + UPDATED_GOODS_NAME);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsName in
        defaultRfidTagFiltering("goodsName.in=" + DEFAULT_GOODS_NAME + "," + UPDATED_GOODS_NAME, "goodsName.in=" + UPDATED_GOODS_NAME);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsName is not null
        defaultRfidTagFiltering("goodsName.specified=true", "goodsName.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsNameContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsName contains
        defaultRfidTagFiltering("goodsName.contains=" + DEFAULT_GOODS_NAME, "goodsName.contains=" + UPDATED_GOODS_NAME);
    }

    @Test
    @Transactional
    void getAllRfidTagsByGoodsNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where goodsName does not contain
        defaultRfidTagFiltering("goodsName.doesNotContain=" + UPDATED_GOODS_NAME, "goodsName.doesNotContain=" + DEFAULT_GOODS_NAME);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagStatus equals to
        defaultRfidTagFiltering("tagStatus.equals=" + DEFAULT_TAG_STATUS, "tagStatus.equals=" + UPDATED_TAG_STATUS);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagStatus in
        defaultRfidTagFiltering("tagStatus.in=" + DEFAULT_TAG_STATUS + "," + UPDATED_TAG_STATUS, "tagStatus.in=" + UPDATED_TAG_STATUS);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTagStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where tagStatus is not null
        defaultRfidTagFiltering("tagStatus.specified=true", "tagStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByTrackingStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where trackingStatus equals to
        defaultRfidTagFiltering("trackingStatus.equals=" + DEFAULT_TRACKING_STATUS, "trackingStatus.equals=" + UPDATED_TRACKING_STATUS);
    }

    @Test
    @Transactional
    void getAllRfidTagsByTrackingStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where trackingStatus in
        defaultRfidTagFiltering(
            "trackingStatus.in=" + DEFAULT_TRACKING_STATUS + "," + UPDATED_TRACKING_STATUS,
            "trackingStatus.in=" + UPDATED_TRACKING_STATUS
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByTrackingStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where trackingStatus is not null
        defaultRfidTagFiltering("trackingStatus.specified=true", "trackingStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByRegisteredAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where registeredAt equals to
        defaultRfidTagFiltering("registeredAt.equals=" + DEFAULT_REGISTERED_AT, "registeredAt.equals=" + UPDATED_REGISTERED_AT);
    }

    @Test
    @Transactional
    void getAllRfidTagsByRegisteredAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where registeredAt in
        defaultRfidTagFiltering(
            "registeredAt.in=" + DEFAULT_REGISTERED_AT + "," + UPDATED_REGISTERED_AT,
            "registeredAt.in=" + UPDATED_REGISTERED_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByRegisteredAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where registeredAt is not null
        defaultRfidTagFiltering("registeredAt.specified=true", "registeredAt.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByRegisteredAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where registeredAt is greater than or equal to
        defaultRfidTagFiltering(
            "registeredAt.greaterThanOrEqual=" + DEFAULT_REGISTERED_AT,
            "registeredAt.greaterThanOrEqual=" + UPDATED_REGISTERED_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByRegisteredAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where registeredAt is less than or equal to
        defaultRfidTagFiltering(
            "registeredAt.lessThanOrEqual=" + DEFAULT_REGISTERED_AT,
            "registeredAt.lessThanOrEqual=" + SMALLER_REGISTERED_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByRegisteredAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where registeredAt is less than
        defaultRfidTagFiltering("registeredAt.lessThan=" + UPDATED_REGISTERED_AT, "registeredAt.lessThan=" + DEFAULT_REGISTERED_AT);
    }

    @Test
    @Transactional
    void getAllRfidTagsByRegisteredAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where registeredAt is greater than
        defaultRfidTagFiltering("registeredAt.greaterThan=" + SMALLER_REGISTERED_AT, "registeredAt.greaterThan=" + DEFAULT_REGISTERED_AT);
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSeenAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSeenAt equals to
        defaultRfidTagFiltering("lastSeenAt.equals=" + DEFAULT_LAST_SEEN_AT, "lastSeenAt.equals=" + UPDATED_LAST_SEEN_AT);
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSeenAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSeenAt in
        defaultRfidTagFiltering(
            "lastSeenAt.in=" + DEFAULT_LAST_SEEN_AT + "," + UPDATED_LAST_SEEN_AT,
            "lastSeenAt.in=" + UPDATED_LAST_SEEN_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSeenAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSeenAt is not null
        defaultRfidTagFiltering("lastSeenAt.specified=true", "lastSeenAt.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSeenAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSeenAt is greater than or equal to
        defaultRfidTagFiltering(
            "lastSeenAt.greaterThanOrEqual=" + DEFAULT_LAST_SEEN_AT,
            "lastSeenAt.greaterThanOrEqual=" + UPDATED_LAST_SEEN_AT
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSeenAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSeenAt is less than or equal to
        defaultRfidTagFiltering("lastSeenAt.lessThanOrEqual=" + DEFAULT_LAST_SEEN_AT, "lastSeenAt.lessThanOrEqual=" + SMALLER_LAST_SEEN_AT);
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSeenAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSeenAt is less than
        defaultRfidTagFiltering("lastSeenAt.lessThan=" + UPDATED_LAST_SEEN_AT, "lastSeenAt.lessThan=" + DEFAULT_LAST_SEEN_AT);
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSeenAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSeenAt is greater than
        defaultRfidTagFiltering("lastSeenAt.greaterThan=" + SMALLER_LAST_SEEN_AT, "lastSeenAt.greaterThan=" + DEFAULT_LAST_SEEN_AT);
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSignalStrengthIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSignalStrength equals to
        defaultRfidTagFiltering(
            "lastSignalStrength.equals=" + DEFAULT_LAST_SIGNAL_STRENGTH,
            "lastSignalStrength.equals=" + UPDATED_LAST_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSignalStrengthIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSignalStrength in
        defaultRfidTagFiltering(
            "lastSignalStrength.in=" + DEFAULT_LAST_SIGNAL_STRENGTH + "," + UPDATED_LAST_SIGNAL_STRENGTH,
            "lastSignalStrength.in=" + UPDATED_LAST_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSignalStrengthIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSignalStrength is not null
        defaultRfidTagFiltering("lastSignalStrength.specified=true", "lastSignalStrength.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSignalStrengthIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSignalStrength is greater than or equal to
        defaultRfidTagFiltering(
            "lastSignalStrength.greaterThanOrEqual=" + DEFAULT_LAST_SIGNAL_STRENGTH,
            "lastSignalStrength.greaterThanOrEqual=" + UPDATED_LAST_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSignalStrengthIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSignalStrength is less than or equal to
        defaultRfidTagFiltering(
            "lastSignalStrength.lessThanOrEqual=" + DEFAULT_LAST_SIGNAL_STRENGTH,
            "lastSignalStrength.lessThanOrEqual=" + SMALLER_LAST_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSignalStrengthIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSignalStrength is less than
        defaultRfidTagFiltering(
            "lastSignalStrength.lessThan=" + UPDATED_LAST_SIGNAL_STRENGTH,
            "lastSignalStrength.lessThan=" + DEFAULT_LAST_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastSignalStrengthIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastSignalStrength is greater than
        defaultRfidTagFiltering(
            "lastSignalStrength.greaterThan=" + SMALLER_LAST_SIGNAL_STRENGTH,
            "lastSignalStrength.greaterThan=" + DEFAULT_LAST_SIGNAL_STRENGTH
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastEventTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastEventType equals to
        defaultRfidTagFiltering("lastEventType.equals=" + DEFAULT_LAST_EVENT_TYPE, "lastEventType.equals=" + UPDATED_LAST_EVENT_TYPE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastEventTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastEventType in
        defaultRfidTagFiltering(
            "lastEventType.in=" + DEFAULT_LAST_EVENT_TYPE + "," + UPDATED_LAST_EVENT_TYPE,
            "lastEventType.in=" + UPDATED_LAST_EVENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastEventTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastEventType is not null
        defaultRfidTagFiltering("lastEventType.specified=true", "lastEventType.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where createdBy equals to
        defaultRfidTagFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidTagsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where createdBy in
        defaultRfidTagFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidTagsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where createdBy is not null
        defaultRfidTagFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where createdBy contains
        defaultRfidTagFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidTagsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where createdBy does not contain
        defaultRfidTagFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRfidTagsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where createdDate equals to
        defaultRfidTagFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllRfidTagsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where createdDate in
        defaultRfidTagFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where createdDate is not null
        defaultRfidTagFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastModifiedBy equals to
        defaultRfidTagFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastModifiedBy in
        defaultRfidTagFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastModifiedBy is not null
        defaultRfidTagFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastModifiedBy contains
        defaultRfidTagFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastModifiedBy does not contain
        defaultRfidTagFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastModifiedDate equals to
        defaultRfidTagFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastModifiedDate in
        defaultRfidTagFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        // Get all the rfidTagList where lastModifiedDate is not null
        defaultRfidTagFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRfidTagsByEquipmentIsEqualToSomething() throws Exception {
        Equipment equipment;
        if (TestUtil.findAll(em, Equipment.class).isEmpty()) {
            rfidTagRepository.saveAndFlush(rfidTag);
            equipment = EquipmentResourceIT.createEntity();
        } else {
            equipment = TestUtil.findAll(em, Equipment.class).getFirst();
        }
        em.persist(equipment);
        em.flush();
        rfidTag.setEquipment(equipment);
        rfidTagRepository.saveAndFlush(rfidTag);
        Long equipmentId = equipment.getId();
        // Get all the rfidTagList where equipment equals to equipmentId
        defaultRfidTagShouldBeFound("equipmentId.equals=" + equipmentId);

        // Get all the rfidTagList where equipment equals to (equipmentId + 1)
        defaultRfidTagShouldNotBeFound("equipmentId.equals=" + (equipmentId + 1));
    }

    @Test
    @Transactional
    void getAllRfidTagsByMaterialInventoryIsEqualToSomething() throws Exception {
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            rfidTagRepository.saveAndFlush(rfidTag);
            materialInventory = MaterialInventoryResourceIT.createEntity();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        em.persist(materialInventory);
        em.flush();
        rfidTag.setMaterialInventory(materialInventory);
        rfidTagRepository.saveAndFlush(rfidTag);
        Long materialInventoryId = materialInventory.getId();
        // Get all the rfidTagList where materialInventory equals to materialInventoryId
        defaultRfidTagShouldBeFound("materialInventoryId.equals=" + materialInventoryId);

        // Get all the rfidTagList where materialInventory equals to (materialInventoryId + 1)
        defaultRfidTagShouldNotBeFound("materialInventoryId.equals=" + (materialInventoryId + 1));
    }

    @Test
    @Transactional
    void getAllRfidTagsByFixedAssetIsEqualToSomething() throws Exception {
        FixedAsset fixedAsset;
        if (TestUtil.findAll(em, FixedAsset.class).isEmpty()) {
            rfidTagRepository.saveAndFlush(rfidTag);
            fixedAsset = FixedAssetResourceIT.createEntity();
        } else {
            fixedAsset = TestUtil.findAll(em, FixedAsset.class).getFirst();
        }
        em.persist(fixedAsset);
        em.flush();
        rfidTag.setFixedAsset(fixedAsset);
        rfidTagRepository.saveAndFlush(rfidTag);
        Long fixedAssetId = fixedAsset.getId();
        // Get all the rfidTagList where fixedAsset equals to fixedAssetId
        defaultRfidTagShouldBeFound("fixedAssetId.equals=" + fixedAssetId);

        // Get all the rfidTagList where fixedAsset equals to (fixedAssetId + 1)
        defaultRfidTagShouldNotBeFound("fixedAssetId.equals=" + (fixedAssetId + 1));
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastKnownFunctionalLocationIsEqualToSomething() throws Exception {
        FunctionalLocation lastKnownFunctionalLocation;
        if (TestUtil.findAll(em, FunctionalLocation.class).isEmpty()) {
            rfidTagRepository.saveAndFlush(rfidTag);
            lastKnownFunctionalLocation = FunctionalLocationResourceIT.createEntity();
        } else {
            lastKnownFunctionalLocation = TestUtil.findAll(em, FunctionalLocation.class).getFirst();
        }
        em.persist(lastKnownFunctionalLocation);
        em.flush();
        rfidTag.setLastKnownFunctionalLocation(lastKnownFunctionalLocation);
        rfidTagRepository.saveAndFlush(rfidTag);
        Long lastKnownFunctionalLocationId = lastKnownFunctionalLocation.getId();
        // Get all the rfidTagList where lastKnownFunctionalLocation equals to lastKnownFunctionalLocationId
        defaultRfidTagShouldBeFound("lastKnownFunctionalLocationId.equals=" + lastKnownFunctionalLocationId);

        // Get all the rfidTagList where lastKnownFunctionalLocation equals to (lastKnownFunctionalLocationId + 1)
        defaultRfidTagShouldNotBeFound("lastKnownFunctionalLocationId.equals=" + (lastKnownFunctionalLocationId + 1));
    }

    @Test
    @Transactional
    void getAllRfidTagsByLastKnownWarehouseIsEqualToSomething() throws Exception {
        Warehouse lastKnownWarehouse;
        if (TestUtil.findAll(em, Warehouse.class).isEmpty()) {
            rfidTagRepository.saveAndFlush(rfidTag);
            lastKnownWarehouse = WarehouseResourceIT.createEntity();
        } else {
            lastKnownWarehouse = TestUtil.findAll(em, Warehouse.class).getFirst();
        }
        em.persist(lastKnownWarehouse);
        em.flush();
        rfidTag.setLastKnownWarehouse(lastKnownWarehouse);
        rfidTagRepository.saveAndFlush(rfidTag);
        Long lastKnownWarehouseId = lastKnownWarehouse.getId();
        // Get all the rfidTagList where lastKnownWarehouse equals to lastKnownWarehouseId
        defaultRfidTagShouldBeFound("lastKnownWarehouseId.equals=" + lastKnownWarehouseId);

        // Get all the rfidTagList where lastKnownWarehouse equals to (lastKnownWarehouseId + 1)
        defaultRfidTagShouldNotBeFound("lastKnownWarehouseId.equals=" + (lastKnownWarehouseId + 1));
    }

    private void defaultRfidTagFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultRfidTagShouldBeFound(shouldBeFound);
        defaultRfidTagShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRfidTagShouldBeFound(String filter) throws Exception {
        restRfidTagMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rfidTag.getId().intValue())))
            .andExpect(jsonPath("$.[*].tagUid").value(hasItem(DEFAULT_TAG_UID)))
            .andExpect(jsonPath("$.[*].tid").value(hasItem(DEFAULT_TID)))
            .andExpect(jsonPath("$.[*].tagType").value(hasItem(DEFAULT_TAG_TYPE.toString())))
            .andExpect(jsonPath("$.[*].goodsType").value(hasItem(DEFAULT_GOODS_TYPE.toString())))
            .andExpect(jsonPath("$.[*].goodsCode").value(hasItem(DEFAULT_GOODS_CODE)))
            .andExpect(jsonPath("$.[*].goodsName").value(hasItem(DEFAULT_GOODS_NAME)))
            .andExpect(jsonPath("$.[*].tagStatus").value(hasItem(DEFAULT_TAG_STATUS.toString())))
            .andExpect(jsonPath("$.[*].trackingStatus").value(hasItem(DEFAULT_TRACKING_STATUS.toString())))
            .andExpect(jsonPath("$.[*].registeredAt").value(hasItem(sameInstant(DEFAULT_REGISTERED_AT))))
            .andExpect(jsonPath("$.[*].lastSeenAt").value(hasItem(sameInstant(DEFAULT_LAST_SEEN_AT))))
            .andExpect(jsonPath("$.[*].lastSignalStrength").value(hasItem(DEFAULT_LAST_SIGNAL_STRENGTH)))
            .andExpect(jsonPath("$.[*].lastEventType").value(hasItem(DEFAULT_LAST_EVENT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restRfidTagMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRfidTagShouldNotBeFound(String filter) throws Exception {
        restRfidTagMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRfidTagMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRfidTag() throws Exception {
        // Get the rfidTag
        restRfidTagMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRfidTag() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidTag
        RfidTag updatedRfidTag = rfidTagRepository.findById(rfidTag.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRfidTag are not directly saved in db
        em.detach(updatedRfidTag);
        updatedRfidTag
            .tagUid(UPDATED_TAG_UID)
            .tid(UPDATED_TID)
            .tagType(UPDATED_TAG_TYPE)
            .goodsType(UPDATED_GOODS_TYPE)
            .goodsCode(UPDATED_GOODS_CODE)
            .goodsName(UPDATED_GOODS_NAME)
            .tagStatus(UPDATED_TAG_STATUS)
            .trackingStatus(UPDATED_TRACKING_STATUS)
            .registeredAt(UPDATED_REGISTERED_AT)
            .lastSeenAt(UPDATED_LAST_SEEN_AT)
            .lastSignalStrength(UPDATED_LAST_SIGNAL_STRENGTH)
            .lastEventType(UPDATED_LAST_EVENT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(updatedRfidTag);

        restRfidTagMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rfidTagDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO))
            )
            .andExpect(status().isOk());

        // Validate the RfidTag in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRfidTagToMatchAllProperties(updatedRfidTag);
    }

    @Test
    @Transactional
    void putNonExistingRfidTag() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidTag.setId(longCount.incrementAndGet());

        // Create the RfidTag
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRfidTagMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rfidTagDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidTag in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRfidTag() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidTag.setId(longCount.incrementAndGet());

        // Create the RfidTag
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidTagMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rfidTagDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidTag in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRfidTag() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidTag.setId(longCount.incrementAndGet());

        // Create the RfidTag
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidTagMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RfidTag in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRfidTagWithPatch() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidTag using partial update
        RfidTag partialUpdatedRfidTag = new RfidTag();
        partialUpdatedRfidTag.setId(rfidTag.getId());

        partialUpdatedRfidTag
            .tagType(UPDATED_TAG_TYPE)
            .goodsCode(UPDATED_GOODS_CODE)
            .goodsName(UPDATED_GOODS_NAME)
            .tagStatus(UPDATED_TAG_STATUS)
            .trackingStatus(UPDATED_TRACKING_STATUS)
            .registeredAt(UPDATED_REGISTERED_AT)
            .lastSignalStrength(UPDATED_LAST_SIGNAL_STRENGTH)
            .lastEventType(UPDATED_LAST_EVENT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restRfidTagMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRfidTag.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRfidTag))
            )
            .andExpect(status().isOk());

        // Validate the RfidTag in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRfidTagUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedRfidTag, rfidTag), getPersistedRfidTag(rfidTag));
    }

    @Test
    @Transactional
    void fullUpdateRfidTagWithPatch() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rfidTag using partial update
        RfidTag partialUpdatedRfidTag = new RfidTag();
        partialUpdatedRfidTag.setId(rfidTag.getId());

        partialUpdatedRfidTag
            .tagUid(UPDATED_TAG_UID)
            .tid(UPDATED_TID)
            .tagType(UPDATED_TAG_TYPE)
            .goodsType(UPDATED_GOODS_TYPE)
            .goodsCode(UPDATED_GOODS_CODE)
            .goodsName(UPDATED_GOODS_NAME)
            .tagStatus(UPDATED_TAG_STATUS)
            .trackingStatus(UPDATED_TRACKING_STATUS)
            .registeredAt(UPDATED_REGISTERED_AT)
            .lastSeenAt(UPDATED_LAST_SEEN_AT)
            .lastSignalStrength(UPDATED_LAST_SIGNAL_STRENGTH)
            .lastEventType(UPDATED_LAST_EVENT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restRfidTagMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRfidTag.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRfidTag))
            )
            .andExpect(status().isOk());

        // Validate the RfidTag in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRfidTagUpdatableFieldsEquals(partialUpdatedRfidTag, getPersistedRfidTag(partialUpdatedRfidTag));
    }

    @Test
    @Transactional
    void patchNonExistingRfidTag() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidTag.setId(longCount.incrementAndGet());

        // Create the RfidTag
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRfidTagMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, rfidTagDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rfidTagDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidTag in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRfidTag() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidTag.setId(longCount.incrementAndGet());

        // Create the RfidTag
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidTagMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rfidTagDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RfidTag in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRfidTag() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rfidTag.setId(longCount.incrementAndGet());

        // Create the RfidTag
        RfidTagDTO rfidTagDTO = rfidTagMapper.toDto(rfidTag);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRfidTagMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(rfidTagDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RfidTag in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRfidTag() throws Exception {
        // Initialize the database
        insertedRfidTag = rfidTagRepository.saveAndFlush(rfidTag);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the rfidTag
        restRfidTagMockMvc
            .perform(delete(ENTITY_API_URL_ID, rfidTag.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return rfidTagRepository.count();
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

    protected RfidTag getPersistedRfidTag(RfidTag rfidTag) {
        return rfidTagRepository.findById(rfidTag.getId()).orElseThrow();
    }

    protected void assertPersistedRfidTagToMatchAllProperties(RfidTag expectedRfidTag) {
        assertRfidTagAllPropertiesEquals(expectedRfidTag, getPersistedRfidTag(expectedRfidTag));
    }

    protected void assertPersistedRfidTagToMatchUpdatableProperties(RfidTag expectedRfidTag) {
        assertRfidTagAllUpdatablePropertiesEquals(expectedRfidTag, getPersistedRfidTag(expectedRfidTag));
    }
}
