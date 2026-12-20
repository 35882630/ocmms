package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.AccessMemberAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AccessMember;
import com.ocmms.cmms.repository.AccessMemberRepository;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.mapper.AccessMemberMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
 * Integration tests for the {@link AccessMemberResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AccessMemberResourceIT {

    private static final String DEFAULT_ORG_INDEX_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ORG_INDEX_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_ORG_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ORG_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PERSON_ID = "AAAAAAAAAA";
    private static final String UPDATED_PERSON_ID = "BBBBBBBBBB";

    private static final String DEFAULT_PERSON_NAME = "AAAAAAAAAA";
    private static final String UPDATED_PERSON_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_IN_AND_OUT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_IN_AND_OUT_TYPE = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_LAST_EVENT_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_LAST_EVENT_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_LAST_EVENT_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final Boolean DEFAULT_IS_HOST = false;
    private static final Boolean UPDATED_IS_HOST = true;

    private static final String ENTITY_API_URL = "/api/access-members";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AccessMemberRepository accessMemberRepository;

    @Autowired
    private AccessMemberMapper accessMemberMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAccessMemberMockMvc;

    private AccessMember accessMember;

    private AccessMember insertedAccessMember;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AccessMember createEntity() {
        return new AccessMember()
            .orgIndexCode(DEFAULT_ORG_INDEX_CODE)
            .orgName(DEFAULT_ORG_NAME)
            .personId(DEFAULT_PERSON_ID)
            .personName(DEFAULT_PERSON_NAME)
            .inAndOutType(DEFAULT_IN_AND_OUT_TYPE)
            .lastEventTime(DEFAULT_LAST_EVENT_TIME)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE)
            .isHost(DEFAULT_IS_HOST);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AccessMember createUpdatedEntity() {
        return new AccessMember()
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgName(UPDATED_ORG_NAME)
            .personId(UPDATED_PERSON_ID)
            .personName(UPDATED_PERSON_NAME)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .lastEventTime(UPDATED_LAST_EVENT_TIME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .isHost(UPDATED_IS_HOST);
    }

    @BeforeEach
    void initTest() {
        accessMember = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAccessMember != null) {
            accessMemberRepository.delete(insertedAccessMember);
            insertedAccessMember = null;
        }
    }

    @Test
    @Transactional
    void createAccessMember() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AccessMember
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(accessMember);
        var returnedAccessMemberDTO = om.readValue(
            restAccessMemberMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accessMemberDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AccessMemberDTO.class
        );

        // Validate the AccessMember in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAccessMember = accessMemberMapper.toEntity(returnedAccessMemberDTO);
        assertAccessMemberUpdatableFieldsEquals(returnedAccessMember, getPersistedAccessMember(returnedAccessMember));

        insertedAccessMember = returnedAccessMember;
    }

    @Test
    @Transactional
    void createAccessMemberWithExistingId() throws Exception {
        // Create the AccessMember with an existing ID
        accessMember.setId(1L);
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(accessMember);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAccessMemberMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accessMemberDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AccessMember in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAccessMembers() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList
        restAccessMemberMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(accessMember.getId().intValue())))
            .andExpect(jsonPath("$.[*].orgIndexCode").value(hasItem(DEFAULT_ORG_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].orgName").value(hasItem(DEFAULT_ORG_NAME)))
            .andExpect(jsonPath("$.[*].personId").value(hasItem(DEFAULT_PERSON_ID)))
            .andExpect(jsonPath("$.[*].personName").value(hasItem(DEFAULT_PERSON_NAME)))
            .andExpect(jsonPath("$.[*].inAndOutType").value(hasItem(DEFAULT_IN_AND_OUT_TYPE)))
            .andExpect(jsonPath("$.[*].lastEventTime").value(hasItem(sameInstant(DEFAULT_LAST_EVENT_TIME))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].isHost").value(hasItem(DEFAULT_IS_HOST)));
    }

    @Test
    @Transactional
    void getAccessMember() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get the accessMember
        restAccessMemberMockMvc
            .perform(get(ENTITY_API_URL_ID, accessMember.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(accessMember.getId().intValue()))
            .andExpect(jsonPath("$.orgIndexCode").value(DEFAULT_ORG_INDEX_CODE))
            .andExpect(jsonPath("$.orgName").value(DEFAULT_ORG_NAME))
            .andExpect(jsonPath("$.personId").value(DEFAULT_PERSON_ID))
            .andExpect(jsonPath("$.personName").value(DEFAULT_PERSON_NAME))
            .andExpect(jsonPath("$.inAndOutType").value(DEFAULT_IN_AND_OUT_TYPE))
            .andExpect(jsonPath("$.lastEventTime").value(sameInstant(DEFAULT_LAST_EVENT_TIME)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()))
            .andExpect(jsonPath("$.isHost").value(DEFAULT_IS_HOST));
    }

    @Test
    @Transactional
    void getAccessMembersByIdFiltering() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        Long id = accessMember.getId();

        defaultAccessMemberFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAccessMemberFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAccessMemberFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgIndexCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgIndexCode equals to
        defaultAccessMemberFiltering("orgIndexCode.equals=" + DEFAULT_ORG_INDEX_CODE, "orgIndexCode.equals=" + UPDATED_ORG_INDEX_CODE);
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgIndexCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgIndexCode in
        defaultAccessMemberFiltering(
            "orgIndexCode.in=" + DEFAULT_ORG_INDEX_CODE + "," + UPDATED_ORG_INDEX_CODE,
            "orgIndexCode.in=" + UPDATED_ORG_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgIndexCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgIndexCode is not null
        defaultAccessMemberFiltering("orgIndexCode.specified=true", "orgIndexCode.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgIndexCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgIndexCode contains
        defaultAccessMemberFiltering("orgIndexCode.contains=" + DEFAULT_ORG_INDEX_CODE, "orgIndexCode.contains=" + UPDATED_ORG_INDEX_CODE);
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgIndexCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgIndexCode does not contain
        defaultAccessMemberFiltering(
            "orgIndexCode.doesNotContain=" + UPDATED_ORG_INDEX_CODE,
            "orgIndexCode.doesNotContain=" + DEFAULT_ORG_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgName equals to
        defaultAccessMemberFiltering("orgName.equals=" + DEFAULT_ORG_NAME, "orgName.equals=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgName in
        defaultAccessMemberFiltering("orgName.in=" + DEFAULT_ORG_NAME + "," + UPDATED_ORG_NAME, "orgName.in=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgName is not null
        defaultAccessMemberFiltering("orgName.specified=true", "orgName.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgName contains
        defaultAccessMemberFiltering("orgName.contains=" + DEFAULT_ORG_NAME, "orgName.contains=" + UPDATED_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllAccessMembersByOrgNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where orgName does not contain
        defaultAccessMemberFiltering("orgName.doesNotContain=" + UPDATED_ORG_NAME, "orgName.doesNotContain=" + DEFAULT_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonIdIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personId equals to
        defaultAccessMemberFiltering("personId.equals=" + DEFAULT_PERSON_ID, "personId.equals=" + UPDATED_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonIdIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personId in
        defaultAccessMemberFiltering("personId.in=" + DEFAULT_PERSON_ID + "," + UPDATED_PERSON_ID, "personId.in=" + UPDATED_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personId is not null
        defaultAccessMemberFiltering("personId.specified=true", "personId.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonIdContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personId contains
        defaultAccessMemberFiltering("personId.contains=" + DEFAULT_PERSON_ID, "personId.contains=" + UPDATED_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonIdNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personId does not contain
        defaultAccessMemberFiltering("personId.doesNotContain=" + UPDATED_PERSON_ID, "personId.doesNotContain=" + DEFAULT_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personName equals to
        defaultAccessMemberFiltering("personName.equals=" + DEFAULT_PERSON_NAME, "personName.equals=" + UPDATED_PERSON_NAME);
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personName in
        defaultAccessMemberFiltering(
            "personName.in=" + DEFAULT_PERSON_NAME + "," + UPDATED_PERSON_NAME,
            "personName.in=" + UPDATED_PERSON_NAME
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personName is not null
        defaultAccessMemberFiltering("personName.specified=true", "personName.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personName contains
        defaultAccessMemberFiltering("personName.contains=" + DEFAULT_PERSON_NAME, "personName.contains=" + UPDATED_PERSON_NAME);
    }

    @Test
    @Transactional
    void getAllAccessMembersByPersonNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where personName does not contain
        defaultAccessMemberFiltering(
            "personName.doesNotContain=" + UPDATED_PERSON_NAME,
            "personName.doesNotContain=" + DEFAULT_PERSON_NAME
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByInAndOutTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where inAndOutType equals to
        defaultAccessMemberFiltering("inAndOutType.equals=" + DEFAULT_IN_AND_OUT_TYPE, "inAndOutType.equals=" + UPDATED_IN_AND_OUT_TYPE);
    }

    @Test
    @Transactional
    void getAllAccessMembersByInAndOutTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where inAndOutType in
        defaultAccessMemberFiltering(
            "inAndOutType.in=" + DEFAULT_IN_AND_OUT_TYPE + "," + UPDATED_IN_AND_OUT_TYPE,
            "inAndOutType.in=" + UPDATED_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByInAndOutTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where inAndOutType is not null
        defaultAccessMemberFiltering("inAndOutType.specified=true", "inAndOutType.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByInAndOutTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where inAndOutType contains
        defaultAccessMemberFiltering(
            "inAndOutType.contains=" + DEFAULT_IN_AND_OUT_TYPE,
            "inAndOutType.contains=" + UPDATED_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByInAndOutTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where inAndOutType does not contain
        defaultAccessMemberFiltering(
            "inAndOutType.doesNotContain=" + UPDATED_IN_AND_OUT_TYPE,
            "inAndOutType.doesNotContain=" + DEFAULT_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastEventTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastEventTime equals to
        defaultAccessMemberFiltering("lastEventTime.equals=" + DEFAULT_LAST_EVENT_TIME, "lastEventTime.equals=" + UPDATED_LAST_EVENT_TIME);
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastEventTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastEventTime in
        defaultAccessMemberFiltering(
            "lastEventTime.in=" + DEFAULT_LAST_EVENT_TIME + "," + UPDATED_LAST_EVENT_TIME,
            "lastEventTime.in=" + UPDATED_LAST_EVENT_TIME
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastEventTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastEventTime is not null
        defaultAccessMemberFiltering("lastEventTime.specified=true", "lastEventTime.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastEventTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastEventTime is greater than or equal to
        defaultAccessMemberFiltering(
            "lastEventTime.greaterThanOrEqual=" + DEFAULT_LAST_EVENT_TIME,
            "lastEventTime.greaterThanOrEqual=" + UPDATED_LAST_EVENT_TIME
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastEventTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastEventTime is less than or equal to
        defaultAccessMemberFiltering(
            "lastEventTime.lessThanOrEqual=" + DEFAULT_LAST_EVENT_TIME,
            "lastEventTime.lessThanOrEqual=" + SMALLER_LAST_EVENT_TIME
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastEventTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastEventTime is less than
        defaultAccessMemberFiltering(
            "lastEventTime.lessThan=" + UPDATED_LAST_EVENT_TIME,
            "lastEventTime.lessThan=" + DEFAULT_LAST_EVENT_TIME
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastEventTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastEventTime is greater than
        defaultAccessMemberFiltering(
            "lastEventTime.greaterThan=" + SMALLER_LAST_EVENT_TIME,
            "lastEventTime.greaterThan=" + DEFAULT_LAST_EVENT_TIME
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where createdBy equals to
        defaultAccessMemberFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAccessMembersByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where createdBy in
        defaultAccessMemberFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAccessMembersByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where createdBy is not null
        defaultAccessMemberFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where createdBy contains
        defaultAccessMemberFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAccessMembersByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where createdBy does not contain
        defaultAccessMemberFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAccessMembersByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where createdDate equals to
        defaultAccessMemberFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAccessMembersByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where createdDate in
        defaultAccessMemberFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where createdDate is not null
        defaultAccessMemberFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastModifiedBy equals to
        defaultAccessMemberFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastModifiedBy in
        defaultAccessMemberFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastModifiedBy is not null
        defaultAccessMemberFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastModifiedBy contains
        defaultAccessMemberFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastModifiedBy does not contain
        defaultAccessMemberFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastModifiedDate equals to
        defaultAccessMemberFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastModifiedDate in
        defaultAccessMemberFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAccessMembersByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where lastModifiedDate is not null
        defaultAccessMemberFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessMembersByIsHostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where isHost equals to
        defaultAccessMemberFiltering("isHost.equals=" + DEFAULT_IS_HOST, "isHost.equals=" + UPDATED_IS_HOST);
    }

    @Test
    @Transactional
    void getAllAccessMembersByIsHostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where isHost in
        defaultAccessMemberFiltering("isHost.in=" + DEFAULT_IS_HOST + "," + UPDATED_IS_HOST, "isHost.in=" + UPDATED_IS_HOST);
    }

    @Test
    @Transactional
    void getAllAccessMembersByIsHostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        // Get all the accessMemberList where isHost is not null
        defaultAccessMemberFiltering("isHost.specified=true", "isHost.specified=false");
    }

    private void defaultAccessMemberFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAccessMemberShouldBeFound(shouldBeFound);
        defaultAccessMemberShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAccessMemberShouldBeFound(String filter) throws Exception {
        restAccessMemberMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(accessMember.getId().intValue())))
            .andExpect(jsonPath("$.[*].orgIndexCode").value(hasItem(DEFAULT_ORG_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].orgName").value(hasItem(DEFAULT_ORG_NAME)))
            .andExpect(jsonPath("$.[*].personId").value(hasItem(DEFAULT_PERSON_ID)))
            .andExpect(jsonPath("$.[*].personName").value(hasItem(DEFAULT_PERSON_NAME)))
            .andExpect(jsonPath("$.[*].inAndOutType").value(hasItem(DEFAULT_IN_AND_OUT_TYPE)))
            .andExpect(jsonPath("$.[*].lastEventTime").value(hasItem(sameInstant(DEFAULT_LAST_EVENT_TIME))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].isHost").value(hasItem(DEFAULT_IS_HOST)));

        // Check, that the count call also returns 1
        restAccessMemberMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAccessMemberShouldNotBeFound(String filter) throws Exception {
        restAccessMemberMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAccessMemberMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAccessMember() throws Exception {
        // Get the accessMember
        restAccessMemberMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAccessMember() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accessMember
        AccessMember updatedAccessMember = accessMemberRepository.findById(accessMember.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAccessMember are not directly saved in db
        em.detach(updatedAccessMember);
        updatedAccessMember
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgName(UPDATED_ORG_NAME)
            .personId(UPDATED_PERSON_ID)
            .personName(UPDATED_PERSON_NAME)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .lastEventTime(UPDATED_LAST_EVENT_TIME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .isHost(UPDATED_IS_HOST);
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(updatedAccessMember);

        restAccessMemberMockMvc
            .perform(
                put(ENTITY_API_URL_ID, accessMemberDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accessMemberDTO))
            )
            .andExpect(status().isOk());

        // Validate the AccessMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAccessMemberToMatchAllProperties(updatedAccessMember);
    }

    @Test
    @Transactional
    void putNonExistingAccessMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessMember.setId(longCount.incrementAndGet());

        // Create the AccessMember
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(accessMember);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAccessMemberMockMvc
            .perform(
                put(ENTITY_API_URL_ID, accessMemberDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accessMemberDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccessMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAccessMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessMember.setId(longCount.incrementAndGet());

        // Create the AccessMember
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(accessMember);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccessMemberMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accessMemberDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccessMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAccessMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessMember.setId(longCount.incrementAndGet());

        // Create the AccessMember
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(accessMember);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccessMemberMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accessMemberDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AccessMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAccessMemberWithPatch() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accessMember using partial update
        AccessMember partialUpdatedAccessMember = new AccessMember();
        partialUpdatedAccessMember.setId(accessMember.getId());

        partialUpdatedAccessMember
            .lastEventTime(UPDATED_LAST_EVENT_TIME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAccessMemberMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAccessMember.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAccessMember))
            )
            .andExpect(status().isOk());

        // Validate the AccessMember in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAccessMemberUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAccessMember, accessMember),
            getPersistedAccessMember(accessMember)
        );
    }

    @Test
    @Transactional
    void fullUpdateAccessMemberWithPatch() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accessMember using partial update
        AccessMember partialUpdatedAccessMember = new AccessMember();
        partialUpdatedAccessMember.setId(accessMember.getId());

        partialUpdatedAccessMember
            .orgIndexCode(UPDATED_ORG_INDEX_CODE)
            .orgName(UPDATED_ORG_NAME)
            .personId(UPDATED_PERSON_ID)
            .personName(UPDATED_PERSON_NAME)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .lastEventTime(UPDATED_LAST_EVENT_TIME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .isHost(UPDATED_IS_HOST);

        restAccessMemberMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAccessMember.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAccessMember))
            )
            .andExpect(status().isOk());

        // Validate the AccessMember in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAccessMemberUpdatableFieldsEquals(partialUpdatedAccessMember, getPersistedAccessMember(partialUpdatedAccessMember));
    }

    @Test
    @Transactional
    void patchNonExistingAccessMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessMember.setId(longCount.incrementAndGet());

        // Create the AccessMember
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(accessMember);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAccessMemberMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, accessMemberDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(accessMemberDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccessMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAccessMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessMember.setId(longCount.incrementAndGet());

        // Create the AccessMember
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(accessMember);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccessMemberMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(accessMemberDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccessMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAccessMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessMember.setId(longCount.incrementAndGet());

        // Create the AccessMember
        AccessMemberDTO accessMemberDTO = accessMemberMapper.toDto(accessMember);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccessMemberMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(accessMemberDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AccessMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAccessMember() throws Exception {
        // Initialize the database
        insertedAccessMember = accessMemberRepository.saveAndFlush(accessMember);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the accessMember
        restAccessMemberMockMvc
            .perform(delete(ENTITY_API_URL_ID, accessMember.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return accessMemberRepository.count();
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

    protected AccessMember getPersistedAccessMember(AccessMember accessMember) {
        return accessMemberRepository.findById(accessMember.getId()).orElseThrow();
    }

    protected void assertPersistedAccessMemberToMatchAllProperties(AccessMember expectedAccessMember) {
        assertAccessMemberAllPropertiesEquals(expectedAccessMember, getPersistedAccessMember(expectedAccessMember));
    }

    protected void assertPersistedAccessMemberToMatchUpdatableProperties(AccessMember expectedAccessMember) {
        assertAccessMemberAllUpdatablePropertiesEquals(expectedAccessMember, getPersistedAccessMember(expectedAccessMember));
    }
}
