package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialInventoryCountAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialInventoryCount;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryStatus;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryType;
import com.ocmms.cmms.repository.MaterialInventoryCountRepository;
import com.ocmms.cmms.service.MaterialInventoryCountService;
import com.ocmms.cmms.service.dto.MaterialInventoryCountDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryCountMapper;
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
 * Integration tests for the {@link MaterialInventoryCountResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaterialInventoryCountResourceIT {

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

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/material-inventory-counts";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialInventoryCountRepository materialInventoryCountRepository;

    @Mock
    private MaterialInventoryCountRepository materialInventoryCountRepositoryMock;

    @Autowired
    private MaterialInventoryCountMapper materialInventoryCountMapper;

    @Mock
    private MaterialInventoryCountService materialInventoryCountServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialInventoryCountMockMvc;

    private MaterialInventoryCount materialInventoryCount;

    private MaterialInventoryCount insertedMaterialInventoryCount;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInventoryCount createEntity() {
        return new MaterialInventoryCount()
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
            .memo(DEFAULT_MEMO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInventoryCount createUpdatedEntity() {
        return new MaterialInventoryCount()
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
            .memo(UPDATED_MEMO);
    }

    @BeforeEach
    void initTest() {
        materialInventoryCount = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialInventoryCount != null) {
            materialInventoryCountRepository.delete(insertedMaterialInventoryCount);
            insertedMaterialInventoryCount = null;
        }
    }

    @Test
    @Transactional
    void createMaterialInventoryCount() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialInventoryCount
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);
        var returnedMaterialInventoryCountDTO = om.readValue(
            restMaterialInventoryCountMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialInventoryCountDTO.class
        );

        // Validate the MaterialInventoryCount in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialInventoryCount = materialInventoryCountMapper.toEntity(returnedMaterialInventoryCountDTO);
        assertMaterialInventoryCountUpdatableFieldsEquals(
            returnedMaterialInventoryCount,
            getPersistedMaterialInventoryCount(returnedMaterialInventoryCount)
        );

        insertedMaterialInventoryCount = returnedMaterialInventoryCount;
    }

    @Test
    @Transactional
    void createMaterialInventoryCountWithExistingId() throws Exception {
        // Create the MaterialInventoryCount with an existing ID
        materialInventoryCount.setId(1L);
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialInventoryCountMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCount in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkInventoryCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInventoryCount.setInventoryCode(null);

        // Create the MaterialInventoryCount, which fails.
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        restMaterialInventoryCountMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInventoryCount.setName(null);

        // Create the MaterialInventoryCount, which fails.
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        restMaterialInventoryCountMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInventoryTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInventoryCount.setInventoryType(null);

        // Create the MaterialInventoryCount, which fails.
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        restMaterialInventoryCountMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInventoryCount.setStatus(null);

        // Create the MaterialInventoryCount, which fails.
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        restMaterialInventoryCountMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInventoryDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInventoryCount.setInventoryDate(null);

        // Create the MaterialInventoryCount, which fails.
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        restMaterialInventoryCountMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCounts() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList
        restMaterialInventoryCountMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInventoryCount.getId().intValue())))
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
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialInventoryCountsWithEagerRelationshipsIsEnabled() throws Exception {
        when(materialInventoryCountServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialInventoryCountMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(materialInventoryCountServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialInventoryCountsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(materialInventoryCountServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialInventoryCountMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(materialInventoryCountRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaterialInventoryCount() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get the materialInventoryCount
        restMaterialInventoryCountMockMvc
            .perform(get(ENTITY_API_URL_ID, materialInventoryCount.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialInventoryCount.getId().intValue()))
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
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO));
    }

    @Test
    @Transactional
    void getMaterialInventoryCountsByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        Long id = materialInventoryCount.getId();

        defaultMaterialInventoryCountFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialInventoryCountFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialInventoryCountFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryCode equals to
        defaultMaterialInventoryCountFiltering(
            "inventoryCode.equals=" + DEFAULT_INVENTORY_CODE,
            "inventoryCode.equals=" + UPDATED_INVENTORY_CODE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryCode in
        defaultMaterialInventoryCountFiltering(
            "inventoryCode.in=" + DEFAULT_INVENTORY_CODE + "," + UPDATED_INVENTORY_CODE,
            "inventoryCode.in=" + UPDATED_INVENTORY_CODE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryCode is not null
        defaultMaterialInventoryCountFiltering("inventoryCode.specified=true", "inventoryCode.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryCode contains
        defaultMaterialInventoryCountFiltering(
            "inventoryCode.contains=" + DEFAULT_INVENTORY_CODE,
            "inventoryCode.contains=" + UPDATED_INVENTORY_CODE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryCode does not contain
        defaultMaterialInventoryCountFiltering(
            "inventoryCode.doesNotContain=" + UPDATED_INVENTORY_CODE,
            "inventoryCode.doesNotContain=" + DEFAULT_INVENTORY_CODE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where name equals to
        defaultMaterialInventoryCountFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where name in
        defaultMaterialInventoryCountFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where name is not null
        defaultMaterialInventoryCountFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where name contains
        defaultMaterialInventoryCountFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where name does not contain
        defaultMaterialInventoryCountFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryType equals to
        defaultMaterialInventoryCountFiltering(
            "inventoryType.equals=" + DEFAULT_INVENTORY_TYPE,
            "inventoryType.equals=" + UPDATED_INVENTORY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryType in
        defaultMaterialInventoryCountFiltering(
            "inventoryType.in=" + DEFAULT_INVENTORY_TYPE + "," + UPDATED_INVENTORY_TYPE,
            "inventoryType.in=" + UPDATED_INVENTORY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryType is not null
        defaultMaterialInventoryCountFiltering("inventoryType.specified=true", "inventoryType.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where status equals to
        defaultMaterialInventoryCountFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where status in
        defaultMaterialInventoryCountFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where status is not null
        defaultMaterialInventoryCountFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByScopeDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where scopeDescription equals to
        defaultMaterialInventoryCountFiltering(
            "scopeDescription.equals=" + DEFAULT_SCOPE_DESCRIPTION,
            "scopeDescription.equals=" + UPDATED_SCOPE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByScopeDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where scopeDescription in
        defaultMaterialInventoryCountFiltering(
            "scopeDescription.in=" + DEFAULT_SCOPE_DESCRIPTION + "," + UPDATED_SCOPE_DESCRIPTION,
            "scopeDescription.in=" + UPDATED_SCOPE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByScopeDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where scopeDescription is not null
        defaultMaterialInventoryCountFiltering("scopeDescription.specified=true", "scopeDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByScopeDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where scopeDescription contains
        defaultMaterialInventoryCountFiltering(
            "scopeDescription.contains=" + DEFAULT_SCOPE_DESCRIPTION,
            "scopeDescription.contains=" + UPDATED_SCOPE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByScopeDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where scopeDescription does not contain
        defaultMaterialInventoryCountFiltering(
            "scopeDescription.doesNotContain=" + UPDATED_SCOPE_DESCRIPTION,
            "scopeDescription.doesNotContain=" + DEFAULT_SCOPE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryDate equals to
        defaultMaterialInventoryCountFiltering(
            "inventoryDate.equals=" + DEFAULT_INVENTORY_DATE,
            "inventoryDate.equals=" + UPDATED_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryDate in
        defaultMaterialInventoryCountFiltering(
            "inventoryDate.in=" + DEFAULT_INVENTORY_DATE + "," + UPDATED_INVENTORY_DATE,
            "inventoryDate.in=" + UPDATED_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryDate is not null
        defaultMaterialInventoryCountFiltering("inventoryDate.specified=true", "inventoryDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryDate is greater than or equal to
        defaultMaterialInventoryCountFiltering(
            "inventoryDate.greaterThanOrEqual=" + DEFAULT_INVENTORY_DATE,
            "inventoryDate.greaterThanOrEqual=" + UPDATED_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryDate is less than or equal to
        defaultMaterialInventoryCountFiltering(
            "inventoryDate.lessThanOrEqual=" + DEFAULT_INVENTORY_DATE,
            "inventoryDate.lessThanOrEqual=" + SMALLER_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryDate is less than
        defaultMaterialInventoryCountFiltering(
            "inventoryDate.lessThan=" + UPDATED_INVENTORY_DATE,
            "inventoryDate.lessThan=" + DEFAULT_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByInventoryDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where inventoryDate is greater than
        defaultMaterialInventoryCountFiltering(
            "inventoryDate.greaterThan=" + SMALLER_INVENTORY_DATE,
            "inventoryDate.greaterThan=" + DEFAULT_INVENTORY_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedStart equals to
        defaultMaterialInventoryCountFiltering(
            "plannedStart.equals=" + DEFAULT_PLANNED_START,
            "plannedStart.equals=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedStart in
        defaultMaterialInventoryCountFiltering(
            "plannedStart.in=" + DEFAULT_PLANNED_START + "," + UPDATED_PLANNED_START,
            "plannedStart.in=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedStart is not null
        defaultMaterialInventoryCountFiltering("plannedStart.specified=true", "plannedStart.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedStart is greater than or equal to
        defaultMaterialInventoryCountFiltering(
            "plannedStart.greaterThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.greaterThanOrEqual=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedStart is less than or equal to
        defaultMaterialInventoryCountFiltering(
            "plannedStart.lessThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.lessThanOrEqual=" + SMALLER_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedStart is less than
        defaultMaterialInventoryCountFiltering(
            "plannedStart.lessThan=" + UPDATED_PLANNED_START,
            "plannedStart.lessThan=" + DEFAULT_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedStart is greater than
        defaultMaterialInventoryCountFiltering(
            "plannedStart.greaterThan=" + SMALLER_PLANNED_START,
            "plannedStart.greaterThan=" + DEFAULT_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedFinishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedFinish equals to
        defaultMaterialInventoryCountFiltering(
            "plannedFinish.equals=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.equals=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedFinishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedFinish in
        defaultMaterialInventoryCountFiltering(
            "plannedFinish.in=" + DEFAULT_PLANNED_FINISH + "," + UPDATED_PLANNED_FINISH,
            "plannedFinish.in=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedFinishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedFinish is not null
        defaultMaterialInventoryCountFiltering("plannedFinish.specified=true", "plannedFinish.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedFinishIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedFinish is greater than or equal to
        defaultMaterialInventoryCountFiltering(
            "plannedFinish.greaterThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.greaterThanOrEqual=" + UPDATED_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedFinishIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedFinish is less than or equal to
        defaultMaterialInventoryCountFiltering(
            "plannedFinish.lessThanOrEqual=" + DEFAULT_PLANNED_FINISH,
            "plannedFinish.lessThanOrEqual=" + SMALLER_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedFinishIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedFinish is less than
        defaultMaterialInventoryCountFiltering(
            "plannedFinish.lessThan=" + UPDATED_PLANNED_FINISH,
            "plannedFinish.lessThan=" + DEFAULT_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByPlannedFinishIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where plannedFinish is greater than
        defaultMaterialInventoryCountFiltering(
            "plannedFinish.greaterThan=" + SMALLER_PLANNED_FINISH,
            "plannedFinish.greaterThan=" + DEFAULT_PLANNED_FINISH
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStartedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where startedAt equals to
        defaultMaterialInventoryCountFiltering("startedAt.equals=" + DEFAULT_STARTED_AT, "startedAt.equals=" + UPDATED_STARTED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStartedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where startedAt in
        defaultMaterialInventoryCountFiltering(
            "startedAt.in=" + DEFAULT_STARTED_AT + "," + UPDATED_STARTED_AT,
            "startedAt.in=" + UPDATED_STARTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStartedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where startedAt is not null
        defaultMaterialInventoryCountFiltering("startedAt.specified=true", "startedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStartedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where startedAt is greater than or equal to
        defaultMaterialInventoryCountFiltering(
            "startedAt.greaterThanOrEqual=" + DEFAULT_STARTED_AT,
            "startedAt.greaterThanOrEqual=" + UPDATED_STARTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStartedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where startedAt is less than or equal to
        defaultMaterialInventoryCountFiltering(
            "startedAt.lessThanOrEqual=" + DEFAULT_STARTED_AT,
            "startedAt.lessThanOrEqual=" + SMALLER_STARTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStartedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where startedAt is less than
        defaultMaterialInventoryCountFiltering("startedAt.lessThan=" + UPDATED_STARTED_AT, "startedAt.lessThan=" + DEFAULT_STARTED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByStartedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where startedAt is greater than
        defaultMaterialInventoryCountFiltering(
            "startedAt.greaterThan=" + SMALLER_STARTED_AT,
            "startedAt.greaterThan=" + DEFAULT_STARTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsBySubmittedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where submittedAt equals to
        defaultMaterialInventoryCountFiltering("submittedAt.equals=" + DEFAULT_SUBMITTED_AT, "submittedAt.equals=" + UPDATED_SUBMITTED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsBySubmittedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where submittedAt in
        defaultMaterialInventoryCountFiltering(
            "submittedAt.in=" + DEFAULT_SUBMITTED_AT + "," + UPDATED_SUBMITTED_AT,
            "submittedAt.in=" + UPDATED_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsBySubmittedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where submittedAt is not null
        defaultMaterialInventoryCountFiltering("submittedAt.specified=true", "submittedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsBySubmittedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where submittedAt is greater than or equal to
        defaultMaterialInventoryCountFiltering(
            "submittedAt.greaterThanOrEqual=" + DEFAULT_SUBMITTED_AT,
            "submittedAt.greaterThanOrEqual=" + UPDATED_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsBySubmittedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where submittedAt is less than or equal to
        defaultMaterialInventoryCountFiltering(
            "submittedAt.lessThanOrEqual=" + DEFAULT_SUBMITTED_AT,
            "submittedAt.lessThanOrEqual=" + SMALLER_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsBySubmittedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where submittedAt is less than
        defaultMaterialInventoryCountFiltering(
            "submittedAt.lessThan=" + UPDATED_SUBMITTED_AT,
            "submittedAt.lessThan=" + DEFAULT_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsBySubmittedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where submittedAt is greater than
        defaultMaterialInventoryCountFiltering(
            "submittedAt.greaterThan=" + SMALLER_SUBMITTED_AT,
            "submittedAt.greaterThan=" + DEFAULT_SUBMITTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByApprovedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where approvedAt equals to
        defaultMaterialInventoryCountFiltering("approvedAt.equals=" + DEFAULT_APPROVED_AT, "approvedAt.equals=" + UPDATED_APPROVED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByApprovedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where approvedAt in
        defaultMaterialInventoryCountFiltering(
            "approvedAt.in=" + DEFAULT_APPROVED_AT + "," + UPDATED_APPROVED_AT,
            "approvedAt.in=" + UPDATED_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByApprovedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where approvedAt is not null
        defaultMaterialInventoryCountFiltering("approvedAt.specified=true", "approvedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByApprovedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where approvedAt is greater than or equal to
        defaultMaterialInventoryCountFiltering(
            "approvedAt.greaterThanOrEqual=" + DEFAULT_APPROVED_AT,
            "approvedAt.greaterThanOrEqual=" + UPDATED_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByApprovedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where approvedAt is less than or equal to
        defaultMaterialInventoryCountFiltering(
            "approvedAt.lessThanOrEqual=" + DEFAULT_APPROVED_AT,
            "approvedAt.lessThanOrEqual=" + SMALLER_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByApprovedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where approvedAt is less than
        defaultMaterialInventoryCountFiltering("approvedAt.lessThan=" + UPDATED_APPROVED_AT, "approvedAt.lessThan=" + DEFAULT_APPROVED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByApprovedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where approvedAt is greater than
        defaultMaterialInventoryCountFiltering(
            "approvedAt.greaterThan=" + SMALLER_APPROVED_AT,
            "approvedAt.greaterThan=" + DEFAULT_APPROVED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByClosedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where closedAt equals to
        defaultMaterialInventoryCountFiltering("closedAt.equals=" + DEFAULT_CLOSED_AT, "closedAt.equals=" + UPDATED_CLOSED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByClosedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where closedAt in
        defaultMaterialInventoryCountFiltering(
            "closedAt.in=" + DEFAULT_CLOSED_AT + "," + UPDATED_CLOSED_AT,
            "closedAt.in=" + UPDATED_CLOSED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByClosedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where closedAt is not null
        defaultMaterialInventoryCountFiltering("closedAt.specified=true", "closedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByClosedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where closedAt is greater than or equal to
        defaultMaterialInventoryCountFiltering(
            "closedAt.greaterThanOrEqual=" + DEFAULT_CLOSED_AT,
            "closedAt.greaterThanOrEqual=" + UPDATED_CLOSED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByClosedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where closedAt is less than or equal to
        defaultMaterialInventoryCountFiltering(
            "closedAt.lessThanOrEqual=" + DEFAULT_CLOSED_AT,
            "closedAt.lessThanOrEqual=" + SMALLER_CLOSED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByClosedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where closedAt is less than
        defaultMaterialInventoryCountFiltering("closedAt.lessThan=" + UPDATED_CLOSED_AT, "closedAt.lessThan=" + DEFAULT_CLOSED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByClosedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where closedAt is greater than
        defaultMaterialInventoryCountFiltering("closedAt.greaterThan=" + SMALLER_CLOSED_AT, "closedAt.greaterThan=" + DEFAULT_CLOSED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where memo equals to
        defaultMaterialInventoryCountFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where memo in
        defaultMaterialInventoryCountFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where memo is not null
        defaultMaterialInventoryCountFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where memo contains
        defaultMaterialInventoryCountFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        // Get all the materialInventoryCountList where memo does not contain
        defaultMaterialInventoryCountFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByCoordinatorIsEqualToSomething() throws Exception {
        OrganizationMember coordinator;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            materialInventoryCountRepository.saveAndFlush(materialInventoryCount);
            coordinator = OrganizationMemberResourceIT.createEntity();
        } else {
            coordinator = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(coordinator);
        em.flush();
        materialInventoryCount.setCoordinator(coordinator);
        materialInventoryCountRepository.saveAndFlush(materialInventoryCount);
        Long coordinatorId = coordinator.getId();
        // Get all the materialInventoryCountList where coordinator equals to coordinatorId
        defaultMaterialInventoryCountShouldBeFound("coordinatorId.equals=" + coordinatorId);

        // Get all the materialInventoryCountList where coordinator equals to (coordinatorId + 1)
        defaultMaterialInventoryCountShouldNotBeFound("coordinatorId.equals=" + (coordinatorId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountsByApprovedByIsEqualToSomething() throws Exception {
        OrganizationMember approvedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            materialInventoryCountRepository.saveAndFlush(materialInventoryCount);
            approvedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            approvedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approvedBy);
        em.flush();
        materialInventoryCount.setApprovedBy(approvedBy);
        materialInventoryCountRepository.saveAndFlush(materialInventoryCount);
        Long approvedById = approvedBy.getId();
        // Get all the materialInventoryCountList where approvedBy equals to approvedById
        defaultMaterialInventoryCountShouldBeFound("approvedById.equals=" + approvedById);

        // Get all the materialInventoryCountList where approvedBy equals to (approvedById + 1)
        defaultMaterialInventoryCountShouldNotBeFound("approvedById.equals=" + (approvedById + 1));
    }

    private void defaultMaterialInventoryCountFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialInventoryCountShouldBeFound(shouldBeFound);
        defaultMaterialInventoryCountShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialInventoryCountShouldBeFound(String filter) throws Exception {
        restMaterialInventoryCountMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInventoryCount.getId().intValue())))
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
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));

        // Check, that the count call also returns 1
        restMaterialInventoryCountMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialInventoryCountShouldNotBeFound(String filter) throws Exception {
        restMaterialInventoryCountMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialInventoryCountMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialInventoryCount() throws Exception {
        // Get the materialInventoryCount
        restMaterialInventoryCountMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialInventoryCount() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventoryCount
        MaterialInventoryCount updatedMaterialInventoryCount = materialInventoryCountRepository
            .findById(materialInventoryCount.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialInventoryCount are not directly saved in db
        em.detach(updatedMaterialInventoryCount);
        updatedMaterialInventoryCount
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
            .memo(UPDATED_MEMO);
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(updatedMaterialInventoryCount);

        restMaterialInventoryCountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInventoryCountDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryCountDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventoryCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialInventoryCountToMatchAllProperties(updatedMaterialInventoryCount);
    }

    @Test
    @Transactional
    void putNonExistingMaterialInventoryCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCount.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCount
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInventoryCountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInventoryCountDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryCountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialInventoryCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCount.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCount
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryCountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryCountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialInventoryCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCount.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCount
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryCountMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInventoryCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialInventoryCountWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventoryCount using partial update
        MaterialInventoryCount partialUpdatedMaterialInventoryCount = new MaterialInventoryCount();
        partialUpdatedMaterialInventoryCount.setId(materialInventoryCount.getId());

        partialUpdatedMaterialInventoryCount
            .inventoryCode(UPDATED_INVENTORY_CODE)
            .name(UPDATED_NAME)
            .inventoryType(UPDATED_INVENTORY_TYPE)
            .status(UPDATED_STATUS)
            .scopeDescription(UPDATED_SCOPE_DESCRIPTION)
            .inventoryDate(UPDATED_INVENTORY_DATE)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .approvedAt(UPDATED_APPROVED_AT);

        restMaterialInventoryCountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInventoryCount.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInventoryCount))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventoryCount in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInventoryCountUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialInventoryCount, materialInventoryCount),
            getPersistedMaterialInventoryCount(materialInventoryCount)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialInventoryCountWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventoryCount using partial update
        MaterialInventoryCount partialUpdatedMaterialInventoryCount = new MaterialInventoryCount();
        partialUpdatedMaterialInventoryCount.setId(materialInventoryCount.getId());

        partialUpdatedMaterialInventoryCount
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
            .memo(UPDATED_MEMO);

        restMaterialInventoryCountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInventoryCount.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInventoryCount))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventoryCount in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInventoryCountUpdatableFieldsEquals(
            partialUpdatedMaterialInventoryCount,
            getPersistedMaterialInventoryCount(partialUpdatedMaterialInventoryCount)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialInventoryCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCount.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCount
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInventoryCountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialInventoryCountDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInventoryCountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialInventoryCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCount.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCount
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryCountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInventoryCountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialInventoryCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCount.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCount
        MaterialInventoryCountDTO materialInventoryCountDTO = materialInventoryCountMapper.toDto(materialInventoryCount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryCountMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialInventoryCountDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInventoryCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialInventoryCount() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCount = materialInventoryCountRepository.saveAndFlush(materialInventoryCount);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialInventoryCount
        restMaterialInventoryCountMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialInventoryCount.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialInventoryCountRepository.count();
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

    protected MaterialInventoryCount getPersistedMaterialInventoryCount(MaterialInventoryCount materialInventoryCount) {
        return materialInventoryCountRepository.findById(materialInventoryCount.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialInventoryCountToMatchAllProperties(MaterialInventoryCount expectedMaterialInventoryCount) {
        assertMaterialInventoryCountAllPropertiesEquals(
            expectedMaterialInventoryCount,
            getPersistedMaterialInventoryCount(expectedMaterialInventoryCount)
        );
    }

    protected void assertPersistedMaterialInventoryCountToMatchUpdatableProperties(MaterialInventoryCount expectedMaterialInventoryCount) {
        assertMaterialInventoryCountAllUpdatablePropertiesEquals(
            expectedMaterialInventoryCount,
            getPersistedMaterialInventoryCount(expectedMaterialInventoryCount)
        );
    }
}
