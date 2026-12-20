package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.TotalFinishedGoodsAsserts.*;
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
import com.ocmms.cmms.domain.TotalFinishedGoods;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.TotalFinishedGoodsRepository;
import com.ocmms.cmms.service.TotalFinishedGoodsService;
import com.ocmms.cmms.service.dto.TotalFinishedGoodsDTO;
import com.ocmms.cmms.service.mapper.TotalFinishedGoodsMapper;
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
 * Integration tests for the {@link TotalFinishedGoodsResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TotalFinishedGoodsResourceIT {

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

    private static final String ENTITY_API_URL = "/api/total-finished-goods";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TotalFinishedGoodsRepository totalFinishedGoodsRepository;

    @Mock
    private TotalFinishedGoodsRepository totalFinishedGoodsRepositoryMock;

    @Autowired
    private TotalFinishedGoodsMapper totalFinishedGoodsMapper;

    @Mock
    private TotalFinishedGoodsService totalFinishedGoodsServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTotalFinishedGoodsMockMvc;

    private TotalFinishedGoods totalFinishedGoods;

    private TotalFinishedGoods insertedTotalFinishedGoods;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TotalFinishedGoods createEntity() {
        return new TotalFinishedGoods()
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
    public static TotalFinishedGoods createUpdatedEntity() {
        return new TotalFinishedGoods()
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
        totalFinishedGoods = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTotalFinishedGoods != null) {
            totalFinishedGoodsRepository.delete(insertedTotalFinishedGoods);
            insertedTotalFinishedGoods = null;
        }
    }

    @Test
    @Transactional
    void createTotalFinishedGoods() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TotalFinishedGoods
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(totalFinishedGoods);
        var returnedTotalFinishedGoodsDTO = om.readValue(
            restTotalFinishedGoodsMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(totalFinishedGoodsDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TotalFinishedGoodsDTO.class
        );

        // Validate the TotalFinishedGoods in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTotalFinishedGoods = totalFinishedGoodsMapper.toEntity(returnedTotalFinishedGoodsDTO);
        assertTotalFinishedGoodsUpdatableFieldsEquals(
            returnedTotalFinishedGoods,
            getPersistedTotalFinishedGoods(returnedTotalFinishedGoods)
        );

        insertedTotalFinishedGoods = returnedTotalFinishedGoods;
    }

    @Test
    @Transactional
    void createTotalFinishedGoodsWithExistingId() throws Exception {
        // Create the TotalFinishedGoods with an existing ID
        totalFinishedGoods.setId(1L);
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(totalFinishedGoods);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTotalFinishedGoodsMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(totalFinishedGoodsDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TotalFinishedGoods in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodses() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList
        restTotalFinishedGoodsMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(totalFinishedGoods.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTotalFinishedGoodsesWithEagerRelationshipsIsEnabled() throws Exception {
        when(totalFinishedGoodsServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTotalFinishedGoodsMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(totalFinishedGoodsServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTotalFinishedGoodsesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(totalFinishedGoodsServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTotalFinishedGoodsMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(totalFinishedGoodsRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTotalFinishedGoods() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get the totalFinishedGoods
        restTotalFinishedGoodsMockMvc
            .perform(get(ENTITY_API_URL_ID, totalFinishedGoods.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(totalFinishedGoods.getId().intValue()))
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
    void getTotalFinishedGoodsesByIdFiltering() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        Long id = totalFinishedGoods.getId();

        defaultTotalFinishedGoodsFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTotalFinishedGoodsFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTotalFinishedGoodsFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where dataRecordTime equals to
        defaultTotalFinishedGoodsFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where dataRecordTime in
        defaultTotalFinishedGoodsFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where dataRecordTime is not null
        defaultTotalFinishedGoodsFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where dataRecordTime is greater than or equal to
        defaultTotalFinishedGoodsFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where dataRecordTime is less than or equal to
        defaultTotalFinishedGoodsFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where dataRecordTime is less than
        defaultTotalFinishedGoodsFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where dataRecordTime is greater than
        defaultTotalFinishedGoodsFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where resultValue equals to
        defaultTotalFinishedGoodsFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where resultValue in
        defaultTotalFinishedGoodsFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where resultValue is not null
        defaultTotalFinishedGoodsFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where resultValue is greater than or equal to
        defaultTotalFinishedGoodsFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where resultValue is less than or equal to
        defaultTotalFinishedGoodsFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where resultValue is less than
        defaultTotalFinishedGoodsFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where resultValue is greater than
        defaultTotalFinishedGoodsFiltering(
            "resultValue.greaterThan=" + SMALLER_RESULT_VALUE,
            "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where memo equals to
        defaultTotalFinishedGoodsFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where memo in
        defaultTotalFinishedGoodsFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where memo is not null
        defaultTotalFinishedGoodsFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where memo contains
        defaultTotalFinishedGoodsFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where memo does not contain
        defaultTotalFinishedGoodsFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where createdBy equals to
        defaultTotalFinishedGoodsFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where createdBy in
        defaultTotalFinishedGoodsFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where createdBy is not null
        defaultTotalFinishedGoodsFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where createdBy contains
        defaultTotalFinishedGoodsFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where createdBy does not contain
        defaultTotalFinishedGoodsFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where createdDate equals to
        defaultTotalFinishedGoodsFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where createdDate in
        defaultTotalFinishedGoodsFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where createdDate is not null
        defaultTotalFinishedGoodsFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where lastModifiedBy equals to
        defaultTotalFinishedGoodsFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where lastModifiedBy in
        defaultTotalFinishedGoodsFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where lastModifiedBy is not null
        defaultTotalFinishedGoodsFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where lastModifiedBy contains
        defaultTotalFinishedGoodsFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where lastModifiedBy does not contain
        defaultTotalFinishedGoodsFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where lastModifiedDate equals to
        defaultTotalFinishedGoodsFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where lastModifiedDate in
        defaultTotalFinishedGoodsFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        // Get all the totalFinishedGoodsList where lastModifiedDate is not null
        defaultTotalFinishedGoodsFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        totalFinishedGoods.setUom(uom);
        totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);
        Long uomId = uom.getId();
        // Get all the totalFinishedGoodsList where uom equals to uomId
        defaultTotalFinishedGoodsShouldBeFound("uomId.equals=" + uomId);

        // Get all the totalFinishedGoodsList where uom equals to (uomId + 1)
        defaultTotalFinishedGoodsShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllTotalFinishedGoodsesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        totalFinishedGoods.setDashboardSubTopic(dashboardSubTopic);
        totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the totalFinishedGoodsList where dashboardSubTopic equals to dashboardSubTopicId
        defaultTotalFinishedGoodsShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the totalFinishedGoodsList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultTotalFinishedGoodsShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultTotalFinishedGoodsFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTotalFinishedGoodsShouldBeFound(shouldBeFound);
        defaultTotalFinishedGoodsShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTotalFinishedGoodsShouldBeFound(String filter) throws Exception {
        restTotalFinishedGoodsMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(totalFinishedGoods.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restTotalFinishedGoodsMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTotalFinishedGoodsShouldNotBeFound(String filter) throws Exception {
        restTotalFinishedGoodsMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTotalFinishedGoodsMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTotalFinishedGoods() throws Exception {
        // Get the totalFinishedGoods
        restTotalFinishedGoodsMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTotalFinishedGoods() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the totalFinishedGoods
        TotalFinishedGoods updatedTotalFinishedGoods = totalFinishedGoodsRepository.findById(totalFinishedGoods.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTotalFinishedGoods are not directly saved in db
        em.detach(updatedTotalFinishedGoods);
        updatedTotalFinishedGoods
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(updatedTotalFinishedGoods);

        restTotalFinishedGoodsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, totalFinishedGoodsDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(totalFinishedGoodsDTO))
            )
            .andExpect(status().isOk());

        // Validate the TotalFinishedGoods in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTotalFinishedGoodsToMatchAllProperties(updatedTotalFinishedGoods);
    }

    @Test
    @Transactional
    void putNonExistingTotalFinishedGoods() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        totalFinishedGoods.setId(longCount.incrementAndGet());

        // Create the TotalFinishedGoods
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(totalFinishedGoods);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTotalFinishedGoodsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, totalFinishedGoodsDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(totalFinishedGoodsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TotalFinishedGoods in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTotalFinishedGoods() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        totalFinishedGoods.setId(longCount.incrementAndGet());

        // Create the TotalFinishedGoods
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(totalFinishedGoods);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTotalFinishedGoodsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(totalFinishedGoodsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TotalFinishedGoods in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTotalFinishedGoods() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        totalFinishedGoods.setId(longCount.incrementAndGet());

        // Create the TotalFinishedGoods
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(totalFinishedGoods);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTotalFinishedGoodsMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(totalFinishedGoodsDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TotalFinishedGoods in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTotalFinishedGoodsWithPatch() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the totalFinishedGoods using partial update
        TotalFinishedGoods partialUpdatedTotalFinishedGoods = new TotalFinishedGoods();
        partialUpdatedTotalFinishedGoods.setId(totalFinishedGoods.getId());

        partialUpdatedTotalFinishedGoods
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restTotalFinishedGoodsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTotalFinishedGoods.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTotalFinishedGoods))
            )
            .andExpect(status().isOk());

        // Validate the TotalFinishedGoods in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTotalFinishedGoodsUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTotalFinishedGoods, totalFinishedGoods),
            getPersistedTotalFinishedGoods(totalFinishedGoods)
        );
    }

    @Test
    @Transactional
    void fullUpdateTotalFinishedGoodsWithPatch() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the totalFinishedGoods using partial update
        TotalFinishedGoods partialUpdatedTotalFinishedGoods = new TotalFinishedGoods();
        partialUpdatedTotalFinishedGoods.setId(totalFinishedGoods.getId());

        partialUpdatedTotalFinishedGoods
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restTotalFinishedGoodsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTotalFinishedGoods.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTotalFinishedGoods))
            )
            .andExpect(status().isOk());

        // Validate the TotalFinishedGoods in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTotalFinishedGoodsUpdatableFieldsEquals(
            partialUpdatedTotalFinishedGoods,
            getPersistedTotalFinishedGoods(partialUpdatedTotalFinishedGoods)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTotalFinishedGoods() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        totalFinishedGoods.setId(longCount.incrementAndGet());

        // Create the TotalFinishedGoods
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(totalFinishedGoods);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTotalFinishedGoodsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, totalFinishedGoodsDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(totalFinishedGoodsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TotalFinishedGoods in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTotalFinishedGoods() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        totalFinishedGoods.setId(longCount.incrementAndGet());

        // Create the TotalFinishedGoods
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(totalFinishedGoods);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTotalFinishedGoodsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(totalFinishedGoodsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TotalFinishedGoods in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTotalFinishedGoods() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        totalFinishedGoods.setId(longCount.incrementAndGet());

        // Create the TotalFinishedGoods
        TotalFinishedGoodsDTO totalFinishedGoodsDTO = totalFinishedGoodsMapper.toDto(totalFinishedGoods);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTotalFinishedGoodsMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(totalFinishedGoodsDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TotalFinishedGoods in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTotalFinishedGoods() throws Exception {
        // Initialize the database
        insertedTotalFinishedGoods = totalFinishedGoodsRepository.saveAndFlush(totalFinishedGoods);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the totalFinishedGoods
        restTotalFinishedGoodsMockMvc
            .perform(delete(ENTITY_API_URL_ID, totalFinishedGoods.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return totalFinishedGoodsRepository.count();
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

    protected TotalFinishedGoods getPersistedTotalFinishedGoods(TotalFinishedGoods totalFinishedGoods) {
        return totalFinishedGoodsRepository.findById(totalFinishedGoods.getId()).orElseThrow();
    }

    protected void assertPersistedTotalFinishedGoodsToMatchAllProperties(TotalFinishedGoods expectedTotalFinishedGoods) {
        assertTotalFinishedGoodsAllPropertiesEquals(expectedTotalFinishedGoods, getPersistedTotalFinishedGoods(expectedTotalFinishedGoods));
    }

    protected void assertPersistedTotalFinishedGoodsToMatchUpdatableProperties(TotalFinishedGoods expectedTotalFinishedGoods) {
        assertTotalFinishedGoodsAllUpdatablePropertiesEquals(
            expectedTotalFinishedGoods,
            getPersistedTotalFinishedGoods(expectedTotalFinishedGoods)
        );
    }
}
