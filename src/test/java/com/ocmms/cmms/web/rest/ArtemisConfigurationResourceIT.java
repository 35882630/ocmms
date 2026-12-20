package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ArtemisConfigurationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ArtemisConfiguration;
import com.ocmms.cmms.repository.ArtemisConfigurationRepository;
import com.ocmms.cmms.service.dto.ArtemisConfigurationDTO;
import com.ocmms.cmms.service.mapper.ArtemisConfigurationMapper;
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
 * Integration tests for the {@link ArtemisConfigurationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ArtemisConfigurationResourceIT {

    private static final String DEFAULT_PATH = "AAAAAAAAAA";
    private static final String UPDATED_PATH = "BBBBBBBBBB";

    private static final String DEFAULT_HOST = "AAAAAAAAAA";
    private static final String UPDATED_HOST = "BBBBBBBBBB";

    private static final String DEFAULT_APP_KEY = "AAAAAAAAAA";
    private static final String UPDATED_APP_KEY = "BBBBBBBBBB";

    private static final String DEFAULT_APP_SECRET = "AAAAAAAAAA";
    private static final String UPDATED_APP_SECRET = "BBBBBBBBBB";

    private static final String DEFAULT_PAGE_SIZE = "AAAAAAAAAA";
    private static final String UPDATED_PAGE_SIZE = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ENABLED = false;
    private static final Boolean UPDATED_ENABLED = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/artemis-configurations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ArtemisConfigurationRepository artemisConfigurationRepository;

    @Autowired
    private ArtemisConfigurationMapper artemisConfigurationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restArtemisConfigurationMockMvc;

    private ArtemisConfiguration artemisConfiguration;

    private ArtemisConfiguration insertedArtemisConfiguration;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ArtemisConfiguration createEntity() {
        return new ArtemisConfiguration()
            .path(DEFAULT_PATH)
            .host(DEFAULT_HOST)
            .appKey(DEFAULT_APP_KEY)
            .appSecret(DEFAULT_APP_SECRET)
            .pageSize(DEFAULT_PAGE_SIZE)
            .enabled(DEFAULT_ENABLED)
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
    public static ArtemisConfiguration createUpdatedEntity() {
        return new ArtemisConfiguration()
            .path(UPDATED_PATH)
            .host(UPDATED_HOST)
            .appKey(UPDATED_APP_KEY)
            .appSecret(UPDATED_APP_SECRET)
            .pageSize(UPDATED_PAGE_SIZE)
            .enabled(UPDATED_ENABLED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        artemisConfiguration = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedArtemisConfiguration != null) {
            artemisConfigurationRepository.delete(insertedArtemisConfiguration);
            insertedArtemisConfiguration = null;
        }
    }

    @Test
    @Transactional
    void createArtemisConfiguration() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ArtemisConfiguration
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(artemisConfiguration);
        var returnedArtemisConfigurationDTO = om.readValue(
            restArtemisConfigurationMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(artemisConfigurationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ArtemisConfigurationDTO.class
        );

        // Validate the ArtemisConfiguration in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedArtemisConfiguration = artemisConfigurationMapper.toEntity(returnedArtemisConfigurationDTO);
        assertArtemisConfigurationUpdatableFieldsEquals(
            returnedArtemisConfiguration,
            getPersistedArtemisConfiguration(returnedArtemisConfiguration)
        );

        insertedArtemisConfiguration = returnedArtemisConfiguration;
    }

    @Test
    @Transactional
    void createArtemisConfigurationWithExistingId() throws Exception {
        // Create the ArtemisConfiguration with an existing ID
        artemisConfiguration.setId(1L);
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(artemisConfiguration);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restArtemisConfigurationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(artemisConfigurationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ArtemisConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurations() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList
        restArtemisConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(artemisConfiguration.getId().intValue())))
            .andExpect(jsonPath("$.[*].path").value(hasItem(DEFAULT_PATH)))
            .andExpect(jsonPath("$.[*].host").value(hasItem(DEFAULT_HOST)))
            .andExpect(jsonPath("$.[*].appKey").value(hasItem(DEFAULT_APP_KEY)))
            .andExpect(jsonPath("$.[*].appSecret").value(hasItem(DEFAULT_APP_SECRET)))
            .andExpect(jsonPath("$.[*].pageSize").value(hasItem(DEFAULT_PAGE_SIZE)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getArtemisConfiguration() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get the artemisConfiguration
        restArtemisConfigurationMockMvc
            .perform(get(ENTITY_API_URL_ID, artemisConfiguration.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(artemisConfiguration.getId().intValue()))
            .andExpect(jsonPath("$.path").value(DEFAULT_PATH))
            .andExpect(jsonPath("$.host").value(DEFAULT_HOST))
            .andExpect(jsonPath("$.appKey").value(DEFAULT_APP_KEY))
            .andExpect(jsonPath("$.appSecret").value(DEFAULT_APP_SECRET))
            .andExpect(jsonPath("$.pageSize").value(DEFAULT_PAGE_SIZE))
            .andExpect(jsonPath("$.enabled").value(DEFAULT_ENABLED))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getArtemisConfigurationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        Long id = artemisConfiguration.getId();

        defaultArtemisConfigurationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultArtemisConfigurationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultArtemisConfigurationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPathIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where path equals to
        defaultArtemisConfigurationFiltering("path.equals=" + DEFAULT_PATH, "path.equals=" + UPDATED_PATH);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPathIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where path in
        defaultArtemisConfigurationFiltering("path.in=" + DEFAULT_PATH + "," + UPDATED_PATH, "path.in=" + UPDATED_PATH);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPathIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where path is not null
        defaultArtemisConfigurationFiltering("path.specified=true", "path.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPathContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where path contains
        defaultArtemisConfigurationFiltering("path.contains=" + DEFAULT_PATH, "path.contains=" + UPDATED_PATH);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPathNotContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where path does not contain
        defaultArtemisConfigurationFiltering("path.doesNotContain=" + UPDATED_PATH, "path.doesNotContain=" + DEFAULT_PATH);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByHostIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where host equals to
        defaultArtemisConfigurationFiltering("host.equals=" + DEFAULT_HOST, "host.equals=" + UPDATED_HOST);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByHostIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where host in
        defaultArtemisConfigurationFiltering("host.in=" + DEFAULT_HOST + "," + UPDATED_HOST, "host.in=" + UPDATED_HOST);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByHostIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where host is not null
        defaultArtemisConfigurationFiltering("host.specified=true", "host.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByHostContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where host contains
        defaultArtemisConfigurationFiltering("host.contains=" + DEFAULT_HOST, "host.contains=" + UPDATED_HOST);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByHostNotContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where host does not contain
        defaultArtemisConfigurationFiltering("host.doesNotContain=" + UPDATED_HOST, "host.doesNotContain=" + DEFAULT_HOST);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppKeyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appKey equals to
        defaultArtemisConfigurationFiltering("appKey.equals=" + DEFAULT_APP_KEY, "appKey.equals=" + UPDATED_APP_KEY);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppKeyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appKey in
        defaultArtemisConfigurationFiltering("appKey.in=" + DEFAULT_APP_KEY + "," + UPDATED_APP_KEY, "appKey.in=" + UPDATED_APP_KEY);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppKeyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appKey is not null
        defaultArtemisConfigurationFiltering("appKey.specified=true", "appKey.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppKeyContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appKey contains
        defaultArtemisConfigurationFiltering("appKey.contains=" + DEFAULT_APP_KEY, "appKey.contains=" + UPDATED_APP_KEY);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppKeyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appKey does not contain
        defaultArtemisConfigurationFiltering("appKey.doesNotContain=" + UPDATED_APP_KEY, "appKey.doesNotContain=" + DEFAULT_APP_KEY);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppSecretIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appSecret equals to
        defaultArtemisConfigurationFiltering("appSecret.equals=" + DEFAULT_APP_SECRET, "appSecret.equals=" + UPDATED_APP_SECRET);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppSecretIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appSecret in
        defaultArtemisConfigurationFiltering(
            "appSecret.in=" + DEFAULT_APP_SECRET + "," + UPDATED_APP_SECRET,
            "appSecret.in=" + UPDATED_APP_SECRET
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppSecretIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appSecret is not null
        defaultArtemisConfigurationFiltering("appSecret.specified=true", "appSecret.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppSecretContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appSecret contains
        defaultArtemisConfigurationFiltering("appSecret.contains=" + DEFAULT_APP_SECRET, "appSecret.contains=" + UPDATED_APP_SECRET);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByAppSecretNotContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where appSecret does not contain
        defaultArtemisConfigurationFiltering(
            "appSecret.doesNotContain=" + UPDATED_APP_SECRET,
            "appSecret.doesNotContain=" + DEFAULT_APP_SECRET
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPageSizeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where pageSize equals to
        defaultArtemisConfigurationFiltering("pageSize.equals=" + DEFAULT_PAGE_SIZE, "pageSize.equals=" + UPDATED_PAGE_SIZE);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPageSizeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where pageSize in
        defaultArtemisConfigurationFiltering(
            "pageSize.in=" + DEFAULT_PAGE_SIZE + "," + UPDATED_PAGE_SIZE,
            "pageSize.in=" + UPDATED_PAGE_SIZE
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPageSizeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where pageSize is not null
        defaultArtemisConfigurationFiltering("pageSize.specified=true", "pageSize.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPageSizeContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where pageSize contains
        defaultArtemisConfigurationFiltering("pageSize.contains=" + DEFAULT_PAGE_SIZE, "pageSize.contains=" + UPDATED_PAGE_SIZE);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByPageSizeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where pageSize does not contain
        defaultArtemisConfigurationFiltering(
            "pageSize.doesNotContain=" + UPDATED_PAGE_SIZE,
            "pageSize.doesNotContain=" + DEFAULT_PAGE_SIZE
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByEnabledIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where enabled equals to
        defaultArtemisConfigurationFiltering("enabled.equals=" + DEFAULT_ENABLED, "enabled.equals=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByEnabledIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where enabled in
        defaultArtemisConfigurationFiltering("enabled.in=" + DEFAULT_ENABLED + "," + UPDATED_ENABLED, "enabled.in=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByEnabledIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where enabled is not null
        defaultArtemisConfigurationFiltering("enabled.specified=true", "enabled.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where createdBy equals to
        defaultArtemisConfigurationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where createdBy in
        defaultArtemisConfigurationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where createdBy is not null
        defaultArtemisConfigurationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where createdBy contains
        defaultArtemisConfigurationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where createdBy does not contain
        defaultArtemisConfigurationFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where createdDate equals to
        defaultArtemisConfigurationFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where createdDate in
        defaultArtemisConfigurationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where createdDate is not null
        defaultArtemisConfigurationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where lastModifiedBy equals to
        defaultArtemisConfigurationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where lastModifiedBy in
        defaultArtemisConfigurationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where lastModifiedBy is not null
        defaultArtemisConfigurationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where lastModifiedBy contains
        defaultArtemisConfigurationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where lastModifiedBy does not contain
        defaultArtemisConfigurationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where lastModifiedDate equals to
        defaultArtemisConfigurationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where lastModifiedDate in
        defaultArtemisConfigurationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllArtemisConfigurationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        // Get all the artemisConfigurationList where lastModifiedDate is not null
        defaultArtemisConfigurationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultArtemisConfigurationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultArtemisConfigurationShouldBeFound(shouldBeFound);
        defaultArtemisConfigurationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultArtemisConfigurationShouldBeFound(String filter) throws Exception {
        restArtemisConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(artemisConfiguration.getId().intValue())))
            .andExpect(jsonPath("$.[*].path").value(hasItem(DEFAULT_PATH)))
            .andExpect(jsonPath("$.[*].host").value(hasItem(DEFAULT_HOST)))
            .andExpect(jsonPath("$.[*].appKey").value(hasItem(DEFAULT_APP_KEY)))
            .andExpect(jsonPath("$.[*].appSecret").value(hasItem(DEFAULT_APP_SECRET)))
            .andExpect(jsonPath("$.[*].pageSize").value(hasItem(DEFAULT_PAGE_SIZE)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restArtemisConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultArtemisConfigurationShouldNotBeFound(String filter) throws Exception {
        restArtemisConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restArtemisConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingArtemisConfiguration() throws Exception {
        // Get the artemisConfiguration
        restArtemisConfigurationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingArtemisConfiguration() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the artemisConfiguration
        ArtemisConfiguration updatedArtemisConfiguration = artemisConfigurationRepository
            .findById(artemisConfiguration.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedArtemisConfiguration are not directly saved in db
        em.detach(updatedArtemisConfiguration);
        updatedArtemisConfiguration
            .path(UPDATED_PATH)
            .host(UPDATED_HOST)
            .appKey(UPDATED_APP_KEY)
            .appSecret(UPDATED_APP_SECRET)
            .pageSize(UPDATED_PAGE_SIZE)
            .enabled(UPDATED_ENABLED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(updatedArtemisConfiguration);

        restArtemisConfigurationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, artemisConfigurationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(artemisConfigurationDTO))
            )
            .andExpect(status().isOk());

        // Validate the ArtemisConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedArtemisConfigurationToMatchAllProperties(updatedArtemisConfiguration);
    }

    @Test
    @Transactional
    void putNonExistingArtemisConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        artemisConfiguration.setId(longCount.incrementAndGet());

        // Create the ArtemisConfiguration
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(artemisConfiguration);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restArtemisConfigurationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, artemisConfigurationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(artemisConfigurationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArtemisConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchArtemisConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        artemisConfiguration.setId(longCount.incrementAndGet());

        // Create the ArtemisConfiguration
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(artemisConfiguration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restArtemisConfigurationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(artemisConfigurationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArtemisConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamArtemisConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        artemisConfiguration.setId(longCount.incrementAndGet());

        // Create the ArtemisConfiguration
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(artemisConfiguration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restArtemisConfigurationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(artemisConfigurationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ArtemisConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateArtemisConfigurationWithPatch() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the artemisConfiguration using partial update
        ArtemisConfiguration partialUpdatedArtemisConfiguration = new ArtemisConfiguration();
        partialUpdatedArtemisConfiguration.setId(artemisConfiguration.getId());

        partialUpdatedArtemisConfiguration
            .path(UPDATED_PATH)
            .host(UPDATED_HOST)
            .appSecret(UPDATED_APP_SECRET)
            .enabled(UPDATED_ENABLED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restArtemisConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedArtemisConfiguration.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedArtemisConfiguration))
            )
            .andExpect(status().isOk());

        // Validate the ArtemisConfiguration in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertArtemisConfigurationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedArtemisConfiguration, artemisConfiguration),
            getPersistedArtemisConfiguration(artemisConfiguration)
        );
    }

    @Test
    @Transactional
    void fullUpdateArtemisConfigurationWithPatch() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the artemisConfiguration using partial update
        ArtemisConfiguration partialUpdatedArtemisConfiguration = new ArtemisConfiguration();
        partialUpdatedArtemisConfiguration.setId(artemisConfiguration.getId());

        partialUpdatedArtemisConfiguration
            .path(UPDATED_PATH)
            .host(UPDATED_HOST)
            .appKey(UPDATED_APP_KEY)
            .appSecret(UPDATED_APP_SECRET)
            .pageSize(UPDATED_PAGE_SIZE)
            .enabled(UPDATED_ENABLED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restArtemisConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedArtemisConfiguration.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedArtemisConfiguration))
            )
            .andExpect(status().isOk());

        // Validate the ArtemisConfiguration in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertArtemisConfigurationUpdatableFieldsEquals(
            partialUpdatedArtemisConfiguration,
            getPersistedArtemisConfiguration(partialUpdatedArtemisConfiguration)
        );
    }

    @Test
    @Transactional
    void patchNonExistingArtemisConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        artemisConfiguration.setId(longCount.incrementAndGet());

        // Create the ArtemisConfiguration
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(artemisConfiguration);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restArtemisConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, artemisConfigurationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(artemisConfigurationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArtemisConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchArtemisConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        artemisConfiguration.setId(longCount.incrementAndGet());

        // Create the ArtemisConfiguration
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(artemisConfiguration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restArtemisConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(artemisConfigurationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArtemisConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamArtemisConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        artemisConfiguration.setId(longCount.incrementAndGet());

        // Create the ArtemisConfiguration
        ArtemisConfigurationDTO artemisConfigurationDTO = artemisConfigurationMapper.toDto(artemisConfiguration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restArtemisConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(artemisConfigurationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ArtemisConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteArtemisConfiguration() throws Exception {
        // Initialize the database
        insertedArtemisConfiguration = artemisConfigurationRepository.saveAndFlush(artemisConfiguration);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the artemisConfiguration
        restArtemisConfigurationMockMvc
            .perform(delete(ENTITY_API_URL_ID, artemisConfiguration.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return artemisConfigurationRepository.count();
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

    protected ArtemisConfiguration getPersistedArtemisConfiguration(ArtemisConfiguration artemisConfiguration) {
        return artemisConfigurationRepository.findById(artemisConfiguration.getId()).orElseThrow();
    }

    protected void assertPersistedArtemisConfigurationToMatchAllProperties(ArtemisConfiguration expectedArtemisConfiguration) {
        assertArtemisConfigurationAllPropertiesEquals(
            expectedArtemisConfiguration,
            getPersistedArtemisConfiguration(expectedArtemisConfiguration)
        );
    }

    protected void assertPersistedArtemisConfigurationToMatchUpdatableProperties(ArtemisConfiguration expectedArtemisConfiguration) {
        assertArtemisConfigurationAllUpdatablePropertiesEquals(
            expectedArtemisConfiguration,
            getPersistedArtemisConfiguration(expectedArtemisConfiguration)
        );
    }
}
