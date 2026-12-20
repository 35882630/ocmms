package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.EhssRateAsserts.*;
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
import com.ocmms.cmms.domain.EhssRate;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.EhssRateRepository;
import com.ocmms.cmms.service.EhssRateService;
import com.ocmms.cmms.service.dto.EhssRateDTO;
import com.ocmms.cmms.service.mapper.EhssRateMapper;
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
 * Integration tests for the {@link EhssRateResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class EhssRateResourceIT {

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

    private static final String ENTITY_API_URL = "/api/ehss-rates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EhssRateRepository ehssRateRepository;

    @Mock
    private EhssRateRepository ehssRateRepositoryMock;

    @Autowired
    private EhssRateMapper ehssRateMapper;

    @Mock
    private EhssRateService ehssRateServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEhssRateMockMvc;

    private EhssRate ehssRate;

    private EhssRate insertedEhssRate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EhssRate createEntity() {
        return new EhssRate()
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
    public static EhssRate createUpdatedEntity() {
        return new EhssRate()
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
        ehssRate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEhssRate != null) {
            ehssRateRepository.delete(insertedEhssRate);
            insertedEhssRate = null;
        }
    }

    @Test
    @Transactional
    void createEhssRate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EhssRate
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(ehssRate);
        var returnedEhssRateDTO = om.readValue(
            restEhssRateMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ehssRateDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EhssRateDTO.class
        );

        // Validate the EhssRate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEhssRate = ehssRateMapper.toEntity(returnedEhssRateDTO);
        assertEhssRateUpdatableFieldsEquals(returnedEhssRate, getPersistedEhssRate(returnedEhssRate));

        insertedEhssRate = returnedEhssRate;
    }

    @Test
    @Transactional
    void createEhssRateWithExistingId() throws Exception {
        // Create the EhssRate with an existing ID
        ehssRate.setId(1L);
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(ehssRate);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEhssRateMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ehssRateDTO)))
            .andExpect(status().isBadRequest());

        // Validate the EhssRate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEhssRates() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList
        restEhssRateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ehssRate.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEhssRatesWithEagerRelationshipsIsEnabled() throws Exception {
        when(ehssRateServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEhssRateMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(ehssRateServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEhssRatesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(ehssRateServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEhssRateMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(ehssRateRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getEhssRate() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get the ehssRate
        restEhssRateMockMvc
            .perform(get(ENTITY_API_URL_ID, ehssRate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ehssRate.getId().intValue()))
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
    void getEhssRatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        Long id = ehssRate.getId();

        defaultEhssRateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultEhssRateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultEhssRateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEhssRatesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where dataRecordTime equals to
        defaultEhssRateFiltering("dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME, "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME);
    }

    @Test
    @Transactional
    void getAllEhssRatesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where dataRecordTime in
        defaultEhssRateFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where dataRecordTime is not null
        defaultEhssRateFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssRatesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where dataRecordTime is greater than or equal to
        defaultEhssRateFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where dataRecordTime is less than or equal to
        defaultEhssRateFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where dataRecordTime is less than
        defaultEhssRateFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where dataRecordTime is greater than
        defaultEhssRateFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where resultValue equals to
        defaultEhssRateFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllEhssRatesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where resultValue in
        defaultEhssRateFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where resultValue is not null
        defaultEhssRateFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssRatesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where resultValue is greater than or equal to
        defaultEhssRateFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where resultValue is less than or equal to
        defaultEhssRateFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where resultValue is less than
        defaultEhssRateFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllEhssRatesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where resultValue is greater than
        defaultEhssRateFiltering("resultValue.greaterThan=" + SMALLER_RESULT_VALUE, "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllEhssRatesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where memo equals to
        defaultEhssRateFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEhssRatesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where memo in
        defaultEhssRateFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEhssRatesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where memo is not null
        defaultEhssRateFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssRatesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where memo contains
        defaultEhssRateFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEhssRatesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where memo does not contain
        defaultEhssRateFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllEhssRatesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where createdBy equals to
        defaultEhssRateFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEhssRatesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where createdBy in
        defaultEhssRateFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEhssRatesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where createdBy is not null
        defaultEhssRateFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssRatesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where createdBy contains
        defaultEhssRateFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEhssRatesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where createdBy does not contain
        defaultEhssRateFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEhssRatesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where createdDate equals to
        defaultEhssRateFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllEhssRatesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where createdDate in
        defaultEhssRateFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where createdDate is not null
        defaultEhssRateFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssRatesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where lastModifiedBy equals to
        defaultEhssRateFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllEhssRatesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where lastModifiedBy in
        defaultEhssRateFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where lastModifiedBy is not null
        defaultEhssRateFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssRatesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where lastModifiedBy contains
        defaultEhssRateFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where lastModifiedBy does not contain
        defaultEhssRateFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where lastModifiedDate equals to
        defaultEhssRateFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where lastModifiedDate in
        defaultEhssRateFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEhssRatesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        // Get all the ehssRateList where lastModifiedDate is not null
        defaultEhssRateFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssRatesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            ehssRateRepository.saveAndFlush(ehssRate);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        ehssRate.setUom(uom);
        ehssRateRepository.saveAndFlush(ehssRate);
        Long uomId = uom.getId();
        // Get all the ehssRateList where uom equals to uomId
        defaultEhssRateShouldBeFound("uomId.equals=" + uomId);

        // Get all the ehssRateList where uom equals to (uomId + 1)
        defaultEhssRateShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllEhssRatesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            ehssRateRepository.saveAndFlush(ehssRate);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        ehssRate.setDashboardSubTopic(dashboardSubTopic);
        ehssRateRepository.saveAndFlush(ehssRate);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the ehssRateList where dashboardSubTopic equals to dashboardSubTopicId
        defaultEhssRateShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the ehssRateList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultEhssRateShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultEhssRateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultEhssRateShouldBeFound(shouldBeFound);
        defaultEhssRateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEhssRateShouldBeFound(String filter) throws Exception {
        restEhssRateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ehssRate.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restEhssRateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEhssRateShouldNotBeFound(String filter) throws Exception {
        restEhssRateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEhssRateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEhssRate() throws Exception {
        // Get the ehssRate
        restEhssRateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEhssRate() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ehssRate
        EhssRate updatedEhssRate = ehssRateRepository.findById(ehssRate.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEhssRate are not directly saved in db
        em.detach(updatedEhssRate);
        updatedEhssRate
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(updatedEhssRate);

        restEhssRateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ehssRateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ehssRateDTO))
            )
            .andExpect(status().isOk());

        // Validate the EhssRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEhssRateToMatchAllProperties(updatedEhssRate);
    }

    @Test
    @Transactional
    void putNonExistingEhssRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssRate.setId(longCount.incrementAndGet());

        // Create the EhssRate
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(ehssRate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEhssRateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ehssRateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ehssRateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EhssRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEhssRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssRate.setId(longCount.incrementAndGet());

        // Create the EhssRate
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(ehssRate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEhssRateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ehssRateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EhssRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEhssRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssRate.setId(longCount.incrementAndGet());

        // Create the EhssRate
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(ehssRate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEhssRateMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ehssRateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EhssRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEhssRateWithPatch() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ehssRate using partial update
        EhssRate partialUpdatedEhssRate = new EhssRate();
        partialUpdatedEhssRate.setId(ehssRate.getId());

        partialUpdatedEhssRate.dataRecordTime(UPDATED_DATA_RECORD_TIME).memo(UPDATED_MEMO).lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEhssRateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEhssRate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEhssRate))
            )
            .andExpect(status().isOk());

        // Validate the EhssRate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEhssRateUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedEhssRate, ehssRate), getPersistedEhssRate(ehssRate));
    }

    @Test
    @Transactional
    void fullUpdateEhssRateWithPatch() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ehssRate using partial update
        EhssRate partialUpdatedEhssRate = new EhssRate();
        partialUpdatedEhssRate.setId(ehssRate.getId());

        partialUpdatedEhssRate
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEhssRateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEhssRate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEhssRate))
            )
            .andExpect(status().isOk());

        // Validate the EhssRate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEhssRateUpdatableFieldsEquals(partialUpdatedEhssRate, getPersistedEhssRate(partialUpdatedEhssRate));
    }

    @Test
    @Transactional
    void patchNonExistingEhssRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssRate.setId(longCount.incrementAndGet());

        // Create the EhssRate
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(ehssRate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEhssRateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ehssRateDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ehssRateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EhssRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEhssRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssRate.setId(longCount.incrementAndGet());

        // Create the EhssRate
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(ehssRate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEhssRateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ehssRateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EhssRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEhssRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssRate.setId(longCount.incrementAndGet());

        // Create the EhssRate
        EhssRateDTO ehssRateDTO = ehssRateMapper.toDto(ehssRate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEhssRateMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(ehssRateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EhssRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEhssRate() throws Exception {
        // Initialize the database
        insertedEhssRate = ehssRateRepository.saveAndFlush(ehssRate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the ehssRate
        restEhssRateMockMvc
            .perform(delete(ENTITY_API_URL_ID, ehssRate.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return ehssRateRepository.count();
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

    protected EhssRate getPersistedEhssRate(EhssRate ehssRate) {
        return ehssRateRepository.findById(ehssRate.getId()).orElseThrow();
    }

    protected void assertPersistedEhssRateToMatchAllProperties(EhssRate expectedEhssRate) {
        assertEhssRateAllPropertiesEquals(expectedEhssRate, getPersistedEhssRate(expectedEhssRate));
    }

    protected void assertPersistedEhssRateToMatchUpdatableProperties(EhssRate expectedEhssRate) {
        assertEhssRateAllUpdatablePropertiesEquals(expectedEhssRate, getPersistedEhssRate(expectedEhssRate));
    }
}
