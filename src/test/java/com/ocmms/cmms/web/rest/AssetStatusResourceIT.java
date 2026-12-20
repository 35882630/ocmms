package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.AssetStatusAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AssetStatus;
import com.ocmms.cmms.repository.AssetStatusRepository;
import com.ocmms.cmms.service.dto.AssetStatusDTO;
import com.ocmms.cmms.service.mapper.AssetStatusMapper;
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
 * Integration tests for the {@link AssetStatusResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AssetStatusResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/asset-statuses";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AssetStatusRepository assetStatusRepository;

    @Autowired
    private AssetStatusMapper assetStatusMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAssetStatusMockMvc;

    private AssetStatus assetStatus;

    private AssetStatus insertedAssetStatus;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AssetStatus createEntity() {
        return new AssetStatus()
            .code(DEFAULT_CODE)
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
    public static AssetStatus createUpdatedEntity() {
        return new AssetStatus()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        assetStatus = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAssetStatus != null) {
            assetStatusRepository.delete(insertedAssetStatus);
            insertedAssetStatus = null;
        }
    }

    @Test
    @Transactional
    void createAssetStatus() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AssetStatus
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(assetStatus);
        var returnedAssetStatusDTO = om.readValue(
            restAssetStatusMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(assetStatusDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AssetStatusDTO.class
        );

        // Validate the AssetStatus in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAssetStatus = assetStatusMapper.toEntity(returnedAssetStatusDTO);
        assertAssetStatusUpdatableFieldsEquals(returnedAssetStatus, getPersistedAssetStatus(returnedAssetStatus));

        insertedAssetStatus = returnedAssetStatus;
    }

    @Test
    @Transactional
    void createAssetStatusWithExistingId() throws Exception {
        // Create the AssetStatus with an existing ID
        assetStatus.setId(1L);
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(assetStatus);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAssetStatusMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(assetStatusDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AssetStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAssetStatuses() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList
        restAssetStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(assetStatus.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getAssetStatus() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get the assetStatus
        restAssetStatusMockMvc
            .perform(get(ENTITY_API_URL_ID, assetStatus.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(assetStatus.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getAssetStatusesByIdFiltering() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        Long id = assetStatus.getId();

        defaultAssetStatusFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAssetStatusFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAssetStatusFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where code equals to
        defaultAssetStatusFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where code in
        defaultAssetStatusFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where code is not null
        defaultAssetStatusFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where code contains
        defaultAssetStatusFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where code does not contain
        defaultAssetStatusFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where description equals to
        defaultAssetStatusFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where description in
        defaultAssetStatusFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where description is not null
        defaultAssetStatusFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetStatusesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where description contains
        defaultAssetStatusFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where description does not contain
        defaultAssetStatusFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where createdBy equals to
        defaultAssetStatusFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where createdBy in
        defaultAssetStatusFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where createdBy is not null
        defaultAssetStatusFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where createdBy contains
        defaultAssetStatusFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where createdBy does not contain
        defaultAssetStatusFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where createdDate equals to
        defaultAssetStatusFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where createdDate in
        defaultAssetStatusFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where createdDate is not null
        defaultAssetStatusFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetStatusesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where lastModifiedBy equals to
        defaultAssetStatusFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where lastModifiedBy in
        defaultAssetStatusFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where lastModifiedBy is not null
        defaultAssetStatusFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetStatusesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where lastModifiedBy contains
        defaultAssetStatusFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where lastModifiedBy does not contain
        defaultAssetStatusFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where lastModifiedDate equals to
        defaultAssetStatusFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where lastModifiedDate in
        defaultAssetStatusFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAssetStatusesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        // Get all the assetStatusList where lastModifiedDate is not null
        defaultAssetStatusFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultAssetStatusFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAssetStatusShouldBeFound(shouldBeFound);
        defaultAssetStatusShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAssetStatusShouldBeFound(String filter) throws Exception {
        restAssetStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(assetStatus.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restAssetStatusMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAssetStatusShouldNotBeFound(String filter) throws Exception {
        restAssetStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAssetStatusMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAssetStatus() throws Exception {
        // Get the assetStatus
        restAssetStatusMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAssetStatus() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the assetStatus
        AssetStatus updatedAssetStatus = assetStatusRepository.findById(assetStatus.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAssetStatus are not directly saved in db
        em.detach(updatedAssetStatus);
        updatedAssetStatus
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(updatedAssetStatus);

        restAssetStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, assetStatusDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(assetStatusDTO))
            )
            .andExpect(status().isOk());

        // Validate the AssetStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAssetStatusToMatchAllProperties(updatedAssetStatus);
    }

    @Test
    @Transactional
    void putNonExistingAssetStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetStatus.setId(longCount.incrementAndGet());

        // Create the AssetStatus
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(assetStatus);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAssetStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, assetStatusDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(assetStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AssetStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAssetStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetStatus.setId(longCount.incrementAndGet());

        // Create the AssetStatus
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(assetStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAssetStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(assetStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AssetStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAssetStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetStatus.setId(longCount.incrementAndGet());

        // Create the AssetStatus
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(assetStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAssetStatusMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(assetStatusDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AssetStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAssetStatusWithPatch() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the assetStatus using partial update
        AssetStatus partialUpdatedAssetStatus = new AssetStatus();
        partialUpdatedAssetStatus.setId(assetStatus.getId());

        partialUpdatedAssetStatus.code(UPDATED_CODE).createdBy(UPDATED_CREATED_BY).lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAssetStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAssetStatus.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAssetStatus))
            )
            .andExpect(status().isOk());

        // Validate the AssetStatus in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAssetStatusUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAssetStatus, assetStatus),
            getPersistedAssetStatus(assetStatus)
        );
    }

    @Test
    @Transactional
    void fullUpdateAssetStatusWithPatch() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the assetStatus using partial update
        AssetStatus partialUpdatedAssetStatus = new AssetStatus();
        partialUpdatedAssetStatus.setId(assetStatus.getId());

        partialUpdatedAssetStatus
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAssetStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAssetStatus.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAssetStatus))
            )
            .andExpect(status().isOk());

        // Validate the AssetStatus in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAssetStatusUpdatableFieldsEquals(partialUpdatedAssetStatus, getPersistedAssetStatus(partialUpdatedAssetStatus));
    }

    @Test
    @Transactional
    void patchNonExistingAssetStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetStatus.setId(longCount.incrementAndGet());

        // Create the AssetStatus
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(assetStatus);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAssetStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, assetStatusDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(assetStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AssetStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAssetStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetStatus.setId(longCount.incrementAndGet());

        // Create the AssetStatus
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(assetStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAssetStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(assetStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AssetStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAssetStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetStatus.setId(longCount.incrementAndGet());

        // Create the AssetStatus
        AssetStatusDTO assetStatusDTO = assetStatusMapper.toDto(assetStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAssetStatusMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(assetStatusDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AssetStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAssetStatus() throws Exception {
        // Initialize the database
        insertedAssetStatus = assetStatusRepository.saveAndFlush(assetStatus);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the assetStatus
        restAssetStatusMockMvc
            .perform(delete(ENTITY_API_URL_ID, assetStatus.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return assetStatusRepository.count();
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

    protected AssetStatus getPersistedAssetStatus(AssetStatus assetStatus) {
        return assetStatusRepository.findById(assetStatus.getId()).orElseThrow();
    }

    protected void assertPersistedAssetStatusToMatchAllProperties(AssetStatus expectedAssetStatus) {
        assertAssetStatusAllPropertiesEquals(expectedAssetStatus, getPersistedAssetStatus(expectedAssetStatus));
    }

    protected void assertPersistedAssetStatusToMatchUpdatableProperties(AssetStatus expectedAssetStatus) {
        assertAssetStatusAllUpdatablePropertiesEquals(expectedAssetStatus, getPersistedAssetStatus(expectedAssetStatus));
    }
}
