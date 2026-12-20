package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OnStreamFactorAsserts.*;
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
import com.ocmms.cmms.domain.OnStreamFactor;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.OnStreamFactorRepository;
import com.ocmms.cmms.service.OnStreamFactorService;
import com.ocmms.cmms.service.dto.OnStreamFactorDTO;
import com.ocmms.cmms.service.mapper.OnStreamFactorMapper;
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
 * Integration tests for the {@link OnStreamFactorResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OnStreamFactorResourceIT {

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

    private static final String ENTITY_API_URL = "/api/on-stream-factors";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OnStreamFactorRepository onStreamFactorRepository;

    @Mock
    private OnStreamFactorRepository onStreamFactorRepositoryMock;

    @Autowired
    private OnStreamFactorMapper onStreamFactorMapper;

    @Mock
    private OnStreamFactorService onStreamFactorServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOnStreamFactorMockMvc;

    private OnStreamFactor onStreamFactor;

    private OnStreamFactor insertedOnStreamFactor;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OnStreamFactor createEntity() {
        return new OnStreamFactor()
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
    public static OnStreamFactor createUpdatedEntity() {
        return new OnStreamFactor()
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
        onStreamFactor = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOnStreamFactor != null) {
            onStreamFactorRepository.delete(insertedOnStreamFactor);
            insertedOnStreamFactor = null;
        }
    }

    @Test
    @Transactional
    void createOnStreamFactor() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OnStreamFactor
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(onStreamFactor);
        var returnedOnStreamFactorDTO = om.readValue(
            restOnStreamFactorMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(onStreamFactorDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OnStreamFactorDTO.class
        );

        // Validate the OnStreamFactor in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOnStreamFactor = onStreamFactorMapper.toEntity(returnedOnStreamFactorDTO);
        assertOnStreamFactorUpdatableFieldsEquals(returnedOnStreamFactor, getPersistedOnStreamFactor(returnedOnStreamFactor));

        insertedOnStreamFactor = returnedOnStreamFactor;
    }

    @Test
    @Transactional
    void createOnStreamFactorWithExistingId() throws Exception {
        // Create the OnStreamFactor with an existing ID
        onStreamFactor.setId(1L);
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(onStreamFactor);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOnStreamFactorMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(onStreamFactorDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OnStreamFactor in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllOnStreamFactors() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList
        restOnStreamFactorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(onStreamFactor.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOnStreamFactorsWithEagerRelationshipsIsEnabled() throws Exception {
        when(onStreamFactorServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOnStreamFactorMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(onStreamFactorServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOnStreamFactorsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(onStreamFactorServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOnStreamFactorMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(onStreamFactorRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOnStreamFactor() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get the onStreamFactor
        restOnStreamFactorMockMvc
            .perform(get(ENTITY_API_URL_ID, onStreamFactor.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(onStreamFactor.getId().intValue()))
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
    void getOnStreamFactorsByIdFiltering() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        Long id = onStreamFactor.getId();

        defaultOnStreamFactorFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOnStreamFactorFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOnStreamFactorFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where dataRecordTime equals to
        defaultOnStreamFactorFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where dataRecordTime in
        defaultOnStreamFactorFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where dataRecordTime is not null
        defaultOnStreamFactorFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where dataRecordTime is greater than or equal to
        defaultOnStreamFactorFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where dataRecordTime is less than or equal to
        defaultOnStreamFactorFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where dataRecordTime is less than
        defaultOnStreamFactorFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where dataRecordTime is greater than
        defaultOnStreamFactorFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where resultValue equals to
        defaultOnStreamFactorFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where resultValue in
        defaultOnStreamFactorFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where resultValue is not null
        defaultOnStreamFactorFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where resultValue is greater than or equal to
        defaultOnStreamFactorFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where resultValue is less than or equal to
        defaultOnStreamFactorFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where resultValue is less than
        defaultOnStreamFactorFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where resultValue is greater than
        defaultOnStreamFactorFiltering(
            "resultValue.greaterThan=" + SMALLER_RESULT_VALUE,
            "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where memo equals to
        defaultOnStreamFactorFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where memo in
        defaultOnStreamFactorFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where memo is not null
        defaultOnStreamFactorFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where memo contains
        defaultOnStreamFactorFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where memo does not contain
        defaultOnStreamFactorFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where createdBy equals to
        defaultOnStreamFactorFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where createdBy in
        defaultOnStreamFactorFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where createdBy is not null
        defaultOnStreamFactorFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where createdBy contains
        defaultOnStreamFactorFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where createdBy does not contain
        defaultOnStreamFactorFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where createdDate equals to
        defaultOnStreamFactorFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where createdDate in
        defaultOnStreamFactorFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where createdDate is not null
        defaultOnStreamFactorFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where lastModifiedBy equals to
        defaultOnStreamFactorFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where lastModifiedBy in
        defaultOnStreamFactorFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where lastModifiedBy is not null
        defaultOnStreamFactorFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where lastModifiedBy contains
        defaultOnStreamFactorFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where lastModifiedBy does not contain
        defaultOnStreamFactorFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where lastModifiedDate equals to
        defaultOnStreamFactorFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where lastModifiedDate in
        defaultOnStreamFactorFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        // Get all the onStreamFactorList where lastModifiedDate is not null
        defaultOnStreamFactorFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            onStreamFactorRepository.saveAndFlush(onStreamFactor);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        onStreamFactor.setUom(uom);
        onStreamFactorRepository.saveAndFlush(onStreamFactor);
        Long uomId = uom.getId();
        // Get all the onStreamFactorList where uom equals to uomId
        defaultOnStreamFactorShouldBeFound("uomId.equals=" + uomId);

        // Get all the onStreamFactorList where uom equals to (uomId + 1)
        defaultOnStreamFactorShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllOnStreamFactorsByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            onStreamFactorRepository.saveAndFlush(onStreamFactor);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        onStreamFactor.setDashboardSubTopic(dashboardSubTopic);
        onStreamFactorRepository.saveAndFlush(onStreamFactor);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the onStreamFactorList where dashboardSubTopic equals to dashboardSubTopicId
        defaultOnStreamFactorShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the onStreamFactorList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultOnStreamFactorShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultOnStreamFactorFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOnStreamFactorShouldBeFound(shouldBeFound);
        defaultOnStreamFactorShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOnStreamFactorShouldBeFound(String filter) throws Exception {
        restOnStreamFactorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(onStreamFactor.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restOnStreamFactorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOnStreamFactorShouldNotBeFound(String filter) throws Exception {
        restOnStreamFactorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOnStreamFactorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOnStreamFactor() throws Exception {
        // Get the onStreamFactor
        restOnStreamFactorMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOnStreamFactor() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the onStreamFactor
        OnStreamFactor updatedOnStreamFactor = onStreamFactorRepository.findById(onStreamFactor.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOnStreamFactor are not directly saved in db
        em.detach(updatedOnStreamFactor);
        updatedOnStreamFactor
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(updatedOnStreamFactor);

        restOnStreamFactorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, onStreamFactorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(onStreamFactorDTO))
            )
            .andExpect(status().isOk());

        // Validate the OnStreamFactor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOnStreamFactorToMatchAllProperties(updatedOnStreamFactor);
    }

    @Test
    @Transactional
    void putNonExistingOnStreamFactor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onStreamFactor.setId(longCount.incrementAndGet());

        // Create the OnStreamFactor
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(onStreamFactor);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOnStreamFactorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, onStreamFactorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(onStreamFactorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OnStreamFactor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOnStreamFactor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onStreamFactor.setId(longCount.incrementAndGet());

        // Create the OnStreamFactor
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(onStreamFactor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOnStreamFactorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(onStreamFactorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OnStreamFactor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOnStreamFactor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onStreamFactor.setId(longCount.incrementAndGet());

        // Create the OnStreamFactor
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(onStreamFactor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOnStreamFactorMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(onStreamFactorDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OnStreamFactor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOnStreamFactorWithPatch() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the onStreamFactor using partial update
        OnStreamFactor partialUpdatedOnStreamFactor = new OnStreamFactor();
        partialUpdatedOnStreamFactor.setId(onStreamFactor.getId());

        partialUpdatedOnStreamFactor.memo(UPDATED_MEMO).createdDate(UPDATED_CREATED_DATE);

        restOnStreamFactorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOnStreamFactor.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOnStreamFactor))
            )
            .andExpect(status().isOk());

        // Validate the OnStreamFactor in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOnStreamFactorUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOnStreamFactor, onStreamFactor),
            getPersistedOnStreamFactor(onStreamFactor)
        );
    }

    @Test
    @Transactional
    void fullUpdateOnStreamFactorWithPatch() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the onStreamFactor using partial update
        OnStreamFactor partialUpdatedOnStreamFactor = new OnStreamFactor();
        partialUpdatedOnStreamFactor.setId(onStreamFactor.getId());

        partialUpdatedOnStreamFactor
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOnStreamFactorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOnStreamFactor.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOnStreamFactor))
            )
            .andExpect(status().isOk());

        // Validate the OnStreamFactor in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOnStreamFactorUpdatableFieldsEquals(partialUpdatedOnStreamFactor, getPersistedOnStreamFactor(partialUpdatedOnStreamFactor));
    }

    @Test
    @Transactional
    void patchNonExistingOnStreamFactor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onStreamFactor.setId(longCount.incrementAndGet());

        // Create the OnStreamFactor
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(onStreamFactor);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOnStreamFactorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, onStreamFactorDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(onStreamFactorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OnStreamFactor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOnStreamFactor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onStreamFactor.setId(longCount.incrementAndGet());

        // Create the OnStreamFactor
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(onStreamFactor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOnStreamFactorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(onStreamFactorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OnStreamFactor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOnStreamFactor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onStreamFactor.setId(longCount.incrementAndGet());

        // Create the OnStreamFactor
        OnStreamFactorDTO onStreamFactorDTO = onStreamFactorMapper.toDto(onStreamFactor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOnStreamFactorMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(onStreamFactorDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OnStreamFactor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOnStreamFactor() throws Exception {
        // Initialize the database
        insertedOnStreamFactor = onStreamFactorRepository.saveAndFlush(onStreamFactor);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the onStreamFactor
        restOnStreamFactorMockMvc
            .perform(delete(ENTITY_API_URL_ID, onStreamFactor.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return onStreamFactorRepository.count();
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

    protected OnStreamFactor getPersistedOnStreamFactor(OnStreamFactor onStreamFactor) {
        return onStreamFactorRepository.findById(onStreamFactor.getId()).orElseThrow();
    }

    protected void assertPersistedOnStreamFactorToMatchAllProperties(OnStreamFactor expectedOnStreamFactor) {
        assertOnStreamFactorAllPropertiesEquals(expectedOnStreamFactor, getPersistedOnStreamFactor(expectedOnStreamFactor));
    }

    protected void assertPersistedOnStreamFactorToMatchUpdatableProperties(OnStreamFactor expectedOnStreamFactor) {
        assertOnStreamFactorAllUpdatablePropertiesEquals(expectedOnStreamFactor, getPersistedOnStreamFactor(expectedOnStreamFactor));
    }
}
