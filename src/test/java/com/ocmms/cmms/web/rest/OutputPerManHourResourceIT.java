package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OutputPerManHourAsserts.*;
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
import com.ocmms.cmms.domain.OutputPerManHour;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.OutputPerManHourRepository;
import com.ocmms.cmms.service.OutputPerManHourService;
import com.ocmms.cmms.service.dto.OutputPerManHourDTO;
import com.ocmms.cmms.service.mapper.OutputPerManHourMapper;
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
 * Integration tests for the {@link OutputPerManHourResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OutputPerManHourResourceIT {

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

    private static final String ENTITY_API_URL = "/api/output-per-man-hours";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OutputPerManHourRepository outputPerManHourRepository;

    @Mock
    private OutputPerManHourRepository outputPerManHourRepositoryMock;

    @Autowired
    private OutputPerManHourMapper outputPerManHourMapper;

    @Mock
    private OutputPerManHourService outputPerManHourServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOutputPerManHourMockMvc;

    private OutputPerManHour outputPerManHour;

    private OutputPerManHour insertedOutputPerManHour;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OutputPerManHour createEntity() {
        return new OutputPerManHour()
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
    public static OutputPerManHour createUpdatedEntity() {
        return new OutputPerManHour()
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
        outputPerManHour = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOutputPerManHour != null) {
            outputPerManHourRepository.delete(insertedOutputPerManHour);
            insertedOutputPerManHour = null;
        }
    }

    @Test
    @Transactional
    void createOutputPerManHour() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OutputPerManHour
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(outputPerManHour);
        var returnedOutputPerManHourDTO = om.readValue(
            restOutputPerManHourMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(outputPerManHourDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OutputPerManHourDTO.class
        );

        // Validate the OutputPerManHour in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOutputPerManHour = outputPerManHourMapper.toEntity(returnedOutputPerManHourDTO);
        assertOutputPerManHourUpdatableFieldsEquals(returnedOutputPerManHour, getPersistedOutputPerManHour(returnedOutputPerManHour));

        insertedOutputPerManHour = returnedOutputPerManHour;
    }

    @Test
    @Transactional
    void createOutputPerManHourWithExistingId() throws Exception {
        // Create the OutputPerManHour with an existing ID
        outputPerManHour.setId(1L);
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(outputPerManHour);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOutputPerManHourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(outputPerManHourDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OutputPerManHour in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllOutputPerManHours() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList
        restOutputPerManHourMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(outputPerManHour.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOutputPerManHoursWithEagerRelationshipsIsEnabled() throws Exception {
        when(outputPerManHourServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOutputPerManHourMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(outputPerManHourServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOutputPerManHoursWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(outputPerManHourServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOutputPerManHourMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(outputPerManHourRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOutputPerManHour() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get the outputPerManHour
        restOutputPerManHourMockMvc
            .perform(get(ENTITY_API_URL_ID, outputPerManHour.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(outputPerManHour.getId().intValue()))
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
    void getOutputPerManHoursByIdFiltering() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        Long id = outputPerManHour.getId();

        defaultOutputPerManHourFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOutputPerManHourFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOutputPerManHourFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where dataRecordTime equals to
        defaultOutputPerManHourFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where dataRecordTime in
        defaultOutputPerManHourFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where dataRecordTime is not null
        defaultOutputPerManHourFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where dataRecordTime is greater than or equal to
        defaultOutputPerManHourFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where dataRecordTime is less than or equal to
        defaultOutputPerManHourFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where dataRecordTime is less than
        defaultOutputPerManHourFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where dataRecordTime is greater than
        defaultOutputPerManHourFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where resultValue equals to
        defaultOutputPerManHourFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where resultValue in
        defaultOutputPerManHourFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where resultValue is not null
        defaultOutputPerManHourFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where resultValue is greater than or equal to
        defaultOutputPerManHourFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where resultValue is less than or equal to
        defaultOutputPerManHourFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where resultValue is less than
        defaultOutputPerManHourFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where resultValue is greater than
        defaultOutputPerManHourFiltering(
            "resultValue.greaterThan=" + SMALLER_RESULT_VALUE,
            "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where memo equals to
        defaultOutputPerManHourFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where memo in
        defaultOutputPerManHourFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where memo is not null
        defaultOutputPerManHourFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where memo contains
        defaultOutputPerManHourFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where memo does not contain
        defaultOutputPerManHourFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where createdBy equals to
        defaultOutputPerManHourFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where createdBy in
        defaultOutputPerManHourFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where createdBy is not null
        defaultOutputPerManHourFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where createdBy contains
        defaultOutputPerManHourFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where createdBy does not contain
        defaultOutputPerManHourFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where createdDate equals to
        defaultOutputPerManHourFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where createdDate in
        defaultOutputPerManHourFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where createdDate is not null
        defaultOutputPerManHourFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where lastModifiedBy equals to
        defaultOutputPerManHourFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where lastModifiedBy in
        defaultOutputPerManHourFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where lastModifiedBy is not null
        defaultOutputPerManHourFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where lastModifiedBy contains
        defaultOutputPerManHourFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where lastModifiedBy does not contain
        defaultOutputPerManHourFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where lastModifiedDate equals to
        defaultOutputPerManHourFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where lastModifiedDate in
        defaultOutputPerManHourFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        // Get all the outputPerManHourList where lastModifiedDate is not null
        defaultOutputPerManHourFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            outputPerManHourRepository.saveAndFlush(outputPerManHour);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        outputPerManHour.setUom(uom);
        outputPerManHourRepository.saveAndFlush(outputPerManHour);
        Long uomId = uom.getId();
        // Get all the outputPerManHourList where uom equals to uomId
        defaultOutputPerManHourShouldBeFound("uomId.equals=" + uomId);

        // Get all the outputPerManHourList where uom equals to (uomId + 1)
        defaultOutputPerManHourShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllOutputPerManHoursByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            outputPerManHourRepository.saveAndFlush(outputPerManHour);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        outputPerManHour.setDashboardSubTopic(dashboardSubTopic);
        outputPerManHourRepository.saveAndFlush(outputPerManHour);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the outputPerManHourList where dashboardSubTopic equals to dashboardSubTopicId
        defaultOutputPerManHourShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the outputPerManHourList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultOutputPerManHourShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultOutputPerManHourFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOutputPerManHourShouldBeFound(shouldBeFound);
        defaultOutputPerManHourShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOutputPerManHourShouldBeFound(String filter) throws Exception {
        restOutputPerManHourMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(outputPerManHour.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restOutputPerManHourMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOutputPerManHourShouldNotBeFound(String filter) throws Exception {
        restOutputPerManHourMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOutputPerManHourMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOutputPerManHour() throws Exception {
        // Get the outputPerManHour
        restOutputPerManHourMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOutputPerManHour() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the outputPerManHour
        OutputPerManHour updatedOutputPerManHour = outputPerManHourRepository.findById(outputPerManHour.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOutputPerManHour are not directly saved in db
        em.detach(updatedOutputPerManHour);
        updatedOutputPerManHour
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(updatedOutputPerManHour);

        restOutputPerManHourMockMvc
            .perform(
                put(ENTITY_API_URL_ID, outputPerManHourDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(outputPerManHourDTO))
            )
            .andExpect(status().isOk());

        // Validate the OutputPerManHour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOutputPerManHourToMatchAllProperties(updatedOutputPerManHour);
    }

    @Test
    @Transactional
    void putNonExistingOutputPerManHour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        outputPerManHour.setId(longCount.incrementAndGet());

        // Create the OutputPerManHour
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(outputPerManHour);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOutputPerManHourMockMvc
            .perform(
                put(ENTITY_API_URL_ID, outputPerManHourDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(outputPerManHourDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OutputPerManHour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOutputPerManHour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        outputPerManHour.setId(longCount.incrementAndGet());

        // Create the OutputPerManHour
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(outputPerManHour);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOutputPerManHourMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(outputPerManHourDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OutputPerManHour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOutputPerManHour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        outputPerManHour.setId(longCount.incrementAndGet());

        // Create the OutputPerManHour
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(outputPerManHour);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOutputPerManHourMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(outputPerManHourDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OutputPerManHour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOutputPerManHourWithPatch() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the outputPerManHour using partial update
        OutputPerManHour partialUpdatedOutputPerManHour = new OutputPerManHour();
        partialUpdatedOutputPerManHour.setId(outputPerManHour.getId());

        partialUpdatedOutputPerManHour
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOutputPerManHourMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOutputPerManHour.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOutputPerManHour))
            )
            .andExpect(status().isOk());

        // Validate the OutputPerManHour in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOutputPerManHourUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOutputPerManHour, outputPerManHour),
            getPersistedOutputPerManHour(outputPerManHour)
        );
    }

    @Test
    @Transactional
    void fullUpdateOutputPerManHourWithPatch() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the outputPerManHour using partial update
        OutputPerManHour partialUpdatedOutputPerManHour = new OutputPerManHour();
        partialUpdatedOutputPerManHour.setId(outputPerManHour.getId());

        partialUpdatedOutputPerManHour
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOutputPerManHourMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOutputPerManHour.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOutputPerManHour))
            )
            .andExpect(status().isOk());

        // Validate the OutputPerManHour in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOutputPerManHourUpdatableFieldsEquals(
            partialUpdatedOutputPerManHour,
            getPersistedOutputPerManHour(partialUpdatedOutputPerManHour)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOutputPerManHour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        outputPerManHour.setId(longCount.incrementAndGet());

        // Create the OutputPerManHour
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(outputPerManHour);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOutputPerManHourMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, outputPerManHourDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(outputPerManHourDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OutputPerManHour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOutputPerManHour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        outputPerManHour.setId(longCount.incrementAndGet());

        // Create the OutputPerManHour
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(outputPerManHour);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOutputPerManHourMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(outputPerManHourDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OutputPerManHour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOutputPerManHour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        outputPerManHour.setId(longCount.incrementAndGet());

        // Create the OutputPerManHour
        OutputPerManHourDTO outputPerManHourDTO = outputPerManHourMapper.toDto(outputPerManHour);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOutputPerManHourMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(outputPerManHourDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OutputPerManHour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOutputPerManHour() throws Exception {
        // Initialize the database
        insertedOutputPerManHour = outputPerManHourRepository.saveAndFlush(outputPerManHour);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the outputPerManHour
        restOutputPerManHourMockMvc
            .perform(delete(ENTITY_API_URL_ID, outputPerManHour.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return outputPerManHourRepository.count();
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

    protected OutputPerManHour getPersistedOutputPerManHour(OutputPerManHour outputPerManHour) {
        return outputPerManHourRepository.findById(outputPerManHour.getId()).orElseThrow();
    }

    protected void assertPersistedOutputPerManHourToMatchAllProperties(OutputPerManHour expectedOutputPerManHour) {
        assertOutputPerManHourAllPropertiesEquals(expectedOutputPerManHour, getPersistedOutputPerManHour(expectedOutputPerManHour));
    }

    protected void assertPersistedOutputPerManHourToMatchUpdatableProperties(OutputPerManHour expectedOutputPerManHour) {
        assertOutputPerManHourAllUpdatablePropertiesEquals(
            expectedOutputPerManHour,
            getPersistedOutputPerManHour(expectedOutputPerManHour)
        );
    }
}
