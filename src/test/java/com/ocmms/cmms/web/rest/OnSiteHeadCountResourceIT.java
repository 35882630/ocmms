package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OnSiteHeadCountAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OnSiteHeadCount;
import com.ocmms.cmms.domain.enumeration.PersonType;
import com.ocmms.cmms.repository.OnSiteHeadCountRepository;
import com.ocmms.cmms.service.dto.OnSiteHeadCountDTO;
import com.ocmms.cmms.service.mapper.OnSiteHeadCountMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link OnSiteHeadCountResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class OnSiteHeadCountResourceIT {

    private static final String DEFAULT_ORG_INDEX_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ORG_INDEX_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_ORG_GROUP_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ORG_GROUP_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_ORG_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ORG_NAME = "BBBBBBBBBB";

    private static final PersonType DEFAULT_PERSON_TYPE = PersonType.FTE;
    private static final PersonType UPDATED_PERSON_TYPE = PersonType.CONTRACTOR;

    private static final Integer DEFAULT_ORG_COUNT = 1;
    private static final Integer UPDATED_ORG_COUNT = 2;
    private static final Integer SMALLER_ORG_COUNT = 1 - 1;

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

    private static final String ENTITY_API_URL = "/api/on-site-head-counts";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OnSiteHeadCountRepository onSiteHeadCountRepository;

    @Autowired
    private OnSiteHeadCountMapper onSiteHeadCountMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOnSiteHeadCountMockMvc;

    private OnSiteHeadCount onSiteHeadCount;

    private OnSiteHeadCount insertedOnSiteHeadCount;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OnSiteHeadCount createEntity() {
        return new OnSiteHeadCount()
            .orgIndexCode(DEFAULT_ORG_INDEX_CODE)
            .orgGroupName(DEFAULT_ORG_GROUP_NAME)
            .orgName(DEFAULT_ORG_NAME)
            .personType(DEFAULT_PERSON_TYPE)
            .orgCount(DEFAULT_ORG_COUNT)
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
    public static OnSiteHeadCount createUpdatedEntity() {
        return new OnSiteHeadCount()
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgGroupName(UPDATED_ORG_GROUP_NAME)
            .orgName(UPDATED_ORG_NAME)
            .personType(UPDATED_PERSON_TYPE)
            .orgCount(UPDATED_ORG_COUNT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        onSiteHeadCount = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOnSiteHeadCount != null) {
            onSiteHeadCountRepository.delete(insertedOnSiteHeadCount);
            insertedOnSiteHeadCount = null;
        }
    }

    @Test
    @Transactional
    void createOnSiteHeadCount() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OnSiteHeadCount
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);
        var returnedOnSiteHeadCountDTO = om.readValue(
            restOnSiteHeadCountMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(onSiteHeadCountDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OnSiteHeadCountDTO.class
        );

        // Validate the OnSiteHeadCount in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOnSiteHeadCount = onSiteHeadCountMapper.toEntity(returnedOnSiteHeadCountDTO);
        assertOnSiteHeadCountUpdatableFieldsEquals(returnedOnSiteHeadCount, getPersistedOnSiteHeadCount(returnedOnSiteHeadCount));

        insertedOnSiteHeadCount = returnedOnSiteHeadCount;
    }

    @Test
    @Transactional
    void createOnSiteHeadCountWithExistingId() throws Exception {
        // Create the OnSiteHeadCount with an existing ID
        onSiteHeadCount.setId(1L);
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOnSiteHeadCountMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(onSiteHeadCountDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OnSiteHeadCount in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPersonTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        onSiteHeadCount.setPersonType(null);

        // Create the OnSiteHeadCount, which fails.
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);

        restOnSiteHeadCountMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(onSiteHeadCountDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCounts() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList
        restOnSiteHeadCountMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(onSiteHeadCount.getId().intValue())))
            .andExpect(jsonPath("$.[*].orgIndexCode").value(hasItem(DEFAULT_ORG_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].orgGroupName").value(hasItem(DEFAULT_ORG_GROUP_NAME)))
            .andExpect(jsonPath("$.[*].orgName").value(hasItem(DEFAULT_ORG_NAME)))
            .andExpect(jsonPath("$.[*].personType").value(hasItem(DEFAULT_PERSON_TYPE.toString())))
            .andExpect(jsonPath("$.[*].orgCount").value(hasItem(DEFAULT_ORG_COUNT)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getOnSiteHeadCount() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get the onSiteHeadCount
        restOnSiteHeadCountMockMvc
            .perform(get(ENTITY_API_URL_ID, onSiteHeadCount.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(onSiteHeadCount.getId().intValue()))
            .andExpect(jsonPath("$.orgIndexCode").value(DEFAULT_ORG_INDEX_CODE))
            .andExpect(jsonPath("$.orgGroupName").value(DEFAULT_ORG_GROUP_NAME))
            .andExpect(jsonPath("$.orgName").value(DEFAULT_ORG_NAME))
            .andExpect(jsonPath("$.personType").value(DEFAULT_PERSON_TYPE.toString()))
            .andExpect(jsonPath("$.orgCount").value(DEFAULT_ORG_COUNT))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getOnSiteHeadCountsByIdFiltering() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        Long id = onSiteHeadCount.getId();

        defaultOnSiteHeadCountFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOnSiteHeadCountFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOnSiteHeadCountFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgIndexCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgIndexCode equals to
        defaultOnSiteHeadCountFiltering("orgIndexCode.equals=" + DEFAULT_ORG_INDEX_CODE, "orgIndexCode.equals=" + UPDATED_ORG_INDEX_CODE);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgIndexCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgIndexCode in
        defaultOnSiteHeadCountFiltering(
            "orgIndexCode.in=" + DEFAULT_ORG_INDEX_CODE + "," + UPDATED_ORG_INDEX_CODE,
            "orgIndexCode.in=" + UPDATED_ORG_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgIndexCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgIndexCode is not null
        defaultOnSiteHeadCountFiltering("orgIndexCode.specified=true", "orgIndexCode.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgIndexCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgIndexCode contains
        defaultOnSiteHeadCountFiltering(
            "orgIndexCode.contains=" + DEFAULT_ORG_INDEX_CODE,
            "orgIndexCode.contains=" + UPDATED_ORG_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgIndexCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgIndexCode does not contain
        defaultOnSiteHeadCountFiltering(
            "orgIndexCode.doesNotContain=" + UPDATED_ORG_INDEX_CODE,
            "orgIndexCode.doesNotContain=" + DEFAULT_ORG_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgGroupNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgGroupName equals to
        defaultOnSiteHeadCountFiltering("orgGroupName.equals=" + DEFAULT_ORG_GROUP_NAME, "orgGroupName.equals=" + UPDATED_ORG_GROUP_NAME);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgGroupNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgGroupName in
        defaultOnSiteHeadCountFiltering(
            "orgGroupName.in=" + DEFAULT_ORG_GROUP_NAME + "," + UPDATED_ORG_GROUP_NAME,
            "orgGroupName.in=" + UPDATED_ORG_GROUP_NAME
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgGroupNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgGroupName is not null
        defaultOnSiteHeadCountFiltering("orgGroupName.specified=true", "orgGroupName.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgGroupNameContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgGroupName contains
        defaultOnSiteHeadCountFiltering(
            "orgGroupName.contains=" + DEFAULT_ORG_GROUP_NAME,
            "orgGroupName.contains=" + UPDATED_ORG_GROUP_NAME
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgGroupNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgGroupName does not contain
        defaultOnSiteHeadCountFiltering(
            "orgGroupName.doesNotContain=" + UPDATED_ORG_GROUP_NAME,
            "orgGroupName.doesNotContain=" + DEFAULT_ORG_GROUP_NAME
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgName equals to
        defaultOnSiteHeadCountFiltering("orgName.equals=" + DEFAULT_ORG_NAME, "orgName.equals=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgName in
        defaultOnSiteHeadCountFiltering("orgName.in=" + DEFAULT_ORG_NAME + "," + UPDATED_ORG_NAME, "orgName.in=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgName is not null
        defaultOnSiteHeadCountFiltering("orgName.specified=true", "orgName.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgNameContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgName contains
        defaultOnSiteHeadCountFiltering("orgName.contains=" + DEFAULT_ORG_NAME, "orgName.contains=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgName does not contain
        defaultOnSiteHeadCountFiltering("orgName.doesNotContain=" + UPDATED_ORG_NAME, "orgName.doesNotContain=" + DEFAULT_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByPersonTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where personType equals to
        defaultOnSiteHeadCountFiltering("personType.equals=" + DEFAULT_PERSON_TYPE, "personType.equals=" + UPDATED_PERSON_TYPE);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByPersonTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where personType in
        defaultOnSiteHeadCountFiltering(
            "personType.in=" + DEFAULT_PERSON_TYPE + "," + UPDATED_PERSON_TYPE,
            "personType.in=" + UPDATED_PERSON_TYPE
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByPersonTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where personType is not null
        defaultOnSiteHeadCountFiltering("personType.specified=true", "personType.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgCount equals to
        defaultOnSiteHeadCountFiltering("orgCount.equals=" + DEFAULT_ORG_COUNT, "orgCount.equals=" + UPDATED_ORG_COUNT);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgCount in
        defaultOnSiteHeadCountFiltering("orgCount.in=" + DEFAULT_ORG_COUNT + "," + UPDATED_ORG_COUNT, "orgCount.in=" + UPDATED_ORG_COUNT);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgCount is not null
        defaultOnSiteHeadCountFiltering("orgCount.specified=true", "orgCount.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgCount is greater than or equal to
        defaultOnSiteHeadCountFiltering(
            "orgCount.greaterThanOrEqual=" + DEFAULT_ORG_COUNT,
            "orgCount.greaterThanOrEqual=" + UPDATED_ORG_COUNT
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgCount is less than or equal to
        defaultOnSiteHeadCountFiltering("orgCount.lessThanOrEqual=" + DEFAULT_ORG_COUNT, "orgCount.lessThanOrEqual=" + SMALLER_ORG_COUNT);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgCount is less than
        defaultOnSiteHeadCountFiltering("orgCount.lessThan=" + UPDATED_ORG_COUNT, "orgCount.lessThan=" + DEFAULT_ORG_COUNT);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByOrgCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where orgCount is greater than
        defaultOnSiteHeadCountFiltering("orgCount.greaterThan=" + SMALLER_ORG_COUNT, "orgCount.greaterThan=" + DEFAULT_ORG_COUNT);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where memo equals to
        defaultOnSiteHeadCountFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where memo in
        defaultOnSiteHeadCountFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where memo is not null
        defaultOnSiteHeadCountFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where memo contains
        defaultOnSiteHeadCountFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where memo does not contain
        defaultOnSiteHeadCountFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where createdBy equals to
        defaultOnSiteHeadCountFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where createdBy in
        defaultOnSiteHeadCountFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where createdBy is not null
        defaultOnSiteHeadCountFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where createdBy contains
        defaultOnSiteHeadCountFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where createdBy does not contain
        defaultOnSiteHeadCountFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where createdDate equals to
        defaultOnSiteHeadCountFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where createdDate in
        defaultOnSiteHeadCountFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where createdDate is not null
        defaultOnSiteHeadCountFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where lastModifiedBy equals to
        defaultOnSiteHeadCountFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where lastModifiedBy in
        defaultOnSiteHeadCountFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where lastModifiedBy is not null
        defaultOnSiteHeadCountFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where lastModifiedBy contains
        defaultOnSiteHeadCountFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where lastModifiedBy does not contain
        defaultOnSiteHeadCountFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where lastModifiedDate equals to
        defaultOnSiteHeadCountFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where lastModifiedDate in
        defaultOnSiteHeadCountFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOnSiteHeadCountsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        // Get all the onSiteHeadCountList where lastModifiedDate is not null
        defaultOnSiteHeadCountFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultOnSiteHeadCountFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOnSiteHeadCountShouldBeFound(shouldBeFound);
        defaultOnSiteHeadCountShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOnSiteHeadCountShouldBeFound(String filter) throws Exception {
        restOnSiteHeadCountMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(onSiteHeadCount.getId().intValue())))
            .andExpect(jsonPath("$.[*].orgIndexCode").value(hasItem(DEFAULT_ORG_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].orgGroupName").value(hasItem(DEFAULT_ORG_GROUP_NAME)))
            .andExpect(jsonPath("$.[*].orgName").value(hasItem(DEFAULT_ORG_NAME)))
            .andExpect(jsonPath("$.[*].personType").value(hasItem(DEFAULT_PERSON_TYPE.toString())))
            .andExpect(jsonPath("$.[*].orgCount").value(hasItem(DEFAULT_ORG_COUNT)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restOnSiteHeadCountMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOnSiteHeadCountShouldNotBeFound(String filter) throws Exception {
        restOnSiteHeadCountMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOnSiteHeadCountMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOnSiteHeadCount() throws Exception {
        // Get the onSiteHeadCount
        restOnSiteHeadCountMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOnSiteHeadCount() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the onSiteHeadCount
        OnSiteHeadCount updatedOnSiteHeadCount = onSiteHeadCountRepository.findById(onSiteHeadCount.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOnSiteHeadCount are not directly saved in db
        em.detach(updatedOnSiteHeadCount);
        updatedOnSiteHeadCount
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgGroupName(UPDATED_ORG_GROUP_NAME)
            .orgName(UPDATED_ORG_NAME)
            .personType(UPDATED_PERSON_TYPE)
            .orgCount(UPDATED_ORG_COUNT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(updatedOnSiteHeadCount);

        restOnSiteHeadCountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, onSiteHeadCountDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(onSiteHeadCountDTO))
            )
            .andExpect(status().isOk());

        // Validate the OnSiteHeadCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOnSiteHeadCountToMatchAllProperties(updatedOnSiteHeadCount);
    }

    @Test
    @Transactional
    void putNonExistingOnSiteHeadCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onSiteHeadCount.setId(longCount.incrementAndGet());

        // Create the OnSiteHeadCount
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOnSiteHeadCountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, onSiteHeadCountDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(onSiteHeadCountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OnSiteHeadCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOnSiteHeadCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onSiteHeadCount.setId(longCount.incrementAndGet());

        // Create the OnSiteHeadCount
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOnSiteHeadCountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(onSiteHeadCountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OnSiteHeadCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOnSiteHeadCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onSiteHeadCount.setId(longCount.incrementAndGet());

        // Create the OnSiteHeadCount
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOnSiteHeadCountMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(onSiteHeadCountDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OnSiteHeadCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOnSiteHeadCountWithPatch() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the onSiteHeadCount using partial update
        OnSiteHeadCount partialUpdatedOnSiteHeadCount = new OnSiteHeadCount();
        partialUpdatedOnSiteHeadCount.setId(onSiteHeadCount.getId());

        partialUpdatedOnSiteHeadCount
            .orgName(UPDATED_ORG_NAME)
            .personType(UPDATED_PERSON_TYPE)
            .orgCount(UPDATED_ORG_COUNT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE);

        restOnSiteHeadCountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOnSiteHeadCount.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOnSiteHeadCount))
            )
            .andExpect(status().isOk());

        // Validate the OnSiteHeadCount in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOnSiteHeadCountUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOnSiteHeadCount, onSiteHeadCount),
            getPersistedOnSiteHeadCount(onSiteHeadCount)
        );
    }

    @Test
    @Transactional
    void fullUpdateOnSiteHeadCountWithPatch() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the onSiteHeadCount using partial update
        OnSiteHeadCount partialUpdatedOnSiteHeadCount = new OnSiteHeadCount();
        partialUpdatedOnSiteHeadCount.setId(onSiteHeadCount.getId());

        partialUpdatedOnSiteHeadCount
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgGroupName(UPDATED_ORG_GROUP_NAME)
            .orgName(UPDATED_ORG_NAME)
            .personType(UPDATED_PERSON_TYPE)
            .orgCount(UPDATED_ORG_COUNT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOnSiteHeadCountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOnSiteHeadCount.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOnSiteHeadCount))
            )
            .andExpect(status().isOk());

        // Validate the OnSiteHeadCount in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOnSiteHeadCountUpdatableFieldsEquals(
            partialUpdatedOnSiteHeadCount,
            getPersistedOnSiteHeadCount(partialUpdatedOnSiteHeadCount)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOnSiteHeadCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onSiteHeadCount.setId(longCount.incrementAndGet());

        // Create the OnSiteHeadCount
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOnSiteHeadCountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, onSiteHeadCountDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(onSiteHeadCountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OnSiteHeadCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOnSiteHeadCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onSiteHeadCount.setId(longCount.incrementAndGet());

        // Create the OnSiteHeadCount
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOnSiteHeadCountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(onSiteHeadCountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OnSiteHeadCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOnSiteHeadCount() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        onSiteHeadCount.setId(longCount.incrementAndGet());

        // Create the OnSiteHeadCount
        OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountMapper.toDto(onSiteHeadCount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOnSiteHeadCountMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(onSiteHeadCountDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OnSiteHeadCount in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOnSiteHeadCount() throws Exception {
        // Initialize the database
        insertedOnSiteHeadCount = onSiteHeadCountRepository.saveAndFlush(onSiteHeadCount);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the onSiteHeadCount
        restOnSiteHeadCountMockMvc
            .perform(delete(ENTITY_API_URL_ID, onSiteHeadCount.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return onSiteHeadCountRepository.count();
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

    protected OnSiteHeadCount getPersistedOnSiteHeadCount(OnSiteHeadCount onSiteHeadCount) {
        return onSiteHeadCountRepository.findById(onSiteHeadCount.getId()).orElseThrow();
    }

    protected void assertPersistedOnSiteHeadCountToMatchAllProperties(OnSiteHeadCount expectedOnSiteHeadCount) {
        assertOnSiteHeadCountAllPropertiesEquals(expectedOnSiteHeadCount, getPersistedOnSiteHeadCount(expectedOnSiteHeadCount));
    }

    protected void assertPersistedOnSiteHeadCountToMatchUpdatableProperties(OnSiteHeadCount expectedOnSiteHeadCount) {
        assertOnSiteHeadCountAllUpdatablePropertiesEquals(expectedOnSiteHeadCount, getPersistedOnSiteHeadCount(expectedOnSiteHeadCount));
    }
}
