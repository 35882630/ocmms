package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.FixedAssetInventoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.FixedAssetInventory;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryStatus;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryType;
import com.ocmms.cmms.repository.FixedAssetInventoryRepository;
import jakarta.persistence.EntityManager;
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
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link FixedAssetInventoryResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FixedAssetInventoryResourceIT {

    private static final String DEFAULT_INVENTORY_CODE = "AAAAAAAAAA";
    private static final String UPDATED_INVENTORY_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final FixedAssetInventoryType DEFAULT_INVENTORY_TYPE = FixedAssetInventoryType.FULL;
    private static final FixedAssetInventoryType UPDATED_INVENTORY_TYPE = FixedAssetInventoryType.CYCLE_COUNT;

    private static final FixedAssetInventoryStatus DEFAULT_STATUS = FixedAssetInventoryStatus.DRAFT;
    private static final FixedAssetInventoryStatus UPDATED_STATUS = FixedAssetInventoryStatus.PLANNED;

    private static final String DEFAULT_SCOPE_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_SCOPE_DESCRIPTION = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_INVENTORY_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INVENTORY_DATE = LocalDate.parse("2026-12-02");

    private static final ZonedDateTime DEFAULT_PLANNED_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_START = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_PLANNED_FINISH = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_FINISH = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_STARTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_STARTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_CLOSED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CLOSED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final Boolean DEFAULT_INCLUDE_DISPOSED_ASSETS = false;
    private static final Boolean UPDATED_INCLUDE_DISPOSED_ASSETS = true;

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/fixed-asset-inventories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FixedAssetInventoryRepository fixedAssetInventoryRepository;

    @Mock
    private FixedAssetInventoryRepository fixedAssetInventoryRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFixedAssetInventoryMockMvc;

    private FixedAssetInventory fixedAssetInventory;

    private FixedAssetInventory insertedFixedAssetInventory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FixedAssetInventory createEntity() {
        return new FixedAssetInventory()
            .inventoryCode(DEFAULT_INVENTORY_CODE)
            .name(DEFAULT_NAME)
            .inventoryType(DEFAULT_INVENTORY_TYPE)
            .status(DEFAULT_STATUS)
            .scopeDescription(DEFAULT_SCOPE_DESCRIPTION)
            .inventoryDate(DEFAULT_INVENTORY_DATE)
            .plannedStart(DEFAULT_PLANNED_START)
            .plannedFinish(DEFAULT_PLANNED_FINISH)
            .startedAt(DEFAULT_STARTED_AT)
            .submittedAt(DEFAULT_SUBMITTED_AT)
            .approvedAt(DEFAULT_APPROVED_AT)
            .closedAt(DEFAULT_CLOSED_AT)
            .includeDisposedAssets(DEFAULT_INCLUDE_DISPOSED_ASSETS)
            .memo(DEFAULT_MEMO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FixedAssetInventory createUpdatedEntity() {
        return new FixedAssetInventory()
            .inventoryCode(UPDATED_INVENTORY_CODE)
            .name(UPDATED_NAME)
            .inventoryType(UPDATED_INVENTORY_TYPE)
            .status(UPDATED_STATUS)
            .scopeDescription(UPDATED_SCOPE_DESCRIPTION)
            .inventoryDate(UPDATED_INVENTORY_DATE)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .startedAt(UPDATED_STARTED_AT)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .approvedAt(UPDATED_APPROVED_AT)
            .closedAt(UPDATED_CLOSED_AT)
            .includeDisposedAssets(UPDATED_INCLUDE_DISPOSED_ASSETS)
            .memo(UPDATED_MEMO);
    }

    @BeforeEach
    void initTest() {
        fixedAssetInventory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFixedAssetInventory != null) {
            fixedAssetInventoryRepository.delete(insertedFixedAssetInventory);
            insertedFixedAssetInventory = null;
        }
    }

    @Test
    @Transactional
    void createFixedAssetInventory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FixedAssetInventory
        var returnedFixedAssetInventory = om.readValue(
            restFixedAssetInventoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FixedAssetInventory.class
        );

        // Validate the FixedAssetInventory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFixedAssetInventoryUpdatableFieldsEquals(
            returnedFixedAssetInventory,
            getPersistedFixedAssetInventory(returnedFixedAssetInventory)
        );

        insertedFixedAssetInventory = returnedFixedAssetInventory;
    }

    @Test
    @Transactional
    void createFixedAssetInventoryWithExistingId() throws Exception {
        // Create the FixedAssetInventory with an existing ID
        fixedAssetInventory.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkInventoryCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventory.setInventoryCode(null);

        // Create the FixedAssetInventory, which fails.

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventory.setName(null);

        // Create the FixedAssetInventory, which fails.

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInventoryTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventory.setInventoryType(null);

        // Create the FixedAssetInventory, which fails.

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventory.setStatus(null);

        // Create the FixedAssetInventory, which fails.

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInventoryDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventory.setInventoryDate(null);

        // Create the FixedAssetInventory, which fails.

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIncludeDisposedAssetsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAssetInventory.setIncludeDisposedAssets(null);

        // Create the FixedAssetInventory, which fails.

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventories() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList
        restFixedAssetInventoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fixedAssetInventory.getId().intValue())))
            .andExpect(jsonPath("$.[*].inventoryCode").value(hasItem(DEFAULT_INVENTORY_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].inventoryType").value(hasItem(DEFAULT_INVENTORY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].scopeDescription").value(hasItem(DEFAULT_SCOPE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].inventoryDate").value(hasItem(DEFAULT_INVENTORY_DATE.toString())))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(sameInstant(DEFAULT_PLANNED_START))))
            .andExpect(jsonPath("$.[*].plannedFinish").value(hasItem(sameInstant(DEFAULT_PLANNED_FINISH))))
            .andExpect(jsonPath("$.[*].startedAt").value(hasItem(sameInstant(DEFAULT_STARTED_AT))))
            .andExpect(jsonPath("$.[*].submittedAt").value(hasItem(sameInstant(DEFAULT_SUBMITTED_AT))))
            .andExpect(jsonPath("$.[*].approvedAt").value(hasItem(sameInstant(DEFAULT_APPROVED_AT))))
            .andExpect(jsonPath("$.[*].closedAt").value(hasItem(sameInstant(DEFAULT_CLOSED_AT))))
            .andExpect(jsonPath("$.[*].includeDisposedAssets").value(hasItem(DEFAULT_INCLUDE_DISPOSED_ASSETS)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetInventoriesWithEagerRelationshipsIsEnabled() throws Exception {
        when(fixedAssetInventoryRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFixedAssetInventoryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(fixedAssetInventoryRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetInventoriesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(fixedAssetInventoryRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFixedAssetInventoryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(fixedAssetInventoryRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFixedAssetInventory() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get the fixedAssetInventory
        restFixedAssetInventoryMockMvc
            .perform(get(ENTITY_API_URL_ID, fixedAssetInventory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fixedAssetInventory.getId().intValue()))
            .andExpect(jsonPath("$.inventoryCode").value(DEFAULT_INVENTORY_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.inventoryType").value(DEFAULT_INVENTORY_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.scopeDescription").value(DEFAULT_SCOPE_DESCRIPTION))
            .andExpect(jsonPath("$.inventoryDate").value(DEFAULT_INVENTORY_DATE.toString()))
            .andExpect(jsonPath("$.plannedStart").value(sameInstant(DEFAULT_PLANNED_START)))
            .andExpect(jsonPath("$.plannedFinish").value(sameInstant(DEFAULT_PLANNED_FINISH)))
            .andExpect(jsonPath("$.startedAt").value(sameInstant(DEFAULT_STARTED_AT)))
            .andExpect(jsonPath("$.submittedAt").value(sameInstant(DEFAULT_SUBMITTED_AT)))
            .andExpect(jsonPath("$.approvedAt").value(sameInstant(DEFAULT_APPROVED_AT)))
            .andExpect(jsonPath("$.closedAt").value(sameInstant(DEFAULT_CLOSED_AT)))
            .andExpect(jsonPath("$.includeDisposedAssets").value(DEFAULT_INCLUDE_DISPOSED_ASSETS))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO));
    }

    @Test
    @Transactional
    void getNonExistingFixedAssetInventory() throws Exception {
        // Get the fixedAssetInventory
        restFixedAssetInventoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFixedAssetInventory() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAssetInventory
        FixedAssetInventory updatedFixedAssetInventory = fixedAssetInventoryRepository.findById(fixedAssetInventory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFixedAssetInventory are not directly saved in db
        em.detach(updatedFixedAssetInventory);
        updatedFixedAssetInventory
            .inventoryCode(UPDATED_INVENTORY_CODE)
            .name(UPDATED_NAME)
            .inventoryType(UPDATED_INVENTORY_TYPE)
            .status(UPDATED_STATUS)
            .scopeDescription(UPDATED_SCOPE_DESCRIPTION)
            .inventoryDate(UPDATED_INVENTORY_DATE)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .startedAt(UPDATED_STARTED_AT)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .approvedAt(UPDATED_APPROVED_AT)
            .closedAt(UPDATED_CLOSED_AT)
            .includeDisposedAssets(UPDATED_INCLUDE_DISPOSED_ASSETS)
            .memo(UPDATED_MEMO);

        restFixedAssetInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFixedAssetInventory.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFixedAssetInventory))
            )
            .andExpect(status().isOk());

        // Validate the FixedAssetInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFixedAssetInventoryToMatchAllProperties(updatedFixedAssetInventory);
    }

    @Test
    @Transactional
    void putNonExistingFixedAssetInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventory.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetInventory.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventory))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFixedAssetInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventory))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFixedAssetInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FixedAssetInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFixedAssetInventoryWithPatch() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAssetInventory using partial update
        FixedAssetInventory partialUpdatedFixedAssetInventory = new FixedAssetInventory();
        partialUpdatedFixedAssetInventory.setId(fixedAssetInventory.getId());

        partialUpdatedFixedAssetInventory
            .inventoryType(UPDATED_INVENTORY_TYPE)
            .status(UPDATED_STATUS)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .closedAt(UPDATED_CLOSED_AT)
            .memo(UPDATED_MEMO);

        restFixedAssetInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFixedAssetInventory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFixedAssetInventory))
            )
            .andExpect(status().isOk());

        // Validate the FixedAssetInventory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFixedAssetInventoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFixedAssetInventory, fixedAssetInventory),
            getPersistedFixedAssetInventory(fixedAssetInventory)
        );
    }

    @Test
    @Transactional
    void fullUpdateFixedAssetInventoryWithPatch() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAssetInventory using partial update
        FixedAssetInventory partialUpdatedFixedAssetInventory = new FixedAssetInventory();
        partialUpdatedFixedAssetInventory.setId(fixedAssetInventory.getId());

        partialUpdatedFixedAssetInventory
            .inventoryCode(UPDATED_INVENTORY_CODE)
            .name(UPDATED_NAME)
            .inventoryType(UPDATED_INVENTORY_TYPE)
            .status(UPDATED_STATUS)
            .scopeDescription(UPDATED_SCOPE_DESCRIPTION)
            .inventoryDate(UPDATED_INVENTORY_DATE)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .startedAt(UPDATED_STARTED_AT)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .approvedAt(UPDATED_APPROVED_AT)
            .closedAt(UPDATED_CLOSED_AT)
            .includeDisposedAssets(UPDATED_INCLUDE_DISPOSED_ASSETS)
            .memo(UPDATED_MEMO);

        restFixedAssetInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFixedAssetInventory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFixedAssetInventory))
            )
            .andExpect(status().isOk());

        // Validate the FixedAssetInventory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFixedAssetInventoryUpdatableFieldsEquals(
            partialUpdatedFixedAssetInventory,
            getPersistedFixedAssetInventory(partialUpdatedFixedAssetInventory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFixedAssetInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventory.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fixedAssetInventory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetInventory))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFixedAssetInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetInventory))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAssetInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFixedAssetInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAssetInventory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fixedAssetInventory)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FixedAssetInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFixedAssetInventory() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fixedAssetInventory
        restFixedAssetInventoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, fixedAssetInventory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fixedAssetInventoryRepository.count();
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

    protected FixedAssetInventory getPersistedFixedAssetInventory(FixedAssetInventory fixedAssetInventory) {
        return fixedAssetInventoryRepository.findById(fixedAssetInventory.getId()).orElseThrow();
    }

    protected void assertPersistedFixedAssetInventoryToMatchAllProperties(FixedAssetInventory expectedFixedAssetInventory) {
        assertFixedAssetInventoryAllPropertiesEquals(
            expectedFixedAssetInventory,
            getPersistedFixedAssetInventory(expectedFixedAssetInventory)
        );
    }

    protected void assertPersistedFixedAssetInventoryToMatchUpdatableProperties(FixedAssetInventory expectedFixedAssetInventory) {
        assertFixedAssetInventoryAllUpdatablePropertiesEquals(
            expectedFixedAssetInventory,
            getPersistedFixedAssetInventory(expectedFixedAssetInventory)
        );
    }
}
