package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialInventoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.domain.InstockType;
import com.ocmms.cmms.domain.MaterialCategory;
import com.ocmms.cmms.domain.MaterialDiscipline;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.MaterialType;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.UnspscCode;
import com.ocmms.cmms.repository.MaterialInventoryRepository;
import com.ocmms.cmms.service.MaterialInventoryService;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link MaterialInventoryResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaterialInventoryResourceIT {

    private static final BigDecimal DEFAULT_TOTAL_INSTOCKED = new BigDecimal(1);
    private static final BigDecimal UPDATED_TOTAL_INSTOCKED = new BigDecimal(2);
    private static final BigDecimal SMALLER_TOTAL_INSTOCKED = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_CURRENT_STOCK = new BigDecimal(1);
    private static final BigDecimal UPDATED_CURRENT_STOCK = new BigDecimal(2);
    private static final BigDecimal SMALLER_CURRENT_STOCK = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_AVAILABLE_STOCK = new BigDecimal(1);
    private static final BigDecimal UPDATED_AVAILABLE_STOCK = new BigDecimal(2);
    private static final BigDecimal SMALLER_AVAILABLE_STOCK = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_MIN_STOCK = new BigDecimal(1);
    private static final BigDecimal UPDATED_MIN_STOCK = new BigDecimal(2);
    private static final BigDecimal SMALLER_MIN_STOCK = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_MAX_STOCK = new BigDecimal(1);
    private static final BigDecimal UPDATED_MAX_STOCK = new BigDecimal(2);
    private static final BigDecimal SMALLER_MAX_STOCK = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_REORDER_STOCK = new BigDecimal(1);
    private static final BigDecimal UPDATED_REORDER_STOCK = new BigDecimal(2);
    private static final BigDecimal SMALLER_REORDER_STOCK = new BigDecimal(1 - 1);

    private static final Long DEFAULT_SHELF_LIFE_DAY = 1L;
    private static final Long UPDATED_SHELF_LIFE_DAY = 2L;
    private static final Long SMALLER_SHELF_LIFE_DAY = 1L - 1L;

    private static final Boolean DEFAULT_USE_LIFE = false;
    private static final Boolean UPDATED_USE_LIFE = true;

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final Boolean DEFAULT_CRITICAL_PART = false;
    private static final Boolean UPDATED_CRITICAL_PART = true;

    private static final String DEFAULT_SHORT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_SHORT_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_LONG_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_LONG_DESCRIPTION = "BBBBBBBBBB";

    private static final Boolean DEFAULT_HAZARDOUS_MATERIAL = false;
    private static final Boolean UPDATED_HAZARDOUS_MATERIAL = true;

    private static final String DEFAULT_INSTOCK_REQUIREMENT = "AAAAAAAAAA";
    private static final String UPDATED_INSTOCK_REQUIREMENT = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_TOTAL_OUTSTOCKED = new BigDecimal(1);
    private static final BigDecimal UPDATED_TOTAL_OUTSTOCKED = new BigDecimal(2);
    private static final BigDecimal SMALLER_TOTAL_OUTSTOCKED = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_AVG_UNIT_PRICE = new BigDecimal(1);
    private static final BigDecimal UPDATED_AVG_UNIT_PRICE = new BigDecimal(2);
    private static final BigDecimal SMALLER_AVG_UNIT_PRICE = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_SAFETY_STOCK = new BigDecimal(1);
    private static final BigDecimal UPDATED_SAFETY_STOCK = new BigDecimal(2);
    private static final BigDecimal SMALLER_SAFETY_STOCK = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ON_ORDER_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_ON_ORDER_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_ON_ORDER_QUANTITY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_TO_ORDER_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_TO_ORDER_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_TO_ORDER_QUANTITY = new BigDecimal(1 - 1);

    private static final String ENTITY_API_URL = "/api/material-inventories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialInventoryRepository materialInventoryRepository;

    @Mock
    private MaterialInventoryRepository materialInventoryRepositoryMock;

    @Autowired
    private MaterialInventoryMapper materialInventoryMapper;

    @Mock
    private MaterialInventoryService materialInventoryServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialInventoryMockMvc;

    private MaterialInventory materialInventory;

    private MaterialInventory insertedMaterialInventory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInventory createEntity() {
        return new MaterialInventory()
            .totalInstocked(DEFAULT_TOTAL_INSTOCKED)
            .currentStock(DEFAULT_CURRENT_STOCK)
            .availableStock(DEFAULT_AVAILABLE_STOCK)
            .minStock(DEFAULT_MIN_STOCK)
            .maxStock(DEFAULT_MAX_STOCK)
            .reorderStock(DEFAULT_REORDER_STOCK)
            .shelfLifeDay(DEFAULT_SHELF_LIFE_DAY)
            .useLife(DEFAULT_USE_LIFE)
            .code(DEFAULT_CODE)
            .name(DEFAULT_NAME)
            .criticalPart(DEFAULT_CRITICAL_PART)
            .shortDescription(DEFAULT_SHORT_DESCRIPTION)
            .longDescription(DEFAULT_LONG_DESCRIPTION)
            .hazardousMaterial(DEFAULT_HAZARDOUS_MATERIAL)
            .instockRequirement(DEFAULT_INSTOCK_REQUIREMENT)
            .totalOutstocked(DEFAULT_TOTAL_OUTSTOCKED)
            .avgUnitPrice(DEFAULT_AVG_UNIT_PRICE)
            .safetyStock(DEFAULT_SAFETY_STOCK)
            .onOrderQuantity(DEFAULT_ON_ORDER_QUANTITY)
            .toOrderQuantity(DEFAULT_TO_ORDER_QUANTITY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInventory createUpdatedEntity() {
        return new MaterialInventory()
            .totalInstocked(UPDATED_TOTAL_INSTOCKED)
            .currentStock(UPDATED_CURRENT_STOCK)
            .availableStock(UPDATED_AVAILABLE_STOCK)
            .minStock(UPDATED_MIN_STOCK)
            .maxStock(UPDATED_MAX_STOCK)
            .reorderStock(UPDATED_REORDER_STOCK)
            .shelfLifeDay(UPDATED_SHELF_LIFE_DAY)
            .useLife(UPDATED_USE_LIFE)
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .criticalPart(UPDATED_CRITICAL_PART)
            .shortDescription(UPDATED_SHORT_DESCRIPTION)
            .longDescription(UPDATED_LONG_DESCRIPTION)
            .hazardousMaterial(UPDATED_HAZARDOUS_MATERIAL)
            .instockRequirement(UPDATED_INSTOCK_REQUIREMENT)
            .totalOutstocked(UPDATED_TOTAL_OUTSTOCKED)
            .avgUnitPrice(UPDATED_AVG_UNIT_PRICE)
            .safetyStock(UPDATED_SAFETY_STOCK)
            .onOrderQuantity(UPDATED_ON_ORDER_QUANTITY)
            .toOrderQuantity(UPDATED_TO_ORDER_QUANTITY);
    }

    @BeforeEach
    void initTest() {
        materialInventory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialInventory != null) {
            materialInventoryRepository.delete(insertedMaterialInventory);
            insertedMaterialInventory = null;
        }
    }

    @Test
    @Transactional
    void createMaterialInventory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialInventory
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(materialInventory);
        var returnedMaterialInventoryDTO = om.readValue(
            restMaterialInventoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialInventoryDTO.class
        );

        // Validate the MaterialInventory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialInventory = materialInventoryMapper.toEntity(returnedMaterialInventoryDTO);
        assertMaterialInventoryUpdatableFieldsEquals(returnedMaterialInventory, getPersistedMaterialInventory(returnedMaterialInventory));

        insertedMaterialInventory = returnedMaterialInventory;
    }

    @Test
    @Transactional
    void createMaterialInventoryWithExistingId() throws Exception {
        // Create the MaterialInventory with an existing ID
        materialInventory.setId(1L);
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(materialInventory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialInventoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMaterialInventories() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList
        restMaterialInventoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInventory.getId().intValue())))
            .andExpect(jsonPath("$.[*].totalInstocked").value(hasItem(sameNumber(DEFAULT_TOTAL_INSTOCKED))))
            .andExpect(jsonPath("$.[*].currentStock").value(hasItem(sameNumber(DEFAULT_CURRENT_STOCK))))
            .andExpect(jsonPath("$.[*].availableStock").value(hasItem(sameNumber(DEFAULT_AVAILABLE_STOCK))))
            .andExpect(jsonPath("$.[*].minStock").value(hasItem(sameNumber(DEFAULT_MIN_STOCK))))
            .andExpect(jsonPath("$.[*].maxStock").value(hasItem(sameNumber(DEFAULT_MAX_STOCK))))
            .andExpect(jsonPath("$.[*].reorderStock").value(hasItem(sameNumber(DEFAULT_REORDER_STOCK))))
            .andExpect(jsonPath("$.[*].shelfLifeDay").value(hasItem(DEFAULT_SHELF_LIFE_DAY.intValue())))
            .andExpect(jsonPath("$.[*].useLife").value(hasItem(DEFAULT_USE_LIFE)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].criticalPart").value(hasItem(DEFAULT_CRITICAL_PART)))
            .andExpect(jsonPath("$.[*].shortDescription").value(hasItem(DEFAULT_SHORT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].longDescription").value(hasItem(DEFAULT_LONG_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].hazardousMaterial").value(hasItem(DEFAULT_HAZARDOUS_MATERIAL)))
            .andExpect(jsonPath("$.[*].instockRequirement").value(hasItem(DEFAULT_INSTOCK_REQUIREMENT)))
            .andExpect(jsonPath("$.[*].totalOutstocked").value(hasItem(sameNumber(DEFAULT_TOTAL_OUTSTOCKED))))
            .andExpect(jsonPath("$.[*].avgUnitPrice").value(hasItem(sameNumber(DEFAULT_AVG_UNIT_PRICE))))
            .andExpect(jsonPath("$.[*].safetyStock").value(hasItem(sameNumber(DEFAULT_SAFETY_STOCK))))
            .andExpect(jsonPath("$.[*].onOrderQuantity").value(hasItem(sameNumber(DEFAULT_ON_ORDER_QUANTITY))))
            .andExpect(jsonPath("$.[*].toOrderQuantity").value(hasItem(sameNumber(DEFAULT_TO_ORDER_QUANTITY))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialInventoriesWithEagerRelationshipsIsEnabled() throws Exception {
        when(materialInventoryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialInventoryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(materialInventoryServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialInventoriesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(materialInventoryServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialInventoryMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(materialInventoryRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaterialInventory() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get the materialInventory
        restMaterialInventoryMockMvc
            .perform(get(ENTITY_API_URL_ID, materialInventory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialInventory.getId().intValue()))
            .andExpect(jsonPath("$.totalInstocked").value(sameNumber(DEFAULT_TOTAL_INSTOCKED)))
            .andExpect(jsonPath("$.currentStock").value(sameNumber(DEFAULT_CURRENT_STOCK)))
            .andExpect(jsonPath("$.availableStock").value(sameNumber(DEFAULT_AVAILABLE_STOCK)))
            .andExpect(jsonPath("$.minStock").value(sameNumber(DEFAULT_MIN_STOCK)))
            .andExpect(jsonPath("$.maxStock").value(sameNumber(DEFAULT_MAX_STOCK)))
            .andExpect(jsonPath("$.reorderStock").value(sameNumber(DEFAULT_REORDER_STOCK)))
            .andExpect(jsonPath("$.shelfLifeDay").value(DEFAULT_SHELF_LIFE_DAY.intValue()))
            .andExpect(jsonPath("$.useLife").value(DEFAULT_USE_LIFE))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.criticalPart").value(DEFAULT_CRITICAL_PART))
            .andExpect(jsonPath("$.shortDescription").value(DEFAULT_SHORT_DESCRIPTION))
            .andExpect(jsonPath("$.longDescription").value(DEFAULT_LONG_DESCRIPTION))
            .andExpect(jsonPath("$.hazardousMaterial").value(DEFAULT_HAZARDOUS_MATERIAL))
            .andExpect(jsonPath("$.instockRequirement").value(DEFAULT_INSTOCK_REQUIREMENT))
            .andExpect(jsonPath("$.totalOutstocked").value(sameNumber(DEFAULT_TOTAL_OUTSTOCKED)))
            .andExpect(jsonPath("$.avgUnitPrice").value(sameNumber(DEFAULT_AVG_UNIT_PRICE)))
            .andExpect(jsonPath("$.safetyStock").value(sameNumber(DEFAULT_SAFETY_STOCK)))
            .andExpect(jsonPath("$.onOrderQuantity").value(sameNumber(DEFAULT_ON_ORDER_QUANTITY)))
            .andExpect(jsonPath("$.toOrderQuantity").value(sameNumber(DEFAULT_TO_ORDER_QUANTITY)));
    }

    @Test
    @Transactional
    void getMaterialInventoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        Long id = materialInventory.getId();

        defaultMaterialInventoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialInventoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialInventoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalInstockedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalInstocked equals to
        defaultMaterialInventoryFiltering(
            "totalInstocked.equals=" + DEFAULT_TOTAL_INSTOCKED,
            "totalInstocked.equals=" + UPDATED_TOTAL_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalInstockedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalInstocked in
        defaultMaterialInventoryFiltering(
            "totalInstocked.in=" + DEFAULT_TOTAL_INSTOCKED + "," + UPDATED_TOTAL_INSTOCKED,
            "totalInstocked.in=" + UPDATED_TOTAL_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalInstockedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalInstocked is not null
        defaultMaterialInventoryFiltering("totalInstocked.specified=true", "totalInstocked.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalInstockedIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalInstocked is greater than or equal to
        defaultMaterialInventoryFiltering(
            "totalInstocked.greaterThanOrEqual=" + DEFAULT_TOTAL_INSTOCKED,
            "totalInstocked.greaterThanOrEqual=" + UPDATED_TOTAL_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalInstockedIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalInstocked is less than or equal to
        defaultMaterialInventoryFiltering(
            "totalInstocked.lessThanOrEqual=" + DEFAULT_TOTAL_INSTOCKED,
            "totalInstocked.lessThanOrEqual=" + SMALLER_TOTAL_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalInstockedIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalInstocked is less than
        defaultMaterialInventoryFiltering(
            "totalInstocked.lessThan=" + UPDATED_TOTAL_INSTOCKED,
            "totalInstocked.lessThan=" + DEFAULT_TOTAL_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalInstockedIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalInstocked is greater than
        defaultMaterialInventoryFiltering(
            "totalInstocked.greaterThan=" + SMALLER_TOTAL_INSTOCKED,
            "totalInstocked.greaterThan=" + DEFAULT_TOTAL_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCurrentStockIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where currentStock equals to
        defaultMaterialInventoryFiltering("currentStock.equals=" + DEFAULT_CURRENT_STOCK, "currentStock.equals=" + UPDATED_CURRENT_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCurrentStockIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where currentStock in
        defaultMaterialInventoryFiltering(
            "currentStock.in=" + DEFAULT_CURRENT_STOCK + "," + UPDATED_CURRENT_STOCK,
            "currentStock.in=" + UPDATED_CURRENT_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCurrentStockIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where currentStock is not null
        defaultMaterialInventoryFiltering("currentStock.specified=true", "currentStock.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCurrentStockIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where currentStock is greater than or equal to
        defaultMaterialInventoryFiltering(
            "currentStock.greaterThanOrEqual=" + DEFAULT_CURRENT_STOCK,
            "currentStock.greaterThanOrEqual=" + UPDATED_CURRENT_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCurrentStockIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where currentStock is less than or equal to
        defaultMaterialInventoryFiltering(
            "currentStock.lessThanOrEqual=" + DEFAULT_CURRENT_STOCK,
            "currentStock.lessThanOrEqual=" + SMALLER_CURRENT_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCurrentStockIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where currentStock is less than
        defaultMaterialInventoryFiltering(
            "currentStock.lessThan=" + UPDATED_CURRENT_STOCK,
            "currentStock.lessThan=" + DEFAULT_CURRENT_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCurrentStockIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where currentStock is greater than
        defaultMaterialInventoryFiltering(
            "currentStock.greaterThan=" + SMALLER_CURRENT_STOCK,
            "currentStock.greaterThan=" + DEFAULT_CURRENT_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvailableStockIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where availableStock equals to
        defaultMaterialInventoryFiltering(
            "availableStock.equals=" + DEFAULT_AVAILABLE_STOCK,
            "availableStock.equals=" + UPDATED_AVAILABLE_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvailableStockIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where availableStock in
        defaultMaterialInventoryFiltering(
            "availableStock.in=" + DEFAULT_AVAILABLE_STOCK + "," + UPDATED_AVAILABLE_STOCK,
            "availableStock.in=" + UPDATED_AVAILABLE_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvailableStockIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where availableStock is not null
        defaultMaterialInventoryFiltering("availableStock.specified=true", "availableStock.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvailableStockIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where availableStock is greater than or equal to
        defaultMaterialInventoryFiltering(
            "availableStock.greaterThanOrEqual=" + DEFAULT_AVAILABLE_STOCK,
            "availableStock.greaterThanOrEqual=" + UPDATED_AVAILABLE_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvailableStockIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where availableStock is less than or equal to
        defaultMaterialInventoryFiltering(
            "availableStock.lessThanOrEqual=" + DEFAULT_AVAILABLE_STOCK,
            "availableStock.lessThanOrEqual=" + SMALLER_AVAILABLE_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvailableStockIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where availableStock is less than
        defaultMaterialInventoryFiltering(
            "availableStock.lessThan=" + UPDATED_AVAILABLE_STOCK,
            "availableStock.lessThan=" + DEFAULT_AVAILABLE_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvailableStockIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where availableStock is greater than
        defaultMaterialInventoryFiltering(
            "availableStock.greaterThan=" + SMALLER_AVAILABLE_STOCK,
            "availableStock.greaterThan=" + DEFAULT_AVAILABLE_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMinStockIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where minStock equals to
        defaultMaterialInventoryFiltering("minStock.equals=" + DEFAULT_MIN_STOCK, "minStock.equals=" + UPDATED_MIN_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMinStockIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where minStock in
        defaultMaterialInventoryFiltering("minStock.in=" + DEFAULT_MIN_STOCK + "," + UPDATED_MIN_STOCK, "minStock.in=" + UPDATED_MIN_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMinStockIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where minStock is not null
        defaultMaterialInventoryFiltering("minStock.specified=true", "minStock.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMinStockIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where minStock is greater than or equal to
        defaultMaterialInventoryFiltering(
            "minStock.greaterThanOrEqual=" + DEFAULT_MIN_STOCK,
            "minStock.greaterThanOrEqual=" + UPDATED_MIN_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMinStockIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where minStock is less than or equal to
        defaultMaterialInventoryFiltering("minStock.lessThanOrEqual=" + DEFAULT_MIN_STOCK, "minStock.lessThanOrEqual=" + SMALLER_MIN_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMinStockIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where minStock is less than
        defaultMaterialInventoryFiltering("minStock.lessThan=" + UPDATED_MIN_STOCK, "minStock.lessThan=" + DEFAULT_MIN_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMinStockIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where minStock is greater than
        defaultMaterialInventoryFiltering("minStock.greaterThan=" + SMALLER_MIN_STOCK, "minStock.greaterThan=" + DEFAULT_MIN_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaxStockIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where maxStock equals to
        defaultMaterialInventoryFiltering("maxStock.equals=" + DEFAULT_MAX_STOCK, "maxStock.equals=" + UPDATED_MAX_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaxStockIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where maxStock in
        defaultMaterialInventoryFiltering("maxStock.in=" + DEFAULT_MAX_STOCK + "," + UPDATED_MAX_STOCK, "maxStock.in=" + UPDATED_MAX_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaxStockIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where maxStock is not null
        defaultMaterialInventoryFiltering("maxStock.specified=true", "maxStock.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaxStockIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where maxStock is greater than or equal to
        defaultMaterialInventoryFiltering(
            "maxStock.greaterThanOrEqual=" + DEFAULT_MAX_STOCK,
            "maxStock.greaterThanOrEqual=" + UPDATED_MAX_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaxStockIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where maxStock is less than or equal to
        defaultMaterialInventoryFiltering("maxStock.lessThanOrEqual=" + DEFAULT_MAX_STOCK, "maxStock.lessThanOrEqual=" + SMALLER_MAX_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaxStockIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where maxStock is less than
        defaultMaterialInventoryFiltering("maxStock.lessThan=" + UPDATED_MAX_STOCK, "maxStock.lessThan=" + DEFAULT_MAX_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaxStockIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where maxStock is greater than
        defaultMaterialInventoryFiltering("maxStock.greaterThan=" + SMALLER_MAX_STOCK, "maxStock.greaterThan=" + DEFAULT_MAX_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByReorderStockIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where reorderStock equals to
        defaultMaterialInventoryFiltering("reorderStock.equals=" + DEFAULT_REORDER_STOCK, "reorderStock.equals=" + UPDATED_REORDER_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByReorderStockIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where reorderStock in
        defaultMaterialInventoryFiltering(
            "reorderStock.in=" + DEFAULT_REORDER_STOCK + "," + UPDATED_REORDER_STOCK,
            "reorderStock.in=" + UPDATED_REORDER_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByReorderStockIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where reorderStock is not null
        defaultMaterialInventoryFiltering("reorderStock.specified=true", "reorderStock.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByReorderStockIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where reorderStock is greater than or equal to
        defaultMaterialInventoryFiltering(
            "reorderStock.greaterThanOrEqual=" + DEFAULT_REORDER_STOCK,
            "reorderStock.greaterThanOrEqual=" + UPDATED_REORDER_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByReorderStockIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where reorderStock is less than or equal to
        defaultMaterialInventoryFiltering(
            "reorderStock.lessThanOrEqual=" + DEFAULT_REORDER_STOCK,
            "reorderStock.lessThanOrEqual=" + SMALLER_REORDER_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByReorderStockIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where reorderStock is less than
        defaultMaterialInventoryFiltering(
            "reorderStock.lessThan=" + UPDATED_REORDER_STOCK,
            "reorderStock.lessThan=" + DEFAULT_REORDER_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByReorderStockIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where reorderStock is greater than
        defaultMaterialInventoryFiltering(
            "reorderStock.greaterThan=" + SMALLER_REORDER_STOCK,
            "reorderStock.greaterThan=" + DEFAULT_REORDER_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShelfLifeDayIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shelfLifeDay equals to
        defaultMaterialInventoryFiltering("shelfLifeDay.equals=" + DEFAULT_SHELF_LIFE_DAY, "shelfLifeDay.equals=" + UPDATED_SHELF_LIFE_DAY);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShelfLifeDayIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shelfLifeDay in
        defaultMaterialInventoryFiltering(
            "shelfLifeDay.in=" + DEFAULT_SHELF_LIFE_DAY + "," + UPDATED_SHELF_LIFE_DAY,
            "shelfLifeDay.in=" + UPDATED_SHELF_LIFE_DAY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShelfLifeDayIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shelfLifeDay is not null
        defaultMaterialInventoryFiltering("shelfLifeDay.specified=true", "shelfLifeDay.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShelfLifeDayIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shelfLifeDay is greater than or equal to
        defaultMaterialInventoryFiltering(
            "shelfLifeDay.greaterThanOrEqual=" + DEFAULT_SHELF_LIFE_DAY,
            "shelfLifeDay.greaterThanOrEqual=" + UPDATED_SHELF_LIFE_DAY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShelfLifeDayIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shelfLifeDay is less than or equal to
        defaultMaterialInventoryFiltering(
            "shelfLifeDay.lessThanOrEqual=" + DEFAULT_SHELF_LIFE_DAY,
            "shelfLifeDay.lessThanOrEqual=" + SMALLER_SHELF_LIFE_DAY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShelfLifeDayIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shelfLifeDay is less than
        defaultMaterialInventoryFiltering(
            "shelfLifeDay.lessThan=" + UPDATED_SHELF_LIFE_DAY,
            "shelfLifeDay.lessThan=" + DEFAULT_SHELF_LIFE_DAY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShelfLifeDayIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shelfLifeDay is greater than
        defaultMaterialInventoryFiltering(
            "shelfLifeDay.greaterThan=" + SMALLER_SHELF_LIFE_DAY,
            "shelfLifeDay.greaterThan=" + DEFAULT_SHELF_LIFE_DAY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByUseLifeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where useLife equals to
        defaultMaterialInventoryFiltering("useLife.equals=" + DEFAULT_USE_LIFE, "useLife.equals=" + UPDATED_USE_LIFE);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByUseLifeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where useLife in
        defaultMaterialInventoryFiltering("useLife.in=" + DEFAULT_USE_LIFE + "," + UPDATED_USE_LIFE, "useLife.in=" + UPDATED_USE_LIFE);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByUseLifeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where useLife is not null
        defaultMaterialInventoryFiltering("useLife.specified=true", "useLife.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where code equals to
        defaultMaterialInventoryFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where code in
        defaultMaterialInventoryFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where code is not null
        defaultMaterialInventoryFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where code contains
        defaultMaterialInventoryFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where code does not contain
        defaultMaterialInventoryFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where name equals to
        defaultMaterialInventoryFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where name in
        defaultMaterialInventoryFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where name is not null
        defaultMaterialInventoryFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where name contains
        defaultMaterialInventoryFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where name does not contain
        defaultMaterialInventoryFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCriticalPartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where criticalPart equals to
        defaultMaterialInventoryFiltering("criticalPart.equals=" + DEFAULT_CRITICAL_PART, "criticalPart.equals=" + UPDATED_CRITICAL_PART);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCriticalPartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where criticalPart in
        defaultMaterialInventoryFiltering(
            "criticalPart.in=" + DEFAULT_CRITICAL_PART + "," + UPDATED_CRITICAL_PART,
            "criticalPart.in=" + UPDATED_CRITICAL_PART
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByCriticalPartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where criticalPart is not null
        defaultMaterialInventoryFiltering("criticalPart.specified=true", "criticalPart.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShortDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shortDescription equals to
        defaultMaterialInventoryFiltering(
            "shortDescription.equals=" + DEFAULT_SHORT_DESCRIPTION,
            "shortDescription.equals=" + UPDATED_SHORT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShortDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shortDescription in
        defaultMaterialInventoryFiltering(
            "shortDescription.in=" + DEFAULT_SHORT_DESCRIPTION + "," + UPDATED_SHORT_DESCRIPTION,
            "shortDescription.in=" + UPDATED_SHORT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShortDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shortDescription is not null
        defaultMaterialInventoryFiltering("shortDescription.specified=true", "shortDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShortDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shortDescription contains
        defaultMaterialInventoryFiltering(
            "shortDescription.contains=" + DEFAULT_SHORT_DESCRIPTION,
            "shortDescription.contains=" + UPDATED_SHORT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByShortDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where shortDescription does not contain
        defaultMaterialInventoryFiltering(
            "shortDescription.doesNotContain=" + UPDATED_SHORT_DESCRIPTION,
            "shortDescription.doesNotContain=" + DEFAULT_SHORT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByLongDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where longDescription equals to
        defaultMaterialInventoryFiltering(
            "longDescription.equals=" + DEFAULT_LONG_DESCRIPTION,
            "longDescription.equals=" + UPDATED_LONG_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByLongDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where longDescription in
        defaultMaterialInventoryFiltering(
            "longDescription.in=" + DEFAULT_LONG_DESCRIPTION + "," + UPDATED_LONG_DESCRIPTION,
            "longDescription.in=" + UPDATED_LONG_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByLongDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where longDescription is not null
        defaultMaterialInventoryFiltering("longDescription.specified=true", "longDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByLongDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where longDescription contains
        defaultMaterialInventoryFiltering(
            "longDescription.contains=" + DEFAULT_LONG_DESCRIPTION,
            "longDescription.contains=" + UPDATED_LONG_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByLongDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where longDescription does not contain
        defaultMaterialInventoryFiltering(
            "longDescription.doesNotContain=" + UPDATED_LONG_DESCRIPTION,
            "longDescription.doesNotContain=" + DEFAULT_LONG_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByHazardousMaterialIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where hazardousMaterial equals to
        defaultMaterialInventoryFiltering(
            "hazardousMaterial.equals=" + DEFAULT_HAZARDOUS_MATERIAL,
            "hazardousMaterial.equals=" + UPDATED_HAZARDOUS_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByHazardousMaterialIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where hazardousMaterial in
        defaultMaterialInventoryFiltering(
            "hazardousMaterial.in=" + DEFAULT_HAZARDOUS_MATERIAL + "," + UPDATED_HAZARDOUS_MATERIAL,
            "hazardousMaterial.in=" + UPDATED_HAZARDOUS_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByHazardousMaterialIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where hazardousMaterial is not null
        defaultMaterialInventoryFiltering("hazardousMaterial.specified=true", "hazardousMaterial.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByInstockRequirementIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where instockRequirement equals to
        defaultMaterialInventoryFiltering(
            "instockRequirement.equals=" + DEFAULT_INSTOCK_REQUIREMENT,
            "instockRequirement.equals=" + UPDATED_INSTOCK_REQUIREMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByInstockRequirementIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where instockRequirement in
        defaultMaterialInventoryFiltering(
            "instockRequirement.in=" + DEFAULT_INSTOCK_REQUIREMENT + "," + UPDATED_INSTOCK_REQUIREMENT,
            "instockRequirement.in=" + UPDATED_INSTOCK_REQUIREMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByInstockRequirementIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where instockRequirement is not null
        defaultMaterialInventoryFiltering("instockRequirement.specified=true", "instockRequirement.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByInstockRequirementContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where instockRequirement contains
        defaultMaterialInventoryFiltering(
            "instockRequirement.contains=" + DEFAULT_INSTOCK_REQUIREMENT,
            "instockRequirement.contains=" + UPDATED_INSTOCK_REQUIREMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByInstockRequirementNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where instockRequirement does not contain
        defaultMaterialInventoryFiltering(
            "instockRequirement.doesNotContain=" + UPDATED_INSTOCK_REQUIREMENT,
            "instockRequirement.doesNotContain=" + DEFAULT_INSTOCK_REQUIREMENT
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalOutstockedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalOutstocked equals to
        defaultMaterialInventoryFiltering(
            "totalOutstocked.equals=" + DEFAULT_TOTAL_OUTSTOCKED,
            "totalOutstocked.equals=" + UPDATED_TOTAL_OUTSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalOutstockedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalOutstocked in
        defaultMaterialInventoryFiltering(
            "totalOutstocked.in=" + DEFAULT_TOTAL_OUTSTOCKED + "," + UPDATED_TOTAL_OUTSTOCKED,
            "totalOutstocked.in=" + UPDATED_TOTAL_OUTSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalOutstockedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalOutstocked is not null
        defaultMaterialInventoryFiltering("totalOutstocked.specified=true", "totalOutstocked.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalOutstockedIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalOutstocked is greater than or equal to
        defaultMaterialInventoryFiltering(
            "totalOutstocked.greaterThanOrEqual=" + DEFAULT_TOTAL_OUTSTOCKED,
            "totalOutstocked.greaterThanOrEqual=" + UPDATED_TOTAL_OUTSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalOutstockedIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalOutstocked is less than or equal to
        defaultMaterialInventoryFiltering(
            "totalOutstocked.lessThanOrEqual=" + DEFAULT_TOTAL_OUTSTOCKED,
            "totalOutstocked.lessThanOrEqual=" + SMALLER_TOTAL_OUTSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalOutstockedIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalOutstocked is less than
        defaultMaterialInventoryFiltering(
            "totalOutstocked.lessThan=" + UPDATED_TOTAL_OUTSTOCKED,
            "totalOutstocked.lessThan=" + DEFAULT_TOTAL_OUTSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByTotalOutstockedIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where totalOutstocked is greater than
        defaultMaterialInventoryFiltering(
            "totalOutstocked.greaterThan=" + SMALLER_TOTAL_OUTSTOCKED,
            "totalOutstocked.greaterThan=" + DEFAULT_TOTAL_OUTSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvgUnitPriceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where avgUnitPrice equals to
        defaultMaterialInventoryFiltering("avgUnitPrice.equals=" + DEFAULT_AVG_UNIT_PRICE, "avgUnitPrice.equals=" + UPDATED_AVG_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvgUnitPriceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where avgUnitPrice in
        defaultMaterialInventoryFiltering(
            "avgUnitPrice.in=" + DEFAULT_AVG_UNIT_PRICE + "," + UPDATED_AVG_UNIT_PRICE,
            "avgUnitPrice.in=" + UPDATED_AVG_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvgUnitPriceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where avgUnitPrice is not null
        defaultMaterialInventoryFiltering("avgUnitPrice.specified=true", "avgUnitPrice.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvgUnitPriceIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where avgUnitPrice is greater than or equal to
        defaultMaterialInventoryFiltering(
            "avgUnitPrice.greaterThanOrEqual=" + DEFAULT_AVG_UNIT_PRICE,
            "avgUnitPrice.greaterThanOrEqual=" + UPDATED_AVG_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvgUnitPriceIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where avgUnitPrice is less than or equal to
        defaultMaterialInventoryFiltering(
            "avgUnitPrice.lessThanOrEqual=" + DEFAULT_AVG_UNIT_PRICE,
            "avgUnitPrice.lessThanOrEqual=" + SMALLER_AVG_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvgUnitPriceIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where avgUnitPrice is less than
        defaultMaterialInventoryFiltering(
            "avgUnitPrice.lessThan=" + UPDATED_AVG_UNIT_PRICE,
            "avgUnitPrice.lessThan=" + DEFAULT_AVG_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAvgUnitPriceIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where avgUnitPrice is greater than
        defaultMaterialInventoryFiltering(
            "avgUnitPrice.greaterThan=" + SMALLER_AVG_UNIT_PRICE,
            "avgUnitPrice.greaterThan=" + DEFAULT_AVG_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesBySafetyStockIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where safetyStock equals to
        defaultMaterialInventoryFiltering("safetyStock.equals=" + DEFAULT_SAFETY_STOCK, "safetyStock.equals=" + UPDATED_SAFETY_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesBySafetyStockIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where safetyStock in
        defaultMaterialInventoryFiltering(
            "safetyStock.in=" + DEFAULT_SAFETY_STOCK + "," + UPDATED_SAFETY_STOCK,
            "safetyStock.in=" + UPDATED_SAFETY_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesBySafetyStockIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where safetyStock is not null
        defaultMaterialInventoryFiltering("safetyStock.specified=true", "safetyStock.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesBySafetyStockIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where safetyStock is greater than or equal to
        defaultMaterialInventoryFiltering(
            "safetyStock.greaterThanOrEqual=" + DEFAULT_SAFETY_STOCK,
            "safetyStock.greaterThanOrEqual=" + UPDATED_SAFETY_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesBySafetyStockIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where safetyStock is less than or equal to
        defaultMaterialInventoryFiltering(
            "safetyStock.lessThanOrEqual=" + DEFAULT_SAFETY_STOCK,
            "safetyStock.lessThanOrEqual=" + SMALLER_SAFETY_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesBySafetyStockIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where safetyStock is less than
        defaultMaterialInventoryFiltering("safetyStock.lessThan=" + UPDATED_SAFETY_STOCK, "safetyStock.lessThan=" + DEFAULT_SAFETY_STOCK);
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesBySafetyStockIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where safetyStock is greater than
        defaultMaterialInventoryFiltering(
            "safetyStock.greaterThan=" + SMALLER_SAFETY_STOCK,
            "safetyStock.greaterThan=" + DEFAULT_SAFETY_STOCK
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByOnOrderQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where onOrderQuantity equals to
        defaultMaterialInventoryFiltering(
            "onOrderQuantity.equals=" + DEFAULT_ON_ORDER_QUANTITY,
            "onOrderQuantity.equals=" + UPDATED_ON_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByOnOrderQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where onOrderQuantity in
        defaultMaterialInventoryFiltering(
            "onOrderQuantity.in=" + DEFAULT_ON_ORDER_QUANTITY + "," + UPDATED_ON_ORDER_QUANTITY,
            "onOrderQuantity.in=" + UPDATED_ON_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByOnOrderQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where onOrderQuantity is not null
        defaultMaterialInventoryFiltering("onOrderQuantity.specified=true", "onOrderQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByOnOrderQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where onOrderQuantity is greater than or equal to
        defaultMaterialInventoryFiltering(
            "onOrderQuantity.greaterThanOrEqual=" + DEFAULT_ON_ORDER_QUANTITY,
            "onOrderQuantity.greaterThanOrEqual=" + UPDATED_ON_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByOnOrderQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where onOrderQuantity is less than or equal to
        defaultMaterialInventoryFiltering(
            "onOrderQuantity.lessThanOrEqual=" + DEFAULT_ON_ORDER_QUANTITY,
            "onOrderQuantity.lessThanOrEqual=" + SMALLER_ON_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByOnOrderQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where onOrderQuantity is less than
        defaultMaterialInventoryFiltering(
            "onOrderQuantity.lessThan=" + UPDATED_ON_ORDER_QUANTITY,
            "onOrderQuantity.lessThan=" + DEFAULT_ON_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByOnOrderQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where onOrderQuantity is greater than
        defaultMaterialInventoryFiltering(
            "onOrderQuantity.greaterThan=" + SMALLER_ON_ORDER_QUANTITY,
            "onOrderQuantity.greaterThan=" + DEFAULT_ON_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByToOrderQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where toOrderQuantity equals to
        defaultMaterialInventoryFiltering(
            "toOrderQuantity.equals=" + DEFAULT_TO_ORDER_QUANTITY,
            "toOrderQuantity.equals=" + UPDATED_TO_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByToOrderQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where toOrderQuantity in
        defaultMaterialInventoryFiltering(
            "toOrderQuantity.in=" + DEFAULT_TO_ORDER_QUANTITY + "," + UPDATED_TO_ORDER_QUANTITY,
            "toOrderQuantity.in=" + UPDATED_TO_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByToOrderQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where toOrderQuantity is not null
        defaultMaterialInventoryFiltering("toOrderQuantity.specified=true", "toOrderQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByToOrderQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where toOrderQuantity is greater than or equal to
        defaultMaterialInventoryFiltering(
            "toOrderQuantity.greaterThanOrEqual=" + DEFAULT_TO_ORDER_QUANTITY,
            "toOrderQuantity.greaterThanOrEqual=" + UPDATED_TO_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByToOrderQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where toOrderQuantity is less than or equal to
        defaultMaterialInventoryFiltering(
            "toOrderQuantity.lessThanOrEqual=" + DEFAULT_TO_ORDER_QUANTITY,
            "toOrderQuantity.lessThanOrEqual=" + SMALLER_TO_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByToOrderQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where toOrderQuantity is less than
        defaultMaterialInventoryFiltering(
            "toOrderQuantity.lessThan=" + UPDATED_TO_ORDER_QUANTITY,
            "toOrderQuantity.lessThan=" + DEFAULT_TO_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByToOrderQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        // Get all the materialInventoryList where toOrderQuantity is greater than
        defaultMaterialInventoryFiltering(
            "toOrderQuantity.greaterThan=" + SMALLER_TO_ORDER_QUANTITY,
            "toOrderQuantity.greaterThan=" + DEFAULT_TO_ORDER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByOwnerIsEqualToSomething() throws Exception {
        OrganizationMember owner;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            materialInventoryRepository.saveAndFlush(materialInventory);
            owner = OrganizationMemberResourceIT.createEntity();
        } else {
            owner = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(owner);
        em.flush();
        materialInventory.setOwner(owner);
        materialInventoryRepository.saveAndFlush(materialInventory);
        Long ownerId = owner.getId();
        // Get all the materialInventoryList where owner equals to ownerId
        defaultMaterialInventoryShouldBeFound("ownerId.equals=" + ownerId);

        // Get all the materialInventoryList where owner equals to (ownerId + 1)
        defaultMaterialInventoryShouldNotBeFound("ownerId.equals=" + (ownerId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByAbcIndicatorIsEqualToSomething() throws Exception {
        AbcIndicator abcIndicator;
        if (TestUtil.findAll(em, AbcIndicator.class).isEmpty()) {
            materialInventoryRepository.saveAndFlush(materialInventory);
            abcIndicator = AbcIndicatorResourceIT.createEntity();
        } else {
            abcIndicator = TestUtil.findAll(em, AbcIndicator.class).getFirst();
        }
        em.persist(abcIndicator);
        em.flush();
        materialInventory.setAbcIndicator(abcIndicator);
        materialInventoryRepository.saveAndFlush(materialInventory);
        Long abcIndicatorId = abcIndicator.getId();
        // Get all the materialInventoryList where abcIndicator equals to abcIndicatorId
        defaultMaterialInventoryShouldBeFound("abcIndicatorId.equals=" + abcIndicatorId);

        // Get all the materialInventoryList where abcIndicator equals to (abcIndicatorId + 1)
        defaultMaterialInventoryShouldNotBeFound("abcIndicatorId.equals=" + (abcIndicatorId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByUnitOfMeasureIsEqualToSomething() throws Exception {
        UnitOfMeasure unitOfMeasure;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            materialInventoryRepository.saveAndFlush(materialInventory);
            unitOfMeasure = UnitOfMeasureResourceIT.createEntity();
        } else {
            unitOfMeasure = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(unitOfMeasure);
        em.flush();
        materialInventory.setUnitOfMeasure(unitOfMeasure);
        materialInventoryRepository.saveAndFlush(materialInventory);
        Long unitOfMeasureId = unitOfMeasure.getId();
        // Get all the materialInventoryList where unitOfMeasure equals to unitOfMeasureId
        defaultMaterialInventoryShouldBeFound("unitOfMeasureId.equals=" + unitOfMeasureId);

        // Get all the materialInventoryList where unitOfMeasure equals to (unitOfMeasureId + 1)
        defaultMaterialInventoryShouldNotBeFound("unitOfMeasureId.equals=" + (unitOfMeasureId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaterialTypeIsEqualToSomething() throws Exception {
        MaterialType materialType;
        if (TestUtil.findAll(em, MaterialType.class).isEmpty()) {
            materialInventoryRepository.saveAndFlush(materialInventory);
            materialType = MaterialTypeResourceIT.createEntity();
        } else {
            materialType = TestUtil.findAll(em, MaterialType.class).getFirst();
        }
        em.persist(materialType);
        em.flush();
        materialInventory.setMaterialType(materialType);
        materialInventoryRepository.saveAndFlush(materialInventory);
        Long materialTypeId = materialType.getId();
        // Get all the materialInventoryList where materialType equals to materialTypeId
        defaultMaterialInventoryShouldBeFound("materialTypeId.equals=" + materialTypeId);

        // Get all the materialInventoryList where materialType equals to (materialTypeId + 1)
        defaultMaterialInventoryShouldNotBeFound("materialTypeId.equals=" + (materialTypeId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaterialDisciplineIsEqualToSomething() throws Exception {
        MaterialDiscipline materialDiscipline;
        if (TestUtil.findAll(em, MaterialDiscipline.class).isEmpty()) {
            materialInventoryRepository.saveAndFlush(materialInventory);
            materialDiscipline = MaterialDisciplineResourceIT.createEntity();
        } else {
            materialDiscipline = TestUtil.findAll(em, MaterialDiscipline.class).getFirst();
        }
        em.persist(materialDiscipline);
        em.flush();
        materialInventory.setMaterialDiscipline(materialDiscipline);
        materialInventoryRepository.saveAndFlush(materialInventory);
        Long materialDisciplineId = materialDiscipline.getId();
        // Get all the materialInventoryList where materialDiscipline equals to materialDisciplineId
        defaultMaterialInventoryShouldBeFound("materialDisciplineId.equals=" + materialDisciplineId);

        // Get all the materialInventoryList where materialDiscipline equals to (materialDisciplineId + 1)
        defaultMaterialInventoryShouldNotBeFound("materialDisciplineId.equals=" + (materialDisciplineId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByMaterialCategoryIsEqualToSomething() throws Exception {
        MaterialCategory materialCategory;
        if (TestUtil.findAll(em, MaterialCategory.class).isEmpty()) {
            materialInventoryRepository.saveAndFlush(materialInventory);
            materialCategory = MaterialCategoryResourceIT.createEntity();
        } else {
            materialCategory = TestUtil.findAll(em, MaterialCategory.class).getFirst();
        }
        em.persist(materialCategory);
        em.flush();
        materialInventory.setMaterialCategory(materialCategory);
        materialInventoryRepository.saveAndFlush(materialInventory);
        Long materialCategoryId = materialCategory.getId();
        // Get all the materialInventoryList where materialCategory equals to materialCategoryId
        defaultMaterialInventoryShouldBeFound("materialCategoryId.equals=" + materialCategoryId);

        // Get all the materialInventoryList where materialCategory equals to (materialCategoryId + 1)
        defaultMaterialInventoryShouldNotBeFound("materialCategoryId.equals=" + (materialCategoryId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByInstockTypeIsEqualToSomething() throws Exception {
        InstockType instockType;
        if (TestUtil.findAll(em, InstockType.class).isEmpty()) {
            materialInventoryRepository.saveAndFlush(materialInventory);
            instockType = InstockTypeResourceIT.createEntity();
        } else {
            instockType = TestUtil.findAll(em, InstockType.class).getFirst();
        }
        em.persist(instockType);
        em.flush();
        materialInventory.setInstockType(instockType);
        materialInventoryRepository.saveAndFlush(materialInventory);
        Long instockTypeId = instockType.getId();
        // Get all the materialInventoryList where instockType equals to instockTypeId
        defaultMaterialInventoryShouldBeFound("instockTypeId.equals=" + instockTypeId);

        // Get all the materialInventoryList where instockType equals to (instockTypeId + 1)
        defaultMaterialInventoryShouldNotBeFound("instockTypeId.equals=" + (instockTypeId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInventoriesByUnspscCodeIsEqualToSomething() throws Exception {
        UnspscCode unspscCode;
        if (TestUtil.findAll(em, UnspscCode.class).isEmpty()) {
            materialInventoryRepository.saveAndFlush(materialInventory);
            unspscCode = UnspscCodeResourceIT.createEntity();
        } else {
            unspscCode = TestUtil.findAll(em, UnspscCode.class).getFirst();
        }
        em.persist(unspscCode);
        em.flush();
        materialInventory.setUnspscCode(unspscCode);
        materialInventoryRepository.saveAndFlush(materialInventory);
        Long unspscCodeId = unspscCode.getId();
        // Get all the materialInventoryList where unspscCode equals to unspscCodeId
        defaultMaterialInventoryShouldBeFound("unspscCodeId.equals=" + unspscCodeId);

        // Get all the materialInventoryList where unspscCode equals to (unspscCodeId + 1)
        defaultMaterialInventoryShouldNotBeFound("unspscCodeId.equals=" + (unspscCodeId + 1));
    }

    private void defaultMaterialInventoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialInventoryShouldBeFound(shouldBeFound);
        defaultMaterialInventoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialInventoryShouldBeFound(String filter) throws Exception {
        restMaterialInventoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInventory.getId().intValue())))
            .andExpect(jsonPath("$.[*].totalInstocked").value(hasItem(sameNumber(DEFAULT_TOTAL_INSTOCKED))))
            .andExpect(jsonPath("$.[*].currentStock").value(hasItem(sameNumber(DEFAULT_CURRENT_STOCK))))
            .andExpect(jsonPath("$.[*].availableStock").value(hasItem(sameNumber(DEFAULT_AVAILABLE_STOCK))))
            .andExpect(jsonPath("$.[*].minStock").value(hasItem(sameNumber(DEFAULT_MIN_STOCK))))
            .andExpect(jsonPath("$.[*].maxStock").value(hasItem(sameNumber(DEFAULT_MAX_STOCK))))
            .andExpect(jsonPath("$.[*].reorderStock").value(hasItem(sameNumber(DEFAULT_REORDER_STOCK))))
            .andExpect(jsonPath("$.[*].shelfLifeDay").value(hasItem(DEFAULT_SHELF_LIFE_DAY.intValue())))
            .andExpect(jsonPath("$.[*].useLife").value(hasItem(DEFAULT_USE_LIFE)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].criticalPart").value(hasItem(DEFAULT_CRITICAL_PART)))
            .andExpect(jsonPath("$.[*].shortDescription").value(hasItem(DEFAULT_SHORT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].longDescription").value(hasItem(DEFAULT_LONG_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].hazardousMaterial").value(hasItem(DEFAULT_HAZARDOUS_MATERIAL)))
            .andExpect(jsonPath("$.[*].instockRequirement").value(hasItem(DEFAULT_INSTOCK_REQUIREMENT)))
            .andExpect(jsonPath("$.[*].totalOutstocked").value(hasItem(sameNumber(DEFAULT_TOTAL_OUTSTOCKED))))
            .andExpect(jsonPath("$.[*].avgUnitPrice").value(hasItem(sameNumber(DEFAULT_AVG_UNIT_PRICE))))
            .andExpect(jsonPath("$.[*].safetyStock").value(hasItem(sameNumber(DEFAULT_SAFETY_STOCK))))
            .andExpect(jsonPath("$.[*].onOrderQuantity").value(hasItem(sameNumber(DEFAULT_ON_ORDER_QUANTITY))))
            .andExpect(jsonPath("$.[*].toOrderQuantity").value(hasItem(sameNumber(DEFAULT_TO_ORDER_QUANTITY))));

        // Check, that the count call also returns 1
        restMaterialInventoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialInventoryShouldNotBeFound(String filter) throws Exception {
        restMaterialInventoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialInventoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialInventory() throws Exception {
        // Get the materialInventory
        restMaterialInventoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialInventory() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventory
        MaterialInventory updatedMaterialInventory = materialInventoryRepository.findById(materialInventory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialInventory are not directly saved in db
        em.detach(updatedMaterialInventory);
        updatedMaterialInventory
            .totalInstocked(UPDATED_TOTAL_INSTOCKED)
            .currentStock(UPDATED_CURRENT_STOCK)
            .availableStock(UPDATED_AVAILABLE_STOCK)
            .minStock(UPDATED_MIN_STOCK)
            .maxStock(UPDATED_MAX_STOCK)
            .reorderStock(UPDATED_REORDER_STOCK)
            .shelfLifeDay(UPDATED_SHELF_LIFE_DAY)
            .useLife(UPDATED_USE_LIFE)
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .criticalPart(UPDATED_CRITICAL_PART)
            .shortDescription(UPDATED_SHORT_DESCRIPTION)
            .longDescription(UPDATED_LONG_DESCRIPTION)
            .hazardousMaterial(UPDATED_HAZARDOUS_MATERIAL)
            .instockRequirement(UPDATED_INSTOCK_REQUIREMENT)
            .totalOutstocked(UPDATED_TOTAL_OUTSTOCKED)
            .avgUnitPrice(UPDATED_AVG_UNIT_PRICE)
            .safetyStock(UPDATED_SAFETY_STOCK)
            .onOrderQuantity(UPDATED_ON_ORDER_QUANTITY)
            .toOrderQuantity(UPDATED_TO_ORDER_QUANTITY);
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(updatedMaterialInventory);

        restMaterialInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInventoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialInventoryToMatchAllProperties(updatedMaterialInventory);
    }

    @Test
    @Transactional
    void putNonExistingMaterialInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventory.setId(longCount.incrementAndGet());

        // Create the MaterialInventory
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(materialInventory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInventoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventory.setId(longCount.incrementAndGet());

        // Create the MaterialInventory
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(materialInventory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInventoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventory.setId(longCount.incrementAndGet());

        // Create the MaterialInventory
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(materialInventory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInventoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialInventoryWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventory using partial update
        MaterialInventory partialUpdatedMaterialInventory = new MaterialInventory();
        partialUpdatedMaterialInventory.setId(materialInventory.getId());

        partialUpdatedMaterialInventory
            .currentStock(UPDATED_CURRENT_STOCK)
            .availableStock(UPDATED_AVAILABLE_STOCK)
            .useLife(UPDATED_USE_LIFE)
            .code(UPDATED_CODE)
            .criticalPart(UPDATED_CRITICAL_PART)
            .shortDescription(UPDATED_SHORT_DESCRIPTION)
            .instockRequirement(UPDATED_INSTOCK_REQUIREMENT)
            .avgUnitPrice(UPDATED_AVG_UNIT_PRICE)
            .safetyStock(UPDATED_SAFETY_STOCK);

        restMaterialInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInventory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInventory))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInventoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialInventory, materialInventory),
            getPersistedMaterialInventory(materialInventory)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialInventoryWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInventory using partial update
        MaterialInventory partialUpdatedMaterialInventory = new MaterialInventory();
        partialUpdatedMaterialInventory.setId(materialInventory.getId());

        partialUpdatedMaterialInventory
            .totalInstocked(UPDATED_TOTAL_INSTOCKED)
            .currentStock(UPDATED_CURRENT_STOCK)
            .availableStock(UPDATED_AVAILABLE_STOCK)
            .minStock(UPDATED_MIN_STOCK)
            .maxStock(UPDATED_MAX_STOCK)
            .reorderStock(UPDATED_REORDER_STOCK)
            .shelfLifeDay(UPDATED_SHELF_LIFE_DAY)
            .useLife(UPDATED_USE_LIFE)
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .criticalPart(UPDATED_CRITICAL_PART)
            .shortDescription(UPDATED_SHORT_DESCRIPTION)
            .longDescription(UPDATED_LONG_DESCRIPTION)
            .hazardousMaterial(UPDATED_HAZARDOUS_MATERIAL)
            .instockRequirement(UPDATED_INSTOCK_REQUIREMENT)
            .totalOutstocked(UPDATED_TOTAL_OUTSTOCKED)
            .avgUnitPrice(UPDATED_AVG_UNIT_PRICE)
            .safetyStock(UPDATED_SAFETY_STOCK)
            .onOrderQuantity(UPDATED_ON_ORDER_QUANTITY)
            .toOrderQuantity(UPDATED_TO_ORDER_QUANTITY);

        restMaterialInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInventory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInventory))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInventory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInventoryUpdatableFieldsEquals(
            partialUpdatedMaterialInventory,
            getPersistedMaterialInventory(partialUpdatedMaterialInventory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventory.setId(longCount.incrementAndGet());

        // Create the MaterialInventory
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(materialInventory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialInventoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInventoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventory.setId(longCount.incrementAndGet());

        // Create the MaterialInventory
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(materialInventory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInventoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialInventory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInventory.setId(longCount.incrementAndGet());

        // Create the MaterialInventory
        MaterialInventoryDTO materialInventoryDTO = materialInventoryMapper.toDto(materialInventory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInventoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialInventoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInventory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialInventory() throws Exception {
        // Initialize the database
        insertedMaterialInventory = materialInventoryRepository.saveAndFlush(materialInventory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialInventory
        restMaterialInventoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialInventory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialInventoryRepository.count();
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

    protected MaterialInventory getPersistedMaterialInventory(MaterialInventory materialInventory) {
        return materialInventoryRepository.findById(materialInventory.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialInventoryToMatchAllProperties(MaterialInventory expectedMaterialInventory) {
        assertMaterialInventoryAllPropertiesEquals(expectedMaterialInventory, getPersistedMaterialInventory(expectedMaterialInventory));
    }

    protected void assertPersistedMaterialInventoryToMatchUpdatableProperties(MaterialInventory expectedMaterialInventory) {
        assertMaterialInventoryAllUpdatablePropertiesEquals(
            expectedMaterialInventory,
            getPersistedMaterialInventory(expectedMaterialInventory)
        );
    }
}
