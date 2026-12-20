package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.AccessControlDoorAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AccessControlDoor;
import com.ocmms.cmms.domain.enumeration.DoorFunctionType;
import com.ocmms.cmms.repository.AccessControlDoorRepository;
import com.ocmms.cmms.service.dto.AccessControlDoorDTO;
import com.ocmms.cmms.service.mapper.AccessControlDoorMapper;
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
 * Integration tests for the {@link AccessControlDoorResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AccessControlDoorResourceIT {

    private static final String DEFAULT_DOOR_INDEX_CODE = "AAAAAAAAAA";
    private static final String UPDATED_DOOR_INDEX_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DOOR_NAME = "AAAAAAAAAA";
    private static final String UPDATED_DOOR_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final DoorFunctionType DEFAULT_FUNCTION_TYPE = DoorFunctionType.GUARD_GATE;
    private static final DoorFunctionType UPDATED_FUNCTION_TYPE = DoorFunctionType.IT_ROOM;

    private static final String DEFAULT_IN_AND_OUT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_IN_AND_OUT_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/access-control-doors";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AccessControlDoorRepository accessControlDoorRepository;

    @Autowired
    private AccessControlDoorMapper accessControlDoorMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAccessControlDoorMockMvc;

    private AccessControlDoor accessControlDoor;

    private AccessControlDoor insertedAccessControlDoor;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AccessControlDoor createEntity() {
        return new AccessControlDoor()
            .doorIndexCode(DEFAULT_DOOR_INDEX_CODE)
            .doorName(DEFAULT_DOOR_NAME)
            .memo(DEFAULT_MEMO)
            .description(DEFAULT_DESCRIPTION)
            .functionType(DEFAULT_FUNCTION_TYPE)
            .inAndOutType(DEFAULT_IN_AND_OUT_TYPE)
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
    public static AccessControlDoor createUpdatedEntity() {
        return new AccessControlDoor()
            .doorIndexCode(UPDATED_DOOR_INDEX_CODE)
            .doorName(UPDATED_DOOR_NAME)
            .memo(UPDATED_MEMO)
            .description(UPDATED_DESCRIPTION)
            .functionType(UPDATED_FUNCTION_TYPE)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        accessControlDoor = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAccessControlDoor != null) {
            accessControlDoorRepository.delete(insertedAccessControlDoor);
            insertedAccessControlDoor = null;
        }
    }

    @Test
    @Transactional
    void createAccessControlDoor() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AccessControlDoor
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(accessControlDoor);
        var returnedAccessControlDoorDTO = om.readValue(
            restAccessControlDoorMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accessControlDoorDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AccessControlDoorDTO.class
        );

        // Validate the AccessControlDoor in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAccessControlDoor = accessControlDoorMapper.toEntity(returnedAccessControlDoorDTO);
        assertAccessControlDoorUpdatableFieldsEquals(returnedAccessControlDoor, getPersistedAccessControlDoor(returnedAccessControlDoor));

        insertedAccessControlDoor = returnedAccessControlDoor;
    }

    @Test
    @Transactional
    void createAccessControlDoorWithExistingId() throws Exception {
        // Create the AccessControlDoor with an existing ID
        accessControlDoor.setId(1L);
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(accessControlDoor);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAccessControlDoorMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accessControlDoorDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AccessControlDoor in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAccessControlDoors() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList
        restAccessControlDoorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(accessControlDoor.getId().intValue())))
            .andExpect(jsonPath("$.[*].doorIndexCode").value(hasItem(DEFAULT_DOOR_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].doorName").value(hasItem(DEFAULT_DOOR_NAME)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].functionType").value(hasItem(DEFAULT_FUNCTION_TYPE.toString())))
            .andExpect(jsonPath("$.[*].inAndOutType").value(hasItem(DEFAULT_IN_AND_OUT_TYPE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getAccessControlDoor() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get the accessControlDoor
        restAccessControlDoorMockMvc
            .perform(get(ENTITY_API_URL_ID, accessControlDoor.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(accessControlDoor.getId().intValue()))
            .andExpect(jsonPath("$.doorIndexCode").value(DEFAULT_DOOR_INDEX_CODE))
            .andExpect(jsonPath("$.doorName").value(DEFAULT_DOOR_NAME))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.functionType").value(DEFAULT_FUNCTION_TYPE.toString()))
            .andExpect(jsonPath("$.inAndOutType").value(DEFAULT_IN_AND_OUT_TYPE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getAccessControlDoorsByIdFiltering() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        Long id = accessControlDoor.getId();

        defaultAccessControlDoorFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAccessControlDoorFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAccessControlDoorFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorIndexCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorIndexCode equals to
        defaultAccessControlDoorFiltering(
            "doorIndexCode.equals=" + DEFAULT_DOOR_INDEX_CODE,
            "doorIndexCode.equals=" + UPDATED_DOOR_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorIndexCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorIndexCode in
        defaultAccessControlDoorFiltering(
            "doorIndexCode.in=" + DEFAULT_DOOR_INDEX_CODE + "," + UPDATED_DOOR_INDEX_CODE,
            "doorIndexCode.in=" + UPDATED_DOOR_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorIndexCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorIndexCode is not null
        defaultAccessControlDoorFiltering("doorIndexCode.specified=true", "doorIndexCode.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorIndexCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorIndexCode contains
        defaultAccessControlDoorFiltering(
            "doorIndexCode.contains=" + DEFAULT_DOOR_INDEX_CODE,
            "doorIndexCode.contains=" + UPDATED_DOOR_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorIndexCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorIndexCode does not contain
        defaultAccessControlDoorFiltering(
            "doorIndexCode.doesNotContain=" + UPDATED_DOOR_INDEX_CODE,
            "doorIndexCode.doesNotContain=" + DEFAULT_DOOR_INDEX_CODE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorName equals to
        defaultAccessControlDoorFiltering("doorName.equals=" + DEFAULT_DOOR_NAME, "doorName.equals=" + UPDATED_DOOR_NAME);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorName in
        defaultAccessControlDoorFiltering("doorName.in=" + DEFAULT_DOOR_NAME + "," + UPDATED_DOOR_NAME, "doorName.in=" + UPDATED_DOOR_NAME);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorName is not null
        defaultAccessControlDoorFiltering("doorName.specified=true", "doorName.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorName contains
        defaultAccessControlDoorFiltering("doorName.contains=" + DEFAULT_DOOR_NAME, "doorName.contains=" + UPDATED_DOOR_NAME);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDoorNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where doorName does not contain
        defaultAccessControlDoorFiltering("doorName.doesNotContain=" + UPDATED_DOOR_NAME, "doorName.doesNotContain=" + DEFAULT_DOOR_NAME);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where memo equals to
        defaultAccessControlDoorFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where memo in
        defaultAccessControlDoorFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where memo is not null
        defaultAccessControlDoorFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where memo contains
        defaultAccessControlDoorFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where memo does not contain
        defaultAccessControlDoorFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where description equals to
        defaultAccessControlDoorFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where description in
        defaultAccessControlDoorFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where description is not null
        defaultAccessControlDoorFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where description contains
        defaultAccessControlDoorFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where description does not contain
        defaultAccessControlDoorFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByFunctionTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where functionType equals to
        defaultAccessControlDoorFiltering("functionType.equals=" + DEFAULT_FUNCTION_TYPE, "functionType.equals=" + UPDATED_FUNCTION_TYPE);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByFunctionTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where functionType in
        defaultAccessControlDoorFiltering(
            "functionType.in=" + DEFAULT_FUNCTION_TYPE + "," + UPDATED_FUNCTION_TYPE,
            "functionType.in=" + UPDATED_FUNCTION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByFunctionTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where functionType is not null
        defaultAccessControlDoorFiltering("functionType.specified=true", "functionType.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByInAndOutTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where inAndOutType equals to
        defaultAccessControlDoorFiltering(
            "inAndOutType.equals=" + DEFAULT_IN_AND_OUT_TYPE,
            "inAndOutType.equals=" + UPDATED_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByInAndOutTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where inAndOutType in
        defaultAccessControlDoorFiltering(
            "inAndOutType.in=" + DEFAULT_IN_AND_OUT_TYPE + "," + UPDATED_IN_AND_OUT_TYPE,
            "inAndOutType.in=" + UPDATED_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByInAndOutTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where inAndOutType is not null
        defaultAccessControlDoorFiltering("inAndOutType.specified=true", "inAndOutType.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByInAndOutTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where inAndOutType contains
        defaultAccessControlDoorFiltering(
            "inAndOutType.contains=" + DEFAULT_IN_AND_OUT_TYPE,
            "inAndOutType.contains=" + UPDATED_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByInAndOutTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where inAndOutType does not contain
        defaultAccessControlDoorFiltering(
            "inAndOutType.doesNotContain=" + UPDATED_IN_AND_OUT_TYPE,
            "inAndOutType.doesNotContain=" + DEFAULT_IN_AND_OUT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where createdBy equals to
        defaultAccessControlDoorFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where createdBy in
        defaultAccessControlDoorFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where createdBy is not null
        defaultAccessControlDoorFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where createdBy contains
        defaultAccessControlDoorFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where createdBy does not contain
        defaultAccessControlDoorFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where createdDate equals to
        defaultAccessControlDoorFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where createdDate in
        defaultAccessControlDoorFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where createdDate is not null
        defaultAccessControlDoorFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where lastModifiedBy equals to
        defaultAccessControlDoorFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where lastModifiedBy in
        defaultAccessControlDoorFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where lastModifiedBy is not null
        defaultAccessControlDoorFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where lastModifiedBy contains
        defaultAccessControlDoorFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where lastModifiedBy does not contain
        defaultAccessControlDoorFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where lastModifiedDate equals to
        defaultAccessControlDoorFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where lastModifiedDate in
        defaultAccessControlDoorFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAccessControlDoorsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        // Get all the accessControlDoorList where lastModifiedDate is not null
        defaultAccessControlDoorFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultAccessControlDoorFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAccessControlDoorShouldBeFound(shouldBeFound);
        defaultAccessControlDoorShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAccessControlDoorShouldBeFound(String filter) throws Exception {
        restAccessControlDoorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(accessControlDoor.getId().intValue())))
            .andExpect(jsonPath("$.[*].doorIndexCode").value(hasItem(DEFAULT_DOOR_INDEX_CODE)))
            .andExpect(jsonPath("$.[*].doorName").value(hasItem(DEFAULT_DOOR_NAME)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].functionType").value(hasItem(DEFAULT_FUNCTION_TYPE.toString())))
            .andExpect(jsonPath("$.[*].inAndOutType").value(hasItem(DEFAULT_IN_AND_OUT_TYPE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restAccessControlDoorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAccessControlDoorShouldNotBeFound(String filter) throws Exception {
        restAccessControlDoorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAccessControlDoorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAccessControlDoor() throws Exception {
        // Get the accessControlDoor
        restAccessControlDoorMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAccessControlDoor() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accessControlDoor
        AccessControlDoor updatedAccessControlDoor = accessControlDoorRepository.findById(accessControlDoor.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAccessControlDoor are not directly saved in db
        em.detach(updatedAccessControlDoor);
        updatedAccessControlDoor
            .doorIndexCode(UPDATED_DOOR_INDEX_CODE)
            .doorName(UPDATED_DOOR_NAME)
            .memo(UPDATED_MEMO)
            .description(UPDATED_DESCRIPTION)
            .functionType(UPDATED_FUNCTION_TYPE)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(updatedAccessControlDoor);

        restAccessControlDoorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, accessControlDoorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accessControlDoorDTO))
            )
            .andExpect(status().isOk());

        // Validate the AccessControlDoor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAccessControlDoorToMatchAllProperties(updatedAccessControlDoor);
    }

    @Test
    @Transactional
    void putNonExistingAccessControlDoor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessControlDoor.setId(longCount.incrementAndGet());

        // Create the AccessControlDoor
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(accessControlDoor);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAccessControlDoorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, accessControlDoorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accessControlDoorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccessControlDoor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAccessControlDoor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessControlDoor.setId(longCount.incrementAndGet());

        // Create the AccessControlDoor
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(accessControlDoor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccessControlDoorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accessControlDoorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccessControlDoor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAccessControlDoor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessControlDoor.setId(longCount.incrementAndGet());

        // Create the AccessControlDoor
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(accessControlDoor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccessControlDoorMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accessControlDoorDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AccessControlDoor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAccessControlDoorWithPatch() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accessControlDoor using partial update
        AccessControlDoor partialUpdatedAccessControlDoor = new AccessControlDoor();
        partialUpdatedAccessControlDoor.setId(accessControlDoor.getId());

        partialUpdatedAccessControlDoor
            .description(UPDATED_DESCRIPTION)
            .functionType(UPDATED_FUNCTION_TYPE)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAccessControlDoorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAccessControlDoor.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAccessControlDoor))
            )
            .andExpect(status().isOk());

        // Validate the AccessControlDoor in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAccessControlDoorUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAccessControlDoor, accessControlDoor),
            getPersistedAccessControlDoor(accessControlDoor)
        );
    }

    @Test
    @Transactional
    void fullUpdateAccessControlDoorWithPatch() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accessControlDoor using partial update
        AccessControlDoor partialUpdatedAccessControlDoor = new AccessControlDoor();
        partialUpdatedAccessControlDoor.setId(accessControlDoor.getId());

        partialUpdatedAccessControlDoor
            .doorIndexCode(UPDATED_DOOR_INDEX_CODE)
            .doorName(UPDATED_DOOR_NAME)
            .memo(UPDATED_MEMO)
            .description(UPDATED_DESCRIPTION)
            .functionType(UPDATED_FUNCTION_TYPE)
            .inAndOutType(UPDATED_IN_AND_OUT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAccessControlDoorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAccessControlDoor.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAccessControlDoor))
            )
            .andExpect(status().isOk());

        // Validate the AccessControlDoor in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAccessControlDoorUpdatableFieldsEquals(
            partialUpdatedAccessControlDoor,
            getPersistedAccessControlDoor(partialUpdatedAccessControlDoor)
        );
    }

    @Test
    @Transactional
    void patchNonExistingAccessControlDoor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessControlDoor.setId(longCount.incrementAndGet());

        // Create the AccessControlDoor
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(accessControlDoor);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAccessControlDoorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, accessControlDoorDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(accessControlDoorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccessControlDoor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAccessControlDoor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessControlDoor.setId(longCount.incrementAndGet());

        // Create the AccessControlDoor
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(accessControlDoor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccessControlDoorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(accessControlDoorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccessControlDoor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAccessControlDoor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accessControlDoor.setId(longCount.incrementAndGet());

        // Create the AccessControlDoor
        AccessControlDoorDTO accessControlDoorDTO = accessControlDoorMapper.toDto(accessControlDoor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccessControlDoorMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(accessControlDoorDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AccessControlDoor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAccessControlDoor() throws Exception {
        // Initialize the database
        insertedAccessControlDoor = accessControlDoorRepository.saveAndFlush(accessControlDoor);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the accessControlDoor
        restAccessControlDoorMockMvc
            .perform(delete(ENTITY_API_URL_ID, accessControlDoor.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return accessControlDoorRepository.count();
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

    protected AccessControlDoor getPersistedAccessControlDoor(AccessControlDoor accessControlDoor) {
        return accessControlDoorRepository.findById(accessControlDoor.getId()).orElseThrow();
    }

    protected void assertPersistedAccessControlDoorToMatchAllProperties(AccessControlDoor expectedAccessControlDoor) {
        assertAccessControlDoorAllPropertiesEquals(expectedAccessControlDoor, getPersistedAccessControlDoor(expectedAccessControlDoor));
    }

    protected void assertPersistedAccessControlDoorToMatchUpdatableProperties(AccessControlDoor expectedAccessControlDoor) {
        assertAccessControlDoorAllUpdatablePropertiesEquals(
            expectedAccessControlDoor,
            getPersistedAccessControlDoor(expectedAccessControlDoor)
        );
    }
}
