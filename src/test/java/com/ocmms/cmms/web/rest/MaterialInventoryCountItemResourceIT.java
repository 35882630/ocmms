package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialInventoryCountItemAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.MaterialInventoryCount;
import com.ocmms.cmms.domain.MaterialInventoryCountItem;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryMethod;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryResult;
import com.ocmms.cmms.domain.enumeration.FixedAssetObservedCondition;
import com.ocmms.cmms.repository.MaterialInventoryCountItemRepository;
import com.ocmms.cmms.service.MaterialInventoryCountItemService;
import com.ocmms.cmms.service.dto.MaterialInventoryCountItemDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryCountItemMapper;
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
 * Integration tests for the {@link MaterialInventoryCountItemResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaterialInventoryCountItemResourceIT {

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

    private static final String DEFAULT_EXPECTED_MATERIAL_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_EXPECTED_MATERIAL_STATUS = "BBBBBBBBBB";

    private static final String DEFAULT_OBSERVED_MATERIAL_CODE = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVED_MATERIAL_CODE = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/material-inventory-count-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialInventoryCountItemRepository materialInventoryCountItemRepository;

    @Mock
    private MaterialInventoryCountItemRepository materialInventoryCountItemRepositoryMock;

    @Autowired
    private MaterialInventoryCountItemMapper materialInventoryCountItemMapper;

    @Mock
    private MaterialInventoryCountItemService materialInventoryCountItemServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialInventoryCountItemMockMvc;

    private MaterialInventoryCountItem materialInventoryCountItem;

    private MaterialInventoryCountItem insertedMaterialInventoryCountItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInventoryCountItem createEntity() {
        return new MaterialInventoryCountItem()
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
            .expectedMaterialStatus(DEFAULT_EXPECTED_MATERIAL_STATUS)
            .observedMaterialCode(DEFAULT_OBSERVED_MATERIAL_CODE)
            .observedDescription(DEFAULT_OBSERVED_DESCRIPTION)
            .observedSerialNumber(DEFAULT_OBSERVED_SERIAL_NUMBER)
            .observedCondition(DEFAULT_OBSERVED_CONDITION)
            .locationMatches(DEFAULT_LOCATION_MATCHES)
            .custodianMatches(DEFAULT_CUSTODIAN_MATCHES)
            .conditionMatches(DEFAULT_CONDITION_MATCHES)
            .tagVerified(DEFAULT_TAG_VERIFIED)
            .countedAt(DEFAULT_COUNTED_AT)
            .notes(DEFAULT_NOTES);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInventoryCountItem createUpdatedEntity() {
        return new MaterialInventoryCountItem()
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
            .expectedMaterialStatus(UPDATED_EXPECTED_MATERIAL_STATUS)
            .observedMaterialCode(UPDATED_OBSERVED_MATERIAL_CODE)
            .observedDescription(UPDATED_OBSERVED_DESCRIPTION)
            .observedSerialNumber(UPDATED_OBSERVED_SERIAL_NUMBER)
            .observedCondition(UPDATED_OBSERVED_CONDITION)
            .locationMatches(UPDATED_LOCATION_MATCHES)
            .custodianMatches(UPDATED_CUSTODIAN_MATCHES)
            .conditionMatches(UPDATED_CONDITION_MATCHES)
            .tagVerified(UPDATED_TAG_VERIFIED)
            .countedAt(UPDATED_COUNTED_AT)
            .notes(UPDATED_NOTES);
    }

    @BeforeEach
    void initTest() {
        materialInventoryCountItem = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialInventoryCountItem != null) {
            materialInventoryCountItemRepository.delete(insertedMaterialInventoryCountItem);
            insertedMaterialInventoryCountItem = null;
        }
    }

    @Test
    @Transactional
    void createMaterialInventoryCountItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialInventoryCountItem
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);
        var returnedMaterialInventoryCountItemDTO = om.readValue(
            restMaterialInventoryCountItemMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(materialInventoryCountItemDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialInventoryCountItemDTO.class
        );

        // Validate the MaterialInventoryCountItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialInventoryCountItem = materialInventoryCountItemMapper.toEntity(returnedMaterialInventoryCountItemDTO);
        assertMaterialInventoryCountItemUpdatableFieldsEquals(
            returnedMaterialInventoryCountItem,
            getPersistedMaterialInventoryCountItem(returnedMaterialInventoryCountItem)
        );

        insertedMaterialInventoryCountItem = returnedMaterialInventoryCountItem;
    }

    @Test
    @Transactional
    void createMaterialInventoryCountItemWithExistingId() throws Exception {
        // Create the MaterialInventoryCountItem with an existing ID
        materialInventoryCountItem.setId(1L);
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialInventoryCountItemMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCountItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkLineNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInventoryCountItem.setLineNumber(null);

        // Create the MaterialInventoryCountItem, which fails.
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        restMaterialInventoryCountItemMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkResultStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInventoryCountItem.setResultStatus(null);

        // Create the MaterialInventoryCountItem, which fails.
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        restMaterialInventoryCountItemMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInventoryMethodIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInventoryCountItem.setInventoryMethod(null);

        // Create the MaterialInventoryCountItem, which fails.
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        restMaterialInventoryCountItemMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItems() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList
        restMaterialInventoryCountItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInventoryCountItem.getId().intValue())))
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
            .andExpect(jsonPath("$.[*].expectedMaterialStatus").value(hasItem(DEFAULT_EXPECTED_MATERIAL_STATUS)))
            .andExpect(jsonPath("$.[*].observedMaterialCode").value(hasItem(DEFAULT_OBSERVED_MATERIAL_CODE)))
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
    void getAllMaterialInventoryCountItemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(materialInventoryCountItemServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialInventoryCountItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(materialInventoryCountItemServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialInventoryCountItemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(materialInventoryCountItemServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialInventoryCountItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(materialInventoryCountItemRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaterialInventoryCountItem() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get the materialInventoryCountItem
        restMaterialInventoryCountItemMockMvc
            .perform(get(ENTITY_API_URL_ID, materialInventoryCountItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialInventoryCountItem.getId().intValue()))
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
            .andExpect(jsonPath("$.expectedMaterialStatus").value(DEFAULT_EXPECTED_MATERIAL_STATUS))
            .andExpect(jsonPath("$.observedMaterialCode").value(DEFAULT_OBSERVED_MATERIAL_CODE))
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
    void getMaterialInventoryCountItemsByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        Long id = materialInventoryCountItem.getId();

        defaultMaterialInventoryCountItemFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialInventoryCountItemFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialInventoryCountItemFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLineNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where lineNumber equals to
        defaultMaterialInventoryCountItemFiltering("lineNumber.equals=" + DEFAULT_LINE_NUMBER, "lineNumber.equals=" + UPDATED_LINE_NUMBER);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLineNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where lineNumber in
        defaultMaterialInventoryCountItemFiltering(
            "lineNumber.in=" + DEFAULT_LINE_NUMBER + "," + UPDATED_LINE_NUMBER,
            "lineNumber.in=" + UPDATED_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLineNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where lineNumber is not null
        defaultMaterialInventoryCountItemFiltering("lineNumber.specified=true", "lineNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLineNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where lineNumber is greater than or equal to
        defaultMaterialInventoryCountItemFiltering(
            "lineNumber.greaterThanOrEqual=" + DEFAULT_LINE_NUMBER,
            "lineNumber.greaterThanOrEqual=" + UPDATED_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLineNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where lineNumber is less than or equal to
        defaultMaterialInventoryCountItemFiltering(
            "lineNumber.lessThanOrEqual=" + DEFAULT_LINE_NUMBER,
            "lineNumber.lessThanOrEqual=" + SMALLER_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLineNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where lineNumber is less than
        defaultMaterialInventoryCountItemFiltering(
            "lineNumber.lessThan=" + UPDATED_LINE_NUMBER,
            "lineNumber.lessThan=" + DEFAULT_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLineNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where lineNumber is greater than
        defaultMaterialInventoryCountItemFiltering(
            "lineNumber.greaterThan=" + SMALLER_LINE_NUMBER,
            "lineNumber.greaterThan=" + DEFAULT_LINE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByResultStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where resultStatus equals to
        defaultMaterialInventoryCountItemFiltering(
            "resultStatus.equals=" + DEFAULT_RESULT_STATUS,
            "resultStatus.equals=" + UPDATED_RESULT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByResultStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where resultStatus in
        defaultMaterialInventoryCountItemFiltering(
            "resultStatus.in=" + DEFAULT_RESULT_STATUS + "," + UPDATED_RESULT_STATUS,
            "resultStatus.in=" + UPDATED_RESULT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByResultStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where resultStatus is not null
        defaultMaterialInventoryCountItemFiltering("resultStatus.specified=true", "resultStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByInventoryMethodIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where inventoryMethod equals to
        defaultMaterialInventoryCountItemFiltering(
            "inventoryMethod.equals=" + DEFAULT_INVENTORY_METHOD,
            "inventoryMethod.equals=" + UPDATED_INVENTORY_METHOD
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByInventoryMethodIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where inventoryMethod in
        defaultMaterialInventoryCountItemFiltering(
            "inventoryMethod.in=" + DEFAULT_INVENTORY_METHOD + "," + UPDATED_INVENTORY_METHOD,
            "inventoryMethod.in=" + UPDATED_INVENTORY_METHOD
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByInventoryMethodIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where inventoryMethod is not null
        defaultMaterialInventoryCountItemFiltering("inventoryMethod.specified=true", "inventoryMethod.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedDepartment equals to
        defaultMaterialInventoryCountItemFiltering(
            "expectedDepartment.equals=" + DEFAULT_EXPECTED_DEPARTMENT,
            "expectedDepartment.equals=" + UPDATED_EXPECTED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedDepartment in
        defaultMaterialInventoryCountItemFiltering(
            "expectedDepartment.in=" + DEFAULT_EXPECTED_DEPARTMENT + "," + UPDATED_EXPECTED_DEPARTMENT,
            "expectedDepartment.in=" + UPDATED_EXPECTED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedDepartment is not null
        defaultMaterialInventoryCountItemFiltering("expectedDepartment.specified=true", "expectedDepartment.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedDepartment contains
        defaultMaterialInventoryCountItemFiltering(
            "expectedDepartment.contains=" + DEFAULT_EXPECTED_DEPARTMENT,
            "expectedDepartment.contains=" + UPDATED_EXPECTED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedDepartment does not contain
        defaultMaterialInventoryCountItemFiltering(
            "expectedDepartment.doesNotContain=" + UPDATED_EXPECTED_DEPARTMENT,
            "expectedDepartment.doesNotContain=" + DEFAULT_EXPECTED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualDepartment equals to
        defaultMaterialInventoryCountItemFiltering(
            "actualDepartment.equals=" + DEFAULT_ACTUAL_DEPARTMENT,
            "actualDepartment.equals=" + UPDATED_ACTUAL_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualDepartment in
        defaultMaterialInventoryCountItemFiltering(
            "actualDepartment.in=" + DEFAULT_ACTUAL_DEPARTMENT + "," + UPDATED_ACTUAL_DEPARTMENT,
            "actualDepartment.in=" + UPDATED_ACTUAL_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualDepartment is not null
        defaultMaterialInventoryCountItemFiltering("actualDepartment.specified=true", "actualDepartment.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualDepartment contains
        defaultMaterialInventoryCountItemFiltering(
            "actualDepartment.contains=" + DEFAULT_ACTUAL_DEPARTMENT,
            "actualDepartment.contains=" + UPDATED_ACTUAL_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualDepartment does not contain
        defaultMaterialInventoryCountItemFiltering(
            "actualDepartment.doesNotContain=" + UPDATED_ACTUAL_DEPARTMENT,
            "actualDepartment.doesNotContain=" + DEFAULT_ACTUAL_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedLocation equals to
        defaultMaterialInventoryCountItemFiltering(
            "expectedLocation.equals=" + DEFAULT_EXPECTED_LOCATION,
            "expectedLocation.equals=" + UPDATED_EXPECTED_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedLocation in
        defaultMaterialInventoryCountItemFiltering(
            "expectedLocation.in=" + DEFAULT_EXPECTED_LOCATION + "," + UPDATED_EXPECTED_LOCATION,
            "expectedLocation.in=" + UPDATED_EXPECTED_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedLocation is not null
        defaultMaterialInventoryCountItemFiltering("expectedLocation.specified=true", "expectedLocation.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedLocation contains
        defaultMaterialInventoryCountItemFiltering(
            "expectedLocation.contains=" + DEFAULT_EXPECTED_LOCATION,
            "expectedLocation.contains=" + UPDATED_EXPECTED_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedLocation does not contain
        defaultMaterialInventoryCountItemFiltering(
            "expectedLocation.doesNotContain=" + UPDATED_EXPECTED_LOCATION,
            "expectedLocation.doesNotContain=" + DEFAULT_EXPECTED_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualLocation equals to
        defaultMaterialInventoryCountItemFiltering(
            "actualLocation.equals=" + DEFAULT_ACTUAL_LOCATION,
            "actualLocation.equals=" + UPDATED_ACTUAL_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualLocation in
        defaultMaterialInventoryCountItemFiltering(
            "actualLocation.in=" + DEFAULT_ACTUAL_LOCATION + "," + UPDATED_ACTUAL_LOCATION,
            "actualLocation.in=" + UPDATED_ACTUAL_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualLocation is not null
        defaultMaterialInventoryCountItemFiltering("actualLocation.specified=true", "actualLocation.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualLocation contains
        defaultMaterialInventoryCountItemFiltering(
            "actualLocation.contains=" + DEFAULT_ACTUAL_LOCATION,
            "actualLocation.contains=" + UPDATED_ACTUAL_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualLocation does not contain
        defaultMaterialInventoryCountItemFiltering(
            "actualLocation.doesNotContain=" + UPDATED_ACTUAL_LOCATION,
            "actualLocation.doesNotContain=" + DEFAULT_ACTUAL_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedRoomIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedRoom equals to
        defaultMaterialInventoryCountItemFiltering(
            "expectedRoom.equals=" + DEFAULT_EXPECTED_ROOM,
            "expectedRoom.equals=" + UPDATED_EXPECTED_ROOM
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedRoomIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedRoom in
        defaultMaterialInventoryCountItemFiltering(
            "expectedRoom.in=" + DEFAULT_EXPECTED_ROOM + "," + UPDATED_EXPECTED_ROOM,
            "expectedRoom.in=" + UPDATED_EXPECTED_ROOM
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedRoomIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedRoom is not null
        defaultMaterialInventoryCountItemFiltering("expectedRoom.specified=true", "expectedRoom.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedRoomContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedRoom contains
        defaultMaterialInventoryCountItemFiltering(
            "expectedRoom.contains=" + DEFAULT_EXPECTED_ROOM,
            "expectedRoom.contains=" + UPDATED_EXPECTED_ROOM
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedRoomNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedRoom does not contain
        defaultMaterialInventoryCountItemFiltering(
            "expectedRoom.doesNotContain=" + UPDATED_EXPECTED_ROOM,
            "expectedRoom.doesNotContain=" + DEFAULT_EXPECTED_ROOM
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualRoomIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualRoom equals to
        defaultMaterialInventoryCountItemFiltering("actualRoom.equals=" + DEFAULT_ACTUAL_ROOM, "actualRoom.equals=" + UPDATED_ACTUAL_ROOM);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualRoomIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualRoom in
        defaultMaterialInventoryCountItemFiltering(
            "actualRoom.in=" + DEFAULT_ACTUAL_ROOM + "," + UPDATED_ACTUAL_ROOM,
            "actualRoom.in=" + UPDATED_ACTUAL_ROOM
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualRoomIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualRoom is not null
        defaultMaterialInventoryCountItemFiltering("actualRoom.specified=true", "actualRoom.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualRoomContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualRoom contains
        defaultMaterialInventoryCountItemFiltering(
            "actualRoom.contains=" + DEFAULT_ACTUAL_ROOM,
            "actualRoom.contains=" + UPDATED_ACTUAL_ROOM
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualRoomNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualRoom does not contain
        defaultMaterialInventoryCountItemFiltering(
            "actualRoom.doesNotContain=" + UPDATED_ACTUAL_ROOM,
            "actualRoom.doesNotContain=" + DEFAULT_ACTUAL_ROOM
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedCustodianIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedCustodian equals to
        defaultMaterialInventoryCountItemFiltering(
            "expectedCustodian.equals=" + DEFAULT_EXPECTED_CUSTODIAN,
            "expectedCustodian.equals=" + UPDATED_EXPECTED_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedCustodianIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedCustodian in
        defaultMaterialInventoryCountItemFiltering(
            "expectedCustodian.in=" + DEFAULT_EXPECTED_CUSTODIAN + "," + UPDATED_EXPECTED_CUSTODIAN,
            "expectedCustodian.in=" + UPDATED_EXPECTED_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedCustodianIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedCustodian is not null
        defaultMaterialInventoryCountItemFiltering("expectedCustodian.specified=true", "expectedCustodian.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedCustodianContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedCustodian contains
        defaultMaterialInventoryCountItemFiltering(
            "expectedCustodian.contains=" + DEFAULT_EXPECTED_CUSTODIAN,
            "expectedCustodian.contains=" + UPDATED_EXPECTED_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedCustodianNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedCustodian does not contain
        defaultMaterialInventoryCountItemFiltering(
            "expectedCustodian.doesNotContain=" + UPDATED_EXPECTED_CUSTODIAN,
            "expectedCustodian.doesNotContain=" + DEFAULT_EXPECTED_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualCustodianIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualCustodian equals to
        defaultMaterialInventoryCountItemFiltering(
            "actualCustodian.equals=" + DEFAULT_ACTUAL_CUSTODIAN,
            "actualCustodian.equals=" + UPDATED_ACTUAL_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualCustodianIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualCustodian in
        defaultMaterialInventoryCountItemFiltering(
            "actualCustodian.in=" + DEFAULT_ACTUAL_CUSTODIAN + "," + UPDATED_ACTUAL_CUSTODIAN,
            "actualCustodian.in=" + UPDATED_ACTUAL_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualCustodianIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualCustodian is not null
        defaultMaterialInventoryCountItemFiltering("actualCustodian.specified=true", "actualCustodian.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualCustodianContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualCustodian contains
        defaultMaterialInventoryCountItemFiltering(
            "actualCustodian.contains=" + DEFAULT_ACTUAL_CUSTODIAN,
            "actualCustodian.contains=" + UPDATED_ACTUAL_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByActualCustodianNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where actualCustodian does not contain
        defaultMaterialInventoryCountItemFiltering(
            "actualCustodian.doesNotContain=" + UPDATED_ACTUAL_CUSTODIAN,
            "actualCustodian.doesNotContain=" + DEFAULT_ACTUAL_CUSTODIAN
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedMaterialStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedMaterialStatus equals to
        defaultMaterialInventoryCountItemFiltering(
            "expectedMaterialStatus.equals=" + DEFAULT_EXPECTED_MATERIAL_STATUS,
            "expectedMaterialStatus.equals=" + UPDATED_EXPECTED_MATERIAL_STATUS
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedMaterialStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedMaterialStatus in
        defaultMaterialInventoryCountItemFiltering(
            "expectedMaterialStatus.in=" + DEFAULT_EXPECTED_MATERIAL_STATUS + "," + UPDATED_EXPECTED_MATERIAL_STATUS,
            "expectedMaterialStatus.in=" + UPDATED_EXPECTED_MATERIAL_STATUS
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedMaterialStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedMaterialStatus is not null
        defaultMaterialInventoryCountItemFiltering("expectedMaterialStatus.specified=true", "expectedMaterialStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedMaterialStatusContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedMaterialStatus contains
        defaultMaterialInventoryCountItemFiltering(
            "expectedMaterialStatus.contains=" + DEFAULT_EXPECTED_MATERIAL_STATUS,
            "expectedMaterialStatus.contains=" + UPDATED_EXPECTED_MATERIAL_STATUS
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByExpectedMaterialStatusNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where expectedMaterialStatus does not contain
        defaultMaterialInventoryCountItemFiltering(
            "expectedMaterialStatus.doesNotContain=" + UPDATED_EXPECTED_MATERIAL_STATUS,
            "expectedMaterialStatus.doesNotContain=" + DEFAULT_EXPECTED_MATERIAL_STATUS
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedMaterialCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedMaterialCode equals to
        defaultMaterialInventoryCountItemFiltering(
            "observedMaterialCode.equals=" + DEFAULT_OBSERVED_MATERIAL_CODE,
            "observedMaterialCode.equals=" + UPDATED_OBSERVED_MATERIAL_CODE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedMaterialCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedMaterialCode in
        defaultMaterialInventoryCountItemFiltering(
            "observedMaterialCode.in=" + DEFAULT_OBSERVED_MATERIAL_CODE + "," + UPDATED_OBSERVED_MATERIAL_CODE,
            "observedMaterialCode.in=" + UPDATED_OBSERVED_MATERIAL_CODE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedMaterialCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedMaterialCode is not null
        defaultMaterialInventoryCountItemFiltering("observedMaterialCode.specified=true", "observedMaterialCode.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedMaterialCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedMaterialCode contains
        defaultMaterialInventoryCountItemFiltering(
            "observedMaterialCode.contains=" + DEFAULT_OBSERVED_MATERIAL_CODE,
            "observedMaterialCode.contains=" + UPDATED_OBSERVED_MATERIAL_CODE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedMaterialCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedMaterialCode does not contain
        defaultMaterialInventoryCountItemFiltering(
            "observedMaterialCode.doesNotContain=" + UPDATED_OBSERVED_MATERIAL_CODE,
            "observedMaterialCode.doesNotContain=" + DEFAULT_OBSERVED_MATERIAL_CODE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedDescription equals to
        defaultMaterialInventoryCountItemFiltering(
            "observedDescription.equals=" + DEFAULT_OBSERVED_DESCRIPTION,
            "observedDescription.equals=" + UPDATED_OBSERVED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedDescription in
        defaultMaterialInventoryCountItemFiltering(
            "observedDescription.in=" + DEFAULT_OBSERVED_DESCRIPTION + "," + UPDATED_OBSERVED_DESCRIPTION,
            "observedDescription.in=" + UPDATED_OBSERVED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedDescription is not null
        defaultMaterialInventoryCountItemFiltering("observedDescription.specified=true", "observedDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedDescription contains
        defaultMaterialInventoryCountItemFiltering(
            "observedDescription.contains=" + DEFAULT_OBSERVED_DESCRIPTION,
            "observedDescription.contains=" + UPDATED_OBSERVED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedDescription does not contain
        defaultMaterialInventoryCountItemFiltering(
            "observedDescription.doesNotContain=" + UPDATED_OBSERVED_DESCRIPTION,
            "observedDescription.doesNotContain=" + DEFAULT_OBSERVED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedSerialNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedSerialNumber equals to
        defaultMaterialInventoryCountItemFiltering(
            "observedSerialNumber.equals=" + DEFAULT_OBSERVED_SERIAL_NUMBER,
            "observedSerialNumber.equals=" + UPDATED_OBSERVED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedSerialNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedSerialNumber in
        defaultMaterialInventoryCountItemFiltering(
            "observedSerialNumber.in=" + DEFAULT_OBSERVED_SERIAL_NUMBER + "," + UPDATED_OBSERVED_SERIAL_NUMBER,
            "observedSerialNumber.in=" + UPDATED_OBSERVED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedSerialNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedSerialNumber is not null
        defaultMaterialInventoryCountItemFiltering("observedSerialNumber.specified=true", "observedSerialNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedSerialNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedSerialNumber contains
        defaultMaterialInventoryCountItemFiltering(
            "observedSerialNumber.contains=" + DEFAULT_OBSERVED_SERIAL_NUMBER,
            "observedSerialNumber.contains=" + UPDATED_OBSERVED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedSerialNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedSerialNumber does not contain
        defaultMaterialInventoryCountItemFiltering(
            "observedSerialNumber.doesNotContain=" + UPDATED_OBSERVED_SERIAL_NUMBER,
            "observedSerialNumber.doesNotContain=" + DEFAULT_OBSERVED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedConditionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedCondition equals to
        defaultMaterialInventoryCountItemFiltering(
            "observedCondition.equals=" + DEFAULT_OBSERVED_CONDITION,
            "observedCondition.equals=" + UPDATED_OBSERVED_CONDITION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedConditionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedCondition in
        defaultMaterialInventoryCountItemFiltering(
            "observedCondition.in=" + DEFAULT_OBSERVED_CONDITION + "," + UPDATED_OBSERVED_CONDITION,
            "observedCondition.in=" + UPDATED_OBSERVED_CONDITION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByObservedConditionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where observedCondition is not null
        defaultMaterialInventoryCountItemFiltering("observedCondition.specified=true", "observedCondition.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLocationMatchesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where locationMatches equals to
        defaultMaterialInventoryCountItemFiltering(
            "locationMatches.equals=" + DEFAULT_LOCATION_MATCHES,
            "locationMatches.equals=" + UPDATED_LOCATION_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLocationMatchesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where locationMatches in
        defaultMaterialInventoryCountItemFiltering(
            "locationMatches.in=" + DEFAULT_LOCATION_MATCHES + "," + UPDATED_LOCATION_MATCHES,
            "locationMatches.in=" + UPDATED_LOCATION_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByLocationMatchesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where locationMatches is not null
        defaultMaterialInventoryCountItemFiltering("locationMatches.specified=true", "locationMatches.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCustodianMatchesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where custodianMatches equals to
        defaultMaterialInventoryCountItemFiltering(
            "custodianMatches.equals=" + DEFAULT_CUSTODIAN_MATCHES,
            "custodianMatches.equals=" + UPDATED_CUSTODIAN_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCustodianMatchesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where custodianMatches in
        defaultMaterialInventoryCountItemFiltering(
            "custodianMatches.in=" + DEFAULT_CUSTODIAN_MATCHES + "," + UPDATED_CUSTODIAN_MATCHES,
            "custodianMatches.in=" + UPDATED_CUSTODIAN_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCustodianMatchesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where custodianMatches is not null
        defaultMaterialInventoryCountItemFiltering("custodianMatches.specified=true", "custodianMatches.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByConditionMatchesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where conditionMatches equals to
        defaultMaterialInventoryCountItemFiltering(
            "conditionMatches.equals=" + DEFAULT_CONDITION_MATCHES,
            "conditionMatches.equals=" + UPDATED_CONDITION_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByConditionMatchesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where conditionMatches in
        defaultMaterialInventoryCountItemFiltering(
            "conditionMatches.in=" + DEFAULT_CONDITION_MATCHES + "," + UPDATED_CONDITION_MATCHES,
            "conditionMatches.in=" + UPDATED_CONDITION_MATCHES
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByConditionMatchesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where conditionMatches is not null
        defaultMaterialInventoryCountItemFiltering("conditionMatches.specified=true", "conditionMatches.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByTagVerifiedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where tagVerified equals to
        defaultMaterialInventoryCountItemFiltering(
            "tagVerified.equals=" + DEFAULT_TAG_VERIFIED,
            "tagVerified.equals=" + UPDATED_TAG_VERIFIED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByTagVerifiedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where tagVerified in
        defaultMaterialInventoryCountItemFiltering(
            "tagVerified.in=" + DEFAULT_TAG_VERIFIED + "," + UPDATED_TAG_VERIFIED,
            "tagVerified.in=" + UPDATED_TAG_VERIFIED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByTagVerifiedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where tagVerified is not null
        defaultMaterialInventoryCountItemFiltering("tagVerified.specified=true", "tagVerified.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCountedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where countedAt equals to
        defaultMaterialInventoryCountItemFiltering("countedAt.equals=" + DEFAULT_COUNTED_AT, "countedAt.equals=" + UPDATED_COUNTED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCountedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where countedAt in
        defaultMaterialInventoryCountItemFiltering(
            "countedAt.in=" + DEFAULT_COUNTED_AT + "," + UPDATED_COUNTED_AT,
            "countedAt.in=" + UPDATED_COUNTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCountedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where countedAt is not null
        defaultMaterialInventoryCountItemFiltering("countedAt.specified=true", "countedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCountedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where countedAt is greater than or equal to
        defaultMaterialInventoryCountItemFiltering(
            "countedAt.greaterThanOrEqual=" + DEFAULT_COUNTED_AT,
            "countedAt.greaterThanOrEqual=" + UPDATED_COUNTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCountedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where countedAt is less than or equal to
        defaultMaterialInventoryCountItemFiltering(
            "countedAt.lessThanOrEqual=" + DEFAULT_COUNTED_AT,
            "countedAt.lessThanOrEqual=" + SMALLER_COUNTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCountedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where countedAt is less than
        defaultMaterialInventoryCountItemFiltering("countedAt.lessThan=" + UPDATED_COUNTED_AT, "countedAt.lessThan=" + DEFAULT_COUNTED_AT);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCountedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where countedAt is greater than
        defaultMaterialInventoryCountItemFiltering(
            "countedAt.greaterThan=" + SMALLER_COUNTED_AT,
            "countedAt.greaterThan=" + DEFAULT_COUNTED_AT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByNotesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where notes equals to
        defaultMaterialInventoryCountItemFiltering("notes.equals=" + DEFAULT_NOTES, "notes.equals=" + UPDATED_NOTES);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByNotesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where notes in
        defaultMaterialInventoryCountItemFiltering("notes.in=" + DEFAULT_NOTES + "," + UPDATED_NOTES, "notes.in=" + UPDATED_NOTES);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByNotesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where notes is not null
        defaultMaterialInventoryCountItemFiltering("notes.specified=true", "notes.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByNotesContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where notes contains
        defaultMaterialInventoryCountItemFiltering("notes.contains=" + DEFAULT_NOTES, "notes.contains=" + UPDATED_NOTES);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByNotesNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        // Get all the materialInventoryCountItemList where notes does not contain
        defaultMaterialInventoryCountItemFiltering("notes.doesNotContain=" + UPDATED_NOTES, "notes.doesNotContain=" + DEFAULT_NOTES);
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByMaterialInventoryCountIsEqualToSomething() throws Exception {
        MaterialInventoryCount materialInventoryCount;
        if (TestUtil.findAll(em, MaterialInventoryCount.class).isEmpty()) {
            materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);
            materialInventoryCount = MaterialInventoryCountResourceIT.createEntity();
        } else {
            materialInventoryCount = TestUtil.findAll(em, MaterialInventoryCount.class).getFirst();
        }
        em.persist(materialInventoryCount);
        em.flush();
        materialInventoryCountItem.setMaterialInventoryCount(materialInventoryCount);
        materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);
        Long materialInventoryCountId = materialInventoryCount.getId();
        // Get all the materialInventoryCountItemList where materialInventoryCount equals to materialInventoryCountId
        defaultMaterialInventoryCountItemShouldBeFound("materialInventoryCountId.equals=" + materialInventoryCountId);

        // Get all the materialInventoryCountItemList where materialInventoryCount equals to (materialInventoryCountId + 1)
        defaultMaterialInventoryCountItemShouldNotBeFound("materialInventoryCountId.equals=" + (materialInventoryCountId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByMaterialInventoryIsEqualToSomething() throws Exception {
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);
            materialInventory = MaterialInventoryResourceIT.createEntity();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        em.persist(materialInventory);
        em.flush();
        materialInventoryCountItem.setMaterialInventory(materialInventory);
        materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);
        Long materialInventoryId = materialInventory.getId();
        // Get all the materialInventoryCountItemList where materialInventory equals to materialInventoryId
        defaultMaterialInventoryCountItemShouldBeFound("materialInventoryId.equals=" + materialInventoryId);

        // Get all the materialInventoryCountItemList where materialInventory equals to (materialInventoryId + 1)
        defaultMaterialInventoryCountItemShouldNotBeFound("materialInventoryId.equals=" + (materialInventoryId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByCountedByIsEqualToSomething() throws Exception {
        OrganizationMember countedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);
            countedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            countedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(countedBy);
        em.flush();
        materialInventoryCountItem.setCountedBy(countedBy);
        materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);
        Long countedById = countedBy.getId();
        // Get all the materialInventoryCountItemList where countedBy equals to countedById
        defaultMaterialInventoryCountItemShouldBeFound("countedById.equals=" + countedById);

        // Get all the materialInventoryCountItemList where countedBy equals to (countedById + 1)
        defaultMaterialInventoryCountItemShouldNotBeFound("countedById.equals=" + (countedById + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoryCountItemsByConfirmedByIsEqualToSomething() throws Exception {
        OrganizationMember confirmedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);
            confirmedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            confirmedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(confirmedBy);
        em.flush();
        materialInventoryCountItem.setConfirmedBy(confirmedBy);
        materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);
        Long confirmedById = confirmedBy.getId();
        // Get all the materialInventoryCountItemList where confirmedBy equals to confirmedById
        defaultMaterialInventoryCountItemShouldBeFound("confirmedById.equals=" + confirmedById);

        // Get all the materialInventoryCountItemList where confirmedBy equals to (confirmedById + 1)
        defaultMaterialInventoryCountItemShouldNotBeFound("confirmedById.equals=" + (confirmedById + 1));
    }

    private void defaultMaterialInventoryCountItemFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialInventoryCountItemShouldBeFound(shouldBeFound);
        defaultMaterialInventoryCountItemShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialInventoryCountItemShouldBeFound(String filter) throws Exception {
        restMaterialInventoryCountItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInventoryCountItem.getId().intValue())))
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
            .andExpect(jsonPath("$.[*].expectedMaterialStatus").value(hasItem(DEFAULT_EXPECTED_MATERIAL_STATUS)))
            .andExpect(jsonPath("$.[*].observedMaterialCode").value(hasItem(DEFAULT_OBSERVED_MATERIAL_CODE)))
            .andExpect(jsonPath("$.[*].observedDescription").value(hasItem(DEFAULT_OBSERVED_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].observedSerialNumber").value(hasItem(DEFAULT_OBSERVED_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].observedCondition").value(hasItem(DEFAULT_OBSERVED_CONDITION.toString())))
            .andExpect(jsonPath("$.[*].locationMatches").value(hasItem(DEFAULT_LOCATION_MATCHES)))
            .andExpect(jsonPath("$.[*].custodianMatches").value(hasItem(DEFAULT_CUSTODIAN_MATCHES)))
            .andExpect(jsonPath("$.[*].conditionMatches").value(hasItem(DEFAULT_CONDITION_MATCHES)))
            .andExpect(jsonPath("$.[*].tagVerified").value(hasItem(DEFAULT_TAG_VERIFIED)))
            .andExpect(jsonPath("$.[*].countedAt").value(hasItem(sameInstant(DEFAULT_COUNTED_AT))))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));

        // Check, that the count call also returns 1
        restMaterialInventoryCountItemMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialInventoryCountItemShouldNotBeFound(String filter) throws Exception {
        restMaterialInventoryCountItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialInventoryCountItemMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialInventoryCountItem() throws Exception {
        // Get the materialInventoryCountItem
        restMaterialInventoryCountItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialInventoryCountItem() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventoryCountItem
        MaterialInventoryCountItem updatedMaterialInventoryCountItem = materialInventoryCountItemRepository
            .findById(materialInventoryCountItem.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialInventoryCountItem are not directly saved in db
        em.detach(updatedMaterialInventoryCountItem);
        updatedMaterialInventoryCountItem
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
            .expectedMaterialStatus(UPDATED_EXPECTED_MATERIAL_STATUS)
            .observedMaterialCode(UPDATED_OBSERVED_MATERIAL_CODE)
            .observedDescription(UPDATED_OBSERVED_DESCRIPTION)
            .observedSerialNumber(UPDATED_OBSERVED_SERIAL_NUMBER)
            .observedCondition(UPDATED_OBSERVED_CONDITION)
            .locationMatches(UPDATED_LOCATION_MATCHES)
            .custodianMatches(UPDATED_CUSTODIAN_MATCHES)
            .conditionMatches(UPDATED_CONDITION_MATCHES)
            .tagVerified(UPDATED_TAG_VERIFIED)
            .countedAt(UPDATED_COUNTED_AT)
            .notes(UPDATED_NOTES);
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(
            updatedMaterialInventoryCountItem
        );

        restMaterialInventoryCountItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInventoryCountItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventoryCountItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialInventoryCountItemToMatchAllProperties(updatedMaterialInventoryCountItem);
    }

    @Test
    @Transactional
    void putNonExistingMaterialInventoryCountItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCountItem.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCountItem
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInventoryCountItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInventoryCountItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCountItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialInventoryCountItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCountItem.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCountItem
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryCountItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCountItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialInventoryCountItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCountItem.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCountItem
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryCountItemMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInventoryCountItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialInventoryCountItemWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventoryCountItem using partial update
        MaterialInventoryCountItem partialUpdatedMaterialInventoryCountItem = new MaterialInventoryCountItem();
        partialUpdatedMaterialInventoryCountItem.setId(materialInventoryCountItem.getId());

        partialUpdatedMaterialInventoryCountItem
            .lineNumber(UPDATED_LINE_NUMBER)
            .inventoryMethod(UPDATED_INVENTORY_METHOD)
            .actualCustodian(UPDATED_ACTUAL_CUSTODIAN)
            .observedSerialNumber(UPDATED_OBSERVED_SERIAL_NUMBER)
            .observedCondition(UPDATED_OBSERVED_CONDITION)
            .conditionMatches(UPDATED_CONDITION_MATCHES)
            .countedAt(UPDATED_COUNTED_AT)
            .notes(UPDATED_NOTES);

        restMaterialInventoryCountItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInventoryCountItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInventoryCountItem))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventoryCountItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInventoryCountItemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialInventoryCountItem, materialInventoryCountItem),
            getPersistedMaterialInventoryCountItem(materialInventoryCountItem)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialInventoryCountItemWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventoryCountItem using partial update
        MaterialInventoryCountItem partialUpdatedMaterialInventoryCountItem = new MaterialInventoryCountItem();
        partialUpdatedMaterialInventoryCountItem.setId(materialInventoryCountItem.getId());

        partialUpdatedMaterialInventoryCountItem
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
            .expectedMaterialStatus(UPDATED_EXPECTED_MATERIAL_STATUS)
            .observedMaterialCode(UPDATED_OBSERVED_MATERIAL_CODE)
            .observedDescription(UPDATED_OBSERVED_DESCRIPTION)
            .observedSerialNumber(UPDATED_OBSERVED_SERIAL_NUMBER)
            .observedCondition(UPDATED_OBSERVED_CONDITION)
            .locationMatches(UPDATED_LOCATION_MATCHES)
            .custodianMatches(UPDATED_CUSTODIAN_MATCHES)
            .conditionMatches(UPDATED_CONDITION_MATCHES)
            .tagVerified(UPDATED_TAG_VERIFIED)
            .countedAt(UPDATED_COUNTED_AT)
            .notes(UPDATED_NOTES);

        restMaterialInventoryCountItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInventoryCountItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInventoryCountItem))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventoryCountItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInventoryCountItemUpdatableFieldsEquals(
            partialUpdatedMaterialInventoryCountItem,
            getPersistedMaterialInventoryCountItem(partialUpdatedMaterialInventoryCountItem)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialInventoryCountItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCountItem.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCountItem
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInventoryCountItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialInventoryCountItemDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCountItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialInventoryCountItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCountItem.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCountItem
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryCountItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventoryCountItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialInventoryCountItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventoryCountItem.setId(longCount.incrementAndGet());

        // Create the MaterialInventoryCountItem
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = materialInventoryCountItemMapper.toDto(materialInventoryCountItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryCountItemMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInventoryCountItemDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInventoryCountItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialInventoryCountItem() throws Exception {
        // Initialize the database
        insertedMaterialInventoryCountItem = materialInventoryCountItemRepository.saveAndFlush(materialInventoryCountItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialInventoryCountItem
        restMaterialInventoryCountItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialInventoryCountItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialInventoryCountItemRepository.count();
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

    protected MaterialInventoryCountItem getPersistedMaterialInventoryCountItem(MaterialInventoryCountItem materialInventoryCountItem) {
        return materialInventoryCountItemRepository.findById(materialInventoryCountItem.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialInventoryCountItemToMatchAllProperties(
        MaterialInventoryCountItem expectedMaterialInventoryCountItem
    ) {
        assertMaterialInventoryCountItemAllPropertiesEquals(
            expectedMaterialInventoryCountItem,
            getPersistedMaterialInventoryCountItem(expectedMaterialInventoryCountItem)
        );
    }

    protected void assertPersistedMaterialInventoryCountItemToMatchUpdatableProperties(
        MaterialInventoryCountItem expectedMaterialInventoryCountItem
    ) {
        assertMaterialInventoryCountItemAllUpdatablePropertiesEquals(
            expectedMaterialInventoryCountItem,
            getPersistedMaterialInventoryCountItem(expectedMaterialInventoryCountItem)
        );
    }
}
