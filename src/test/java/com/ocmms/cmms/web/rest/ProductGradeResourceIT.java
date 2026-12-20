package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProductGradeAsserts.*;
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
import com.ocmms.cmms.domain.ProductGrade;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.ProductGradeRepository;
import com.ocmms.cmms.service.ProductGradeService;
import com.ocmms.cmms.service.dto.ProductGradeDTO;
import com.ocmms.cmms.service.mapper.ProductGradeMapper;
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
 * Integration tests for the {@link ProductGradeResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProductGradeResourceIT {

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

    private static final String ENTITY_API_URL = "/api/product-grades";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProductGradeRepository productGradeRepository;

    @Mock
    private ProductGradeRepository productGradeRepositoryMock;

    @Autowired
    private ProductGradeMapper productGradeMapper;

    @Mock
    private ProductGradeService productGradeServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProductGradeMockMvc;

    private ProductGrade productGrade;

    private ProductGrade insertedProductGrade;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductGrade createEntity() {
        return new ProductGrade()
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
    public static ProductGrade createUpdatedEntity() {
        return new ProductGrade()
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
        productGrade = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProductGrade != null) {
            productGradeRepository.delete(insertedProductGrade);
            insertedProductGrade = null;
        }
    }

    @Test
    @Transactional
    void createProductGrade() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProductGrade
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(productGrade);
        var returnedProductGradeDTO = om.readValue(
            restProductGradeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productGradeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProductGradeDTO.class
        );

        // Validate the ProductGrade in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProductGrade = productGradeMapper.toEntity(returnedProductGradeDTO);
        assertProductGradeUpdatableFieldsEquals(returnedProductGrade, getPersistedProductGrade(returnedProductGrade));

        insertedProductGrade = returnedProductGrade;
    }

    @Test
    @Transactional
    void createProductGradeWithExistingId() throws Exception {
        // Create the ProductGrade with an existing ID
        productGrade.setId(1L);
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(productGrade);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProductGradeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productGradeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProductGrade in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProductGrades() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList
        restProductGradeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productGrade.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductGradesWithEagerRelationshipsIsEnabled() throws Exception {
        when(productGradeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductGradeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(productGradeServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductGradesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(productGradeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductGradeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(productGradeRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProductGrade() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get the productGrade
        restProductGradeMockMvc
            .perform(get(ENTITY_API_URL_ID, productGrade.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(productGrade.getId().intValue()))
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
    void getProductGradesByIdFiltering() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        Long id = productGrade.getId();

        defaultProductGradeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProductGradeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProductGradeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProductGradesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where dataRecordTime equals to
        defaultProductGradeFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where dataRecordTime in
        defaultProductGradeFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where dataRecordTime is not null
        defaultProductGradeFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllProductGradesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where dataRecordTime is greater than or equal to
        defaultProductGradeFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where dataRecordTime is less than or equal to
        defaultProductGradeFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where dataRecordTime is less than
        defaultProductGradeFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where dataRecordTime is greater than
        defaultProductGradeFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where resultValue equals to
        defaultProductGradeFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllProductGradesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where resultValue in
        defaultProductGradeFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where resultValue is not null
        defaultProductGradeFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllProductGradesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where resultValue is greater than or equal to
        defaultProductGradeFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where resultValue is less than or equal to
        defaultProductGradeFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where resultValue is less than
        defaultProductGradeFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllProductGradesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where resultValue is greater than
        defaultProductGradeFiltering("resultValue.greaterThan=" + SMALLER_RESULT_VALUE, "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllProductGradesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where memo equals to
        defaultProductGradeFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductGradesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where memo in
        defaultProductGradeFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductGradesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where memo is not null
        defaultProductGradeFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProductGradesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where memo contains
        defaultProductGradeFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductGradesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where memo does not contain
        defaultProductGradeFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProductGradesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where createdBy equals to
        defaultProductGradeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductGradesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where createdBy in
        defaultProductGradeFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductGradesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where createdBy is not null
        defaultProductGradeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductGradesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where createdBy contains
        defaultProductGradeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductGradesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where createdBy does not contain
        defaultProductGradeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductGradesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where createdDate equals to
        defaultProductGradeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProductGradesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where createdDate in
        defaultProductGradeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where createdDate is not null
        defaultProductGradeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductGradesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where lastModifiedBy equals to
        defaultProductGradeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where lastModifiedBy in
        defaultProductGradeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where lastModifiedBy is not null
        defaultProductGradeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductGradesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where lastModifiedBy contains
        defaultProductGradeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where lastModifiedBy does not contain
        defaultProductGradeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where lastModifiedDate equals to
        defaultProductGradeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where lastModifiedDate in
        defaultProductGradeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductGradesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        // Get all the productGradeList where lastModifiedDate is not null
        defaultProductGradeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductGradesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            productGradeRepository.saveAndFlush(productGrade);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        productGrade.setUom(uom);
        productGradeRepository.saveAndFlush(productGrade);
        Long uomId = uom.getId();
        // Get all the productGradeList where uom equals to uomId
        defaultProductGradeShouldBeFound("uomId.equals=" + uomId);

        // Get all the productGradeList where uom equals to (uomId + 1)
        defaultProductGradeShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllProductGradesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            productGradeRepository.saveAndFlush(productGrade);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        productGrade.setDashboardSubTopic(dashboardSubTopic);
        productGradeRepository.saveAndFlush(productGrade);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the productGradeList where dashboardSubTopic equals to dashboardSubTopicId
        defaultProductGradeShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the productGradeList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultProductGradeShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultProductGradeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProductGradeShouldBeFound(shouldBeFound);
        defaultProductGradeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProductGradeShouldBeFound(String filter) throws Exception {
        restProductGradeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productGrade.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProductGradeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProductGradeShouldNotBeFound(String filter) throws Exception {
        restProductGradeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProductGradeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProductGrade() throws Exception {
        // Get the productGrade
        restProductGradeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProductGrade() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productGrade
        ProductGrade updatedProductGrade = productGradeRepository.findById(productGrade.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProductGrade are not directly saved in db
        em.detach(updatedProductGrade);
        updatedProductGrade
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(updatedProductGrade);

        restProductGradeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productGradeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productGradeDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProductGrade in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProductGradeToMatchAllProperties(updatedProductGrade);
    }

    @Test
    @Transactional
    void putNonExistingProductGrade() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productGrade.setId(longCount.incrementAndGet());

        // Create the ProductGrade
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(productGrade);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductGradeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productGradeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productGradeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductGrade in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProductGrade() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productGrade.setId(longCount.incrementAndGet());

        // Create the ProductGrade
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(productGrade);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductGradeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productGradeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductGrade in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProductGrade() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productGrade.setId(longCount.incrementAndGet());

        // Create the ProductGrade
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(productGrade);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductGradeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productGradeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductGrade in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProductGradeWithPatch() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productGrade using partial update
        ProductGrade partialUpdatedProductGrade = new ProductGrade();
        partialUpdatedProductGrade.setId(productGrade.getId());

        partialUpdatedProductGrade
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProductGradeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductGrade.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductGrade))
            )
            .andExpect(status().isOk());

        // Validate the ProductGrade in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductGradeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProductGrade, productGrade),
            getPersistedProductGrade(productGrade)
        );
    }

    @Test
    @Transactional
    void fullUpdateProductGradeWithPatch() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productGrade using partial update
        ProductGrade partialUpdatedProductGrade = new ProductGrade();
        partialUpdatedProductGrade.setId(productGrade.getId());

        partialUpdatedProductGrade
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProductGradeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductGrade.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductGrade))
            )
            .andExpect(status().isOk());

        // Validate the ProductGrade in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductGradeUpdatableFieldsEquals(partialUpdatedProductGrade, getPersistedProductGrade(partialUpdatedProductGrade));
    }

    @Test
    @Transactional
    void patchNonExistingProductGrade() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productGrade.setId(longCount.incrementAndGet());

        // Create the ProductGrade
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(productGrade);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductGradeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, productGradeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productGradeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductGrade in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProductGrade() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productGrade.setId(longCount.incrementAndGet());

        // Create the ProductGrade
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(productGrade);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductGradeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productGradeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductGrade in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProductGrade() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productGrade.setId(longCount.incrementAndGet());

        // Create the ProductGrade
        ProductGradeDTO productGradeDTO = productGradeMapper.toDto(productGrade);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductGradeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(productGradeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductGrade in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProductGrade() throws Exception {
        // Initialize the database
        insertedProductGrade = productGradeRepository.saveAndFlush(productGrade);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the productGrade
        restProductGradeMockMvc
            .perform(delete(ENTITY_API_URL_ID, productGrade.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return productGradeRepository.count();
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

    protected ProductGrade getPersistedProductGrade(ProductGrade productGrade) {
        return productGradeRepository.findById(productGrade.getId()).orElseThrow();
    }

    protected void assertPersistedProductGradeToMatchAllProperties(ProductGrade expectedProductGrade) {
        assertProductGradeAllPropertiesEquals(expectedProductGrade, getPersistedProductGrade(expectedProductGrade));
    }

    protected void assertPersistedProductGradeToMatchUpdatableProperties(ProductGrade expectedProductGrade) {
        assertProductGradeAllUpdatablePropertiesEquals(expectedProductGrade, getPersistedProductGrade(expectedProductGrade));
    }
}
