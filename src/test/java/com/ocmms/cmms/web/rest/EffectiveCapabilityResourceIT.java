package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.EffectiveCapabilityAsserts.*;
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
import com.ocmms.cmms.domain.EffectiveCapability;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.EffectiveCapabilityRepository;
import com.ocmms.cmms.service.EffectiveCapabilityService;
import com.ocmms.cmms.service.dto.EffectiveCapabilityDTO;
import com.ocmms.cmms.service.mapper.EffectiveCapabilityMapper;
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
 * Integration tests for the {@link EffectiveCapabilityResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class EffectiveCapabilityResourceIT {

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

    private static final String ENTITY_API_URL = "/api/effective-capabilities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EffectiveCapabilityRepository effectiveCapabilityRepository;

    @Mock
    private EffectiveCapabilityRepository effectiveCapabilityRepositoryMock;

    @Autowired
    private EffectiveCapabilityMapper effectiveCapabilityMapper;

    @Mock
    private EffectiveCapabilityService effectiveCapabilityServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEffectiveCapabilityMockMvc;

    private EffectiveCapability effectiveCapability;

    private EffectiveCapability insertedEffectiveCapability;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EffectiveCapability createEntity() {
        return new EffectiveCapability()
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
    public static EffectiveCapability createUpdatedEntity() {
        return new EffectiveCapability()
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
        effectiveCapability = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEffectiveCapability != null) {
            effectiveCapabilityRepository.delete(insertedEffectiveCapability);
            insertedEffectiveCapability = null;
        }
    }

    @Test
    @Transactional
    void createEffectiveCapability() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EffectiveCapability
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(effectiveCapability);
        var returnedEffectiveCapabilityDTO = om.readValue(
            restEffectiveCapabilityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(effectiveCapabilityDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EffectiveCapabilityDTO.class
        );

        // Validate the EffectiveCapability in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEffectiveCapability = effectiveCapabilityMapper.toEntity(returnedEffectiveCapabilityDTO);
        assertEffectiveCapabilityUpdatableFieldsEquals(
            returnedEffectiveCapability,
            getPersistedEffectiveCapability(returnedEffectiveCapability)
        );

        insertedEffectiveCapability = returnedEffectiveCapability;
    }

    @Test
    @Transactional
    void createEffectiveCapabilityWithExistingId() throws Exception {
        // Create the EffectiveCapability with an existing ID
        effectiveCapability.setId(1L);
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(effectiveCapability);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEffectiveCapabilityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(effectiveCapabilityDTO)))
            .andExpect(status().isBadRequest());

        // Validate the EffectiveCapability in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilities() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList
        restEffectiveCapabilityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(effectiveCapability.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEffectiveCapabilitiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(effectiveCapabilityServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEffectiveCapabilityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(effectiveCapabilityServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEffectiveCapabilitiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(effectiveCapabilityServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEffectiveCapabilityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(effectiveCapabilityRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getEffectiveCapability() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get the effectiveCapability
        restEffectiveCapabilityMockMvc
            .perform(get(ENTITY_API_URL_ID, effectiveCapability.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(effectiveCapability.getId().intValue()))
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
    void getEffectiveCapabilitiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        Long id = effectiveCapability.getId();

        defaultEffectiveCapabilityFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultEffectiveCapabilityFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultEffectiveCapabilityFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where dataRecordTime equals to
        defaultEffectiveCapabilityFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where dataRecordTime in
        defaultEffectiveCapabilityFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where dataRecordTime is not null
        defaultEffectiveCapabilityFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where dataRecordTime is greater than or equal to
        defaultEffectiveCapabilityFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where dataRecordTime is less than or equal to
        defaultEffectiveCapabilityFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where dataRecordTime is less than
        defaultEffectiveCapabilityFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where dataRecordTime is greater than
        defaultEffectiveCapabilityFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where resultValue equals to
        defaultEffectiveCapabilityFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where resultValue in
        defaultEffectiveCapabilityFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where resultValue is not null
        defaultEffectiveCapabilityFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where resultValue is greater than or equal to
        defaultEffectiveCapabilityFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where resultValue is less than or equal to
        defaultEffectiveCapabilityFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where resultValue is less than
        defaultEffectiveCapabilityFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where resultValue is greater than
        defaultEffectiveCapabilityFiltering(
            "resultValue.greaterThan=" + SMALLER_RESULT_VALUE,
            "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where memo equals to
        defaultEffectiveCapabilityFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where memo in
        defaultEffectiveCapabilityFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where memo is not null
        defaultEffectiveCapabilityFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where memo contains
        defaultEffectiveCapabilityFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where memo does not contain
        defaultEffectiveCapabilityFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where createdBy equals to
        defaultEffectiveCapabilityFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where createdBy in
        defaultEffectiveCapabilityFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where createdBy is not null
        defaultEffectiveCapabilityFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where createdBy contains
        defaultEffectiveCapabilityFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where createdBy does not contain
        defaultEffectiveCapabilityFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where createdDate equals to
        defaultEffectiveCapabilityFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where createdDate in
        defaultEffectiveCapabilityFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where createdDate is not null
        defaultEffectiveCapabilityFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where lastModifiedBy equals to
        defaultEffectiveCapabilityFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where lastModifiedBy in
        defaultEffectiveCapabilityFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where lastModifiedBy is not null
        defaultEffectiveCapabilityFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where lastModifiedBy contains
        defaultEffectiveCapabilityFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where lastModifiedBy does not contain
        defaultEffectiveCapabilityFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where lastModifiedDate equals to
        defaultEffectiveCapabilityFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where lastModifiedDate in
        defaultEffectiveCapabilityFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        // Get all the effectiveCapabilityList where lastModifiedDate is not null
        defaultEffectiveCapabilityFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            effectiveCapabilityRepository.saveAndFlush(effectiveCapability);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        effectiveCapability.setUom(uom);
        effectiveCapabilityRepository.saveAndFlush(effectiveCapability);
        Long uomId = uom.getId();
        // Get all the effectiveCapabilityList where uom equals to uomId
        defaultEffectiveCapabilityShouldBeFound("uomId.equals=" + uomId);

        // Get all the effectiveCapabilityList where uom equals to (uomId + 1)
        defaultEffectiveCapabilityShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllEffectiveCapabilitiesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            effectiveCapabilityRepository.saveAndFlush(effectiveCapability);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        effectiveCapability.setDashboardSubTopic(dashboardSubTopic);
        effectiveCapabilityRepository.saveAndFlush(effectiveCapability);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the effectiveCapabilityList where dashboardSubTopic equals to dashboardSubTopicId
        defaultEffectiveCapabilityShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the effectiveCapabilityList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultEffectiveCapabilityShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultEffectiveCapabilityFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultEffectiveCapabilityShouldBeFound(shouldBeFound);
        defaultEffectiveCapabilityShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEffectiveCapabilityShouldBeFound(String filter) throws Exception {
        restEffectiveCapabilityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(effectiveCapability.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restEffectiveCapabilityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEffectiveCapabilityShouldNotBeFound(String filter) throws Exception {
        restEffectiveCapabilityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEffectiveCapabilityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEffectiveCapability() throws Exception {
        // Get the effectiveCapability
        restEffectiveCapabilityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEffectiveCapability() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the effectiveCapability
        EffectiveCapability updatedEffectiveCapability = effectiveCapabilityRepository.findById(effectiveCapability.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEffectiveCapability are not directly saved in db
        em.detach(updatedEffectiveCapability);
        updatedEffectiveCapability
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(updatedEffectiveCapability);

        restEffectiveCapabilityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, effectiveCapabilityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(effectiveCapabilityDTO))
            )
            .andExpect(status().isOk());

        // Validate the EffectiveCapability in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEffectiveCapabilityToMatchAllProperties(updatedEffectiveCapability);
    }

    @Test
    @Transactional
    void putNonExistingEffectiveCapability() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        effectiveCapability.setId(longCount.incrementAndGet());

        // Create the EffectiveCapability
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(effectiveCapability);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEffectiveCapabilityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, effectiveCapabilityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(effectiveCapabilityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EffectiveCapability in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEffectiveCapability() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        effectiveCapability.setId(longCount.incrementAndGet());

        // Create the EffectiveCapability
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(effectiveCapability);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEffectiveCapabilityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(effectiveCapabilityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EffectiveCapability in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEffectiveCapability() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        effectiveCapability.setId(longCount.incrementAndGet());

        // Create the EffectiveCapability
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(effectiveCapability);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEffectiveCapabilityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(effectiveCapabilityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EffectiveCapability in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEffectiveCapabilityWithPatch() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the effectiveCapability using partial update
        EffectiveCapability partialUpdatedEffectiveCapability = new EffectiveCapability();
        partialUpdatedEffectiveCapability.setId(effectiveCapability.getId());

        partialUpdatedEffectiveCapability
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEffectiveCapabilityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEffectiveCapability.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEffectiveCapability))
            )
            .andExpect(status().isOk());

        // Validate the EffectiveCapability in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEffectiveCapabilityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEffectiveCapability, effectiveCapability),
            getPersistedEffectiveCapability(effectiveCapability)
        );
    }

    @Test
    @Transactional
    void fullUpdateEffectiveCapabilityWithPatch() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the effectiveCapability using partial update
        EffectiveCapability partialUpdatedEffectiveCapability = new EffectiveCapability();
        partialUpdatedEffectiveCapability.setId(effectiveCapability.getId());

        partialUpdatedEffectiveCapability
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEffectiveCapabilityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEffectiveCapability.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEffectiveCapability))
            )
            .andExpect(status().isOk());

        // Validate the EffectiveCapability in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEffectiveCapabilityUpdatableFieldsEquals(
            partialUpdatedEffectiveCapability,
            getPersistedEffectiveCapability(partialUpdatedEffectiveCapability)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEffectiveCapability() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        effectiveCapability.setId(longCount.incrementAndGet());

        // Create the EffectiveCapability
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(effectiveCapability);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEffectiveCapabilityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, effectiveCapabilityDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(effectiveCapabilityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EffectiveCapability in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEffectiveCapability() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        effectiveCapability.setId(longCount.incrementAndGet());

        // Create the EffectiveCapability
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(effectiveCapability);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEffectiveCapabilityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(effectiveCapabilityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EffectiveCapability in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEffectiveCapability() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        effectiveCapability.setId(longCount.incrementAndGet());

        // Create the EffectiveCapability
        EffectiveCapabilityDTO effectiveCapabilityDTO = effectiveCapabilityMapper.toDto(effectiveCapability);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEffectiveCapabilityMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(effectiveCapabilityDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EffectiveCapability in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEffectiveCapability() throws Exception {
        // Initialize the database
        insertedEffectiveCapability = effectiveCapabilityRepository.saveAndFlush(effectiveCapability);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the effectiveCapability
        restEffectiveCapabilityMockMvc
            .perform(delete(ENTITY_API_URL_ID, effectiveCapability.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return effectiveCapabilityRepository.count();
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

    protected EffectiveCapability getPersistedEffectiveCapability(EffectiveCapability effectiveCapability) {
        return effectiveCapabilityRepository.findById(effectiveCapability.getId()).orElseThrow();
    }

    protected void assertPersistedEffectiveCapabilityToMatchAllProperties(EffectiveCapability expectedEffectiveCapability) {
        assertEffectiveCapabilityAllPropertiesEquals(
            expectedEffectiveCapability,
            getPersistedEffectiveCapability(expectedEffectiveCapability)
        );
    }

    protected void assertPersistedEffectiveCapabilityToMatchUpdatableProperties(EffectiveCapability expectedEffectiveCapability) {
        assertEffectiveCapabilityAllUpdatablePropertiesEquals(
            expectedEffectiveCapability,
            getPersistedEffectiveCapability(expectedEffectiveCapability)
        );
    }
}
