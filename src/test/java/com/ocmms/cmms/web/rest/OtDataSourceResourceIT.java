package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OtDataSourceAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OtDataSource;
import com.ocmms.cmms.domain.OtDevice;
import com.ocmms.cmms.repository.OtDataSourceRepository;
import com.ocmms.cmms.service.OtDataSourceService;
import com.ocmms.cmms.service.dto.OtDataSourceDTO;
import com.ocmms.cmms.service.mapper.OtDataSourceMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
 * Integration tests for the {@link OtDataSourceResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OtDataSourceResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_CONNECTION_STRING = "AAAAAAAAAA";
    private static final String UPDATED_CONNECTION_STRING = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/ot-data-sources";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OtDataSourceRepository otDataSourceRepository;

    @Mock
    private OtDataSourceRepository otDataSourceRepositoryMock;

    @Autowired
    private OtDataSourceMapper otDataSourceMapper;

    @Mock
    private OtDataSourceService otDataSourceServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOtDataSourceMockMvc;

    private OtDataSource otDataSource;

    private OtDataSource insertedOtDataSource;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OtDataSource createEntity() {
        return new OtDataSource()
            .name(DEFAULT_NAME)
            .connectionString(DEFAULT_CONNECTION_STRING)
            .description(DEFAULT_DESCRIPTION)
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
    public static OtDataSource createUpdatedEntity() {
        return new OtDataSource()
            .name(UPDATED_NAME)
            .connectionString(UPDATED_CONNECTION_STRING)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        otDataSource = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOtDataSource != null) {
            otDataSourceRepository.delete(insertedOtDataSource);
            insertedOtDataSource = null;
        }
    }

    @Test
    @Transactional
    void createOtDataSource() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OtDataSource
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(otDataSource);
        var returnedOtDataSourceDTO = om.readValue(
            restOtDataSourceMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otDataSourceDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OtDataSourceDTO.class
        );

        // Validate the OtDataSource in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOtDataSource = otDataSourceMapper.toEntity(returnedOtDataSourceDTO);
        assertOtDataSourceUpdatableFieldsEquals(returnedOtDataSource, getPersistedOtDataSource(returnedOtDataSource));

        insertedOtDataSource = returnedOtDataSource;
    }

    @Test
    @Transactional
    void createOtDataSourceWithExistingId() throws Exception {
        // Create the OtDataSource with an existing ID
        otDataSource.setId(1L);
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(otDataSource);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOtDataSourceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otDataSourceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OtDataSource in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllOtDataSources() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList
        restOtDataSourceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(otDataSource.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].connectionString").value(hasItem(DEFAULT_CONNECTION_STRING)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOtDataSourcesWithEagerRelationshipsIsEnabled() throws Exception {
        when(otDataSourceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOtDataSourceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(otDataSourceServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOtDataSourcesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(otDataSourceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOtDataSourceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(otDataSourceRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOtDataSource() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get the otDataSource
        restOtDataSourceMockMvc
            .perform(get(ENTITY_API_URL_ID, otDataSource.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(otDataSource.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.connectionString").value(DEFAULT_CONNECTION_STRING))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getOtDataSourcesByIdFiltering() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        Long id = otDataSource.getId();

        defaultOtDataSourceFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOtDataSourceFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOtDataSourceFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where name equals to
        defaultOtDataSourceFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where name in
        defaultOtDataSourceFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where name is not null
        defaultOtDataSourceFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where name contains
        defaultOtDataSourceFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where name does not contain
        defaultOtDataSourceFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByConnectionStringIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where connectionString equals to
        defaultOtDataSourceFiltering(
            "connectionString.equals=" + DEFAULT_CONNECTION_STRING,
            "connectionString.equals=" + UPDATED_CONNECTION_STRING
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByConnectionStringIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where connectionString in
        defaultOtDataSourceFiltering(
            "connectionString.in=" + DEFAULT_CONNECTION_STRING + "," + UPDATED_CONNECTION_STRING,
            "connectionString.in=" + UPDATED_CONNECTION_STRING
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByConnectionStringIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where connectionString is not null
        defaultOtDataSourceFiltering("connectionString.specified=true", "connectionString.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByConnectionStringContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where connectionString contains
        defaultOtDataSourceFiltering(
            "connectionString.contains=" + DEFAULT_CONNECTION_STRING,
            "connectionString.contains=" + UPDATED_CONNECTION_STRING
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByConnectionStringNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where connectionString does not contain
        defaultOtDataSourceFiltering(
            "connectionString.doesNotContain=" + UPDATED_CONNECTION_STRING,
            "connectionString.doesNotContain=" + DEFAULT_CONNECTION_STRING
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where description equals to
        defaultOtDataSourceFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where description in
        defaultOtDataSourceFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where description is not null
        defaultOtDataSourceFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where description contains
        defaultOtDataSourceFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where description does not contain
        defaultOtDataSourceFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where createdBy equals to
        defaultOtDataSourceFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where createdBy in
        defaultOtDataSourceFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where createdBy is not null
        defaultOtDataSourceFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where createdBy contains
        defaultOtDataSourceFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where createdBy does not contain
        defaultOtDataSourceFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where createdDate equals to
        defaultOtDataSourceFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where createdDate in
        defaultOtDataSourceFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where createdDate is not null
        defaultOtDataSourceFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where lastModifiedBy equals to
        defaultOtDataSourceFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where lastModifiedBy in
        defaultOtDataSourceFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where lastModifiedBy is not null
        defaultOtDataSourceFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where lastModifiedBy contains
        defaultOtDataSourceFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where lastModifiedBy does not contain
        defaultOtDataSourceFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where lastModifiedDate equals to
        defaultOtDataSourceFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where lastModifiedDate in
        defaultOtDataSourceFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        // Get all the otDataSourceList where lastModifiedDate is not null
        defaultOtDataSourceFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDataSourcesByOtDeviceIsEqualToSomething() throws Exception {
        OtDevice otDevice;
        if (TestUtil.findAll(em, OtDevice.class).isEmpty()) {
            otDataSourceRepository.saveAndFlush(otDataSource);
            otDevice = OtDeviceResourceIT.createEntity();
        } else {
            otDevice = TestUtil.findAll(em, OtDevice.class).getFirst();
        }
        em.persist(otDevice);
        em.flush();
        otDataSource.setOtDevice(otDevice);
        otDataSourceRepository.saveAndFlush(otDataSource);
        Long otDeviceId = otDevice.getId();
        // Get all the otDataSourceList where otDevice equals to otDeviceId
        defaultOtDataSourceShouldBeFound("otDeviceId.equals=" + otDeviceId);

        // Get all the otDataSourceList where otDevice equals to (otDeviceId + 1)
        defaultOtDataSourceShouldNotBeFound("otDeviceId.equals=" + (otDeviceId + 1));
    }

    private void defaultOtDataSourceFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOtDataSourceShouldBeFound(shouldBeFound);
        defaultOtDataSourceShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOtDataSourceShouldBeFound(String filter) throws Exception {
        restOtDataSourceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(otDataSource.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].connectionString").value(hasItem(DEFAULT_CONNECTION_STRING)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restOtDataSourceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOtDataSourceShouldNotBeFound(String filter) throws Exception {
        restOtDataSourceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOtDataSourceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOtDataSource() throws Exception {
        // Get the otDataSource
        restOtDataSourceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOtDataSource() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otDataSource
        OtDataSource updatedOtDataSource = otDataSourceRepository.findById(otDataSource.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOtDataSource are not directly saved in db
        em.detach(updatedOtDataSource);
        updatedOtDataSource
            .name(UPDATED_NAME)
            .connectionString(UPDATED_CONNECTION_STRING)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(updatedOtDataSource);

        restOtDataSourceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, otDataSourceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otDataSourceDTO))
            )
            .andExpect(status().isOk());

        // Validate the OtDataSource in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOtDataSourceToMatchAllProperties(updatedOtDataSource);
    }

    @Test
    @Transactional
    void putNonExistingOtDataSource() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDataSource.setId(longCount.incrementAndGet());

        // Create the OtDataSource
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(otDataSource);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOtDataSourceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, otDataSourceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otDataSourceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtDataSource in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOtDataSource() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDataSource.setId(longCount.incrementAndGet());

        // Create the OtDataSource
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(otDataSource);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtDataSourceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otDataSourceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtDataSource in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOtDataSource() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDataSource.setId(longCount.incrementAndGet());

        // Create the OtDataSource
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(otDataSource);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtDataSourceMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otDataSourceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OtDataSource in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOtDataSourceWithPatch() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otDataSource using partial update
        OtDataSource partialUpdatedOtDataSource = new OtDataSource();
        partialUpdatedOtDataSource.setId(otDataSource.getId());

        partialUpdatedOtDataSource
            .name(UPDATED_NAME)
            .connectionString(UPDATED_CONNECTION_STRING)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOtDataSourceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOtDataSource.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOtDataSource))
            )
            .andExpect(status().isOk());

        // Validate the OtDataSource in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOtDataSourceUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOtDataSource, otDataSource),
            getPersistedOtDataSource(otDataSource)
        );
    }

    @Test
    @Transactional
    void fullUpdateOtDataSourceWithPatch() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otDataSource using partial update
        OtDataSource partialUpdatedOtDataSource = new OtDataSource();
        partialUpdatedOtDataSource.setId(otDataSource.getId());

        partialUpdatedOtDataSource
            .name(UPDATED_NAME)
            .connectionString(UPDATED_CONNECTION_STRING)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOtDataSourceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOtDataSource.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOtDataSource))
            )
            .andExpect(status().isOk());

        // Validate the OtDataSource in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOtDataSourceUpdatableFieldsEquals(partialUpdatedOtDataSource, getPersistedOtDataSource(partialUpdatedOtDataSource));
    }

    @Test
    @Transactional
    void patchNonExistingOtDataSource() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDataSource.setId(longCount.incrementAndGet());

        // Create the OtDataSource
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(otDataSource);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOtDataSourceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, otDataSourceDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(otDataSourceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtDataSource in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOtDataSource() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDataSource.setId(longCount.incrementAndGet());

        // Create the OtDataSource
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(otDataSource);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtDataSourceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(otDataSourceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtDataSource in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOtDataSource() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDataSource.setId(longCount.incrementAndGet());

        // Create the OtDataSource
        OtDataSourceDTO otDataSourceDTO = otDataSourceMapper.toDto(otDataSource);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtDataSourceMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(otDataSourceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OtDataSource in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOtDataSource() throws Exception {
        // Initialize the database
        insertedOtDataSource = otDataSourceRepository.saveAndFlush(otDataSource);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the otDataSource
        restOtDataSourceMockMvc
            .perform(delete(ENTITY_API_URL_ID, otDataSource.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return otDataSourceRepository.count();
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

    protected OtDataSource getPersistedOtDataSource(OtDataSource otDataSource) {
        return otDataSourceRepository.findById(otDataSource.getId()).orElseThrow();
    }

    protected void assertPersistedOtDataSourceToMatchAllProperties(OtDataSource expectedOtDataSource) {
        assertOtDataSourceAllPropertiesEquals(expectedOtDataSource, getPersistedOtDataSource(expectedOtDataSource));
    }

    protected void assertPersistedOtDataSourceToMatchUpdatableProperties(OtDataSource expectedOtDataSource) {
        assertOtDataSourceAllUpdatablePropertiesEquals(expectedOtDataSource, getPersistedOtDataSource(expectedOtDataSource));
    }
}
