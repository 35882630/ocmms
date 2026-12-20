package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.QualityIssueAsserts.*;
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
import com.ocmms.cmms.domain.QualityIssue;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.QualityIssueRepository;
import com.ocmms.cmms.service.QualityIssueService;
import com.ocmms.cmms.service.dto.QualityIssueDTO;
import com.ocmms.cmms.service.mapper.QualityIssueMapper;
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
 * Integration tests for the {@link QualityIssueResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class QualityIssueResourceIT {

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

    private static final String ENTITY_API_URL = "/api/quality-issues";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private QualityIssueRepository qualityIssueRepository;

    @Mock
    private QualityIssueRepository qualityIssueRepositoryMock;

    @Autowired
    private QualityIssueMapper qualityIssueMapper;

    @Mock
    private QualityIssueService qualityIssueServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restQualityIssueMockMvc;

    private QualityIssue qualityIssue;

    private QualityIssue insertedQualityIssue;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static QualityIssue createEntity() {
        return new QualityIssue()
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
    public static QualityIssue createUpdatedEntity() {
        return new QualityIssue()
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
        qualityIssue = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedQualityIssue != null) {
            qualityIssueRepository.delete(insertedQualityIssue);
            insertedQualityIssue = null;
        }
    }

    @Test
    @Transactional
    void createQualityIssue() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the QualityIssue
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(qualityIssue);
        var returnedQualityIssueDTO = om.readValue(
            restQualityIssueMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(qualityIssueDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            QualityIssueDTO.class
        );

        // Validate the QualityIssue in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedQualityIssue = qualityIssueMapper.toEntity(returnedQualityIssueDTO);
        assertQualityIssueUpdatableFieldsEquals(returnedQualityIssue, getPersistedQualityIssue(returnedQualityIssue));

        insertedQualityIssue = returnedQualityIssue;
    }

    @Test
    @Transactional
    void createQualityIssueWithExistingId() throws Exception {
        // Create the QualityIssue with an existing ID
        qualityIssue.setId(1L);
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(qualityIssue);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restQualityIssueMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(qualityIssueDTO)))
            .andExpect(status().isBadRequest());

        // Validate the QualityIssue in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllQualityIssues() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList
        restQualityIssueMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(qualityIssue.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllQualityIssuesWithEagerRelationshipsIsEnabled() throws Exception {
        when(qualityIssueServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restQualityIssueMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(qualityIssueServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllQualityIssuesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(qualityIssueServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restQualityIssueMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(qualityIssueRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getQualityIssue() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get the qualityIssue
        restQualityIssueMockMvc
            .perform(get(ENTITY_API_URL_ID, qualityIssue.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(qualityIssue.getId().intValue()))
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
    void getQualityIssuesByIdFiltering() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        Long id = qualityIssue.getId();

        defaultQualityIssueFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultQualityIssueFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultQualityIssueFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where dataRecordTime equals to
        defaultQualityIssueFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where dataRecordTime in
        defaultQualityIssueFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where dataRecordTime is not null
        defaultQualityIssueFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityIssuesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where dataRecordTime is greater than or equal to
        defaultQualityIssueFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where dataRecordTime is less than or equal to
        defaultQualityIssueFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where dataRecordTime is less than
        defaultQualityIssueFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where dataRecordTime is greater than
        defaultQualityIssueFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where resultValue equals to
        defaultQualityIssueFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where resultValue in
        defaultQualityIssueFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where resultValue is not null
        defaultQualityIssueFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityIssuesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where resultValue is greater than or equal to
        defaultQualityIssueFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where resultValue is less than or equal to
        defaultQualityIssueFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where resultValue is less than
        defaultQualityIssueFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where resultValue is greater than
        defaultQualityIssueFiltering("resultValue.greaterThan=" + SMALLER_RESULT_VALUE, "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where memo equals to
        defaultQualityIssueFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where memo in
        defaultQualityIssueFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where memo is not null
        defaultQualityIssueFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityIssuesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where memo contains
        defaultQualityIssueFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where memo does not contain
        defaultQualityIssueFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where createdBy equals to
        defaultQualityIssueFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where createdBy in
        defaultQualityIssueFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where createdBy is not null
        defaultQualityIssueFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityIssuesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where createdBy contains
        defaultQualityIssueFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where createdBy does not contain
        defaultQualityIssueFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where createdDate equals to
        defaultQualityIssueFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllQualityIssuesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where createdDate in
        defaultQualityIssueFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where createdDate is not null
        defaultQualityIssueFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityIssuesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where lastModifiedBy equals to
        defaultQualityIssueFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where lastModifiedBy in
        defaultQualityIssueFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where lastModifiedBy is not null
        defaultQualityIssueFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityIssuesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where lastModifiedBy contains
        defaultQualityIssueFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where lastModifiedBy does not contain
        defaultQualityIssueFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where lastModifiedDate equals to
        defaultQualityIssueFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where lastModifiedDate in
        defaultQualityIssueFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllQualityIssuesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        // Get all the qualityIssueList where lastModifiedDate is not null
        defaultQualityIssueFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityIssuesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            qualityIssueRepository.saveAndFlush(qualityIssue);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        qualityIssue.setUom(uom);
        qualityIssueRepository.saveAndFlush(qualityIssue);
        Long uomId = uom.getId();
        // Get all the qualityIssueList where uom equals to uomId
        defaultQualityIssueShouldBeFound("uomId.equals=" + uomId);

        // Get all the qualityIssueList where uom equals to (uomId + 1)
        defaultQualityIssueShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllQualityIssuesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            qualityIssueRepository.saveAndFlush(qualityIssue);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        qualityIssue.setDashboardSubTopic(dashboardSubTopic);
        qualityIssueRepository.saveAndFlush(qualityIssue);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the qualityIssueList where dashboardSubTopic equals to dashboardSubTopicId
        defaultQualityIssueShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the qualityIssueList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultQualityIssueShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultQualityIssueFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultQualityIssueShouldBeFound(shouldBeFound);
        defaultQualityIssueShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultQualityIssueShouldBeFound(String filter) throws Exception {
        restQualityIssueMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(qualityIssue.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restQualityIssueMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultQualityIssueShouldNotBeFound(String filter) throws Exception {
        restQualityIssueMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restQualityIssueMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingQualityIssue() throws Exception {
        // Get the qualityIssue
        restQualityIssueMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingQualityIssue() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the qualityIssue
        QualityIssue updatedQualityIssue = qualityIssueRepository.findById(qualityIssue.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedQualityIssue are not directly saved in db
        em.detach(updatedQualityIssue);
        updatedQualityIssue
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(updatedQualityIssue);

        restQualityIssueMockMvc
            .perform(
                put(ENTITY_API_URL_ID, qualityIssueDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(qualityIssueDTO))
            )
            .andExpect(status().isOk());

        // Validate the QualityIssue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedQualityIssueToMatchAllProperties(updatedQualityIssue);
    }

    @Test
    @Transactional
    void putNonExistingQualityIssue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityIssue.setId(longCount.incrementAndGet());

        // Create the QualityIssue
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(qualityIssue);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restQualityIssueMockMvc
            .perform(
                put(ENTITY_API_URL_ID, qualityIssueDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(qualityIssueDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the QualityIssue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchQualityIssue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityIssue.setId(longCount.incrementAndGet());

        // Create the QualityIssue
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(qualityIssue);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restQualityIssueMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(qualityIssueDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the QualityIssue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamQualityIssue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityIssue.setId(longCount.incrementAndGet());

        // Create the QualityIssue
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(qualityIssue);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restQualityIssueMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(qualityIssueDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the QualityIssue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateQualityIssueWithPatch() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the qualityIssue using partial update
        QualityIssue partialUpdatedQualityIssue = new QualityIssue();
        partialUpdatedQualityIssue.setId(qualityIssue.getId());

        partialUpdatedQualityIssue.resultValue(UPDATED_RESULT_VALUE).lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restQualityIssueMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedQualityIssue.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedQualityIssue))
            )
            .andExpect(status().isOk());

        // Validate the QualityIssue in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertQualityIssueUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedQualityIssue, qualityIssue),
            getPersistedQualityIssue(qualityIssue)
        );
    }

    @Test
    @Transactional
    void fullUpdateQualityIssueWithPatch() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the qualityIssue using partial update
        QualityIssue partialUpdatedQualityIssue = new QualityIssue();
        partialUpdatedQualityIssue.setId(qualityIssue.getId());

        partialUpdatedQualityIssue
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restQualityIssueMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedQualityIssue.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedQualityIssue))
            )
            .andExpect(status().isOk());

        // Validate the QualityIssue in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertQualityIssueUpdatableFieldsEquals(partialUpdatedQualityIssue, getPersistedQualityIssue(partialUpdatedQualityIssue));
    }

    @Test
    @Transactional
    void patchNonExistingQualityIssue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityIssue.setId(longCount.incrementAndGet());

        // Create the QualityIssue
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(qualityIssue);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restQualityIssueMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, qualityIssueDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(qualityIssueDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the QualityIssue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchQualityIssue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityIssue.setId(longCount.incrementAndGet());

        // Create the QualityIssue
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(qualityIssue);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restQualityIssueMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(qualityIssueDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the QualityIssue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamQualityIssue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityIssue.setId(longCount.incrementAndGet());

        // Create the QualityIssue
        QualityIssueDTO qualityIssueDTO = qualityIssueMapper.toDto(qualityIssue);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restQualityIssueMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(qualityIssueDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the QualityIssue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteQualityIssue() throws Exception {
        // Initialize the database
        insertedQualityIssue = qualityIssueRepository.saveAndFlush(qualityIssue);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the qualityIssue
        restQualityIssueMockMvc
            .perform(delete(ENTITY_API_URL_ID, qualityIssue.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return qualityIssueRepository.count();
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

    protected QualityIssue getPersistedQualityIssue(QualityIssue qualityIssue) {
        return qualityIssueRepository.findById(qualityIssue.getId()).orElseThrow();
    }

    protected void assertPersistedQualityIssueToMatchAllProperties(QualityIssue expectedQualityIssue) {
        assertQualityIssueAllPropertiesEquals(expectedQualityIssue, getPersistedQualityIssue(expectedQualityIssue));
    }

    protected void assertPersistedQualityIssueToMatchUpdatableProperties(QualityIssue expectedQualityIssue) {
        assertQualityIssueAllUpdatablePropertiesEquals(expectedQualityIssue, getPersistedQualityIssue(expectedQualityIssue));
    }
}
