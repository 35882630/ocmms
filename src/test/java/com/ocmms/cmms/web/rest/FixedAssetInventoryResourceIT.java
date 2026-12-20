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
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryStatus;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryType;
import com.ocmms.cmms.repository.FixedAssetInventoryRepository;
import com.ocmms.cmms.service.FixedAssetInventoryService;
import com.ocmms.cmms.service.dto.FixedAssetInventoryDTO;
import com.ocmms.cmms.service.mapper.FixedAssetInventoryMapper;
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
import org.springframework.data.domain.PageImpl;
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
    private static final LocalDate SMALLER_INVENTORY_DATE = LocalDate.ofEpochDay(-1L);

    private static final ZonedDateTime DEFAULT_PLANNED_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_START = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_PLANNED_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_PLANNED_FINISH = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_FINISH = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_PLANNED_FINISH = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_STARTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_STARTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_STARTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_CLOSED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CLOSED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_CLOSED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Boolean DEFAULT_INCLUDE_DISPOSED_ASSETS = false;
    private static final Boolean UPDATED_INCLUDE_DISPOSED_ASSETS = true;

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
    private FixedAssetInventoryMapper fixedAssetInventoryMapper;

    @Mock
    private FixedAssetInventoryService fixedAssetInventoryServiceMock;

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
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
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
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);
        var returnedFixedAssetInventoryDTO = om.readValue(
            restFixedAssetInventoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FixedAssetInventoryDTO.class
        );

        // Validate the FixedAssetInventory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFixedAssetInventory = fixedAssetInventoryMapper.toEntity(returnedFixedAssetInventoryDTO);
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
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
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
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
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
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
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
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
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
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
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
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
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
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        restFixedAssetInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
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
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetInventoriesWithEagerRelationshipsIsEnabled() throws Exception {
        when(fixedAssetInventoryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFixedAssetInventoryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(fixedAssetInventoryServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetInventoriesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(fixedAssetInventoryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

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
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getFixedAssetInventoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        Long id = fixedAssetInventory.getId();

        defaultFixedAssetInventoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFixedAssetInventoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFixedAssetInventoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryCode equals to
        defaultFixedAssetInventoryFiltering(
            "inventoryCode.equals=" + DEFAULT_INVENTORY_CODE,
            "inventoryCode.equals=" + UPDATED_INVENTORY_CODE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryCode in
        defaultFixedAssetInventoryFiltering(
            "inventoryCode.in=" + DEFAULT_INVENTORY_CODE + "," + UPDATED_INVENTORY_CODE,
            "inventoryCode.in=" + UPDATED_INVENTORY_CODE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryCode is not null
        defaultFixedAssetInventoryFiltering("inventoryCode.specified=true", "inventoryCode.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryCode contains
        defaultFixedAssetInventoryFiltering(
            "inventoryCode.contains=" + DEFAULT_INVENTORY_CODE,
            "inventoryCode.contains=" + UPDATED_INVENTORY_CODE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryCode does not contain
        defaultFixedAssetInventoryFiltering(
            "inventoryCode.doesNotContain=" + UPDATED_INVENTORY_CODE,
            "inventoryCode.doesNotContain=" + DEFAULT_INVENTORY_CODE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where name equals to
        defaultFixedAssetInventoryFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where name in
        defaultFixedAssetInventoryFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where name is not null
        defaultFixedAssetInventoryFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where name contains
        defaultFixedAssetInventoryFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where name does not contain
        defaultFixedAssetInventoryFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryType equals to
        defaultFixedAssetInventoryFiltering(
            "inventoryType.equals=" + DEFAULT_INVENTORY_TYPE,
            "inventoryType.equals=" + UPDATED_INVENTORY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryType in
        defaultFixedAssetInventoryFiltering(
            "inventoryType.in=" + DEFAULT_INVENTORY_TYPE + "," + UPDATED_INVENTORY_TYPE,
            "inventoryType.in=" + UPDATED_INVENTORY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryType is not null
        defaultFixedAssetInventoryFiltering("inventoryType.specified=true", "inventoryType.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where status equals to
        defaultFixedAssetInventoryFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where status in
        defaultFixedAssetInventoryFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where status is not null
        defaultFixedAssetInventoryFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryDate equals to
        defaultFixedAssetInventoryFiltering(
            "inventoryDate.equals=" + DEFAULT_INVENTORY_DATE,
            "inventoryDate.equals=" + UPDATED_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryDate in
        defaultFixedAssetInventoryFiltering(
            "inventoryDate.in=" + DEFAULT_INVENTORY_DATE + "," + UPDATED_INVENTORY_DATE,
            "inventoryDate.in=" + UPDATED_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryDate is not null
        defaultFixedAssetInventoryFiltering("inventoryDate.specified=true", "inventoryDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryDate is greater than or equal to
        defaultFixedAssetInventoryFiltering(
            "inventoryDate.greaterThanOrEqual=" + DEFAULT_INVENTORY_DATE,
            "inventoryDate.greaterThanOrEqual=" + UPDATED_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryDate is less than or equal to
        defaultFixedAssetInventoryFiltering(
            "inventoryDate.lessThanOrEqual=" + DEFAULT_INVENTORY_DATE,
            "inventoryDate.lessThanOrEqual=" + SMALLER_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryDate is less than
        defaultFixedAssetInventoryFiltering(
            "inventoryDate.lessThan=" + UPDATED_INVENTORY_DATE,
            "inventoryDate.lessThan=" + DEFAULT_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByInventoryDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where inventoryDate is greater than
        defaultFixedAssetInventoryFiltering(
            "inventoryDate.greaterThan=" + SMALLER_INVENTORY_DATE,
            "inventoryDate.greaterThan=" + DEFAULT_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedStart equals to
        defaultFixedAssetInventoryFiltering("plannedStart.equals=" + DEFAULT_PLANNED_START, "plannedStart.equals=" + UPDATED_PLANNED_START);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedStart in
        defaultFixedAssetInventoryFiltering(
            "plannedStart.in=" + DEFAULT_PLANNED_START + "," + UPDATED_PLANNED_START,
            "plannedStart.in=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedStart is not null
        defaultFixedAssetInventoryFiltering("plannedStart.specified=true", "plannedStart.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedStart is greater than or equal to
        defaultFixedAssetInventoryFiltering(
            "plannedStart.greaterThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.greaterThanOrEqual=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedStart is less than or equal to
        defaultFixedAssetInventoryFiltering(
            "plannedStart.lessThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.lessThanOrEqual=" + SMALLER_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedStart is less than
        defaultFixedAssetInventoryFiltering(
            "plannedStart.lessThan=" + UPDATED_PLANNED_START,
            "plannedStart.lessThan=" + DEFAULT_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedStart is greater than
        defaultFixedAssetInventoryFiltering(
            "plannedStart.greaterThan=" + SMALLER_PLANNED_START,
            "plannedStart.greaterThan=" + DEFAULT_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedFinish equals to
        defaultFixedAssetInventoryFiltering(
            "plannedFinish.equals=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.equals=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedFinish in
        defaultFixedAssetInventoryFiltering(
            "plannedFinish.in=" + DEFAULT_PLANNED_FINISH + "," + UPDATED_PLANNED_FINISH,
            "plannedFinish.in=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedFinish is not null
        defaultFixedAssetInventoryFiltering("plannedFinish.specified=true", "plannedFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedFinish is greater than or equal to
        defaultFixedAssetInventoryFiltering(
            "plannedFinish.greaterThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.greaterThanOrEqual=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedFinish is less than or equal to
        defaultFixedAssetInventoryFiltering(
            "plannedFinish.lessThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.lessThanOrEqual=" + SMALLER_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedFinish is less than
        defaultFixedAssetInventoryFiltering(
            "plannedFinish.lessThan=" + UPDATED_PLANNED_FINISH,
            "plannedFinish.lessThan=" + DEFAULT_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByPlannedFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where plannedFinish is greater than
        defaultFixedAssetInventoryFiltering(
            "plannedFinish.greaterThan=" + SMALLER_PLANNED_FINISH,
            "plannedFinish.greaterThan=" + DEFAULT_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStartedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where startedAt equals to
        defaultFixedAssetInventoryFiltering("startedAt.equals=" + DEFAULT_STARTED_AT, "startedAt.equals=" + UPDATED_STARTED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStartedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where startedAt in
        defaultFixedAssetInventoryFiltering(
            "startedAt.in=" + DEFAULT_STARTED_AT + "," + UPDATED_STARTED_AT,
            "startedAt.in=" + UPDATED_STARTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStartedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where startedAt is not null
        defaultFixedAssetInventoryFiltering("startedAt.specified=true", "startedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStartedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where startedAt is greater than or equal to
        defaultFixedAssetInventoryFiltering(
            "startedAt.greaterThanOrEqual=" + DEFAULT_STARTED_AT,
            "startedAt.greaterThanOrEqual=" + UPDATED_STARTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStartedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where startedAt is less than or equal to
        defaultFixedAssetInventoryFiltering(
            "startedAt.lessThanOrEqual=" + DEFAULT_STARTED_AT,
            "startedAt.lessThanOrEqual=" + SMALLER_STARTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStartedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where startedAt is less than
        defaultFixedAssetInventoryFiltering("startedAt.lessThan=" + UPDATED_STARTED_AT, "startedAt.lessThan=" + DEFAULT_STARTED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByStartedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where startedAt is greater than
        defaultFixedAssetInventoryFiltering("startedAt.greaterThan=" + SMALLER_STARTED_AT, "startedAt.greaterThan=" + DEFAULT_STARTED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesBySubmittedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where submittedAt equals to
        defaultFixedAssetInventoryFiltering("submittedAt.equals=" + DEFAULT_SUBMITTED_AT, "submittedAt.equals=" + UPDATED_SUBMITTED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesBySubmittedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where submittedAt in
        defaultFixedAssetInventoryFiltering(
            "submittedAt.in=" + DEFAULT_SUBMITTED_AT + "," + UPDATED_SUBMITTED_AT,
            "submittedAt.in=" + UPDATED_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesBySubmittedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where submittedAt is not null
        defaultFixedAssetInventoryFiltering("submittedAt.specified=true", "submittedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesBySubmittedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where submittedAt is greater than or equal to
        defaultFixedAssetInventoryFiltering(
            "submittedAt.greaterThanOrEqual=" + DEFAULT_SUBMITTED_AT,
            "submittedAt.greaterThanOrEqual=" + UPDATED_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesBySubmittedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where submittedAt is less than or equal to
        defaultFixedAssetInventoryFiltering(
            "submittedAt.lessThanOrEqual=" + DEFAULT_SUBMITTED_AT,
            "submittedAt.lessThanOrEqual=" + SMALLER_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesBySubmittedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where submittedAt is less than
        defaultFixedAssetInventoryFiltering("submittedAt.lessThan=" + UPDATED_SUBMITTED_AT, "submittedAt.lessThan=" + DEFAULT_SUBMITTED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesBySubmittedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where submittedAt is greater than
        defaultFixedAssetInventoryFiltering(
            "submittedAt.greaterThan=" + SMALLER_SUBMITTED_AT,
            "submittedAt.greaterThan=" + DEFAULT_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByApprovedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where approvedAt equals to
        defaultFixedAssetInventoryFiltering("approvedAt.equals=" + DEFAULT_APPROVED_AT, "approvedAt.equals=" + UPDATED_APPROVED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByApprovedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where approvedAt in
        defaultFixedAssetInventoryFiltering(
            "approvedAt.in=" + DEFAULT_APPROVED_AT + "," + UPDATED_APPROVED_AT,
            "approvedAt.in=" + UPDATED_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByApprovedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where approvedAt is not null
        defaultFixedAssetInventoryFiltering("approvedAt.specified=true", "approvedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByApprovedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where approvedAt is greater than or equal to
        defaultFixedAssetInventoryFiltering(
            "approvedAt.greaterThanOrEqual=" + DEFAULT_APPROVED_AT,
            "approvedAt.greaterThanOrEqual=" + UPDATED_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByApprovedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where approvedAt is less than or equal to
        defaultFixedAssetInventoryFiltering(
            "approvedAt.lessThanOrEqual=" + DEFAULT_APPROVED_AT,
            "approvedAt.lessThanOrEqual=" + SMALLER_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByApprovedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where approvedAt is less than
        defaultFixedAssetInventoryFiltering("approvedAt.lessThan=" + UPDATED_APPROVED_AT, "approvedAt.lessThan=" + DEFAULT_APPROVED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByApprovedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where approvedAt is greater than
        defaultFixedAssetInventoryFiltering(
            "approvedAt.greaterThan=" + SMALLER_APPROVED_AT,
            "approvedAt.greaterThan=" + DEFAULT_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByClosedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where closedAt equals to
        defaultFixedAssetInventoryFiltering("closedAt.equals=" + DEFAULT_CLOSED_AT, "closedAt.equals=" + UPDATED_CLOSED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByClosedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where closedAt in
        defaultFixedAssetInventoryFiltering(
            "closedAt.in=" + DEFAULT_CLOSED_AT + "," + UPDATED_CLOSED_AT,
            "closedAt.in=" + UPDATED_CLOSED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByClosedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where closedAt is not null
        defaultFixedAssetInventoryFiltering("closedAt.specified=true", "closedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByClosedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where closedAt is greater than or equal to
        defaultFixedAssetInventoryFiltering(
            "closedAt.greaterThanOrEqual=" + DEFAULT_CLOSED_AT,
            "closedAt.greaterThanOrEqual=" + UPDATED_CLOSED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByClosedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where closedAt is less than or equal to
        defaultFixedAssetInventoryFiltering(
            "closedAt.lessThanOrEqual=" + DEFAULT_CLOSED_AT,
            "closedAt.lessThanOrEqual=" + SMALLER_CLOSED_AT
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByClosedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where closedAt is less than
        defaultFixedAssetInventoryFiltering("closedAt.lessThan=" + UPDATED_CLOSED_AT, "closedAt.lessThan=" + DEFAULT_CLOSED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByClosedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where closedAt is greater than
        defaultFixedAssetInventoryFiltering("closedAt.greaterThan=" + SMALLER_CLOSED_AT, "closedAt.greaterThan=" + DEFAULT_CLOSED_AT);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByIncludeDisposedAssetsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where includeDisposedAssets equals to
        defaultFixedAssetInventoryFiltering(
            "includeDisposedAssets.equals=" + DEFAULT_INCLUDE_DISPOSED_ASSETS,
            "includeDisposedAssets.equals=" + UPDATED_INCLUDE_DISPOSED_ASSETS
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByIncludeDisposedAssetsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where includeDisposedAssets in
        defaultFixedAssetInventoryFiltering(
            "includeDisposedAssets.in=" + DEFAULT_INCLUDE_DISPOSED_ASSETS + "," + UPDATED_INCLUDE_DISPOSED_ASSETS,
            "includeDisposedAssets.in=" + UPDATED_INCLUDE_DISPOSED_ASSETS
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByIncludeDisposedAssetsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where includeDisposedAssets is not null
        defaultFixedAssetInventoryFiltering("includeDisposedAssets.specified=true", "includeDisposedAssets.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where createdBy equals to
        defaultFixedAssetInventoryFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where createdBy in
        defaultFixedAssetInventoryFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where createdBy is not null
        defaultFixedAssetInventoryFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where createdBy contains
        defaultFixedAssetInventoryFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where createdBy does not contain
        defaultFixedAssetInventoryFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where createdDate equals to
        defaultFixedAssetInventoryFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where createdDate in
        defaultFixedAssetInventoryFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where createdDate is not null
        defaultFixedAssetInventoryFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where lastModifiedBy equals to
        defaultFixedAssetInventoryFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where lastModifiedBy in
        defaultFixedAssetInventoryFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where lastModifiedBy is not null
        defaultFixedAssetInventoryFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where lastModifiedBy contains
        defaultFixedAssetInventoryFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where lastModifiedBy does not contain
        defaultFixedAssetInventoryFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where lastModifiedDate equals to
        defaultFixedAssetInventoryFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where lastModifiedDate in
        defaultFixedAssetInventoryFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAssetInventory = fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);

        // Get all the fixedAssetInventoryList where lastModifiedDate is not null
        defaultFixedAssetInventoryFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByCoordinatorIsEqualToSomething() throws Exception {
        OrganizationMember coordinator;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);
            coordinator = OrganizationMemberResourceIT.createEntity();
        } else {
            coordinator = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(coordinator);
        em.flush();
        fixedAssetInventory.setCoordinator(coordinator);
        fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);
        Long coordinatorId = coordinator.getId();
        // Get all the fixedAssetInventoryList where coordinator equals to coordinatorId
        defaultFixedAssetInventoryShouldBeFound("coordinatorId.equals=" + coordinatorId);

        // Get all the fixedAssetInventoryList where coordinator equals to (coordinatorId + 1)
        defaultFixedAssetInventoryShouldNotBeFound("coordinatorId.equals=" + (coordinatorId + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetInventoriesByApprovedByIsEqualToSomething() throws Exception {
        OrganizationMember approvedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);
            approvedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            approvedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approvedBy);
        em.flush();
        fixedAssetInventory.setApprovedBy(approvedBy);
        fixedAssetInventoryRepository.saveAndFlush(fixedAssetInventory);
        Long approvedById = approvedBy.getId();
        // Get all the fixedAssetInventoryList where approvedBy equals to approvedById
        defaultFixedAssetInventoryShouldBeFound("approvedById.equals=" + approvedById);

        // Get all the fixedAssetInventoryList where approvedBy equals to (approvedById + 1)
        defaultFixedAssetInventoryShouldNotBeFound("approvedById.equals=" + (approvedById + 1));
    }

    private void defaultFixedAssetInventoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultFixedAssetInventoryShouldBeFound(shouldBeFound);
        defaultFixedAssetInventoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFixedAssetInventoryShouldBeFound(String filter) throws Exception {
        restFixedAssetInventoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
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
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restFixedAssetInventoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFixedAssetInventoryShouldNotBeFound(String filter) throws Exception {
        restFixedAssetInventoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFixedAssetInventoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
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
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(updatedFixedAssetInventory);

        restFixedAssetInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetInventoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventoryDTO))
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

        // Create the FixedAssetInventory
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetInventoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventoryDTO))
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

        // Create the FixedAssetInventory
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetInventoryDTO))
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

        // Create the FixedAssetInventory
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetInventoryDTO)))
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
            .memo(UPDATED_MEMO)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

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
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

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

        // Create the FixedAssetInventory
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fixedAssetInventoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetInventoryDTO))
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

        // Create the FixedAssetInventory
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetInventoryDTO))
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

        // Create the FixedAssetInventory
        FixedAssetInventoryDTO fixedAssetInventoryDTO = fixedAssetInventoryMapper.toDto(fixedAssetInventory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fixedAssetInventoryDTO))
            )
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
