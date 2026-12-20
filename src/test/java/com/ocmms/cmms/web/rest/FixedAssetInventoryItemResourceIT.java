package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.FixedAssetInventoryItemAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.domain.FixedAssetInventory;
import com.ocmms.cmms.domain.FixedAssetInventoryItem;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.RfidTag;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryMethod;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryResult;
import com.ocmms.cmms.domain.enumeration.FixedAssetObservedCondition;
import com.ocmms.cmms.repository.FixedAssetInventoryItemRepository;
import com.ocmms.cmms.service.dto.FixedAssetInventoryItemDTO;
import com.ocmms.cmms.service.mapper.FixedAssetInventoryItemMapper;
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
 * Integration tests for the {@link FixedAssetInventoryItemResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FixedAssetInventoryItemResourceIT {

    private static final Integer DEFAULT_LINE_NUMBER = 1;
    private static final Integer UPDATED_LINE_NUMBER = 2;
    private static final Integer SMALLER_LINE_NUMBER = 1 - 1;

    private static final FixedAssetInventoryResult DEFAULT_RESULT_STATUS = FixedAssetInventoryResult.PENDING;
    private static final FixedAssetInventoryResult UPDATED_RESULT_STATUS = FixedAssetInventoryResult.MATCHED;

    private static final FixedAssetInventoryMethod DEFAULT_INVENTORY_METHOD = FixedAssetInventoryMethod.MANUAL;
    private static final FixedAssetInventoryMethod UPDATED_INVENTORY_METHOD = FixedAssetInventoryMethod.BARCODE;

    private static final String DEFAULT_EXPECTED_DEPARTMENT = "AAAAAAAAAA";
    private static final String UPDATED_EXPECTED_DEPARTMENT = "BBBBBBBBBB";

    private static final String DEFAULT_ACTUAL_DEPARTMENT = "AAAAAAAAAA";
    private static final String UPDATED_ACTUAL_DEPARTMENT = "BBBBBBBBBB";

    private static final String DEFAULT_EXPECTED_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_EXPECTED_LOCATION = "BBBBBBBBBB";

    private static final String DEFAULT_ACTUAL_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_ACTUAL_LOCATION = "BBBBBBBBBB";

    private static final String DEFAULT_EXPECTED_ROOM = "AAAAAAAAAA";
    private static final String UPDATED_EXPECTED_ROOM = "BBBBBBBBBB";

    private static final String DEFAULT_ACTUAL_ROOM = "AAAAAAAAAA";
    private static final String UPDATED_ACTUAL_ROOM = "BBBBBBBBBB";

    private static final String DEFAULT_EXPECTED_CUSTODIAN = "AAAAAAAAAA";
    private static final String UPDATED_EXPECTED_CUSTODIAN = "BBBBBBBBBB";

    private static final String DEFAULT_ACTUAL_CUSTODIAN = "AAAAAAAAAA";
    private static final String UPDATED_ACTUAL_CUSTODIAN = "BBBBBBBBBB";

    private static final String DEFAULT_EXPECTED_ASSET_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_EXPECTED_ASSET_STATUS = "BBBBBBBBBB";

    private static final String DEFAULT_OBSERVED_ASSET_CODE = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVED_ASSET_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_OBSERVED_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_OBSERVED_SERIAL_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVED_SERIAL_NUMBER = "BBBBBBBBBB";

    private static final FixedAssetObservedCondition DEFAULT_OBSERVED_CONDITION = FixedAssetObservedCondition.UNKNOWN;
    private static final FixedAssetObservedCondition UPDATED_OBSERVED_CONDITION = FixedAssetObservedCondition.GOOD;

    private static final Boolean DEFAULT_LOCATION_MATCHES = false;
    private static final Boolean UPDATED_LOCATION_MATCHES = true;

    private static final Boolean DEFAULT_CUSTODIAN_MATCHES = false;
    private static final Boolean UPDATED_CUSTODIAN_MATCHES = true;

    private static final Boolean DEFAULT_CONDITION_MATCHES = false;
    private static final Boolean UPDATED_CONDITION_MATCHES = true;

    private static final Boolean DEFAULT_TAG_VERIFIED = false;
    private static final Boolean UPDATED_TAG_VERIFIED = true;

    private static final ZonedDateTime DEFAULT_COUNTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_COUNTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_COUNTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/fixed-asset-inventory-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FixedAssetInventoryItemRepository fixedAssetInventoryItemRepository;

    @Mock
    private FixedAssetInventoryItemRepository fixedAssetInventoryItemRepositoryMock;

    @Autowired
    private FixedAssetInventoryItemMapper fixedAssetInventoryItemMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFixedAssetInventoryItemMockMvc;

    private FixedAssetInventoryItem fixedAssetInventoryItem;

    private FixedAssetInventoryItem insertedFixedAssetInventoryItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FixedAssetInventoryItem createEntity(EntityManager em) {
        FixedAssetInventoryItem fixedAssetInventoryItem = new FixedAssetInventoryItem()
            .lineNumber(DEFAULT_LINE_NUMBER)
            .resultStatus(DEFAULT_RESULT_STATUS)
            .inventoryMethod(DEFAULT_INVENTORY_METHOD)
            .expectedDepartment(DEFAULT_EXPECTED_DEPARTMENT)
            .actualDepartment(DEFAULT_ACTUAL_DEPARTMENT)
            .expectedLocation(DEFAULT_EXPECTED_LOCATION)
            .actualLocation(DEFAULT_ACTUAL_LOCATION)
            .expectedRoom(DEFAULT_EXPECTED_ROOM)
            .actualRoom(DEFAULT_ACTUAL_ROOM)
            .expectedCustodian(DEFAULT_EXPECTED_CUSTODIAN)
            .actualCustodian(DEFAULT_ACTUAL_CUSTODIAN)
            .expectedAssetStatus(DEFAULT_EXPECTED_ASSET_STATUS)
            .observedAssetCode(DEFAULT_OBSERVED_ASSET_CODE)
            .observedDescription(DEFAULT_OBSERVED_DESCRIPTION)
            .observedSerialNumber(DEFAULT_OBSERVED_SERIAL_NUMBER)
            .observedCondition(DEFAULT_OBSERVED_CONDITION)
            .locationMatches(DEFAULT_LOCATION_MATCHES)
            .custodianMatches(DEFAULT_CUSTODIAN_MATCHES)
            .conditionMatches(DEFAULT_CONDITION_MATCHES)
            .tagVerified(DEFAULT_TAG_VERIFIED)
            .countedAt(DEFAULT_COUNTED_AT)
            .notes(DEFAULT_NOTES)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        FixedAssetInventory fixedAssetInventory;
        if (TestUtil.findAll(em, FixedAssetInventory.class).isEmpty()) {
            fixedAssetInventory = FixedAssetInventoryResourceIT.createEntity();
            em.persist(fixedAssetInventory);
            em.flush();
        } else {
            fixedAssetInventory = TestUtil.findAll(em, FixedAssetInventory.class).getFirst();
        }
        fixedAssetInventoryItem.setInventory(fixedAssetInventory);
        return fixedAssetInventoryItem;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FixedAssetInventoryItem createUpdatedEntity(EntityManager em) {
        FixedAssetInventoryItem updatedFixedAssetInventoryItem = new FixedAssetInventoryItem()
            .lineNumber(UPDATED_LINE_NUMBER)
            .resultStatus(UPDATED_RESULT_STATUS)
            .inventoryMethod(UPDATED_INVENTORY_METHOD)
            .expectedDepartment(UPDATED_EXPECTED_DEPARTMENT)
            .actualDepartment(UPDATED_ACTUAL_DEPARTMENT)
            .expectedLocation(UPDATED_EXPECTED_LOCATION)
            .actualLocation(UPDATED_ACTUAL_LOCATION)
            .expectedRoom(UPDATED_EXPECTED_ROOM)
            .actualRoom(UPDATED_ACTUAL_ROOM)
            .expectedCustodian(UPDATED_EXPECTED_CUSTODIAN)
            .actualCustodian(UPDATED_ACTUAL_CUSTODIAN)
            .expectedAssetStatus(UPDATED_EXPECTED_ASSET_STATUS)
            .observedAssetCode(UPDATED_OBSERVED_ASSET_CODE)
            .observedDescription(UPDATED_OBSERVED_DESCRIPTION)
            .observedSerialNumber(UPDATED_OBSERVED_SERIAL_NUMBER)
            .observedCondition(UPDATED_OBSERVED_CONDITION)
            .locationMatches(UPDATED_LOCATION_MATCHES)
            .custodianMatches(UPDATED_CUSTODIAN_MATCHES)
            .conditionMatches(UPDATED_CONDITION_MATCHES)
            .tagVerified(UPDATED_TAG_VERIFIED)
            .countedAt(UPDATED_COUNTED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        FixedAssetInventory fixedAssetInventory;
        if (TestUtil.findAll(em, FixedAssetInventory.class).isEmpty()) {
            fixedAssetInventory = FixedAssetInventoryResourceIT.createUpdatedEntity();
            em.persist(fixedAssetInventory);
            em.flush();
        } else {
            fixedAssetInventory = TestUtil.findAll(em, FixedAssetInventory.class).getFirst();
        }
        updatedFixedAssetInventoryItem.setInventory(fixedAssetInventory);
        return updatedFixedAssetInventoryItem;
    }

    @BeforeEach
    void initTest() {
        fixedAssetInventoryItem = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedFixedAssetInventoryItem != null) {
            fixedAssetInventoryItemRepository.delete(insertedFixedAssetInventoryItem);
            insertedFixedAssetInventoryItem = null;
        }
    }

    @Test
    @Transactional
    void createFixedAssetInventoryItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FixedAssetInventoryItem
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);
        var returnedFixedAssetInventoryItemDTO = om.readValue(
            restFixedAssetInventoryItemMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItemDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FixedAssetInventoryItemDTO.class
        );

        // Validate the FixedAssetInventoryItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFixedAssetInventoryItem = fixedAssetInventoryItemMapper.toEntity(returnedFixedAssetInventoryItemDTO);
        assertFixedAssetInventoryItemUpdatableFieldsEquals(
            returnedFixedAssetInventoryItem,
            getPersistedFixedAssetInventoryItem(returnedFixedAssetInventoryItem)
        );

        insertedFixedAssetInventoryItem = returnedFixedAssetInventoryItem;
    }

    @Test
    @Transactional
    void createFixedAssetInventoryItemWithExistingId() throws Exception {
        // Create the FixedAssetInventoryItem with an existing ID
        fixedAssetInventoryItem.setId(1L);
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFixedAssetInventoryItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItemDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventoryItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkLineNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventoryItem.setLineNumber(null);

        // Create the FixedAssetInventoryItem, which fails.
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        restFixedAssetInventoryItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItemDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkResultStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventoryItem.setResultStatus(null);

        // Create the FixedAssetInventoryItem, which fails.
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        restFixedAssetInventoryItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItemDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInventoryMethodIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventoryItem.setInventoryMethod(null);

        // Create the FixedAssetInventoryItem, which fails.
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        restFixedAssetInventoryItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItemDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItems() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList
        restFixedAssetInventoryItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fixedAssetInventoryItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].lineNumber").value(hasItem(DEFAULT_LINE_NUMBER)))
            .andExpect(jsonPath("$.[*].resultStatus").value(hasItem(DEFAULT_RESULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].inventoryMethod").value(hasItem(DEFAULT_INVENTORY_METHOD.toString())))
            .andExpect(jsonPath("$.[*].expectedDepartment").value(hasItem(DEFAULT_EXPECTED_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].actualDepartment").value(hasItem(DEFAULT_ACTUAL_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].expectedLocation").value(hasItem(DEFAULT_EXPECTED_LOCATION)))
            .andExpect(jsonPath("$.[*].actualLocation").value(hasItem(DEFAULT_ACTUAL_LOCATION)))
            .andExpect(jsonPath("$.[*].expectedRoom").value(hasItem(DEFAULT_EXPECTED_ROOM)))
            .andExpect(jsonPath("$.[*].actualRoom").value(hasItem(DEFAULT_ACTUAL_ROOM)))
            .andExpect(jsonPath("$.[*].expectedCustodian").value(hasItem(DEFAULT_EXPECTED_CUSTODIAN)))
            .andExpect(jsonPath("$.[*].actualCustodian").value(hasItem(DEFAULT_ACTUAL_CUSTODIAN)))
            .andExpect(jsonPath("$.[*].expectedAssetStatus").value(hasItem(DEFAULT_EXPECTED_ASSET_STATUS)))
            .andExpect(jsonPath("$.[*].observedAssetCode").value(hasItem(DEFAULT_OBSERVED_ASSET_CODE)))
            .andExpect(jsonPath("$.[*].observedDescription").value(hasItem(DEFAULT_OBSERVED_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].observedSerialNumber").value(hasItem(DEFAULT_OBSERVED_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].observedCondition").value(hasItem(DEFAULT_OBSERVED_CONDITION.toString())))
            .andExpect(jsonPath("$.[*].locationMatches").value(hasItem(DEFAULT_LOCATION_MATCHES)))
            .andExpect(jsonPath("$.[*].custodianMatches").value(hasItem(DEFAULT_CUSTODIAN_MATCHES)))
            .andExpect(jsonPath("$.[*].conditionMatches").value(hasItem(DEFAULT_CONDITION_MATCHES)))
            .andExpect(jsonPath("$.[*].tagVerified").value(hasItem(DEFAULT_TAG_VERIFIED)))
            .andExpect(jsonPath("$.[*].countedAt").value(hasItem(sameInstant(DEFAULT_COUNTED_AT))))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetInventoryItemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(fixedAssetInventoryItemRepositoryMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFixedAssetInventoryItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(fixedAssetInventoryItemRepositoryMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetInventoryItemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(fixedAssetInventoryItemRepositoryMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFixedAssetInventoryItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(fixedAssetInventoryItemRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFixedAssetInventoryItem() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get the fixedAssetInventoryItem
        restFixedAssetInventoryItemMockMvc
            .perform(get(ENTITY_API_URL_ID, fixedAssetInventoryItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fixedAssetInventoryItem.getId().intValue()))
            .andExpect(jsonPath("$.lineNumber").value(DEFAULT_LINE_NUMBER))
            .andExpect(jsonPath("$.resultStatus").value(DEFAULT_RESULT_STATUS.toString()))
            .andExpect(jsonPath("$.inventoryMethod").value(DEFAULT_INVENTORY_METHOD.toString()))
            .andExpect(jsonPath("$.expectedDepartment").value(DEFAULT_EXPECTED_DEPARTMENT))
            .andExpect(jsonPath("$.actualDepartment").value(DEFAULT_ACTUAL_DEPARTMENT))
            .andExpect(jsonPath("$.expectedLocation").value(DEFAULT_EXPECTED_LOCATION))
            .andExpect(jsonPath("$.actualLocation").value(DEFAULT_ACTUAL_LOCATION))
            .andExpect(jsonPath("$.expectedRoom").value(DEFAULT_EXPECTED_ROOM))
            .andExpect(jsonPath("$.actualRoom").value(DEFAULT_ACTUAL_ROOM))
            .andExpect(jsonPath("$.expectedCustodian").value(DEFAULT_EXPECTED_CUSTODIAN))
            .andExpect(jsonPath("$.actualCustodian").value(DEFAULT_ACTUAL_CUSTODIAN))
            .andExpect(jsonPath("$.expectedAssetStatus").value(DEFAULT_EXPECTED_ASSET_STATUS))
            .andExpect(jsonPath("$.observedAssetCode").value(DEFAULT_OBSERVED_ASSET_CODE))
            .andExpect(jsonPath("$.observedDescription").value(DEFAULT_OBSERVED_DESCRIPTION))
            .andExpect(jsonPath("$.observedSerialNumber").value(DEFAULT_OBSERVED_SERIAL_NUMBER))
            .andExpect(jsonPath("$.observedCondition").value(DEFAULT_OBSERVED_CONDITION.toString()))
            .andExpect(jsonPath("$.locationMatches").value(DEFAULT_LOCATION_MATCHES))
            .andExpect(jsonPath("$.custodianMatches").value(DEFAULT_CUSTODIAN_MATCHES))
            .andExpect(jsonPath("$.conditionMatches").value(DEFAULT_CONDITION_MATCHES))
            .andExpect(jsonPath("$.tagVerified").value(DEFAULT_TAG_VERIFIED))
            .andExpect(jsonPath("$.countedAt").value(sameInstant(DEFAULT_COUNTED_AT)))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getFixedAssetInventoryItemsByIdFiltering() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        Long id = fixedAssetInventoryItem.getId();

        defaultFixedAssetInventoryItemFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFixedAssetInventoryItemFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFixedAssetInventoryItemFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLineNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lineNumber equals to
        defaultFixedAssetInventoryItemFiltering("lineNumber.equals=" + DEFAULT_LINE_NUMBER, "lineNumber.equals=" + UPDATED_LINE_NUMBER);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLineNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lineNumber in
        defaultFixedAssetInventoryItemFiltering(
            "lineNumber.in=" + DEFAULT_LINE_NUMBER + "," + UPDATED_LINE_NUMBER,
            "lineNumber.in=" + UPDATED_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLineNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lineNumber is not null
        defaultFixedAssetInventoryItemFiltering("lineNumber.specified=true", "lineNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLineNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lineNumber is greater than or equal to
        defaultFixedAssetInventoryItemFiltering(
            "lineNumber.greaterThanOrEqual=" + DEFAULT_LINE_NUMBER,
            "lineNumber.greaterThanOrEqual=" + UPDATED_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLineNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lineNumber is less than or equal to
        defaultFixedAssetInventoryItemFiltering(
            "lineNumber.lessThanOrEqual=" + DEFAULT_LINE_NUMBER,
            "lineNumber.lessThanOrEqual=" + SMALLER_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLineNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lineNumber is less than
        defaultFixedAssetInventoryItemFiltering("lineNumber.lessThan=" + UPDATED_LINE_NUMBER, "lineNumber.lessThan=" + DEFAULT_LINE_NUMBER);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLineNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lineNumber is greater than
        defaultFixedAssetInventoryItemFiltering(
            "lineNumber.greaterThan=" + SMALLER_LINE_NUMBER,
            "lineNumber.greaterThan=" + DEFAULT_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByResultStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where resultStatus equals to
        defaultFixedAssetInventoryItemFiltering(
            "resultStatus.equals=" + DEFAULT_RESULT_STATUS,
            "resultStatus.equals=" + UPDATED_RESULT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByResultStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where resultStatus in
        defaultFixedAssetInventoryItemFiltering(
            "resultStatus.in=" + DEFAULT_RESULT_STATUS + "," + UPDATED_RESULT_STATUS,
            "resultStatus.in=" + UPDATED_RESULT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByResultStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where resultStatus is not null
        defaultFixedAssetInventoryItemFiltering("resultStatus.specified=true", "resultStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByInventoryMethodIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where inventoryMethod equals to
        defaultFixedAssetInventoryItemFiltering(
            "inventoryMethod.equals=" + DEFAULT_INVENTORY_METHOD,
            "inventoryMethod.equals=" + UPDATED_INVENTORY_METHOD
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByInventoryMethodIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where inventoryMethod in
        defaultFixedAssetInventoryItemFiltering(
            "inventoryMethod.in=" + DEFAULT_INVENTORY_METHOD + "," + UPDATED_INVENTORY_METHOD,
            "inventoryMethod.in=" + UPDATED_INVENTORY_METHOD
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByInventoryMethodIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where inventoryMethod is not null
        defaultFixedAssetInventoryItemFiltering("inventoryMethod.specified=true", "inventoryMethod.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedDepartment equals to
        defaultFixedAssetInventoryItemFiltering(
            "expectedDepartment.equals=" + DEFAULT_EXPECTED_DEPARTMENT,
            "expectedDepartment.equals=" + UPDATED_EXPECTED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedDepartment in
        defaultFixedAssetInventoryItemFiltering(
            "expectedDepartment.in=" + DEFAULT_EXPECTED_DEPARTMENT + "," + UPDATED_EXPECTED_DEPARTMENT,
            "expectedDepartment.in=" + UPDATED_EXPECTED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedDepartment is not null
        defaultFixedAssetInventoryItemFiltering("expectedDepartment.specified=true", "expectedDepartment.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedDepartment contains
        defaultFixedAssetInventoryItemFiltering(
            "expectedDepartment.contains=" + DEFAULT_EXPECTED_DEPARTMENT,
            "expectedDepartment.contains=" + UPDATED_EXPECTED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedDepartment does not contain
        defaultFixedAssetInventoryItemFiltering(
            "expectedDepartment.doesNotContain=" + UPDATED_EXPECTED_DEPARTMENT,
            "expectedDepartment.doesNotContain=" + DEFAULT_EXPECTED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualDepartment equals to
        defaultFixedAssetInventoryItemFiltering(
            "actualDepartment.equals=" + DEFAULT_ACTUAL_DEPARTMENT,
            "actualDepartment.equals=" + UPDATED_ACTUAL_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualDepartment in
        defaultFixedAssetInventoryItemFiltering(
            "actualDepartment.in=" + DEFAULT_ACTUAL_DEPARTMENT + "," + UPDATED_ACTUAL_DEPARTMENT,
            "actualDepartment.in=" + UPDATED_ACTUAL_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualDepartment is not null
        defaultFixedAssetInventoryItemFiltering("actualDepartment.specified=true", "actualDepartment.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualDepartment contains
        defaultFixedAssetInventoryItemFiltering(
            "actualDepartment.contains=" + DEFAULT_ACTUAL_DEPARTMENT,
            "actualDepartment.contains=" + UPDATED_ACTUAL_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualDepartment does not contain
        defaultFixedAssetInventoryItemFiltering(
            "actualDepartment.doesNotContain=" + UPDATED_ACTUAL_DEPARTMENT,
            "actualDepartment.doesNotContain=" + DEFAULT_ACTUAL_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedLocation equals to
        defaultFixedAssetInventoryItemFiltering(
            "expectedLocation.equals=" + DEFAULT_EXPECTED_LOCATION,
            "expectedLocation.equals=" + UPDATED_EXPECTED_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedLocation in
        defaultFixedAssetInventoryItemFiltering(
            "expectedLocation.in=" + DEFAULT_EXPECTED_LOCATION + "," + UPDATED_EXPECTED_LOCATION,
            "expectedLocation.in=" + UPDATED_EXPECTED_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedLocation is not null
        defaultFixedAssetInventoryItemFiltering("expectedLocation.specified=true", "expectedLocation.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedLocation contains
        defaultFixedAssetInventoryItemFiltering(
            "expectedLocation.contains=" + DEFAULT_EXPECTED_LOCATION,
            "expectedLocation.contains=" + UPDATED_EXPECTED_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedLocation does not contain
        defaultFixedAssetInventoryItemFiltering(
            "expectedLocation.doesNotContain=" + UPDATED_EXPECTED_LOCATION,
            "expectedLocation.doesNotContain=" + DEFAULT_EXPECTED_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualLocation equals to
        defaultFixedAssetInventoryItemFiltering(
            "actualLocation.equals=" + DEFAULT_ACTUAL_LOCATION,
            "actualLocation.equals=" + UPDATED_ACTUAL_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualLocation in
        defaultFixedAssetInventoryItemFiltering(
            "actualLocation.in=" + DEFAULT_ACTUAL_LOCATION + "," + UPDATED_ACTUAL_LOCATION,
            "actualLocation.in=" + UPDATED_ACTUAL_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualLocation is not null
        defaultFixedAssetInventoryItemFiltering("actualLocation.specified=true", "actualLocation.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualLocation contains
        defaultFixedAssetInventoryItemFiltering(
            "actualLocation.contains=" + DEFAULT_ACTUAL_LOCATION,
            "actualLocation.contains=" + UPDATED_ACTUAL_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualLocation does not contain
        defaultFixedAssetInventoryItemFiltering(
            "actualLocation.doesNotContain=" + UPDATED_ACTUAL_LOCATION,
            "actualLocation.doesNotContain=" + DEFAULT_ACTUAL_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedRoomIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedRoom equals to
        defaultFixedAssetInventoryItemFiltering(
            "expectedRoom.equals=" + DEFAULT_EXPECTED_ROOM,
            "expectedRoom.equals=" + UPDATED_EXPECTED_ROOM
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedRoomIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedRoom in
        defaultFixedAssetInventoryItemFiltering(
            "expectedRoom.in=" + DEFAULT_EXPECTED_ROOM + "," + UPDATED_EXPECTED_ROOM,
            "expectedRoom.in=" + UPDATED_EXPECTED_ROOM
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedRoomIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedRoom is not null
        defaultFixedAssetInventoryItemFiltering("expectedRoom.specified=true", "expectedRoom.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedRoomContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedRoom contains
        defaultFixedAssetInventoryItemFiltering(
            "expectedRoom.contains=" + DEFAULT_EXPECTED_ROOM,
            "expectedRoom.contains=" + UPDATED_EXPECTED_ROOM
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedRoomNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedRoom does not contain
        defaultFixedAssetInventoryItemFiltering(
            "expectedRoom.doesNotContain=" + UPDATED_EXPECTED_ROOM,
            "expectedRoom.doesNotContain=" + DEFAULT_EXPECTED_ROOM
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualRoomIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualRoom equals to
        defaultFixedAssetInventoryItemFiltering("actualRoom.equals=" + DEFAULT_ACTUAL_ROOM, "actualRoom.equals=" + UPDATED_ACTUAL_ROOM);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualRoomIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualRoom in
        defaultFixedAssetInventoryItemFiltering(
            "actualRoom.in=" + DEFAULT_ACTUAL_ROOM + "," + UPDATED_ACTUAL_ROOM,
            "actualRoom.in=" + UPDATED_ACTUAL_ROOM
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualRoomIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualRoom is not null
        defaultFixedAssetInventoryItemFiltering("actualRoom.specified=true", "actualRoom.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualRoomContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualRoom contains
        defaultFixedAssetInventoryItemFiltering("actualRoom.contains=" + DEFAULT_ACTUAL_ROOM, "actualRoom.contains=" + UPDATED_ACTUAL_ROOM);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualRoomNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualRoom does not contain
        defaultFixedAssetInventoryItemFiltering(
            "actualRoom.doesNotContain=" + UPDATED_ACTUAL_ROOM,
            "actualRoom.doesNotContain=" + DEFAULT_ACTUAL_ROOM
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedCustodianIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedCustodian equals to
        defaultFixedAssetInventoryItemFiltering(
            "expectedCustodian.equals=" + DEFAULT_EXPECTED_CUSTODIAN,
            "expectedCustodian.equals=" + UPDATED_EXPECTED_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedCustodianIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedCustodian in
        defaultFixedAssetInventoryItemFiltering(
            "expectedCustodian.in=" + DEFAULT_EXPECTED_CUSTODIAN + "," + UPDATED_EXPECTED_CUSTODIAN,
            "expectedCustodian.in=" + UPDATED_EXPECTED_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedCustodianIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedCustodian is not null
        defaultFixedAssetInventoryItemFiltering("expectedCustodian.specified=true", "expectedCustodian.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedCustodianContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedCustodian contains
        defaultFixedAssetInventoryItemFiltering(
            "expectedCustodian.contains=" + DEFAULT_EXPECTED_CUSTODIAN,
            "expectedCustodian.contains=" + UPDATED_EXPECTED_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedCustodianNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedCustodian does not contain
        defaultFixedAssetInventoryItemFiltering(
            "expectedCustodian.doesNotContain=" + UPDATED_EXPECTED_CUSTODIAN,
            "expectedCustodian.doesNotContain=" + DEFAULT_EXPECTED_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualCustodianIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualCustodian equals to
        defaultFixedAssetInventoryItemFiltering(
            "actualCustodian.equals=" + DEFAULT_ACTUAL_CUSTODIAN,
            "actualCustodian.equals=" + UPDATED_ACTUAL_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualCustodianIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualCustodian in
        defaultFixedAssetInventoryItemFiltering(
            "actualCustodian.in=" + DEFAULT_ACTUAL_CUSTODIAN + "," + UPDATED_ACTUAL_CUSTODIAN,
            "actualCustodian.in=" + UPDATED_ACTUAL_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualCustodianIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualCustodian is not null
        defaultFixedAssetInventoryItemFiltering("actualCustodian.specified=true", "actualCustodian.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualCustodianContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualCustodian contains
        defaultFixedAssetInventoryItemFiltering(
            "actualCustodian.contains=" + DEFAULT_ACTUAL_CUSTODIAN,
            "actualCustodian.contains=" + UPDATED_ACTUAL_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByActualCustodianNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where actualCustodian does not contain
        defaultFixedAssetInventoryItemFiltering(
            "actualCustodian.doesNotContain=" + UPDATED_ACTUAL_CUSTODIAN,
            "actualCustodian.doesNotContain=" + DEFAULT_ACTUAL_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedAssetStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedAssetStatus equals to
        defaultFixedAssetInventoryItemFiltering(
            "expectedAssetStatus.equals=" + DEFAULT_EXPECTED_ASSET_STATUS,
            "expectedAssetStatus.equals=" + UPDATED_EXPECTED_ASSET_STATUS
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedAssetStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedAssetStatus in
        defaultFixedAssetInventoryItemFiltering(
            "expectedAssetStatus.in=" + DEFAULT_EXPECTED_ASSET_STATUS + "," + UPDATED_EXPECTED_ASSET_STATUS,
            "expectedAssetStatus.in=" + UPDATED_EXPECTED_ASSET_STATUS
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedAssetStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedAssetStatus is not null
        defaultFixedAssetInventoryItemFiltering("expectedAssetStatus.specified=true", "expectedAssetStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedAssetStatusContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedAssetStatus contains
        defaultFixedAssetInventoryItemFiltering(
            "expectedAssetStatus.contains=" + DEFAULT_EXPECTED_ASSET_STATUS,
            "expectedAssetStatus.contains=" + UPDATED_EXPECTED_ASSET_STATUS
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByExpectedAssetStatusNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where expectedAssetStatus does not contain
        defaultFixedAssetInventoryItemFiltering(
            "expectedAssetStatus.doesNotContain=" + UPDATED_EXPECTED_ASSET_STATUS,
            "expectedAssetStatus.doesNotContain=" + DEFAULT_EXPECTED_ASSET_STATUS
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedAssetCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedAssetCode equals to
        defaultFixedAssetInventoryItemFiltering(
            "observedAssetCode.equals=" + DEFAULT_OBSERVED_ASSET_CODE,
            "observedAssetCode.equals=" + UPDATED_OBSERVED_ASSET_CODE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedAssetCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedAssetCode in
        defaultFixedAssetInventoryItemFiltering(
            "observedAssetCode.in=" + DEFAULT_OBSERVED_ASSET_CODE + "," + UPDATED_OBSERVED_ASSET_CODE,
            "observedAssetCode.in=" + UPDATED_OBSERVED_ASSET_CODE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedAssetCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedAssetCode is not null
        defaultFixedAssetInventoryItemFiltering("observedAssetCode.specified=true", "observedAssetCode.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedAssetCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedAssetCode contains
        defaultFixedAssetInventoryItemFiltering(
            "observedAssetCode.contains=" + DEFAULT_OBSERVED_ASSET_CODE,
            "observedAssetCode.contains=" + UPDATED_OBSERVED_ASSET_CODE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedAssetCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedAssetCode does not contain
        defaultFixedAssetInventoryItemFiltering(
            "observedAssetCode.doesNotContain=" + UPDATED_OBSERVED_ASSET_CODE,
            "observedAssetCode.doesNotContain=" + DEFAULT_OBSERVED_ASSET_CODE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedDescription equals to
        defaultFixedAssetInventoryItemFiltering(
            "observedDescription.equals=" + DEFAULT_OBSERVED_DESCRIPTION,
            "observedDescription.equals=" + UPDATED_OBSERVED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedDescription in
        defaultFixedAssetInventoryItemFiltering(
            "observedDescription.in=" + DEFAULT_OBSERVED_DESCRIPTION + "," + UPDATED_OBSERVED_DESCRIPTION,
            "observedDescription.in=" + UPDATED_OBSERVED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedDescription is not null
        defaultFixedAssetInventoryItemFiltering("observedDescription.specified=true", "observedDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedDescription contains
        defaultFixedAssetInventoryItemFiltering(
            "observedDescription.contains=" + DEFAULT_OBSERVED_DESCRIPTION,
            "observedDescription.contains=" + UPDATED_OBSERVED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedDescription does not contain
        defaultFixedAssetInventoryItemFiltering(
            "observedDescription.doesNotContain=" + UPDATED_OBSERVED_DESCRIPTION,
            "observedDescription.doesNotContain=" + DEFAULT_OBSERVED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedSerialNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedSerialNumber equals to
        defaultFixedAssetInventoryItemFiltering(
            "observedSerialNumber.equals=" + DEFAULT_OBSERVED_SERIAL_NUMBER,
            "observedSerialNumber.equals=" + UPDATED_OBSERVED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedSerialNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedSerialNumber in
        defaultFixedAssetInventoryItemFiltering(
            "observedSerialNumber.in=" + DEFAULT_OBSERVED_SERIAL_NUMBER + "," + UPDATED_OBSERVED_SERIAL_NUMBER,
            "observedSerialNumber.in=" + UPDATED_OBSERVED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedSerialNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedSerialNumber is not null
        defaultFixedAssetInventoryItemFiltering("observedSerialNumber.specified=true", "observedSerialNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedSerialNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedSerialNumber contains
        defaultFixedAssetInventoryItemFiltering(
            "observedSerialNumber.contains=" + DEFAULT_OBSERVED_SERIAL_NUMBER,
            "observedSerialNumber.contains=" + UPDATED_OBSERVED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedSerialNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedSerialNumber does not contain
        defaultFixedAssetInventoryItemFiltering(
            "observedSerialNumber.doesNotContain=" + UPDATED_OBSERVED_SERIAL_NUMBER,
            "observedSerialNumber.doesNotContain=" + DEFAULT_OBSERVED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedConditionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedCondition equals to
        defaultFixedAssetInventoryItemFiltering(
            "observedCondition.equals=" + DEFAULT_OBSERVED_CONDITION,
            "observedCondition.equals=" + UPDATED_OBSERVED_CONDITION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedConditionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedCondition in
        defaultFixedAssetInventoryItemFiltering(
            "observedCondition.in=" + DEFAULT_OBSERVED_CONDITION + "," + UPDATED_OBSERVED_CONDITION,
            "observedCondition.in=" + UPDATED_OBSERVED_CONDITION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByObservedConditionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where observedCondition is not null
        defaultFixedAssetInventoryItemFiltering("observedCondition.specified=true", "observedCondition.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLocationMatchesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where locationMatches equals to
        defaultFixedAssetInventoryItemFiltering(
            "locationMatches.equals=" + DEFAULT_LOCATION_MATCHES,
            "locationMatches.equals=" + UPDATED_LOCATION_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLocationMatchesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where locationMatches in
        defaultFixedAssetInventoryItemFiltering(
            "locationMatches.in=" + DEFAULT_LOCATION_MATCHES + "," + UPDATED_LOCATION_MATCHES,
            "locationMatches.in=" + UPDATED_LOCATION_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLocationMatchesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where locationMatches is not null
        defaultFixedAssetInventoryItemFiltering("locationMatches.specified=true", "locationMatches.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCustodianMatchesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where custodianMatches equals to
        defaultFixedAssetInventoryItemFiltering(
            "custodianMatches.equals=" + DEFAULT_CUSTODIAN_MATCHES,
            "custodianMatches.equals=" + UPDATED_CUSTODIAN_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCustodianMatchesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where custodianMatches in
        defaultFixedAssetInventoryItemFiltering(
            "custodianMatches.in=" + DEFAULT_CUSTODIAN_MATCHES + "," + UPDATED_CUSTODIAN_MATCHES,
            "custodianMatches.in=" + UPDATED_CUSTODIAN_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCustodianMatchesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where custodianMatches is not null
        defaultFixedAssetInventoryItemFiltering("custodianMatches.specified=true", "custodianMatches.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByConditionMatchesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where conditionMatches equals to
        defaultFixedAssetInventoryItemFiltering(
            "conditionMatches.equals=" + DEFAULT_CONDITION_MATCHES,
            "conditionMatches.equals=" + UPDATED_CONDITION_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByConditionMatchesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where conditionMatches in
        defaultFixedAssetInventoryItemFiltering(
            "conditionMatches.in=" + DEFAULT_CONDITION_MATCHES + "," + UPDATED_CONDITION_MATCHES,
            "conditionMatches.in=" + UPDATED_CONDITION_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByConditionMatchesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where conditionMatches is not null
        defaultFixedAssetInventoryItemFiltering("conditionMatches.specified=true", "conditionMatches.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByTagVerifiedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where tagVerified equals to
        defaultFixedAssetInventoryItemFiltering("tagVerified.equals=" + DEFAULT_TAG_VERIFIED, "tagVerified.equals=" + UPDATED_TAG_VERIFIED);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByTagVerifiedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where tagVerified in
        defaultFixedAssetInventoryItemFiltering(
            "tagVerified.in=" + DEFAULT_TAG_VERIFIED + "," + UPDATED_TAG_VERIFIED,
            "tagVerified.in=" + UPDATED_TAG_VERIFIED
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByTagVerifiedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where tagVerified is not null
        defaultFixedAssetInventoryItemFiltering("tagVerified.specified=true", "tagVerified.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCountedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where countedAt equals to
        defaultFixedAssetInventoryItemFiltering("countedAt.equals=" + DEFAULT_COUNTED_AT, "countedAt.equals=" + UPDATED_COUNTED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCountedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where countedAt in
        defaultFixedAssetInventoryItemFiltering(
            "countedAt.in=" + DEFAULT_COUNTED_AT + "," + UPDATED_COUNTED_AT,
            "countedAt.in=" + UPDATED_COUNTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCountedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where countedAt is not null
        defaultFixedAssetInventoryItemFiltering("countedAt.specified=true", "countedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCountedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where countedAt is greater than or equal to
        defaultFixedAssetInventoryItemFiltering(
            "countedAt.greaterThanOrEqual=" + DEFAULT_COUNTED_AT,
            "countedAt.greaterThanOrEqual=" + UPDATED_COUNTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCountedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where countedAt is less than or equal to
        defaultFixedAssetInventoryItemFiltering(
            "countedAt.lessThanOrEqual=" + DEFAULT_COUNTED_AT,
            "countedAt.lessThanOrEqual=" + SMALLER_COUNTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCountedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where countedAt is less than
        defaultFixedAssetInventoryItemFiltering("countedAt.lessThan=" + UPDATED_COUNTED_AT, "countedAt.lessThan=" + DEFAULT_COUNTED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCountedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where countedAt is greater than
        defaultFixedAssetInventoryItemFiltering(
            "countedAt.greaterThan=" + SMALLER_COUNTED_AT,
            "countedAt.greaterThan=" + DEFAULT_COUNTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where createdBy equals to
        defaultFixedAssetInventoryItemFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where createdBy in
        defaultFixedAssetInventoryItemFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where createdBy is not null
        defaultFixedAssetInventoryItemFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where createdBy contains
        defaultFixedAssetInventoryItemFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where createdBy does not contain
        defaultFixedAssetInventoryItemFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where createdDate equals to
        defaultFixedAssetInventoryItemFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where createdDate in
        defaultFixedAssetInventoryItemFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where createdDate is not null
        defaultFixedAssetInventoryItemFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lastModifiedBy equals to
        defaultFixedAssetInventoryItemFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lastModifiedBy in
        defaultFixedAssetInventoryItemFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lastModifiedBy is not null
        defaultFixedAssetInventoryItemFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lastModifiedBy contains
        defaultFixedAssetInventoryItemFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lastModifiedBy does not contain
        defaultFixedAssetInventoryItemFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lastModifiedDate equals to
        defaultFixedAssetInventoryItemFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lastModifiedDate in
        defaultFixedAssetInventoryItemFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        // Get all the fixedAssetInventoryItemList where lastModifiedDate is not null
        defaultFixedAssetInventoryItemFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByInventoryIsEqualToSomething() throws Exception {
        FixedAssetInventory inventory;
        if (TestUtil.findAll(em, FixedAssetInventory.class).isEmpty()) {
            fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);
            inventory = FixedAssetInventoryResourceIT.createEntity();
        } else {
            inventory = TestUtil.findAll(em, FixedAssetInventory.class).getFirst();
        }
        em.persist(inventory);
        em.flush();
        fixedAssetInventoryItem.setInventory(inventory);
        fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);
        Long inventoryId = inventory.getId();
        // Get all the fixedAssetInventoryItemList where inventory equals to inventoryId
        defaultFixedAssetInventoryItemShouldBeFound("inventoryId.equals=" + inventoryId);

        // Get all the fixedAssetInventoryItemList where inventory equals to (inventoryId + 1)
        defaultFixedAssetInventoryItemShouldNotBeFound("inventoryId.equals=" + (inventoryId + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByFixedAssetIsEqualToSomething() throws Exception {
        FixedAsset fixedAsset;
        if (TestUtil.findAll(em, FixedAsset.class).isEmpty()) {
            fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);
            fixedAsset = FixedAssetResourceIT.createEntity();
        } else {
            fixedAsset = TestUtil.findAll(em, FixedAsset.class).getFirst();
        }
        em.persist(fixedAsset);
        em.flush();
        fixedAssetInventoryItem.setFixedAsset(fixedAsset);
        fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);
        Long fixedAssetId = fixedAsset.getId();
        // Get all the fixedAssetInventoryItemList where fixedAsset equals to fixedAssetId
        defaultFixedAssetInventoryItemShouldBeFound("fixedAssetId.equals=" + fixedAssetId);

        // Get all the fixedAssetInventoryItemList where fixedAsset equals to (fixedAssetId + 1)
        defaultFixedAssetInventoryItemShouldNotBeFound("fixedAssetId.equals=" + (fixedAssetId + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByCountedByIsEqualToSomething() throws Exception {
        OrganizationMember countedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);
            countedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            countedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(countedBy);
        em.flush();
        fixedAssetInventoryItem.setCountedBy(countedBy);
        fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);
        Long countedById = countedBy.getId();
        // Get all the fixedAssetInventoryItemList where countedBy equals to countedById
        defaultFixedAssetInventoryItemShouldBeFound("countedById.equals=" + countedById);

        // Get all the fixedAssetInventoryItemList where countedBy equals to (countedById + 1)
        defaultFixedAssetInventoryItemShouldNotBeFound("countedById.equals=" + (countedById + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoryItemsByRfidTagIsEqualToSomething() throws Exception {
        RfidTag rfidTag;
        if (TestUtil.findAll(em, RfidTag.class).isEmpty()) {
            fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);
            rfidTag = RfidTagResourceIT.createEntity();
        } else {
            rfidTag = TestUtil.findAll(em, RfidTag.class).getFirst();
        }
        em.persist(rfidTag);
        em.flush();
        fixedAssetInventoryItem.setRfidTag(rfidTag);
        fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);
        Long rfidTagId = rfidTag.getId();
        // Get all the fixedAssetInventoryItemList where rfidTag equals to rfidTagId
        defaultFixedAssetInventoryItemShouldBeFound("rfidTagId.equals=" + rfidTagId);

        // Get all the fixedAssetInventoryItemList where rfidTag equals to (rfidTagId + 1)
        defaultFixedAssetInventoryItemShouldNotBeFound("rfidTagId.equals=" + (rfidTagId + 1));
    }

    private void defaultFixedAssetInventoryItemFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultFixedAssetInventoryItemShouldBeFound(shouldBeFound);
        defaultFixedAssetInventoryItemShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFixedAssetInventoryItemShouldBeFound(String filter) throws Exception {
        restFixedAssetInventoryItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fixedAssetInventoryItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].lineNumber").value(hasItem(DEFAULT_LINE_NUMBER)))
            .andExpect(jsonPath("$.[*].resultStatus").value(hasItem(DEFAULT_RESULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].inventoryMethod").value(hasItem(DEFAULT_INVENTORY_METHOD.toString())))
            .andExpect(jsonPath("$.[*].expectedDepartment").value(hasItem(DEFAULT_EXPECTED_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].actualDepartment").value(hasItem(DEFAULT_ACTUAL_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].expectedLocation").value(hasItem(DEFAULT_EXPECTED_LOCATION)))
            .andExpect(jsonPath("$.[*].actualLocation").value(hasItem(DEFAULT_ACTUAL_LOCATION)))
            .andExpect(jsonPath("$.[*].expectedRoom").value(hasItem(DEFAULT_EXPECTED_ROOM)))
            .andExpect(jsonPath("$.[*].actualRoom").value(hasItem(DEFAULT_ACTUAL_ROOM)))
            .andExpect(jsonPath("$.[*].expectedCustodian").value(hasItem(DEFAULT_EXPECTED_CUSTODIAN)))
            .andExpect(jsonPath("$.[*].actualCustodian").value(hasItem(DEFAULT_ACTUAL_CUSTODIAN)))
            .andExpect(jsonPath("$.[*].expectedAssetStatus").value(hasItem(DEFAULT_EXPECTED_ASSET_STATUS)))
            .andExpect(jsonPath("$.[*].observedAssetCode").value(hasItem(DEFAULT_OBSERVED_ASSET_CODE)))
            .andExpect(jsonPath("$.[*].observedDescription").value(hasItem(DEFAULT_OBSERVED_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].observedSerialNumber").value(hasItem(DEFAULT_OBSERVED_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].observedCondition").value(hasItem(DEFAULT_OBSERVED_CONDITION.toString())))
            .andExpect(jsonPath("$.[*].locationMatches").value(hasItem(DEFAULT_LOCATION_MATCHES)))
            .andExpect(jsonPath("$.[*].custodianMatches").value(hasItem(DEFAULT_CUSTODIAN_MATCHES)))
            .andExpect(jsonPath("$.[*].conditionMatches").value(hasItem(DEFAULT_CONDITION_MATCHES)))
            .andExpect(jsonPath("$.[*].tagVerified").value(hasItem(DEFAULT_TAG_VERIFIED)))
            .andExpect(jsonPath("$.[*].countedAt").value(hasItem(sameInstant(DEFAULT_COUNTED_AT))))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restFixedAssetInventoryItemMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFixedAssetInventoryItemShouldNotBeFound(String filter) throws Exception {
        restFixedAssetInventoryItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFixedAssetInventoryItemMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingFixedAssetInventoryItem() throws Exception {
        // Get the fixedAssetInventoryItem
        restFixedAssetInventoryItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFixedAssetInventoryItem() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAssetInventoryItem
        FixedAssetInventoryItem updatedFixedAssetInventoryItem = fixedAssetInventoryItemRepository
            .findById(fixedAssetInventoryItem.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedFixedAssetInventoryItem are not directly saved in db
        em.detach(updatedFixedAssetInventoryItem);
        updatedFixedAssetInventoryItem
            .lineNumber(UPDATED_LINE_NUMBER)
            .resultStatus(UPDATED_RESULT_STATUS)
            .inventoryMethod(UPDATED_INVENTORY_METHOD)
            .expectedDepartment(UPDATED_EXPECTED_DEPARTMENT)
            .actualDepartment(UPDATED_ACTUAL_DEPARTMENT)
            .expectedLocation(UPDATED_EXPECTED_LOCATION)
            .actualLocation(UPDATED_ACTUAL_LOCATION)
            .expectedRoom(UPDATED_EXPECTED_ROOM)
            .actualRoom(UPDATED_ACTUAL_ROOM)
            .expectedCustodian(UPDATED_EXPECTED_CUSTODIAN)
            .actualCustodian(UPDATED_ACTUAL_CUSTODIAN)
            .expectedAssetStatus(UPDATED_EXPECTED_ASSET_STATUS)
            .observedAssetCode(UPDATED_OBSERVED_ASSET_CODE)
            .observedDescription(UPDATED_OBSERVED_DESCRIPTION)
            .observedSerialNumber(UPDATED_OBSERVED_SERIAL_NUMBER)
            .observedCondition(UPDATED_OBSERVED_CONDITION)
            .locationMatches(UPDATED_LOCATION_MATCHES)
            .custodianMatches(UPDATED_CUSTODIAN_MATCHES)
            .conditionMatches(UPDATED_CONDITION_MATCHES)
            .tagVerified(UPDATED_TAG_VERIFIED)
            .countedAt(UPDATED_COUNTED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(updatedFixedAssetInventoryItem);

        restFixedAssetInventoryItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetInventoryItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventoryItemDTO))
            )
            .andExpect(status().isOk());

        // Validate the FixedAssetInventoryItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFixedAssetInventoryItemToMatchAllProperties(updatedFixedAssetInventoryItem);
    }

    @Test
    @Transactional
    void putNonExistingFixedAssetInventoryItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventoryItem.setId(longCount.incrementAndGet());

        // Create the FixedAssetInventoryItem
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetInventoryItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventoryItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventoryItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFixedAssetInventoryItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventoryItem.setId(longCount.incrementAndGet());

        // Create the FixedAssetInventoryItem
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventoryItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventoryItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFixedAssetInventoryItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventoryItem.setId(longCount.incrementAndGet());

        // Create the FixedAssetInventoryItem
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FixedAssetInventoryItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFixedAssetInventoryItemWithPatch() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAssetInventoryItem using partial update
        FixedAssetInventoryItem partialUpdatedFixedAssetInventoryItem = new FixedAssetInventoryItem();
        partialUpdatedFixedAssetInventoryItem.setId(fixedAssetInventoryItem.getId());

        partialUpdatedFixedAssetInventoryItem
            .lineNumber(UPDATED_LINE_NUMBER)
            .inventoryMethod(UPDATED_INVENTORY_METHOD)
            .actualRoom(UPDATED_ACTUAL_ROOM)
            .actualCustodian(UPDATED_ACTUAL_CUSTODIAN)
            .expectedAssetStatus(UPDATED_EXPECTED_ASSET_STATUS)
            .observedAssetCode(UPDATED_OBSERVED_ASSET_CODE)
            .custodianMatches(UPDATED_CUSTODIAN_MATCHES)
            .tagVerified(UPDATED_TAG_VERIFIED)
            .countedAt(UPDATED_COUNTED_AT)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restFixedAssetInventoryItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFixedAssetInventoryItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFixedAssetInventoryItem))
            )
            .andExpect(status().isOk());

        // Validate the FixedAssetInventoryItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFixedAssetInventoryItemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFixedAssetInventoryItem, fixedAssetInventoryItem),
            getPersistedFixedAssetInventoryItem(fixedAssetInventoryItem)
        );
    }

    @Test
    @Transactional
    void fullUpdateFixedAssetInventoryItemWithPatch() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAssetInventoryItem using partial update
        FixedAssetInventoryItem partialUpdatedFixedAssetInventoryItem = new FixedAssetInventoryItem();
        partialUpdatedFixedAssetInventoryItem.setId(fixedAssetInventoryItem.getId());

        partialUpdatedFixedAssetInventoryItem
            .lineNumber(UPDATED_LINE_NUMBER)
            .resultStatus(UPDATED_RESULT_STATUS)
            .inventoryMethod(UPDATED_INVENTORY_METHOD)
            .expectedDepartment(UPDATED_EXPECTED_DEPARTMENT)
            .actualDepartment(UPDATED_ACTUAL_DEPARTMENT)
            .expectedLocation(UPDATED_EXPECTED_LOCATION)
            .actualLocation(UPDATED_ACTUAL_LOCATION)
            .expectedRoom(UPDATED_EXPECTED_ROOM)
            .actualRoom(UPDATED_ACTUAL_ROOM)
            .expectedCustodian(UPDATED_EXPECTED_CUSTODIAN)
            .actualCustodian(UPDATED_ACTUAL_CUSTODIAN)
            .expectedAssetStatus(UPDATED_EXPECTED_ASSET_STATUS)
            .observedAssetCode(UPDATED_OBSERVED_ASSET_CODE)
            .observedDescription(UPDATED_OBSERVED_DESCRIPTION)
            .observedSerialNumber(UPDATED_OBSERVED_SERIAL_NUMBER)
            .observedCondition(UPDATED_OBSERVED_CONDITION)
            .locationMatches(UPDATED_LOCATION_MATCHES)
            .custodianMatches(UPDATED_CUSTODIAN_MATCHES)
            .conditionMatches(UPDATED_CONDITION_MATCHES)
            .tagVerified(UPDATED_TAG_VERIFIED)
            .countedAt(UPDATED_COUNTED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restFixedAssetInventoryItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFixedAssetInventoryItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFixedAssetInventoryItem))
            )
            .andExpect(status().isOk());

        // Validate the FixedAssetInventoryItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFixedAssetInventoryItemUpdatableFieldsEquals(
            partialUpdatedFixedAssetInventoryItem,
            getPersistedFixedAssetInventoryItem(partialUpdatedFixedAssetInventoryItem)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFixedAssetInventoryItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventoryItem.setId(longCount.incrementAndGet());

        // Create the FixedAssetInventoryItem
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fixedAssetInventoryItemDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetInventoryItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventoryItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFixedAssetInventoryItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventoryItem.setId(longCount.incrementAndGet());

        // Create the FixedAssetInventoryItem
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetInventoryItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventoryItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFixedAssetInventoryItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventoryItem.setId(longCount.incrementAndGet());

        // Create the FixedAssetInventoryItem
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fixedAssetInventoryItemDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FixedAssetInventoryItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFixedAssetInventoryItem() throws Exception {
        // Initialize the database
        insertedFixedAssetInventoryItem = fixedAssetInventoryItemRepository.saveAndFlush(fixedAssetInventoryItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fixedAssetInventoryItem
        restFixedAssetInventoryItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, fixedAssetInventoryItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fixedAssetInventoryItemRepository.count();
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

    protected FixedAssetInventoryItem getPersistedFixedAssetInventoryItem(FixedAssetInventoryItem fixedAssetInventoryItem) {
        return fixedAssetInventoryItemRepository.findById(fixedAssetInventoryItem.getId()).orElseThrow();
    }

    protected void assertPersistedFixedAssetInventoryItemToMatchAllProperties(FixedAssetInventoryItem expectedFixedAssetInventoryItem) {
        assertFixedAssetInventoryItemAllPropertiesEquals(
            expectedFixedAssetInventoryItem,
            getPersistedFixedAssetInventoryItem(expectedFixedAssetInventoryItem)
        );
    }

    protected void assertPersistedFixedAssetInventoryItemToMatchUpdatableProperties(
        FixedAssetInventoryItem expectedFixedAssetInventoryItem
    ) {
        assertFixedAssetInventoryItemAllUpdatablePropertiesEquals(
            expectedFixedAssetInventoryItem,
            getPersistedFixedAssetInventoryItem(expectedFixedAssetInventoryItem)
        );
    }
}
