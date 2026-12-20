package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProcurementInformationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Currency;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.domain.PurchaseRequestCategory;
import com.ocmms.cmms.domain.PurchaseRequestPriority;
import com.ocmms.cmms.repository.ProcurementInformationRepository;
import com.ocmms.cmms.service.ProcurementInformationService;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import com.ocmms.cmms.service.mapper.ProcurementInformationMapper;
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
 * Integration tests for the {@link ProcurementInformationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProcurementInformationResourceIT {

    private static final LocalDate DEFAULT_REQUISITION_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_REQUISITION_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_REQUISITION_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_REQUISITION = "AAAAAAAAAA";
    private static final String UPDATED_REQUISITION = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_PURCHASE_ORDER_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PURCHASE_ORDER_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_PURCHASE_ORDER_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_PURCHASE_ORDER = "AAAAAAAAAA";
    private static final String UPDATED_PURCHASE_ORDER = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_QUANTITY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_INSTOCKED = new BigDecimal(1);
    private static final BigDecimal UPDATED_INSTOCKED = new BigDecimal(2);
    private static final BigDecimal SMALLER_INSTOCKED = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_UNIT_PRICE = new BigDecimal(1);
    private static final BigDecimal UPDATED_UNIT_PRICE = new BigDecimal(2);
    private static final BigDecimal SMALLER_UNIT_PRICE = new BigDecimal(1 - 1);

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

    private static final String ENTITY_API_URL = "/api/procurement-informations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProcurementInformationRepository procurementInformationRepository;

    @Mock
    private ProcurementInformationRepository procurementInformationRepositoryMock;

    @Autowired
    private ProcurementInformationMapper procurementInformationMapper;

    @Mock
    private ProcurementInformationService procurementInformationServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProcurementInformationMockMvc;

    private ProcurementInformation procurementInformation;

    private ProcurementInformation insertedProcurementInformation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProcurementInformation createEntity() {
        return new ProcurementInformation()
            .requisitionDate(DEFAULT_REQUISITION_DATE)
            .requisition(DEFAULT_REQUISITION)
            .purchaseOrderDate(DEFAULT_PURCHASE_ORDER_DATE)
            .purchaseOrder(DEFAULT_PURCHASE_ORDER)
            .quantity(DEFAULT_QUANTITY)
            .instocked(DEFAULT_INSTOCKED)
            .unitPrice(DEFAULT_UNIT_PRICE)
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
    public static ProcurementInformation createUpdatedEntity() {
        return new ProcurementInformation()
            .requisitionDate(UPDATED_REQUISITION_DATE)
            .requisition(UPDATED_REQUISITION)
            .purchaseOrderDate(UPDATED_PURCHASE_ORDER_DATE)
            .purchaseOrder(UPDATED_PURCHASE_ORDER)
            .quantity(UPDATED_QUANTITY)
            .instocked(UPDATED_INSTOCKED)
            .unitPrice(UPDATED_UNIT_PRICE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        procurementInformation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProcurementInformation != null) {
            procurementInformationRepository.delete(insertedProcurementInformation);
            insertedProcurementInformation = null;
        }
    }

    @Test
    @Transactional
    void createProcurementInformation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProcurementInformation
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(procurementInformation);
        var returnedProcurementInformationDTO = om.readValue(
            restProcurementInformationMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(procurementInformationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProcurementInformationDTO.class
        );

        // Validate the ProcurementInformation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProcurementInformation = procurementInformationMapper.toEntity(returnedProcurementInformationDTO);
        assertProcurementInformationUpdatableFieldsEquals(
            returnedProcurementInformation,
            getPersistedProcurementInformation(returnedProcurementInformation)
        );

        insertedProcurementInformation = returnedProcurementInformation;
    }

    @Test
    @Transactional
    void createProcurementInformationWithExistingId() throws Exception {
        // Create the ProcurementInformation with an existing ID
        procurementInformation.setId(1L);
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(procurementInformation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProcurementInformationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(procurementInformationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProcurementInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProcurementInformations() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList
        restProcurementInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(procurementInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].requisitionDate").value(hasItem(DEFAULT_REQUISITION_DATE.toString())))
            .andExpect(jsonPath("$.[*].requisition").value(hasItem(DEFAULT_REQUISITION)))
            .andExpect(jsonPath("$.[*].purchaseOrderDate").value(hasItem(DEFAULT_PURCHASE_ORDER_DATE.toString())))
            .andExpect(jsonPath("$.[*].purchaseOrder").value(hasItem(DEFAULT_PURCHASE_ORDER)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].instocked").value(hasItem(sameNumber(DEFAULT_INSTOCKED))))
            .andExpect(jsonPath("$.[*].unitPrice").value(hasItem(sameNumber(DEFAULT_UNIT_PRICE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProcurementInformationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(procurementInformationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProcurementInformationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(procurementInformationServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProcurementInformationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(procurementInformationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProcurementInformationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(procurementInformationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProcurementInformation() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get the procurementInformation
        restProcurementInformationMockMvc
            .perform(get(ENTITY_API_URL_ID, procurementInformation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(procurementInformation.getId().intValue()))
            .andExpect(jsonPath("$.requisitionDate").value(DEFAULT_REQUISITION_DATE.toString()))
            .andExpect(jsonPath("$.requisition").value(DEFAULT_REQUISITION))
            .andExpect(jsonPath("$.purchaseOrderDate").value(DEFAULT_PURCHASE_ORDER_DATE.toString()))
            .andExpect(jsonPath("$.purchaseOrder").value(DEFAULT_PURCHASE_ORDER))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.instocked").value(sameNumber(DEFAULT_INSTOCKED)))
            .andExpect(jsonPath("$.unitPrice").value(sameNumber(DEFAULT_UNIT_PRICE)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProcurementInformationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        Long id = procurementInformation.getId();

        defaultProcurementInformationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProcurementInformationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProcurementInformationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisitionDate equals to
        defaultProcurementInformationFiltering(
            "requisitionDate.equals=" + DEFAULT_REQUISITION_DATE,
            "requisitionDate.equals=" + UPDATED_REQUISITION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisitionDate in
        defaultProcurementInformationFiltering(
            "requisitionDate.in=" + DEFAULT_REQUISITION_DATE + "," + UPDATED_REQUISITION_DATE,
            "requisitionDate.in=" + UPDATED_REQUISITION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisitionDate is not null
        defaultProcurementInformationFiltering("requisitionDate.specified=true", "requisitionDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisitionDate is greater than or equal to
        defaultProcurementInformationFiltering(
            "requisitionDate.greaterThanOrEqual=" + DEFAULT_REQUISITION_DATE,
            "requisitionDate.greaterThanOrEqual=" + UPDATED_REQUISITION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisitionDate is less than or equal to
        defaultProcurementInformationFiltering(
            "requisitionDate.lessThanOrEqual=" + DEFAULT_REQUISITION_DATE,
            "requisitionDate.lessThanOrEqual=" + SMALLER_REQUISITION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisitionDate is less than
        defaultProcurementInformationFiltering(
            "requisitionDate.lessThan=" + UPDATED_REQUISITION_DATE,
            "requisitionDate.lessThan=" + DEFAULT_REQUISITION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisitionDate is greater than
        defaultProcurementInformationFiltering(
            "requisitionDate.greaterThan=" + SMALLER_REQUISITION_DATE,
            "requisitionDate.greaterThan=" + DEFAULT_REQUISITION_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisition equals to
        defaultProcurementInformationFiltering("requisition.equals=" + DEFAULT_REQUISITION, "requisition.equals=" + UPDATED_REQUISITION);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisition in
        defaultProcurementInformationFiltering(
            "requisition.in=" + DEFAULT_REQUISITION + "," + UPDATED_REQUISITION,
            "requisition.in=" + UPDATED_REQUISITION
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisition is not null
        defaultProcurementInformationFiltering("requisition.specified=true", "requisition.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisition contains
        defaultProcurementInformationFiltering(
            "requisition.contains=" + DEFAULT_REQUISITION,
            "requisition.contains=" + UPDATED_REQUISITION
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequisitionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where requisition does not contain
        defaultProcurementInformationFiltering(
            "requisition.doesNotContain=" + UPDATED_REQUISITION,
            "requisition.doesNotContain=" + DEFAULT_REQUISITION
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrderDate equals to
        defaultProcurementInformationFiltering(
            "purchaseOrderDate.equals=" + DEFAULT_PURCHASE_ORDER_DATE,
            "purchaseOrderDate.equals=" + UPDATED_PURCHASE_ORDER_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrderDate in
        defaultProcurementInformationFiltering(
            "purchaseOrderDate.in=" + DEFAULT_PURCHASE_ORDER_DATE + "," + UPDATED_PURCHASE_ORDER_DATE,
            "purchaseOrderDate.in=" + UPDATED_PURCHASE_ORDER_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrderDate is not null
        defaultProcurementInformationFiltering("purchaseOrderDate.specified=true", "purchaseOrderDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrderDate is greater than or equal to
        defaultProcurementInformationFiltering(
            "purchaseOrderDate.greaterThanOrEqual=" + DEFAULT_PURCHASE_ORDER_DATE,
            "purchaseOrderDate.greaterThanOrEqual=" + UPDATED_PURCHASE_ORDER_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrderDate is less than or equal to
        defaultProcurementInformationFiltering(
            "purchaseOrderDate.lessThanOrEqual=" + DEFAULT_PURCHASE_ORDER_DATE,
            "purchaseOrderDate.lessThanOrEqual=" + SMALLER_PURCHASE_ORDER_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrderDate is less than
        defaultProcurementInformationFiltering(
            "purchaseOrderDate.lessThan=" + UPDATED_PURCHASE_ORDER_DATE,
            "purchaseOrderDate.lessThan=" + DEFAULT_PURCHASE_ORDER_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrderDate is greater than
        defaultProcurementInformationFiltering(
            "purchaseOrderDate.greaterThan=" + SMALLER_PURCHASE_ORDER_DATE,
            "purchaseOrderDate.greaterThan=" + DEFAULT_PURCHASE_ORDER_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrder equals to
        defaultProcurementInformationFiltering(
            "purchaseOrder.equals=" + DEFAULT_PURCHASE_ORDER,
            "purchaseOrder.equals=" + UPDATED_PURCHASE_ORDER
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrder in
        defaultProcurementInformationFiltering(
            "purchaseOrder.in=" + DEFAULT_PURCHASE_ORDER + "," + UPDATED_PURCHASE_ORDER,
            "purchaseOrder.in=" + UPDATED_PURCHASE_ORDER
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrder is not null
        defaultProcurementInformationFiltering("purchaseOrder.specified=true", "purchaseOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrder contains
        defaultProcurementInformationFiltering(
            "purchaseOrder.contains=" + DEFAULT_PURCHASE_ORDER,
            "purchaseOrder.contains=" + UPDATED_PURCHASE_ORDER
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseOrderNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where purchaseOrder does not contain
        defaultProcurementInformationFiltering(
            "purchaseOrder.doesNotContain=" + UPDATED_PURCHASE_ORDER,
            "purchaseOrder.doesNotContain=" + DEFAULT_PURCHASE_ORDER
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where quantity equals to
        defaultProcurementInformationFiltering("quantity.equals=" + DEFAULT_QUANTITY, "quantity.equals=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where quantity in
        defaultProcurementInformationFiltering(
            "quantity.in=" + DEFAULT_QUANTITY + "," + UPDATED_QUANTITY,
            "quantity.in=" + UPDATED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where quantity is not null
        defaultProcurementInformationFiltering("quantity.specified=true", "quantity.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where quantity is greater than or equal to
        defaultProcurementInformationFiltering(
            "quantity.greaterThanOrEqual=" + DEFAULT_QUANTITY,
            "quantity.greaterThanOrEqual=" + UPDATED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where quantity is less than or equal to
        defaultProcurementInformationFiltering(
            "quantity.lessThanOrEqual=" + DEFAULT_QUANTITY,
            "quantity.lessThanOrEqual=" + SMALLER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where quantity is less than
        defaultProcurementInformationFiltering("quantity.lessThan=" + UPDATED_QUANTITY, "quantity.lessThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where quantity is greater than
        defaultProcurementInformationFiltering("quantity.greaterThan=" + SMALLER_QUANTITY, "quantity.greaterThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByInstockedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where instocked equals to
        defaultProcurementInformationFiltering("instocked.equals=" + DEFAULT_INSTOCKED, "instocked.equals=" + UPDATED_INSTOCKED);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByInstockedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where instocked in
        defaultProcurementInformationFiltering(
            "instocked.in=" + DEFAULT_INSTOCKED + "," + UPDATED_INSTOCKED,
            "instocked.in=" + UPDATED_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByInstockedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where instocked is not null
        defaultProcurementInformationFiltering("instocked.specified=true", "instocked.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByInstockedIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where instocked is greater than or equal to
        defaultProcurementInformationFiltering(
            "instocked.greaterThanOrEqual=" + DEFAULT_INSTOCKED,
            "instocked.greaterThanOrEqual=" + UPDATED_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByInstockedIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where instocked is less than or equal to
        defaultProcurementInformationFiltering(
            "instocked.lessThanOrEqual=" + DEFAULT_INSTOCKED,
            "instocked.lessThanOrEqual=" + SMALLER_INSTOCKED
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByInstockedIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where instocked is less than
        defaultProcurementInformationFiltering("instocked.lessThan=" + UPDATED_INSTOCKED, "instocked.lessThan=" + DEFAULT_INSTOCKED);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByInstockedIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where instocked is greater than
        defaultProcurementInformationFiltering("instocked.greaterThan=" + SMALLER_INSTOCKED, "instocked.greaterThan=" + DEFAULT_INSTOCKED);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByUnitPriceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where unitPrice equals to
        defaultProcurementInformationFiltering("unitPrice.equals=" + DEFAULT_UNIT_PRICE, "unitPrice.equals=" + UPDATED_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByUnitPriceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where unitPrice in
        defaultProcurementInformationFiltering(
            "unitPrice.in=" + DEFAULT_UNIT_PRICE + "," + UPDATED_UNIT_PRICE,
            "unitPrice.in=" + UPDATED_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByUnitPriceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where unitPrice is not null
        defaultProcurementInformationFiltering("unitPrice.specified=true", "unitPrice.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByUnitPriceIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where unitPrice is greater than or equal to
        defaultProcurementInformationFiltering(
            "unitPrice.greaterThanOrEqual=" + DEFAULT_UNIT_PRICE,
            "unitPrice.greaterThanOrEqual=" + UPDATED_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByUnitPriceIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where unitPrice is less than or equal to
        defaultProcurementInformationFiltering(
            "unitPrice.lessThanOrEqual=" + DEFAULT_UNIT_PRICE,
            "unitPrice.lessThanOrEqual=" + SMALLER_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByUnitPriceIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where unitPrice is less than
        defaultProcurementInformationFiltering("unitPrice.lessThan=" + UPDATED_UNIT_PRICE, "unitPrice.lessThan=" + DEFAULT_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByUnitPriceIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where unitPrice is greater than
        defaultProcurementInformationFiltering(
            "unitPrice.greaterThan=" + SMALLER_UNIT_PRICE,
            "unitPrice.greaterThan=" + DEFAULT_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where memo equals to
        defaultProcurementInformationFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where memo in
        defaultProcurementInformationFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where memo is not null
        defaultProcurementInformationFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where memo contains
        defaultProcurementInformationFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where memo does not contain
        defaultProcurementInformationFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where createdBy equals to
        defaultProcurementInformationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where createdBy in
        defaultProcurementInformationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where createdBy is not null
        defaultProcurementInformationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where createdBy contains
        defaultProcurementInformationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where createdBy does not contain
        defaultProcurementInformationFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where createdDate equals to
        defaultProcurementInformationFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where createdDate in
        defaultProcurementInformationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where createdDate is not null
        defaultProcurementInformationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where lastModifiedBy equals to
        defaultProcurementInformationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where lastModifiedBy in
        defaultProcurementInformationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where lastModifiedBy is not null
        defaultProcurementInformationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where lastModifiedBy contains
        defaultProcurementInformationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where lastModifiedBy does not contain
        defaultProcurementInformationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where lastModifiedDate equals to
        defaultProcurementInformationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where lastModifiedDate in
        defaultProcurementInformationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        // Get all the procurementInformationList where lastModifiedDate is not null
        defaultProcurementInformationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByRequesterIsEqualToSomething() throws Exception {
        OrganizationMember requester;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            procurementInformationRepository.saveAndFlush(procurementInformation);
            requester = OrganizationMemberResourceIT.createEntity();
        } else {
            requester = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(requester);
        em.flush();
        procurementInformation.setRequester(requester);
        procurementInformationRepository.saveAndFlush(procurementInformation);
        Long requesterId = requester.getId();
        // Get all the procurementInformationList where requester equals to requesterId
        defaultProcurementInformationShouldBeFound("requesterId.equals=" + requesterId);

        // Get all the procurementInformationList where requester equals to (requesterId + 1)
        defaultProcurementInformationShouldNotBeFound("requesterId.equals=" + (requesterId + 1));
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByMaterialInventoryIsEqualToSomething() throws Exception {
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            procurementInformationRepository.saveAndFlush(procurementInformation);
            materialInventory = MaterialInventoryResourceIT.createEntity();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        em.persist(materialInventory);
        em.flush();
        procurementInformation.setMaterialInventory(materialInventory);
        procurementInformationRepository.saveAndFlush(procurementInformation);
        Long materialInventoryId = materialInventory.getId();
        // Get all the procurementInformationList where materialInventory equals to materialInventoryId
        defaultProcurementInformationShouldBeFound("materialInventoryId.equals=" + materialInventoryId);

        // Get all the procurementInformationList where materialInventory equals to (materialInventoryId + 1)
        defaultProcurementInformationShouldNotBeFound("materialInventoryId.equals=" + (materialInventoryId + 1));
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByCurrencyIsEqualToSomething() throws Exception {
        Currency currency;
        if (TestUtil.findAll(em, Currency.class).isEmpty()) {
            procurementInformationRepository.saveAndFlush(procurementInformation);
            currency = CurrencyResourceIT.createEntity();
        } else {
            currency = TestUtil.findAll(em, Currency.class).getFirst();
        }
        em.persist(currency);
        em.flush();
        procurementInformation.setCurrency(currency);
        procurementInformationRepository.saveAndFlush(procurementInformation);
        Long currencyId = currency.getId();
        // Get all the procurementInformationList where currency equals to currencyId
        defaultProcurementInformationShouldBeFound("currencyId.equals=" + currencyId);

        // Get all the procurementInformationList where currency equals to (currencyId + 1)
        defaultProcurementInformationShouldNotBeFound("currencyId.equals=" + (currencyId + 1));
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseRequestPriorityIsEqualToSomething() throws Exception {
        PurchaseRequestPriority purchaseRequestPriority;
        if (TestUtil.findAll(em, PurchaseRequestPriority.class).isEmpty()) {
            procurementInformationRepository.saveAndFlush(procurementInformation);
            purchaseRequestPriority = PurchaseRequestPriorityResourceIT.createEntity();
        } else {
            purchaseRequestPriority = TestUtil.findAll(em, PurchaseRequestPriority.class).getFirst();
        }
        em.persist(purchaseRequestPriority);
        em.flush();
        procurementInformation.setPurchaseRequestPriority(purchaseRequestPriority);
        procurementInformationRepository.saveAndFlush(procurementInformation);
        Long purchaseRequestPriorityId = purchaseRequestPriority.getId();
        // Get all the procurementInformationList where purchaseRequestPriority equals to purchaseRequestPriorityId
        defaultProcurementInformationShouldBeFound("purchaseRequestPriorityId.equals=" + purchaseRequestPriorityId);

        // Get all the procurementInformationList where purchaseRequestPriority equals to (purchaseRequestPriorityId + 1)
        defaultProcurementInformationShouldNotBeFound("purchaseRequestPriorityId.equals=" + (purchaseRequestPriorityId + 1));
    }

    @Test
    @Transactional
    void getAllProcurementInformationsByPurchaseRequestCategoryIsEqualToSomething() throws Exception {
        PurchaseRequestCategory purchaseRequestCategory;
        if (TestUtil.findAll(em, PurchaseRequestCategory.class).isEmpty()) {
            procurementInformationRepository.saveAndFlush(procurementInformation);
            purchaseRequestCategory = PurchaseRequestCategoryResourceIT.createEntity();
        } else {
            purchaseRequestCategory = TestUtil.findAll(em, PurchaseRequestCategory.class).getFirst();
        }
        em.persist(purchaseRequestCategory);
        em.flush();
        procurementInformation.setPurchaseRequestCategory(purchaseRequestCategory);
        procurementInformationRepository.saveAndFlush(procurementInformation);
        Long purchaseRequestCategoryId = purchaseRequestCategory.getId();
        // Get all the procurementInformationList where purchaseRequestCategory equals to purchaseRequestCategoryId
        defaultProcurementInformationShouldBeFound("purchaseRequestCategoryId.equals=" + purchaseRequestCategoryId);

        // Get all the procurementInformationList where purchaseRequestCategory equals to (purchaseRequestCategoryId + 1)
        defaultProcurementInformationShouldNotBeFound("purchaseRequestCategoryId.equals=" + (purchaseRequestCategoryId + 1));
    }

    @Test
    @Transactional
    void getAllProcurementInformationsBySupplierIsEqualToSomething() throws Exception {
        Organization supplier;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            procurementInformationRepository.saveAndFlush(procurementInformation);
            supplier = OrganizationResourceIT.createEntity();
        } else {
            supplier = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(supplier);
        em.flush();
        procurementInformation.setSupplier(supplier);
        procurementInformationRepository.saveAndFlush(procurementInformation);
        Long supplierId = supplier.getId();
        // Get all the procurementInformationList where supplier equals to supplierId
        defaultProcurementInformationShouldBeFound("supplierId.equals=" + supplierId);

        // Get all the procurementInformationList where supplier equals to (supplierId + 1)
        defaultProcurementInformationShouldNotBeFound("supplierId.equals=" + (supplierId + 1));
    }

    private void defaultProcurementInformationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProcurementInformationShouldBeFound(shouldBeFound);
        defaultProcurementInformationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProcurementInformationShouldBeFound(String filter) throws Exception {
        restProcurementInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(procurementInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].requisitionDate").value(hasItem(DEFAULT_REQUISITION_DATE.toString())))
            .andExpect(jsonPath("$.[*].requisition").value(hasItem(DEFAULT_REQUISITION)))
            .andExpect(jsonPath("$.[*].purchaseOrderDate").value(hasItem(DEFAULT_PURCHASE_ORDER_DATE.toString())))
            .andExpect(jsonPath("$.[*].purchaseOrder").value(hasItem(DEFAULT_PURCHASE_ORDER)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].instocked").value(hasItem(sameNumber(DEFAULT_INSTOCKED))))
            .andExpect(jsonPath("$.[*].unitPrice").value(hasItem(sameNumber(DEFAULT_UNIT_PRICE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProcurementInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProcurementInformationShouldNotBeFound(String filter) throws Exception {
        restProcurementInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProcurementInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProcurementInformation() throws Exception {
        // Get the procurementInformation
        restProcurementInformationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProcurementInformation() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the procurementInformation
        ProcurementInformation updatedProcurementInformation = procurementInformationRepository
            .findById(procurementInformation.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedProcurementInformation are not directly saved in db
        em.detach(updatedProcurementInformation);
        updatedProcurementInformation
            .requisitionDate(UPDATED_REQUISITION_DATE)
            .requisition(UPDATED_REQUISITION)
            .purchaseOrderDate(UPDATED_PURCHASE_ORDER_DATE)
            .purchaseOrder(UPDATED_PURCHASE_ORDER)
            .quantity(UPDATED_QUANTITY)
            .instocked(UPDATED_INSTOCKED)
            .unitPrice(UPDATED_UNIT_PRICE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(updatedProcurementInformation);

        restProcurementInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, procurementInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(procurementInformationDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProcurementInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProcurementInformationToMatchAllProperties(updatedProcurementInformation);
    }

    @Test
    @Transactional
    void putNonExistingProcurementInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procurementInformation.setId(longCount.incrementAndGet());

        // Create the ProcurementInformation
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(procurementInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProcurementInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, procurementInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(procurementInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcurementInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProcurementInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procurementInformation.setId(longCount.incrementAndGet());

        // Create the ProcurementInformation
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(procurementInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcurementInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(procurementInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcurementInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProcurementInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procurementInformation.setId(longCount.incrementAndGet());

        // Create the ProcurementInformation
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(procurementInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcurementInformationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(procurementInformationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProcurementInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProcurementInformationWithPatch() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the procurementInformation using partial update
        ProcurementInformation partialUpdatedProcurementInformation = new ProcurementInformation();
        partialUpdatedProcurementInformation.setId(procurementInformation.getId());

        partialUpdatedProcurementInformation
            .requisitionDate(UPDATED_REQUISITION_DATE)
            .purchaseOrderDate(UPDATED_PURCHASE_ORDER_DATE)
            .quantity(UPDATED_QUANTITY)
            .instocked(UPDATED_INSTOCKED)
            .memo(UPDATED_MEMO)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProcurementInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProcurementInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProcurementInformation))
            )
            .andExpect(status().isOk());

        // Validate the ProcurementInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcurementInformationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProcurementInformation, procurementInformation),
            getPersistedProcurementInformation(procurementInformation)
        );
    }

    @Test
    @Transactional
    void fullUpdateProcurementInformationWithPatch() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the procurementInformation using partial update
        ProcurementInformation partialUpdatedProcurementInformation = new ProcurementInformation();
        partialUpdatedProcurementInformation.setId(procurementInformation.getId());

        partialUpdatedProcurementInformation
            .requisitionDate(UPDATED_REQUISITION_DATE)
            .requisition(UPDATED_REQUISITION)
            .purchaseOrderDate(UPDATED_PURCHASE_ORDER_DATE)
            .purchaseOrder(UPDATED_PURCHASE_ORDER)
            .quantity(UPDATED_QUANTITY)
            .instocked(UPDATED_INSTOCKED)
            .unitPrice(UPDATED_UNIT_PRICE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProcurementInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProcurementInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProcurementInformation))
            )
            .andExpect(status().isOk());

        // Validate the ProcurementInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcurementInformationUpdatableFieldsEquals(
            partialUpdatedProcurementInformation,
            getPersistedProcurementInformation(partialUpdatedProcurementInformation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProcurementInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procurementInformation.setId(longCount.incrementAndGet());

        // Create the ProcurementInformation
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(procurementInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProcurementInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, procurementInformationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(procurementInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcurementInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProcurementInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procurementInformation.setId(longCount.incrementAndGet());

        // Create the ProcurementInformation
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(procurementInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcurementInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(procurementInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcurementInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProcurementInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procurementInformation.setId(longCount.incrementAndGet());

        // Create the ProcurementInformation
        ProcurementInformationDTO procurementInformationDTO = procurementInformationMapper.toDto(procurementInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcurementInformationMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(procurementInformationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProcurementInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProcurementInformation() throws Exception {
        // Initialize the database
        insertedProcurementInformation = procurementInformationRepository.saveAndFlush(procurementInformation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the procurementInformation
        restProcurementInformationMockMvc
            .perform(delete(ENTITY_API_URL_ID, procurementInformation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return procurementInformationRepository.count();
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

    protected ProcurementInformation getPersistedProcurementInformation(ProcurementInformation procurementInformation) {
        return procurementInformationRepository.findById(procurementInformation.getId()).orElseThrow();
    }

    protected void assertPersistedProcurementInformationToMatchAllProperties(ProcurementInformation expectedProcurementInformation) {
        assertProcurementInformationAllPropertiesEquals(
            expectedProcurementInformation,
            getPersistedProcurementInformation(expectedProcurementInformation)
        );
    }

    protected void assertPersistedProcurementInformationToMatchUpdatableProperties(ProcurementInformation expectedProcurementInformation) {
        assertProcurementInformationAllUpdatablePropertiesEquals(
            expectedProcurementInformation,
            getPersistedProcurementInformation(expectedProcurementInformation)
        );
    }
}
