package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialOutstockAsserts.*;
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
import com.ocmms.cmms.domain.MaterialOutstock;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.repository.MaterialOutstockRepository;
import com.ocmms.cmms.service.MaterialOutstockService;
import com.ocmms.cmms.service.dto.MaterialOutstockDTO;
import com.ocmms.cmms.service.mapper.MaterialOutstockMapper;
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
 * Integration tests for the {@link MaterialOutstockResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaterialOutstockResourceIT {

    private static final LocalDate DEFAULT_OUTSTOCK_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_OUTSTOCK_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_OUTSTOCK_DATE = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_QUANTITY = new BigDecimal(1 - 1);

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/material-outstocks";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialOutstockRepository materialOutstockRepository;

    @Mock
    private MaterialOutstockRepository materialOutstockRepositoryMock;

    @Autowired
    private MaterialOutstockMapper materialOutstockMapper;

    @Mock
    private MaterialOutstockService materialOutstockServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialOutstockMockMvc;

    private MaterialOutstock materialOutstock;

    private MaterialOutstock insertedMaterialOutstock;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialOutstock createEntity() {
        return new MaterialOutstock().outstockDate(DEFAULT_OUTSTOCK_DATE).quantity(DEFAULT_QUANTITY).memo(DEFAULT_MEMO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialOutstock createUpdatedEntity() {
        return new MaterialOutstock().outstockDate(UPDATED_OUTSTOCK_DATE).quantity(UPDATED_QUANTITY).memo(UPDATED_MEMO);
    }

    @BeforeEach
    void initTest() {
        materialOutstock = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialOutstock != null) {
            materialOutstockRepository.delete(insertedMaterialOutstock);
            insertedMaterialOutstock = null;
        }
    }

    @Test
    @Transactional
    void createMaterialOutstock() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialOutstock
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(materialOutstock);
        var returnedMaterialOutstockDTO = om.readValue(
            restMaterialOutstockMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialOutstockDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialOutstockDTO.class
        );

        // Validate the MaterialOutstock in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialOutstock = materialOutstockMapper.toEntity(returnedMaterialOutstockDTO);
        assertMaterialOutstockUpdatableFieldsEquals(returnedMaterialOutstock, getPersistedMaterialOutstock(returnedMaterialOutstock));

        insertedMaterialOutstock = returnedMaterialOutstock;
    }

    @Test
    @Transactional
    void createMaterialOutstockWithExistingId() throws Exception {
        // Create the MaterialOutstock with an existing ID
        materialOutstock.setId(1L);
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(materialOutstock);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialOutstockMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialOutstockDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstock in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocks() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList
        restMaterialOutstockMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialOutstock.getId().intValue())))
            .andExpect(jsonPath("$.[*].outstockDate").value(hasItem(DEFAULT_OUTSTOCK_DATE.toString())))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialOutstocksWithEagerRelationshipsIsEnabled() throws Exception {
        when(materialOutstockServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialOutstockMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(materialOutstockServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialOutstocksWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(materialOutstockServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMaterialOutstockMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(materialOutstockRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaterialOutstock() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get the materialOutstock
        restMaterialOutstockMockMvc
            .perform(get(ENTITY_API_URL_ID, materialOutstock.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialOutstock.getId().intValue()))
            .andExpect(jsonPath("$.outstockDate").value(DEFAULT_OUTSTOCK_DATE.toString()))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO));
    }

    @Test
    @Transactional
    void getMaterialOutstocksByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        Long id = materialOutstock.getId();

        defaultMaterialOutstockFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialOutstockFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialOutstockFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByOutstockDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where outstockDate equals to
        defaultMaterialOutstockFiltering("outstockDate.equals=" + DEFAULT_OUTSTOCK_DATE, "outstockDate.equals=" + UPDATED_OUTSTOCK_DATE);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByOutstockDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where outstockDate in
        defaultMaterialOutstockFiltering(
            "outstockDate.in=" + DEFAULT_OUTSTOCK_DATE + "," + UPDATED_OUTSTOCK_DATE,
            "outstockDate.in=" + UPDATED_OUTSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByOutstockDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where outstockDate is not null
        defaultMaterialOutstockFiltering("outstockDate.specified=true", "outstockDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByOutstockDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where outstockDate is greater than or equal to
        defaultMaterialOutstockFiltering(
            "outstockDate.greaterThanOrEqual=" + DEFAULT_OUTSTOCK_DATE,
            "outstockDate.greaterThanOrEqual=" + UPDATED_OUTSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByOutstockDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where outstockDate is less than or equal to
        defaultMaterialOutstockFiltering(
            "outstockDate.lessThanOrEqual=" + DEFAULT_OUTSTOCK_DATE,
            "outstockDate.lessThanOrEqual=" + SMALLER_OUTSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByOutstockDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where outstockDate is less than
        defaultMaterialOutstockFiltering(
            "outstockDate.lessThan=" + UPDATED_OUTSTOCK_DATE,
            "outstockDate.lessThan=" + DEFAULT_OUTSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByOutstockDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where outstockDate is greater than
        defaultMaterialOutstockFiltering(
            "outstockDate.greaterThan=" + SMALLER_OUTSTOCK_DATE,
            "outstockDate.greaterThan=" + DEFAULT_OUTSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where quantity equals to
        defaultMaterialOutstockFiltering("quantity.equals=" + DEFAULT_QUANTITY, "quantity.equals=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where quantity in
        defaultMaterialOutstockFiltering("quantity.in=" + DEFAULT_QUANTITY + "," + UPDATED_QUANTITY, "quantity.in=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where quantity is not null
        defaultMaterialOutstockFiltering("quantity.specified=true", "quantity.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where quantity is greater than or equal to
        defaultMaterialOutstockFiltering(
            "quantity.greaterThanOrEqual=" + DEFAULT_QUANTITY,
            "quantity.greaterThanOrEqual=" + UPDATED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where quantity is less than or equal to
        defaultMaterialOutstockFiltering("quantity.lessThanOrEqual=" + DEFAULT_QUANTITY, "quantity.lessThanOrEqual=" + SMALLER_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where quantity is less than
        defaultMaterialOutstockFiltering("quantity.lessThan=" + UPDATED_QUANTITY, "quantity.lessThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where quantity is greater than
        defaultMaterialOutstockFiltering("quantity.greaterThan=" + SMALLER_QUANTITY, "quantity.greaterThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where memo equals to
        defaultMaterialOutstockFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where memo in
        defaultMaterialOutstockFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where memo is not null
        defaultMaterialOutstockFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where memo contains
        defaultMaterialOutstockFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        // Get all the materialOutstockList where memo does not contain
        defaultMaterialOutstockFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByReceiverIsEqualToSomething() throws Exception {
        OrganizationMember receiver;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            materialOutstockRepository.saveAndFlush(materialOutstock);
            receiver = OrganizationMemberResourceIT.createEntity();
        } else {
            receiver = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(receiver);
        em.flush();
        materialOutstock.setReceiver(receiver);
        materialOutstockRepository.saveAndFlush(materialOutstock);
        Long receiverId = receiver.getId();
        // Get all the materialOutstockList where receiver equals to receiverId
        defaultMaterialOutstockShouldBeFound("receiverId.equals=" + receiverId);

        // Get all the materialOutstockList where receiver equals to (receiverId + 1)
        defaultMaterialOutstockShouldNotBeFound("receiverId.equals=" + (receiverId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByKeeperIsEqualToSomething() throws Exception {
        OrganizationMember keeper;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            materialOutstockRepository.saveAndFlush(materialOutstock);
            keeper = OrganizationMemberResourceIT.createEntity();
        } else {
            keeper = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(keeper);
        em.flush();
        materialOutstock.setKeeper(keeper);
        materialOutstockRepository.saveAndFlush(materialOutstock);
        Long keeperId = keeper.getId();
        // Get all the materialOutstockList where keeper equals to keeperId
        defaultMaterialOutstockShouldBeFound("keeperId.equals=" + keeperId);

        // Get all the materialOutstockList where keeper equals to (keeperId + 1)
        defaultMaterialOutstockShouldNotBeFound("keeperId.equals=" + (keeperId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByWorkTaskIsEqualToSomething() throws Exception {
        WorkTask workTask;
        if (TestUtil.findAll(em, WorkTask.class).isEmpty()) {
            materialOutstockRepository.saveAndFlush(materialOutstock);
            workTask = WorkTaskResourceIT.createEntity();
        } else {
            workTask = TestUtil.findAll(em, WorkTask.class).getFirst();
        }
        em.persist(workTask);
        em.flush();
        materialOutstock.setWorkTask(workTask);
        materialOutstockRepository.saveAndFlush(materialOutstock);
        Long workTaskId = workTask.getId();
        // Get all the materialOutstockList where workTask equals to workTaskId
        defaultMaterialOutstockShouldBeFound("workTaskId.equals=" + workTaskId);

        // Get all the materialOutstockList where workTask equals to (workTaskId + 1)
        defaultMaterialOutstockShouldNotBeFound("workTaskId.equals=" + (workTaskId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByMaterialInstockIsEqualToSomething() throws Exception {
        MaterialInstock materialInstock;
        if (TestUtil.findAll(em, MaterialInstock.class).isEmpty()) {
            materialOutstockRepository.saveAndFlush(materialOutstock);
            materialInstock = MaterialInstockResourceIT.createEntity();
        } else {
            materialInstock = TestUtil.findAll(em, MaterialInstock.class).getFirst();
        }
        em.persist(materialInstock);
        em.flush();
        materialOutstock.setMaterialInstock(materialInstock);
        materialOutstockRepository.saveAndFlush(materialOutstock);
        Long materialInstockId = materialInstock.getId();
        // Get all the materialOutstockList where materialInstock equals to materialInstockId
        defaultMaterialOutstockShouldBeFound("materialInstockId.equals=" + materialInstockId);

        // Get all the materialOutstockList where materialInstock equals to (materialInstockId + 1)
        defaultMaterialOutstockShouldNotBeFound("materialInstockId.equals=" + (materialInstockId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByMaterialInventoryIsEqualToSomething() throws Exception {
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            materialOutstockRepository.saveAndFlush(materialOutstock);
            materialInventory = MaterialInventoryResourceIT.createEntity();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        em.persist(materialInventory);
        em.flush();
        materialOutstock.setMaterialInventory(materialInventory);
        materialOutstockRepository.saveAndFlush(materialOutstock);
        Long materialInventoryId = materialInventory.getId();
        // Get all the materialOutstockList where materialInventory equals to materialInventoryId
        defaultMaterialOutstockShouldBeFound("materialInventoryId.equals=" + materialInventoryId);

        // Get all the materialOutstockList where materialInventory equals to (materialInventoryId + 1)
        defaultMaterialOutstockShouldNotBeFound("materialInventoryId.equals=" + (materialInventoryId + 1));
    }

    @Test
    @Transactional
    void getAllMaterialOutstocksByProcurementInformationIsEqualToSomething() throws Exception {
        ProcurementInformation procurementInformation;
        if (TestUtil.findAll(em, ProcurementInformation.class).isEmpty()) {
            materialOutstockRepository.saveAndFlush(materialOutstock);
            procurementInformation = ProcurementInformationResourceIT.createEntity();
        } else {
            procurementInformation = TestUtil.findAll(em, ProcurementInformation.class).getFirst();
        }
        em.persist(procurementInformation);
        em.flush();
        materialOutstock.setProcurementInformation(procurementInformation);
        materialOutstockRepository.saveAndFlush(materialOutstock);
        Long procurementInformationId = procurementInformation.getId();
        // Get all the materialOutstockList where procurementInformation equals to procurementInformationId
        defaultMaterialOutstockShouldBeFound("procurementInformationId.equals=" + procurementInformationId);

        // Get all the materialOutstockList where procurementInformation equals to (procurementInformationId + 1)
        defaultMaterialOutstockShouldNotBeFound("procurementInformationId.equals=" + (procurementInformationId + 1));
    }

    private void defaultMaterialOutstockFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialOutstockShouldBeFound(shouldBeFound);
        defaultMaterialOutstockShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialOutstockShouldBeFound(String filter) throws Exception {
        restMaterialOutstockMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialOutstock.getId().intValue())))
            .andExpect(jsonPath("$.[*].outstockDate").value(hasItem(DEFAULT_OUTSTOCK_DATE.toString())))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));

        // Check, that the count call also returns 1
        restMaterialOutstockMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialOutstockShouldNotBeFound(String filter) throws Exception {
        restMaterialOutstockMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialOutstockMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialOutstock() throws Exception {
        // Get the materialOutstock
        restMaterialOutstockMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialOutstock() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialOutstock
        MaterialOutstock updatedMaterialOutstock = materialOutstockRepository.findById(materialOutstock.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialOutstock are not directly saved in db
        em.detach(updatedMaterialOutstock);
        updatedMaterialOutstock.outstockDate(UPDATED_OUTSTOCK_DATE).quantity(UPDATED_QUANTITY).memo(UPDATED_MEMO);
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(updatedMaterialOutstock);

        restMaterialOutstockMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialOutstockDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialOutstockDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialOutstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialOutstockToMatchAllProperties(updatedMaterialOutstock);
    }

    @Test
    @Transactional
    void putNonExistingMaterialOutstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstock.setId(longCount.incrementAndGet());

        // Create the MaterialOutstock
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(materialOutstock);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialOutstockMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialOutstockDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialOutstockDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialOutstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstock.setId(longCount.incrementAndGet());

        // Create the MaterialOutstock
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(materialOutstock);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialOutstockMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialOutstockDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialOutstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstock.setId(longCount.incrementAndGet());

        // Create the MaterialOutstock
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(materialOutstock);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialOutstockMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialOutstockDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialOutstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialOutstockWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialOutstock using partial update
        MaterialOutstock partialUpdatedMaterialOutstock = new MaterialOutstock();
        partialUpdatedMaterialOutstock.setId(materialOutstock.getId());

        partialUpdatedMaterialOutstock.outstockDate(UPDATED_OUTSTOCK_DATE);

        restMaterialOutstockMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialOutstock.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialOutstock))
            )
            .andExpect(status().isOk());

        // Validate the MaterialOutstock in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialOutstockUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialOutstock, materialOutstock),
            getPersistedMaterialOutstock(materialOutstock)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialOutstockWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialOutstock using partial update
        MaterialOutstock partialUpdatedMaterialOutstock = new MaterialOutstock();
        partialUpdatedMaterialOutstock.setId(materialOutstock.getId());

        partialUpdatedMaterialOutstock.outstockDate(UPDATED_OUTSTOCK_DATE).quantity(UPDATED_QUANTITY).memo(UPDATED_MEMO);

        restMaterialOutstockMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialOutstock.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialOutstock))
            )
            .andExpect(status().isOk());

        // Validate the MaterialOutstock in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialOutstockUpdatableFieldsEquals(
            partialUpdatedMaterialOutstock,
            getPersistedMaterialOutstock(partialUpdatedMaterialOutstock)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialOutstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstock.setId(longCount.incrementAndGet());

        // Create the MaterialOutstock
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(materialOutstock);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialOutstockMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialOutstockDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialOutstockDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialOutstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstock.setId(longCount.incrementAndGet());

        // Create the MaterialOutstock
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(materialOutstock);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialOutstockMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialOutstockDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialOutstock() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstock.setId(longCount.incrementAndGet());

        // Create the MaterialOutstock
        MaterialOutstockDTO materialOutstockDTO = materialOutstockMapper.toDto(materialOutstock);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialOutstockMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialOutstockDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialOutstock in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialOutstock() throws Exception {
        // Initialize the database
        insertedMaterialOutstock = materialOutstockRepository.saveAndFlush(materialOutstock);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialOutstock
        restMaterialOutstockMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialOutstock.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialOutstockRepository.count();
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

    protected MaterialOutstock getPersistedMaterialOutstock(MaterialOutstock materialOutstock) {
        return materialOutstockRepository.findById(materialOutstock.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialOutstockToMatchAllProperties(MaterialOutstock expectedMaterialOutstock) {
        assertMaterialOutstockAllPropertiesEquals(expectedMaterialOutstock, getPersistedMaterialOutstock(expectedMaterialOutstock));
    }

    protected void assertPersistedMaterialOutstockToMatchUpdatableProperties(MaterialOutstock expectedMaterialOutstock) {
        assertMaterialOutstockAllUpdatablePropertiesEquals(
            expectedMaterialOutstock,
            getPersistedMaterialOutstock(expectedMaterialOutstock)
        );
    }
}
