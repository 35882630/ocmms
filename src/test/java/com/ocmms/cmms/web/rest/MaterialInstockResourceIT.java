package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialInstockAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialInstock;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.domain.StockLocation;
import com.ocmms.cmms.repository.MaterialInstockRepository;
import com.ocmms.cmms.service.MaterialInstockService;
import com.ocmms.cmms.service.dto.MaterialInstockDTO;
import com.ocmms.cmms.service.mapper.MaterialInstockMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link MaterialInstockResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaterialInstockResourceIT {

    private static final LocalDate DEFAULT_EXPIRATION_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_EXPIRATION_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_EXPIRATION_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_INSTOCK_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INSTOCK_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_INSTOCK_DATE = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_QUANTITY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_UNIT_PRICE = new BigDecimal(1);
    private static final BigDecimal UPDATED_UNIT_PRICE = new BigDecimal(2);
    private static final BigDecimal SMALLER_UNIT_PRICE = new BigDecimal(1 - 1);

    private static final String ENTITY_API_URL = "/api/material-instocks";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialInstockRepository materialInstockRepository;

    @Mock
    private MaterialInstockRepository materialInstockRepositoryMock;

    @Autowired
    private MaterialInstockMapper materialInstockMapper;

    @Mock
    private MaterialInstockService materialInstockServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialInstockMockMvc;

    private MaterialInstock materialInstock;

    private MaterialInstock insertedMaterialInstock;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInstock createEntity() {
        return new MaterialInstock()
            .expirationDate(DEFAULT_EXPIRATION_DATE)
            .instockDate(DEFAULT_INSTOCK_DATE)
            .quantity(DEFAULT_QUANTITY)
            .unitPrice(DEFAULT_UNIT_PRICE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInstock createUpdatedEntity() {
        return new MaterialInstock()
            .expirationDate(UPDATED_EXPIRATION_DATE)
            .instockDate(UPDATED_INSTOCK_DATE)
            .quantity(UPDATED_QUANTITY)
            .unitPrice(UPDATED_UNIT_PRICE);
    }

    @BeforeEach
    void initTest() {
        materialInstock = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialInstock != null) {
            materialInstockRepository.delete(insertedMaterialInstock);
            insertedMaterialInstock = null;
        }
    }

    @Test
    @Transactional
    void createMaterialInstock() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialInstock
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(materialInstock);
        var returnedMaterialInstockDTO = om.readValue(
            restMaterialInstockMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialInstockDTO.class
        );

        // Validate the MaterialInstock in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialInstock = materialInstockMapper.toEntity(returnedMaterialInstockDTO);
        assertMaterialInstockUpdatableFieldsEquals(returnedMaterialInstock, getPersistedMaterialInstock(returnedMaterialInstock));

        insertedMaterialInstock = returnedMaterialInstock;
    }

    @Test
    @Transactional
    void createMaterialInstockWithExistingId() throws Exception {
        // Create the MaterialInstock with an existing ID
        materialInstock.setId(1L);
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(materialInstock);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialInstockMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstock in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMaterialInstocks() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList
        restMaterialInstockMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInstock.getId().intValue())))
            .andExpect(jsonPath("$.[*].expirationDate").value(hasItem(DEFAULT_EXPIRATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].instockDate").value(hasItem(DEFAULT_INSTOCK_DATE.toString())))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].unitPrice").value(hasItem(sameNumber(DEFAULT_UNIT_PRICE))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialInstocksWithEagerRelationshipsIsEnabled() throws Exception {
        when(materialInstockServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialInstockMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(materialInstockServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialInstocksWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(materialInstockServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialInstockMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(materialInstockRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaterialInstock() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get the materialInstock
        restMaterialInstockMockMvc
            .perform(get(ENTITY_API_URL_ID, materialInstock.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialInstock.getId().intValue()))
            .andExpect(jsonPath("$.expirationDate").value(DEFAULT_EXPIRATION_DATE.toString()))
            .andExpect(jsonPath("$.instockDate").value(DEFAULT_INSTOCK_DATE.toString()))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.unitPrice").value(sameNumber(DEFAULT_UNIT_PRICE)));
    }

    @Test
    @Transactional
    void getMaterialInstocksByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        Long id = materialInstock.getId();

        defaultMaterialInstockFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialInstockFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialInstockFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByExpirationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where expirationDate equals to
        defaultMaterialInstockFiltering(
            "expirationDate.equals=" + DEFAULT_EXPIRATION_DATE,
            "expirationDate.equals=" + UPDATED_EXPIRATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByExpirationDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where expirationDate in
        defaultMaterialInstockFiltering(
            "expirationDate.in=" + DEFAULT_EXPIRATION_DATE + "," + UPDATED_EXPIRATION_DATE,
            "expirationDate.in=" + UPDATED_EXPIRATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByExpirationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where expirationDate is not null
        defaultMaterialInstockFiltering("expirationDate.specified=true", "expirationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByExpirationDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where expirationDate is greater than or equal to
        defaultMaterialInstockFiltering(
            "expirationDate.greaterThanOrEqual=" + DEFAULT_EXPIRATION_DATE,
            "expirationDate.greaterThanOrEqual=" + UPDATED_EXPIRATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByExpirationDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where expirationDate is less than or equal to
        defaultMaterialInstockFiltering(
            "expirationDate.lessThanOrEqual=" + DEFAULT_EXPIRATION_DATE,
            "expirationDate.lessThanOrEqual=" + SMALLER_EXPIRATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByExpirationDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where expirationDate is less than
        defaultMaterialInstockFiltering(
            "expirationDate.lessThan=" + UPDATED_EXPIRATION_DATE,
            "expirationDate.lessThan=" + DEFAULT_EXPIRATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByExpirationDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where expirationDate is greater than
        defaultMaterialInstockFiltering(
            "expirationDate.greaterThan=" + SMALLER_EXPIRATION_DATE,
            "expirationDate.greaterThan=" + DEFAULT_EXPIRATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByInstockDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where instockDate equals to
        defaultMaterialInstockFiltering("instockDate.equals=" + DEFAULT_INSTOCK_DATE, "instockDate.equals=" + UPDATED_INSTOCK_DATE);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByInstockDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where instockDate in
        defaultMaterialInstockFiltering(
            "instockDate.in=" + DEFAULT_INSTOCK_DATE + "," + UPDATED_INSTOCK_DATE,
            "instockDate.in=" + UPDATED_INSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByInstockDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where instockDate is not null
        defaultMaterialInstockFiltering("instockDate.specified=true", "instockDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByInstockDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where instockDate is greater than or equal to
        defaultMaterialInstockFiltering(
            "instockDate.greaterThanOrEqual=" + DEFAULT_INSTOCK_DATE,
            "instockDate.greaterThanOrEqual=" + UPDATED_INSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByInstockDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where instockDate is less than or equal to
        defaultMaterialInstockFiltering(
            "instockDate.lessThanOrEqual=" + DEFAULT_INSTOCK_DATE,
            "instockDate.lessThanOrEqual=" + SMALLER_INSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByInstockDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where instockDate is less than
        defaultMaterialInstockFiltering("instockDate.lessThan=" + UPDATED_INSTOCK_DATE, "instockDate.lessThan=" + DEFAULT_INSTOCK_DATE);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByInstockDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where instockDate is greater than
        defaultMaterialInstockFiltering(
            "instockDate.greaterThan=" + SMALLER_INSTOCK_DATE,
            "instockDate.greaterThan=" + DEFAULT_INSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where quantity equals to
        defaultMaterialInstockFiltering("quantity.equals=" + DEFAULT_QUANTITY, "quantity.equals=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where quantity in
        defaultMaterialInstockFiltering("quantity.in=" + DEFAULT_QUANTITY + "," + UPDATED_QUANTITY, "quantity.in=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where quantity is not null
        defaultMaterialInstockFiltering("quantity.specified=true", "quantity.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where quantity is greater than or equal to
        defaultMaterialInstockFiltering(
            "quantity.greaterThanOrEqual=" + DEFAULT_QUANTITY,
            "quantity.greaterThanOrEqual=" + UPDATED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where quantity is less than or equal to
        defaultMaterialInstockFiltering("quantity.lessThanOrEqual=" + DEFAULT_QUANTITY, "quantity.lessThanOrEqual=" + SMALLER_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where quantity is less than
        defaultMaterialInstockFiltering("quantity.lessThan=" + UPDATED_QUANTITY, "quantity.lessThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where quantity is greater than
        defaultMaterialInstockFiltering("quantity.greaterThan=" + SMALLER_QUANTITY, "quantity.greaterThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByUnitPriceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where unitPrice equals to
        defaultMaterialInstockFiltering("unitPrice.equals=" + DEFAULT_UNIT_PRICE, "unitPrice.equals=" + UPDATED_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByUnitPriceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where unitPrice in
        defaultMaterialInstockFiltering(
            "unitPrice.in=" + DEFAULT_UNIT_PRICE + "," + UPDATED_UNIT_PRICE,
            "unitPrice.in=" + UPDATED_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByUnitPriceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where unitPrice is not null
        defaultMaterialInstockFiltering("unitPrice.specified=true", "unitPrice.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByUnitPriceIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where unitPrice is greater than or equal to
        defaultMaterialInstockFiltering(
            "unitPrice.greaterThanOrEqual=" + DEFAULT_UNIT_PRICE,
            "unitPrice.greaterThanOrEqual=" + UPDATED_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByUnitPriceIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where unitPrice is less than or equal to
        defaultMaterialInstockFiltering(
            "unitPrice.lessThanOrEqual=" + DEFAULT_UNIT_PRICE,
            "unitPrice.lessThanOrEqual=" + SMALLER_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByUnitPriceIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where unitPrice is less than
        defaultMaterialInstockFiltering("unitPrice.lessThan=" + UPDATED_UNIT_PRICE, "unitPrice.lessThan=" + DEFAULT_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByUnitPriceIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        // Get all the materialInstockList where unitPrice is greater than
        defaultMaterialInstockFiltering("unitPrice.greaterThan=" + SMALLER_UNIT_PRICE, "unitPrice.greaterThan=" + DEFAULT_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByReceiverIsEqualToSomething() throws Exception {
        OrganizationMember receiver;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            materialInstockRepository.saveAndFlush(materialInstock);
            receiver = OrganizationMemberResourceIT.createEntity();
        } else {
            receiver = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(receiver);
        em.flush();
        materialInstock.setReceiver(receiver);
        materialInstockRepository.saveAndFlush(materialInstock);
        Long receiverId = receiver.getId();
        // Get all the materialInstockList where receiver equals to receiverId
        defaultMaterialInstockShouldBeFound("receiverId.equals=" + receiverId);

        // Get all the materialInstockList where receiver equals to (receiverId + 1)
        defaultMaterialInstockShouldNotBeFound("receiverId.equals=" + (receiverId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByProcurementInformationIsEqualToSomething() throws Exception {
        ProcurementInformation procurementInformation;
        if (TestUtil.findAll(em, ProcurementInformation.class).isEmpty()) {
            materialInstockRepository.saveAndFlush(materialInstock);
            procurementInformation = ProcurementInformationResourceIT.createEntity();
        } else {
            procurementInformation = TestUtil.findAll(em, ProcurementInformation.class).getFirst();
        }
        em.persist(procurementInformation);
        em.flush();
        materialInstock.setProcurementInformation(procurementInformation);
        materialInstockRepository.saveAndFlush(materialInstock);
        Long procurementInformationId = procurementInformation.getId();
        // Get all the materialInstockList where procurementInformation equals to procurementInformationId
        defaultMaterialInstockShouldBeFound("procurementInformationId.equals=" + procurementInformationId);

        // Get all the materialInstockList where procurementInformation equals to (procurementInformationId + 1)
        defaultMaterialInstockShouldNotBeFound("procurementInformationId.equals=" + (procurementInformationId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByMaterialInventoryIsEqualToSomething() throws Exception {
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            materialInstockRepository.saveAndFlush(materialInstock);
            materialInventory = MaterialInventoryResourceIT.createEntity();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        em.persist(materialInventory);
        em.flush();
        materialInstock.setMaterialInventory(materialInventory);
        materialInstockRepository.saveAndFlush(materialInstock);
        Long materialInventoryId = materialInventory.getId();
        // Get all the materialInstockList where materialInventory equals to materialInventoryId
        defaultMaterialInstockShouldBeFound("materialInventoryId.equals=" + materialInventoryId);

        // Get all the materialInstockList where materialInventory equals to (materialInventoryId + 1)
        defaultMaterialInstockShouldNotBeFound("materialInventoryId.equals=" + (materialInventoryId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialInstocksByStockLocationIsEqualToSomething() throws Exception {
        StockLocation stockLocation;
        if (TestUtil.findAll(em, StockLocation.class).isEmpty()) {
            materialInstockRepository.saveAndFlush(materialInstock);
            stockLocation = StockLocationResourceIT.createEntity(em);
        } else {
            stockLocation = TestUtil.findAll(em, StockLocation.class).getFirst();
        }
        em.persist(stockLocation);
        em.flush();
        materialInstock.setStockLocation(stockLocation);
        materialInstockRepository.saveAndFlush(materialInstock);
        Long stockLocationId = stockLocation.getId();
        // Get all the materialInstockList where stockLocation equals to stockLocationId
        defaultMaterialInstockShouldBeFound("stockLocationId.equals=" + stockLocationId);

        // Get all the materialInstockList where stockLocation equals to (stockLocationId + 1)
        defaultMaterialInstockShouldNotBeFound("stockLocationId.equals=" + (stockLocationId + 1));
    }

    private void defaultMaterialInstockFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialInstockShouldBeFound(shouldBeFound);
        defaultMaterialInstockShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialInstockShouldBeFound(String filter) throws Exception {
        restMaterialInstockMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInstock.getId().intValue())))
            .andExpect(jsonPath("$.[*].expirationDate").value(hasItem(DEFAULT_EXPIRATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].instockDate").value(hasItem(DEFAULT_INSTOCK_DATE.toString())))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].unitPrice").value(hasItem(sameNumber(DEFAULT_UNIT_PRICE))));

        // Check, that the count call also returns 1
        restMaterialInstockMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialInstockShouldNotBeFound(String filter) throws Exception {
        restMaterialInstockMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialInstockMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialInstock() throws Exception {
        // Get the materialInstock
        restMaterialInstockMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialInstock() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstock
        MaterialInstock updatedMaterialInstock = materialInstockRepository.findById(materialInstock.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialInstock are not directly saved in db
        em.detach(updatedMaterialInstock);
        updatedMaterialInstock
            .expirationDate(UPDATED_EXPIRATION_DATE)
            .instockDate(UPDATED_INSTOCK_DATE)
            .quantity(UPDATED_QUANTITY)
            .unitPrice(UPDATED_UNIT_PRICE);
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(updatedMaterialInstock);

        restMaterialInstockMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInstockDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialInstockToMatchAllProperties(updatedMaterialInstock);
    }

    @Test
    @Transactional
    void putNonExistingMaterialInstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstock.setId(longCount.incrementAndGet());

        // Create the MaterialInstock
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(materialInstock);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInstockMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInstockDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialInstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstock.setId(longCount.incrementAndGet());

        // Create the MaterialInstock
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(materialInstock);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialInstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstock.setId(longCount.incrementAndGet());

        // Create the MaterialInstock
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(materialInstock);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialInstockWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstock using partial update
        MaterialInstock partialUpdatedMaterialInstock = new MaterialInstock();
        partialUpdatedMaterialInstock.setId(materialInstock.getId());

        partialUpdatedMaterialInstock
            .expirationDate(UPDATED_EXPIRATION_DATE)
            .instockDate(UPDATED_INSTOCK_DATE)
            .unitPrice(UPDATED_UNIT_PRICE);

        restMaterialInstockMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInstock.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInstock))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstock in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInstockUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialInstock, materialInstock),
            getPersistedMaterialInstock(materialInstock)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialInstockWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstock using partial update
        MaterialInstock partialUpdatedMaterialInstock = new MaterialInstock();
        partialUpdatedMaterialInstock.setId(materialInstock.getId());

        partialUpdatedMaterialInstock
            .expirationDate(UPDATED_EXPIRATION_DATE)
            .instockDate(UPDATED_INSTOCK_DATE)
            .quantity(UPDATED_QUANTITY)
            .unitPrice(UPDATED_UNIT_PRICE);

        restMaterialInstockMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInstock.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInstock))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstock in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInstockUpdatableFieldsEquals(
            partialUpdatedMaterialInstock,
            getPersistedMaterialInstock(partialUpdatedMaterialInstock)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialInstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstock.setId(longCount.incrementAndGet());

        // Create the MaterialInstock
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(materialInstock);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInstockMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialInstockDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialInstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstock.setId(longCount.incrementAndGet());

        // Create the MaterialInstock
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(materialInstock);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialInstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstock.setId(longCount.incrementAndGet());

        // Create the MaterialInstock
        MaterialInstockDTO materialInstockDTO = materialInstockMapper.toDto(materialInstock);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialInstockDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialInstock() throws Exception {
        // Initialize the database
        insertedMaterialInstock = materialInstockRepository.saveAndFlush(materialInstock);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialInstock
        restMaterialInstockMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialInstock.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialInstockRepository.count();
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

    protected MaterialInstock getPersistedMaterialInstock(MaterialInstock materialInstock) {
        return materialInstockRepository.findById(materialInstock.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialInstockToMatchAllProperties(MaterialInstock expectedMaterialInstock) {
        assertMaterialInstockAllPropertiesEquals(expectedMaterialInstock, getPersistedMaterialInstock(expectedMaterialInstock));
    }

    protected void assertPersistedMaterialInstockToMatchUpdatableProperties(MaterialInstock expectedMaterialInstock) {
        assertMaterialInstockAllUpdatablePropertiesEquals(expectedMaterialInstock, getPersistedMaterialInstock(expectedMaterialInstock));
    }
}
