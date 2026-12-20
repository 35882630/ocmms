package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProductItemAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.ProductItem;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.ProductItemRepository;
import com.ocmms.cmms.service.ProductItemService;
import com.ocmms.cmms.service.dto.ProductItemDTO;
import com.ocmms.cmms.service.mapper.ProductItemMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link ProductItemResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProductItemResourceIT {

    private static final ZonedDateTime DEFAULT_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_DATA_RECORD_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_RESULT_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_RESULT_VALUE = new BigDecimal(2);
    private static final BigDecimal SMALLER_RESULT_VALUE = new BigDecimal(1 - 1);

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

    private static final String ENTITY_API_URL = "/api/product-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProductItemRepository productItemRepository;

    @Mock
    private ProductItemRepository productItemRepositoryMock;

    @Autowired
    private ProductItemMapper productItemMapper;

    @Mock
    private ProductItemService productItemServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProductItemMockMvc;

    private ProductItem productItem;

    private ProductItem insertedProductItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductItem createEntity() {
        return new ProductItem()
            .dataRecordTime(DEFAULT_DATA_RECORD_TIME)
            .resultValue(DEFAULT_RESULT_VALUE)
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
    public static ProductItem createUpdatedEntity() {
        return new ProductItem()
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        productItem = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProductItem != null) {
            productItemRepository.delete(insertedProductItem);
            insertedProductItem = null;
        }
    }

    @Test
    @Transactional
    void createProductItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProductItem
        ProductItemDTO productItemDTO = productItemMapper.toDto(productItem);
        var returnedProductItemDTO = om.readValue(
            restProductItemMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productItemDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProductItemDTO.class
        );

        // Validate the ProductItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProductItem = productItemMapper.toEntity(returnedProductItemDTO);
        assertProductItemUpdatableFieldsEquals(returnedProductItem, getPersistedProductItem(returnedProductItem));

        insertedProductItem = returnedProductItem;
    }

    @Test
    @Transactional
    void createProductItemWithExistingId() throws Exception {
        // Create the ProductItem with an existing ID
        productItem.setId(1L);
        ProductItemDTO productItemDTO = productItemMapper.toDto(productItem);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProductItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productItemDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProductItems() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList
        restProductItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductItemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(productItemServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(productItemServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductItemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(productItemServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(productItemRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProductItem() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get the productItem
        restProductItemMockMvc
            .perform(get(ENTITY_API_URL_ID, productItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(productItem.getId().intValue()))
            .andExpect(jsonPath("$.dataRecordTime").value(sameInstant(DEFAULT_DATA_RECORD_TIME)))
            .andExpect(jsonPath("$.resultValue").value(sameNumber(DEFAULT_RESULT_VALUE)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProductItemsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        Long id = productItem.getId();

        defaultProductItemFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProductItemFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProductItemFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProductItemsByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where dataRecordTime equals to
        defaultProductItemFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where dataRecordTime in
        defaultProductItemFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where dataRecordTime is not null
        defaultProductItemFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllProductItemsByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where dataRecordTime is greater than or equal to
        defaultProductItemFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where dataRecordTime is less than or equal to
        defaultProductItemFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where dataRecordTime is less than
        defaultProductItemFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where dataRecordTime is greater than
        defaultProductItemFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where resultValue equals to
        defaultProductItemFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllProductItemsByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where resultValue in
        defaultProductItemFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where resultValue is not null
        defaultProductItemFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllProductItemsByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where resultValue is greater than or equal to
        defaultProductItemFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where resultValue is less than or equal to
        defaultProductItemFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where resultValue is less than
        defaultProductItemFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllProductItemsByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where resultValue is greater than
        defaultProductItemFiltering("resultValue.greaterThan=" + SMALLER_RESULT_VALUE, "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllProductItemsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where memo equals to
        defaultProductItemFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductItemsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where memo in
        defaultProductItemFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductItemsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where memo is not null
        defaultProductItemFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProductItemsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where memo contains
        defaultProductItemFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductItemsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where memo does not contain
        defaultProductItemFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProductItemsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where createdBy equals to
        defaultProductItemFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductItemsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where createdBy in
        defaultProductItemFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductItemsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where createdBy is not null
        defaultProductItemFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductItemsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where createdBy contains
        defaultProductItemFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductItemsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where createdBy does not contain
        defaultProductItemFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductItemsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where createdDate equals to
        defaultProductItemFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProductItemsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where createdDate in
        defaultProductItemFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where createdDate is not null
        defaultProductItemFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductItemsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where lastModifiedBy equals to
        defaultProductItemFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where lastModifiedBy in
        defaultProductItemFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where lastModifiedBy is not null
        defaultProductItemFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductItemsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where lastModifiedBy contains
        defaultProductItemFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where lastModifiedBy does not contain
        defaultProductItemFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where lastModifiedDate equals to
        defaultProductItemFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where lastModifiedDate in
        defaultProductItemFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductItemsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList where lastModifiedDate is not null
        defaultProductItemFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductItemsByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            productItemRepository.saveAndFlush(productItem);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        productItem.setUom(uom);
        productItemRepository.saveAndFlush(productItem);
        Long uomId = uom.getId();
        // Get all the productItemList where uom equals to uomId
        defaultProductItemShouldBeFound("uomId.equals=" + uomId);

        // Get all the productItemList where uom equals to (uomId + 1)
        defaultProductItemShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllProductItemsByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            productItemRepository.saveAndFlush(productItem);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        productItem.setDashboardSubTopic(dashboardSubTopic);
        productItemRepository.saveAndFlush(productItem);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the productItemList where dashboardSubTopic equals to dashboardSubTopicId
        defaultProductItemShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the productItemList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultProductItemShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultProductItemFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProductItemShouldBeFound(shouldBeFound);
        defaultProductItemShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProductItemShouldBeFound(String filter) throws Exception {
        restProductItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProductItemMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProductItemShouldNotBeFound(String filter) throws Exception {
        restProductItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProductItemMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProductItem() throws Exception {
        // Get the productItem
        restProductItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProductItem() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productItem
        ProductItem updatedProductItem = productItemRepository.findById(productItem.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProductItem are not directly saved in db
        em.detach(updatedProductItem);
        updatedProductItem
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProductItemDTO productItemDTO = productItemMapper.toDto(updatedProductItem);

        restProductItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productItemDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProductItemToMatchAllProperties(updatedProductItem);
    }

    @Test
    @Transactional
    void putNonExistingProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // Create the ProductItem
        ProductItemDTO productItemDTO = productItemMapper.toDto(productItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // Create the ProductItem
        ProductItemDTO productItemDTO = productItemMapper.toDto(productItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // Create the ProductItem
        ProductItemDTO productItemDTO = productItemMapper.toDto(productItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productItemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProductItemWithPatch() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productItem using partial update
        ProductItem partialUpdatedProductItem = new ProductItem();
        partialUpdatedProductItem.setId(productItem.getId());

        partialUpdatedProductItem.dataRecordTime(UPDATED_DATA_RECORD_TIME).createdBy(UPDATED_CREATED_BY);

        restProductItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductItem))
            )
            .andExpect(status().isOk());

        // Validate the ProductItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductItemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProductItem, productItem),
            getPersistedProductItem(productItem)
        );
    }

    @Test
    @Transactional
    void fullUpdateProductItemWithPatch() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productItem using partial update
        ProductItem partialUpdatedProductItem = new ProductItem();
        partialUpdatedProductItem.setId(productItem.getId());

        partialUpdatedProductItem
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProductItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductItem))
            )
            .andExpect(status().isOk());

        // Validate the ProductItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductItemUpdatableFieldsEquals(partialUpdatedProductItem, getPersistedProductItem(partialUpdatedProductItem));
    }

    @Test
    @Transactional
    void patchNonExistingProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // Create the ProductItem
        ProductItemDTO productItemDTO = productItemMapper.toDto(productItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, productItemDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // Create the ProductItem
        ProductItemDTO productItemDTO = productItemMapper.toDto(productItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // Create the ProductItem
        ProductItemDTO productItemDTO = productItemMapper.toDto(productItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(productItemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProductItem() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the productItem
        restProductItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, productItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return productItemRepository.count();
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

    protected ProductItem getPersistedProductItem(ProductItem productItem) {
        return productItemRepository.findById(productItem.getId()).orElseThrow();
    }

    protected void assertPersistedProductItemToMatchAllProperties(ProductItem expectedProductItem) {
        assertProductItemAllPropertiesEquals(expectedProductItem, getPersistedProductItem(expectedProductItem));
    }

    protected void assertPersistedProductItemToMatchUpdatableProperties(ProductItem expectedProductItem) {
        assertProductItemAllUpdatablePropertiesEquals(expectedProductItem, getPersistedProductItem(expectedProductItem));
    }
}
