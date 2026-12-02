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
import com.ocmms.cmms.domain.FixedAssetInventory;
import com.ocmms.cmms.domain.FixedAssetInventoryItem;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryMethod;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryResult;
import com.ocmms.cmms.domain.enumeration.FixedAssetObservedCondition;
import com.ocmms.cmms.repository.FixedAssetInventoryItemRepository;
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

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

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
            .notes(DEFAULT_NOTES);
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
            .notes(UPDATED_NOTES);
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
        var returnedFixedAssetInventoryItem = om.readValue(
            restFixedAssetInventoryItemMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItem))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FixedAssetInventoryItem.class
        );

        // Validate the FixedAssetInventoryItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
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

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFixedAssetInventoryItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItem)))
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

        restFixedAssetInventoryItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItem)))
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

        restFixedAssetInventoryItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItem)))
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

        restFixedAssetInventoryItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItem)))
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
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetInventoryItemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(fixedAssetInventoryItemRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFixedAssetInventoryItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(fixedAssetInventoryItemRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetInventoryItemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(fixedAssetInventoryItemRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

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
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES));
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
            .notes(UPDATED_NOTES);

        restFixedAssetInventoryItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFixedAssetInventoryItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFixedAssetInventoryItem))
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

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetInventoryItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventoryItem))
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

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventoryItem))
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

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryItem)))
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
            .notes(UPDATED_NOTES);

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
            .notes(UPDATED_NOTES);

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

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fixedAssetInventoryItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetInventoryItem))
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

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetInventoryItem))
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

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryItemMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fixedAssetInventoryItem))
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
