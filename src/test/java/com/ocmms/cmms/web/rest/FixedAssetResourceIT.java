package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.FixedAssetAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AssetStatus;
import com.ocmms.cmms.domain.AssetType;
import com.ocmms.cmms.domain.CostCenter;
import com.ocmms.cmms.domain.Currency;
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.repository.FixedAssetRepository;
import com.ocmms.cmms.service.FixedAssetService;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import com.ocmms.cmms.service.mapper.FixedAssetMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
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
 * Integration tests for the {@link FixedAssetResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FixedAssetResourceIT {

    private static final String DEFAULT_ASSET_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ASSET_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_LOCAL_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_LOCAL_DESCRIPTION = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_ACQUIRED_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ACQUIRED_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_ACQUIRED_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_CAPITALIZED_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_CAPITALIZED_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_CAPITALIZED_DATE = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_CAPITALIZED_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_CAPITALIZED_VALUE = new BigDecimal(2);
    private static final BigDecimal SMALLER_CAPITALIZED_VALUE = new BigDecimal(1 - 1);

    private static final Integer DEFAULT_DEPRECIATION_YEAR = 1;
    private static final Integer UPDATED_DEPRECIATION_YEAR = 2;
    private static final Integer SMALLER_DEPRECIATION_YEAR = 1 - 1;

    private static final String DEFAULT_PROJECT_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_PROJECT_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_CONTRACT = "AAAAAAAAAA";
    private static final String UPDATED_CONTRACT = "BBBBBBBBBB";

    private static final String DEFAULT_DEPARTMENT = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTMENT = "BBBBBBBBBB";

    private static final String DEFAULT_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION = "BBBBBBBBBB";

    private static final String DEFAULT_ROOM = "AAAAAAAAAA";
    private static final String UPDATED_ROOM = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DISPOSED_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DISPOSED_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_DISPOSED_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/fixed-assets";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FixedAssetRepository fixedAssetRepository;

    @Mock
    private FixedAssetRepository fixedAssetRepositoryMock;

    @Autowired
    private FixedAssetMapper fixedAssetMapper;

    @Mock
    private FixedAssetService fixedAssetServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFixedAssetMockMvc;

    private FixedAsset fixedAsset;

    private FixedAsset insertedFixedAsset;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FixedAsset createEntity() {
        return new FixedAsset()
            .assetCode(DEFAULT_ASSET_CODE)
            .description(DEFAULT_DESCRIPTION)
            .localDescription(DEFAULT_LOCAL_DESCRIPTION)
            .acquiredDate(DEFAULT_ACQUIRED_DATE)
            .capitalizedDate(DEFAULT_CAPITALIZED_DATE)
            .capitalizedValue(DEFAULT_CAPITALIZED_VALUE)
            .depreciationYear(DEFAULT_DEPRECIATION_YEAR)
            .projectNumber(DEFAULT_PROJECT_NUMBER)
            .contract(DEFAULT_CONTRACT)
            .department(DEFAULT_DEPARTMENT)
            .location(DEFAULT_LOCATION)
            .room(DEFAULT_ROOM)
            .memo(DEFAULT_MEMO)
            .disposedDate(DEFAULT_DISPOSED_DATE)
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
    public static FixedAsset createUpdatedEntity() {
        return new FixedAsset()
            .assetCode(UPDATED_ASSET_CODE)
            .description(UPDATED_DESCRIPTION)
            .localDescription(UPDATED_LOCAL_DESCRIPTION)
            .acquiredDate(UPDATED_ACQUIRED_DATE)
            .capitalizedDate(UPDATED_CAPITALIZED_DATE)
            .capitalizedValue(UPDATED_CAPITALIZED_VALUE)
            .depreciationYear(UPDATED_DEPRECIATION_YEAR)
            .projectNumber(UPDATED_PROJECT_NUMBER)
            .contract(UPDATED_CONTRACT)
            .department(UPDATED_DEPARTMENT)
            .location(UPDATED_LOCATION)
            .room(UPDATED_ROOM)
            .memo(UPDATED_MEMO)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        fixedAsset = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFixedAsset != null) {
            fixedAssetRepository.delete(insertedFixedAsset);
            insertedFixedAsset = null;
        }
    }

    @Test
    @Transactional
    void createFixedAsset() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);
        var returnedFixedAssetDTO = om.readValue(
            restFixedAssetMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FixedAssetDTO.class
        );

        // Validate the FixedAsset in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFixedAsset = fixedAssetMapper.toEntity(returnedFixedAssetDTO);
        assertFixedAssetUpdatableFieldsEquals(returnedFixedAsset, getPersistedFixedAsset(returnedFixedAsset));

        insertedFixedAsset = returnedFixedAsset;
    }

    @Test
    @Transactional
    void createFixedAssetWithExistingId() throws Exception {
        // Create the FixedAsset with an existing ID
        fixedAsset.setId(1L);
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFixedAssetMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkAssetCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAsset.setAssetCode(null);

        // Create the FixedAsset, which fails.
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        restFixedAssetMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFixedAssets() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fixedAsset.getId().intValue())))
            .andExpect(jsonPath("$.[*].assetCode").value(hasItem(DEFAULT_ASSET_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].localDescription").value(hasItem(DEFAULT_LOCAL_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].acquiredDate").value(hasItem(DEFAULT_ACQUIRED_DATE.toString())))
            .andExpect(jsonPath("$.[*].capitalizedDate").value(hasItem(DEFAULT_CAPITALIZED_DATE.toString())))
            .andExpect(jsonPath("$.[*].capitalizedValue").value(hasItem(sameNumber(DEFAULT_CAPITALIZED_VALUE))))
            .andExpect(jsonPath("$.[*].depreciationYear").value(hasItem(DEFAULT_DEPRECIATION_YEAR)))
            .andExpect(jsonPath("$.[*].projectNumber").value(hasItem(DEFAULT_PROJECT_NUMBER)))
            .andExpect(jsonPath("$.[*].contract").value(hasItem(DEFAULT_CONTRACT)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].room").value(hasItem(DEFAULT_ROOM)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].disposedDate").value(hasItem(DEFAULT_DISPOSED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetsWithEagerRelationshipsIsEnabled() throws Exception {
        when(fixedAssetServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFixedAssetMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(fixedAssetServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFixedAssetsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(fixedAssetServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFixedAssetMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(fixedAssetRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFixedAsset() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get the fixedAsset
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL_ID, fixedAsset.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fixedAsset.getId().intValue()))
            .andExpect(jsonPath("$.assetCode").value(DEFAULT_ASSET_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.localDescription").value(DEFAULT_LOCAL_DESCRIPTION))
            .andExpect(jsonPath("$.acquiredDate").value(DEFAULT_ACQUIRED_DATE.toString()))
            .andExpect(jsonPath("$.capitalizedDate").value(DEFAULT_CAPITALIZED_DATE.toString()))
            .andExpect(jsonPath("$.capitalizedValue").value(sameNumber(DEFAULT_CAPITALIZED_VALUE)))
            .andExpect(jsonPath("$.depreciationYear").value(DEFAULT_DEPRECIATION_YEAR))
            .andExpect(jsonPath("$.projectNumber").value(DEFAULT_PROJECT_NUMBER))
            .andExpect(jsonPath("$.contract").value(DEFAULT_CONTRACT))
            .andExpect(jsonPath("$.department").value(DEFAULT_DEPARTMENT))
            .andExpect(jsonPath("$.location").value(DEFAULT_LOCATION))
            .andExpect(jsonPath("$.room").value(DEFAULT_ROOM))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.disposedDate").value(DEFAULT_DISPOSED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getFixedAssetsByIdFiltering() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        Long id = fixedAsset.getId();

        defaultFixedAssetFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFixedAssetFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFixedAssetFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode equals to
        defaultFixedAssetFiltering("assetCode.equals=" + DEFAULT_ASSET_CODE, "assetCode.equals=" + UPDATED_ASSET_CODE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode in
        defaultFixedAssetFiltering("assetCode.in=" + DEFAULT_ASSET_CODE + "," + UPDATED_ASSET_CODE, "assetCode.in=" + UPDATED_ASSET_CODE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode is not null
        defaultFixedAssetFiltering("assetCode.specified=true", "assetCode.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode contains
        defaultFixedAssetFiltering("assetCode.contains=" + DEFAULT_ASSET_CODE, "assetCode.contains=" + UPDATED_ASSET_CODE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode does not contain
        defaultFixedAssetFiltering("assetCode.doesNotContain=" + UPDATED_ASSET_CODE, "assetCode.doesNotContain=" + DEFAULT_ASSET_CODE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description equals to
        defaultFixedAssetFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description in
        defaultFixedAssetFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description is not null
        defaultFixedAssetFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description contains
        defaultFixedAssetFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description does not contain
        defaultFixedAssetFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription equals to
        defaultFixedAssetFiltering(
            "localDescription.equals=" + DEFAULT_LOCAL_DESCRIPTION,
            "localDescription.equals=" + UPDATED_LOCAL_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription in
        defaultFixedAssetFiltering(
            "localDescription.in=" + DEFAULT_LOCAL_DESCRIPTION + "," + UPDATED_LOCAL_DESCRIPTION,
            "localDescription.in=" + UPDATED_LOCAL_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription is not null
        defaultFixedAssetFiltering("localDescription.specified=true", "localDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription contains
        defaultFixedAssetFiltering(
            "localDescription.contains=" + DEFAULT_LOCAL_DESCRIPTION,
            "localDescription.contains=" + UPDATED_LOCAL_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription does not contain
        defaultFixedAssetFiltering(
            "localDescription.doesNotContain=" + UPDATED_LOCAL_DESCRIPTION,
            "localDescription.doesNotContain=" + DEFAULT_LOCAL_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate equals to
        defaultFixedAssetFiltering("acquiredDate.equals=" + DEFAULT_ACQUIRED_DATE, "acquiredDate.equals=" + UPDATED_ACQUIRED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate in
        defaultFixedAssetFiltering(
            "acquiredDate.in=" + DEFAULT_ACQUIRED_DATE + "," + UPDATED_ACQUIRED_DATE,
            "acquiredDate.in=" + UPDATED_ACQUIRED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate is not null
        defaultFixedAssetFiltering("acquiredDate.specified=true", "acquiredDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate is greater than or equal to
        defaultFixedAssetFiltering(
            "acquiredDate.greaterThanOrEqual=" + DEFAULT_ACQUIRED_DATE,
            "acquiredDate.greaterThanOrEqual=" + UPDATED_ACQUIRED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate is less than or equal to
        defaultFixedAssetFiltering(
            "acquiredDate.lessThanOrEqual=" + DEFAULT_ACQUIRED_DATE,
            "acquiredDate.lessThanOrEqual=" + SMALLER_ACQUIRED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate is less than
        defaultFixedAssetFiltering("acquiredDate.lessThan=" + UPDATED_ACQUIRED_DATE, "acquiredDate.lessThan=" + DEFAULT_ACQUIRED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate is greater than
        defaultFixedAssetFiltering(
            "acquiredDate.greaterThan=" + SMALLER_ACQUIRED_DATE,
            "acquiredDate.greaterThan=" + DEFAULT_ACQUIRED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate equals to
        defaultFixedAssetFiltering(
            "capitalizedDate.equals=" + DEFAULT_CAPITALIZED_DATE,
            "capitalizedDate.equals=" + UPDATED_CAPITALIZED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate in
        defaultFixedAssetFiltering(
            "capitalizedDate.in=" + DEFAULT_CAPITALIZED_DATE + "," + UPDATED_CAPITALIZED_DATE,
            "capitalizedDate.in=" + UPDATED_CAPITALIZED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate is not null
        defaultFixedAssetFiltering("capitalizedDate.specified=true", "capitalizedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate is greater than or equal to
        defaultFixedAssetFiltering(
            "capitalizedDate.greaterThanOrEqual=" + DEFAULT_CAPITALIZED_DATE,
            "capitalizedDate.greaterThanOrEqual=" + UPDATED_CAPITALIZED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate is less than or equal to
        defaultFixedAssetFiltering(
            "capitalizedDate.lessThanOrEqual=" + DEFAULT_CAPITALIZED_DATE,
            "capitalizedDate.lessThanOrEqual=" + SMALLER_CAPITALIZED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate is less than
        defaultFixedAssetFiltering(
            "capitalizedDate.lessThan=" + UPDATED_CAPITALIZED_DATE,
            "capitalizedDate.lessThan=" + DEFAULT_CAPITALIZED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate is greater than
        defaultFixedAssetFiltering(
            "capitalizedDate.greaterThan=" + SMALLER_CAPITALIZED_DATE,
            "capitalizedDate.greaterThan=" + DEFAULT_CAPITALIZED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue equals to
        defaultFixedAssetFiltering(
            "capitalizedValue.equals=" + DEFAULT_CAPITALIZED_VALUE,
            "capitalizedValue.equals=" + UPDATED_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue in
        defaultFixedAssetFiltering(
            "capitalizedValue.in=" + DEFAULT_CAPITALIZED_VALUE + "," + UPDATED_CAPITALIZED_VALUE,
            "capitalizedValue.in=" + UPDATED_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is not null
        defaultFixedAssetFiltering("capitalizedValue.specified=true", "capitalizedValue.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is greater than or equal to
        defaultFixedAssetFiltering(
            "capitalizedValue.greaterThanOrEqual=" + DEFAULT_CAPITALIZED_VALUE,
            "capitalizedValue.greaterThanOrEqual=" + UPDATED_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is less than or equal to
        defaultFixedAssetFiltering(
            "capitalizedValue.lessThanOrEqual=" + DEFAULT_CAPITALIZED_VALUE,
            "capitalizedValue.lessThanOrEqual=" + SMALLER_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is less than
        defaultFixedAssetFiltering(
            "capitalizedValue.lessThan=" + UPDATED_CAPITALIZED_VALUE,
            "capitalizedValue.lessThan=" + DEFAULT_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is greater than
        defaultFixedAssetFiltering(
            "capitalizedValue.greaterThan=" + SMALLER_CAPITALIZED_VALUE,
            "capitalizedValue.greaterThan=" + DEFAULT_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear equals to
        defaultFixedAssetFiltering(
            "depreciationYear.equals=" + DEFAULT_DEPRECIATION_YEAR,
            "depreciationYear.equals=" + UPDATED_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear in
        defaultFixedAssetFiltering(
            "depreciationYear.in=" + DEFAULT_DEPRECIATION_YEAR + "," + UPDATED_DEPRECIATION_YEAR,
            "depreciationYear.in=" + UPDATED_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is not null
        defaultFixedAssetFiltering("depreciationYear.specified=true", "depreciationYear.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is greater than or equal to
        defaultFixedAssetFiltering(
            "depreciationYear.greaterThanOrEqual=" + DEFAULT_DEPRECIATION_YEAR,
            "depreciationYear.greaterThanOrEqual=" + UPDATED_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is less than or equal to
        defaultFixedAssetFiltering(
            "depreciationYear.lessThanOrEqual=" + DEFAULT_DEPRECIATION_YEAR,
            "depreciationYear.lessThanOrEqual=" + SMALLER_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is less than
        defaultFixedAssetFiltering(
            "depreciationYear.lessThan=" + UPDATED_DEPRECIATION_YEAR,
            "depreciationYear.lessThan=" + DEFAULT_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is greater than
        defaultFixedAssetFiltering(
            "depreciationYear.greaterThan=" + SMALLER_DEPRECIATION_YEAR,
            "depreciationYear.greaterThan=" + DEFAULT_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber equals to
        defaultFixedAssetFiltering("projectNumber.equals=" + DEFAULT_PROJECT_NUMBER, "projectNumber.equals=" + UPDATED_PROJECT_NUMBER);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber in
        defaultFixedAssetFiltering(
            "projectNumber.in=" + DEFAULT_PROJECT_NUMBER + "," + UPDATED_PROJECT_NUMBER,
            "projectNumber.in=" + UPDATED_PROJECT_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber is not null
        defaultFixedAssetFiltering("projectNumber.specified=true", "projectNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber contains
        defaultFixedAssetFiltering("projectNumber.contains=" + DEFAULT_PROJECT_NUMBER, "projectNumber.contains=" + UPDATED_PROJECT_NUMBER);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber does not contain
        defaultFixedAssetFiltering(
            "projectNumber.doesNotContain=" + UPDATED_PROJECT_NUMBER,
            "projectNumber.doesNotContain=" + DEFAULT_PROJECT_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByContractIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where contract equals to
        defaultFixedAssetFiltering("contract.equals=" + DEFAULT_CONTRACT, "contract.equals=" + UPDATED_CONTRACT);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByContractIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where contract in
        defaultFixedAssetFiltering("contract.in=" + DEFAULT_CONTRACT + "," + UPDATED_CONTRACT, "contract.in=" + UPDATED_CONTRACT);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByContractIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where contract is not null
        defaultFixedAssetFiltering("contract.specified=true", "contract.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByContractContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where contract contains
        defaultFixedAssetFiltering("contract.contains=" + DEFAULT_CONTRACT, "contract.contains=" + UPDATED_CONTRACT);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByContractNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where contract does not contain
        defaultFixedAssetFiltering("contract.doesNotContain=" + UPDATED_CONTRACT, "contract.doesNotContain=" + DEFAULT_CONTRACT);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where department equals to
        defaultFixedAssetFiltering("department.equals=" + DEFAULT_DEPARTMENT, "department.equals=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where department in
        defaultFixedAssetFiltering("department.in=" + DEFAULT_DEPARTMENT + "," + UPDATED_DEPARTMENT, "department.in=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where department is not null
        defaultFixedAssetFiltering("department.specified=true", "department.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where department contains
        defaultFixedAssetFiltering("department.contains=" + DEFAULT_DEPARTMENT, "department.contains=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where department does not contain
        defaultFixedAssetFiltering("department.doesNotContain=" + UPDATED_DEPARTMENT, "department.doesNotContain=" + DEFAULT_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where location equals to
        defaultFixedAssetFiltering("location.equals=" + DEFAULT_LOCATION, "location.equals=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where location in
        defaultFixedAssetFiltering("location.in=" + DEFAULT_LOCATION + "," + UPDATED_LOCATION, "location.in=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where location is not null
        defaultFixedAssetFiltering("location.specified=true", "location.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where location contains
        defaultFixedAssetFiltering("location.contains=" + DEFAULT_LOCATION, "location.contains=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where location does not contain
        defaultFixedAssetFiltering("location.doesNotContain=" + UPDATED_LOCATION, "location.doesNotContain=" + DEFAULT_LOCATION);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByRoomIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where room equals to
        defaultFixedAssetFiltering("room.equals=" + DEFAULT_ROOM, "room.equals=" + UPDATED_ROOM);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByRoomIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where room in
        defaultFixedAssetFiltering("room.in=" + DEFAULT_ROOM + "," + UPDATED_ROOM, "room.in=" + UPDATED_ROOM);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByRoomIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where room is not null
        defaultFixedAssetFiltering("room.specified=true", "room.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByRoomContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where room contains
        defaultFixedAssetFiltering("room.contains=" + DEFAULT_ROOM, "room.contains=" + UPDATED_ROOM);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByRoomNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where room does not contain
        defaultFixedAssetFiltering("room.doesNotContain=" + UPDATED_ROOM, "room.doesNotContain=" + DEFAULT_ROOM);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo equals to
        defaultFixedAssetFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo in
        defaultFixedAssetFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo is not null
        defaultFixedAssetFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo contains
        defaultFixedAssetFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo does not contain
        defaultFixedAssetFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate equals to
        defaultFixedAssetFiltering("disposedDate.equals=" + DEFAULT_DISPOSED_DATE, "disposedDate.equals=" + UPDATED_DISPOSED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate in
        defaultFixedAssetFiltering(
            "disposedDate.in=" + DEFAULT_DISPOSED_DATE + "," + UPDATED_DISPOSED_DATE,
            "disposedDate.in=" + UPDATED_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate is not null
        defaultFixedAssetFiltering("disposedDate.specified=true", "disposedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate is greater than or equal to
        defaultFixedAssetFiltering(
            "disposedDate.greaterThanOrEqual=" + DEFAULT_DISPOSED_DATE,
            "disposedDate.greaterThanOrEqual=" + UPDATED_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate is less than or equal to
        defaultFixedAssetFiltering(
            "disposedDate.lessThanOrEqual=" + DEFAULT_DISPOSED_DATE,
            "disposedDate.lessThanOrEqual=" + SMALLER_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate is less than
        defaultFixedAssetFiltering("disposedDate.lessThan=" + UPDATED_DISPOSED_DATE, "disposedDate.lessThan=" + DEFAULT_DISPOSED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate is greater than
        defaultFixedAssetFiltering(
            "disposedDate.greaterThan=" + SMALLER_DISPOSED_DATE,
            "disposedDate.greaterThan=" + DEFAULT_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where createdBy equals to
        defaultFixedAssetFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where createdBy in
        defaultFixedAssetFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where createdBy is not null
        defaultFixedAssetFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where createdBy contains
        defaultFixedAssetFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where createdBy does not contain
        defaultFixedAssetFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where createdDate equals to
        defaultFixedAssetFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where createdDate in
        defaultFixedAssetFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where createdDate is not null
        defaultFixedAssetFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where lastModifiedBy equals to
        defaultFixedAssetFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where lastModifiedBy in
        defaultFixedAssetFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where lastModifiedBy is not null
        defaultFixedAssetFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where lastModifiedBy contains
        defaultFixedAssetFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where lastModifiedBy does not contain
        defaultFixedAssetFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where lastModifiedDate equals to
        defaultFixedAssetFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where lastModifiedDate in
        defaultFixedAssetFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where lastModifiedDate is not null
        defaultFixedAssetFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetStatusIsEqualToSomething() throws Exception {
        AssetStatus assetStatus;
        if (TestUtil.findAll(em, AssetStatus.class).isEmpty()) {
            fixedAssetRepository.saveAndFlush(fixedAsset);
            assetStatus = AssetStatusResourceIT.createEntity();
        } else {
            assetStatus = TestUtil.findAll(em, AssetStatus.class).getFirst();
        }
        em.persist(assetStatus);
        em.flush();
        fixedAsset.setAssetStatus(assetStatus);
        fixedAssetRepository.saveAndFlush(fixedAsset);
        Long assetStatusId = assetStatus.getId();
        // Get all the fixedAssetList where assetStatus equals to assetStatusId
        defaultFixedAssetShouldBeFound("assetStatusId.equals=" + assetStatusId);

        // Get all the fixedAssetList where assetStatus equals to (assetStatusId + 1)
        defaultFixedAssetShouldNotBeFound("assetStatusId.equals=" + (assetStatusId + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetTypeIsEqualToSomething() throws Exception {
        AssetType assetType;
        if (TestUtil.findAll(em, AssetType.class).isEmpty()) {
            fixedAssetRepository.saveAndFlush(fixedAsset);
            assetType = AssetTypeResourceIT.createEntity();
        } else {
            assetType = TestUtil.findAll(em, AssetType.class).getFirst();
        }
        em.persist(assetType);
        em.flush();
        fixedAsset.setAssetType(assetType);
        fixedAssetRepository.saveAndFlush(fixedAsset);
        Long assetTypeId = assetType.getId();
        // Get all the fixedAssetList where assetType equals to assetTypeId
        defaultFixedAssetShouldBeFound("assetTypeId.equals=" + assetTypeId);

        // Get all the fixedAssetList where assetType equals to (assetTypeId + 1)
        defaultFixedAssetShouldNotBeFound("assetTypeId.equals=" + (assetTypeId + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetsByOrganizationIsEqualToSomething() throws Exception {
        Organization organization;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            fixedAssetRepository.saveAndFlush(fixedAsset);
            organization = OrganizationResourceIT.createEntity();
        } else {
            organization = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(organization);
        em.flush();
        fixedAsset.setOrganization(organization);
        fixedAssetRepository.saveAndFlush(fixedAsset);
        Long organizationId = organization.getId();
        // Get all the fixedAssetList where organization equals to organizationId
        defaultFixedAssetShouldBeFound("organizationId.equals=" + organizationId);

        // Get all the fixedAssetList where organization equals to (organizationId + 1)
        defaultFixedAssetShouldNotBeFound("organizationId.equals=" + (organizationId + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetsByFocalPointIsEqualToSomething() throws Exception {
        OrganizationMember focalPoint;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            fixedAssetRepository.saveAndFlush(fixedAsset);
            focalPoint = OrganizationMemberResourceIT.createEntity();
        } else {
            focalPoint = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(focalPoint);
        em.flush();
        fixedAsset.setFocalPoint(focalPoint);
        fixedAssetRepository.saveAndFlush(fixedAsset);
        Long focalPointId = focalPoint.getId();
        // Get all the fixedAssetList where focalPoint equals to focalPointId
        defaultFixedAssetShouldBeFound("focalPointId.equals=" + focalPointId);

        // Get all the fixedAssetList where focalPoint equals to (focalPointId + 1)
        defaultFixedAssetShouldNotBeFound("focalPointId.equals=" + (focalPointId + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedCurrencyIsEqualToSomething() throws Exception {
        Currency capitalizedCurrency;
        if (TestUtil.findAll(em, Currency.class).isEmpty()) {
            fixedAssetRepository.saveAndFlush(fixedAsset);
            capitalizedCurrency = CurrencyResourceIT.createEntity();
        } else {
            capitalizedCurrency = TestUtil.findAll(em, Currency.class).getFirst();
        }
        em.persist(capitalizedCurrency);
        em.flush();
        fixedAsset.setCapitalizedCurrency(capitalizedCurrency);
        fixedAssetRepository.saveAndFlush(fixedAsset);
        Long capitalizedCurrencyId = capitalizedCurrency.getId();
        // Get all the fixedAssetList where capitalizedCurrency equals to capitalizedCurrencyId
        defaultFixedAssetShouldBeFound("capitalizedCurrencyId.equals=" + capitalizedCurrencyId);

        // Get all the fixedAssetList where capitalizedCurrency equals to (capitalizedCurrencyId + 1)
        defaultFixedAssetShouldNotBeFound("capitalizedCurrencyId.equals=" + (capitalizedCurrencyId + 1));
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCostCenterIsEqualToSomething() throws Exception {
        CostCenter costCenter;
        if (TestUtil.findAll(em, CostCenter.class).isEmpty()) {
            fixedAssetRepository.saveAndFlush(fixedAsset);
            costCenter = CostCenterResourceIT.createEntity();
        } else {
            costCenter = TestUtil.findAll(em, CostCenter.class).getFirst();
        }
        em.persist(costCenter);
        em.flush();
        fixedAsset.setCostCenter(costCenter);
        fixedAssetRepository.saveAndFlush(fixedAsset);
        Long costCenterId = costCenter.getId();
        // Get all the fixedAssetList where costCenter equals to costCenterId
        defaultFixedAssetShouldBeFound("costCenterId.equals=" + costCenterId);

        // Get all the fixedAssetList where costCenter equals to (costCenterId + 1)
        defaultFixedAssetShouldNotBeFound("costCenterId.equals=" + (costCenterId + 1));
    }

    private void defaultFixedAssetFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultFixedAssetShouldBeFound(shouldBeFound);
        defaultFixedAssetShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFixedAssetShouldBeFound(String filter) throws Exception {
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fixedAsset.getId().intValue())))
            .andExpect(jsonPath("$.[*].assetCode").value(hasItem(DEFAULT_ASSET_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].localDescription").value(hasItem(DEFAULT_LOCAL_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].acquiredDate").value(hasItem(DEFAULT_ACQUIRED_DATE.toString())))
            .andExpect(jsonPath("$.[*].capitalizedDate").value(hasItem(DEFAULT_CAPITALIZED_DATE.toString())))
            .andExpect(jsonPath("$.[*].capitalizedValue").value(hasItem(sameNumber(DEFAULT_CAPITALIZED_VALUE))))
            .andExpect(jsonPath("$.[*].depreciationYear").value(hasItem(DEFAULT_DEPRECIATION_YEAR)))
            .andExpect(jsonPath("$.[*].projectNumber").value(hasItem(DEFAULT_PROJECT_NUMBER)))
            .andExpect(jsonPath("$.[*].contract").value(hasItem(DEFAULT_CONTRACT)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].room").value(hasItem(DEFAULT_ROOM)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].disposedDate").value(hasItem(DEFAULT_DISPOSED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFixedAssetShouldNotBeFound(String filter) throws Exception {
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingFixedAsset() throws Exception {
        // Get the fixedAsset
        restFixedAssetMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFixedAsset() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAsset
        FixedAsset updatedFixedAsset = fixedAssetRepository.findById(fixedAsset.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFixedAsset are not directly saved in db
        em.detach(updatedFixedAsset);
        updatedFixedAsset
            .assetCode(UPDATED_ASSET_CODE)
            .description(UPDATED_DESCRIPTION)
            .localDescription(UPDATED_LOCAL_DESCRIPTION)
            .acquiredDate(UPDATED_ACQUIRED_DATE)
            .capitalizedDate(UPDATED_CAPITALIZED_DATE)
            .capitalizedValue(UPDATED_CAPITALIZED_VALUE)
            .depreciationYear(UPDATED_DEPRECIATION_YEAR)
            .projectNumber(UPDATED_PROJECT_NUMBER)
            .contract(UPDATED_CONTRACT)
            .department(UPDATED_DEPARTMENT)
            .location(UPDATED_LOCATION)
            .room(UPDATED_ROOM)
            .memo(UPDATED_MEMO)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(updatedFixedAsset);

        restFixedAssetMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isOk());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFixedAssetToMatchAllProperties(updatedFixedAsset);
    }

    @Test
    @Transactional
    void putNonExistingFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFixedAssetWithPatch() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAsset using partial update
        FixedAsset partialUpdatedFixedAsset = new FixedAsset();
        partialUpdatedFixedAsset.setId(fixedAsset.getId());

        partialUpdatedFixedAsset
            .assetCode(UPDATED_ASSET_CODE)
            .description(UPDATED_DESCRIPTION)
            .localDescription(UPDATED_LOCAL_DESCRIPTION)
            .capitalizedDate(UPDATED_CAPITALIZED_DATE)
            .contract(UPDATED_CONTRACT)
            .department(UPDATED_DEPARTMENT)
            .location(UPDATED_LOCATION)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restFixedAssetMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFixedAsset.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFixedAsset))
            )
            .andExpect(status().isOk());

        // Validate the FixedAsset in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFixedAssetUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFixedAsset, fixedAsset),
            getPersistedFixedAsset(fixedAsset)
        );
    }

    @Test
    @Transactional
    void fullUpdateFixedAssetWithPatch() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAsset using partial update
        FixedAsset partialUpdatedFixedAsset = new FixedAsset();
        partialUpdatedFixedAsset.setId(fixedAsset.getId());

        partialUpdatedFixedAsset
            .assetCode(UPDATED_ASSET_CODE)
            .description(UPDATED_DESCRIPTION)
            .localDescription(UPDATED_LOCAL_DESCRIPTION)
            .acquiredDate(UPDATED_ACQUIRED_DATE)
            .capitalizedDate(UPDATED_CAPITALIZED_DATE)
            .capitalizedValue(UPDATED_CAPITALIZED_VALUE)
            .depreciationYear(UPDATED_DEPRECIATION_YEAR)
            .projectNumber(UPDATED_PROJECT_NUMBER)
            .contract(UPDATED_CONTRACT)
            .department(UPDATED_DEPARTMENT)
            .location(UPDATED_LOCATION)
            .room(UPDATED_ROOM)
            .memo(UPDATED_MEMO)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restFixedAssetMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFixedAsset.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFixedAsset))
            )
            .andExpect(status().isOk());

        // Validate the FixedAsset in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFixedAssetUpdatableFieldsEquals(partialUpdatedFixedAsset, getPersistedFixedAsset(partialUpdatedFixedAsset));
    }

    @Test
    @Transactional
    void patchNonExistingFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fixedAssetDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fixedAssetDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFixedAsset() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fixedAsset
        restFixedAssetMockMvc
            .perform(delete(ENTITY_API_URL_ID, fixedAsset.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fixedAssetRepository.count();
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

    protected FixedAsset getPersistedFixedAsset(FixedAsset fixedAsset) {
        return fixedAssetRepository.findById(fixedAsset.getId()).orElseThrow();
    }

    protected void assertPersistedFixedAssetToMatchAllProperties(FixedAsset expectedFixedAsset) {
        assertFixedAssetAllPropertiesEquals(expectedFixedAsset, getPersistedFixedAsset(expectedFixedAsset));
    }

    protected void assertPersistedFixedAssetToMatchUpdatableProperties(FixedAsset expectedFixedAsset) {
        assertFixedAssetAllUpdatablePropertiesEquals(expectedFixedAsset, getPersistedFixedAsset(expectedFixedAsset));
    }
}
