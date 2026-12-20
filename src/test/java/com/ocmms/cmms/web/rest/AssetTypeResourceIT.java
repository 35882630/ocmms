package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.AssetTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AssetType;
import com.ocmms.cmms.repository.AssetTypeRepository;
import com.ocmms.cmms.service.dto.AssetTypeDTO;
import com.ocmms.cmms.service.mapper.AssetTypeMapper;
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
 * Integration tests for the {@link AssetTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AssetTypeResourceIT {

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

    private static final String ENTITY_API_URL = "/api/asset-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AssetTypeRepository assetTypeRepository;

    @Autowired
    private AssetTypeMapper assetTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAssetTypeMockMvc;

    private AssetType assetType;

    private AssetType insertedAssetType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AssetType createEntity() {
        return new AssetType()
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
    public static AssetType createUpdatedEntity() {
        return new AssetType()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        assetType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAssetType != null) {
            assetTypeRepository.delete(insertedAssetType);
            insertedAssetType = null;
        }
    }

    @Test
    @Transactional
    void createAssetType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AssetType
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);
        var returnedAssetTypeDTO = om.readValue(
            restAssetTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(assetTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AssetTypeDTO.class
        );

        // Validate the AssetType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAssetType = assetTypeMapper.toEntity(returnedAssetTypeDTO);
        assertAssetTypeUpdatableFieldsEquals(returnedAssetType, getPersistedAssetType(returnedAssetType));

        insertedAssetType = returnedAssetType;
    }

    @Test
    @Transactional
    void createAssetTypeWithExistingId() throws Exception {
        // Create the AssetType with an existing ID
        assetType.setId(1L);
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAssetTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(assetTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AssetType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        assetType.setCode(null);

        // Create the AssetType, which fails.
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);

        restAssetTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(assetTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAssetTypes() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList
        restAssetTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(assetType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getAssetType() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get the assetType
        restAssetTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, assetType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(assetType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getAssetTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        Long id = assetType.getId();

        defaultAssetTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAssetTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAssetTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where code equals to
        defaultAssetTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where code in
        defaultAssetTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where code is not null
        defaultAssetTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where code contains
        defaultAssetTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where code does not contain
        defaultAssetTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllAssetTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where description equals to
        defaultAssetTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAssetTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where description in
        defaultAssetTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllAssetTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where description is not null
        defaultAssetTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where description contains
        defaultAssetTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAssetTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where description does not contain
        defaultAssetTypeFiltering("description.doesNotContain=" + UPDATED_DESCRIPTION, "description.doesNotContain=" + DEFAULT_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where createdBy equals to
        defaultAssetTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where createdBy in
        defaultAssetTypeFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where createdBy is not null
        defaultAssetTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where createdBy contains
        defaultAssetTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where createdBy does not contain
        defaultAssetTypeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where createdDate equals to
        defaultAssetTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAssetTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where createdDate in
        defaultAssetTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAssetTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where createdDate is not null
        defaultAssetTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where lastModifiedBy equals to
        defaultAssetTypeFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllAssetTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where lastModifiedBy in
        defaultAssetTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAssetTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where lastModifiedBy is not null
        defaultAssetTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAssetTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where lastModifiedBy contains
        defaultAssetTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAssetTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where lastModifiedBy does not contain
        defaultAssetTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAssetTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where lastModifiedDate equals to
        defaultAssetTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAssetTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where lastModifiedDate in
        defaultAssetTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAssetTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        // Get all the assetTypeList where lastModifiedDate is not null
        defaultAssetTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultAssetTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAssetTypeShouldBeFound(shouldBeFound);
        defaultAssetTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAssetTypeShouldBeFound(String filter) throws Exception {
        restAssetTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(assetType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restAssetTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAssetTypeShouldNotBeFound(String filter) throws Exception {
        restAssetTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAssetTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAssetType() throws Exception {
        // Get the assetType
        restAssetTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAssetType() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the assetType
        AssetType updatedAssetType = assetTypeRepository.findById(assetType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAssetType are not directly saved in db
        em.detach(updatedAssetType);
        updatedAssetType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(updatedAssetType);

        restAssetTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, assetTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(assetTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the AssetType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAssetTypeToMatchAllProperties(updatedAssetType);
    }

    @Test
    @Transactional
    void putNonExistingAssetType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetType.setId(longCount.incrementAndGet());

        // Create the AssetType
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAssetTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, assetTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(assetTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AssetType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAssetType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetType.setId(longCount.incrementAndGet());

        // Create the AssetType
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAssetTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(assetTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AssetType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAssetType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetType.setId(longCount.incrementAndGet());

        // Create the AssetType
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAssetTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(assetTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AssetType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAssetTypeWithPatch() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the assetType using partial update
        AssetType partialUpdatedAssetType = new AssetType();
        partialUpdatedAssetType.setId(assetType.getId());

        partialUpdatedAssetType.createdBy(UPDATED_CREATED_BY).createdDate(UPDATED_CREATED_DATE).lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restAssetTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAssetType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAssetType))
            )
            .andExpect(status().isOk());

        // Validate the AssetType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAssetTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAssetType, assetType),
            getPersistedAssetType(assetType)
        );
    }

    @Test
    @Transactional
    void fullUpdateAssetTypeWithPatch() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the assetType using partial update
        AssetType partialUpdatedAssetType = new AssetType();
        partialUpdatedAssetType.setId(assetType.getId());

        partialUpdatedAssetType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAssetTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAssetType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAssetType))
            )
            .andExpect(status().isOk());

        // Validate the AssetType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAssetTypeUpdatableFieldsEquals(partialUpdatedAssetType, getPersistedAssetType(partialUpdatedAssetType));
    }

    @Test
    @Transactional
    void patchNonExistingAssetType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetType.setId(longCount.incrementAndGet());

        // Create the AssetType
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAssetTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, assetTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(assetTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AssetType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAssetType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetType.setId(longCount.incrementAndGet());

        // Create the AssetType
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAssetTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(assetTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AssetType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAssetType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        assetType.setId(longCount.incrementAndGet());

        // Create the AssetType
        AssetTypeDTO assetTypeDTO = assetTypeMapper.toDto(assetType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAssetTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(assetTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AssetType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAssetType() throws Exception {
        // Initialize the database
        insertedAssetType = assetTypeRepository.saveAndFlush(assetType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the assetType
        restAssetTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, assetType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return assetTypeRepository.count();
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

    protected AssetType getPersistedAssetType(AssetType assetType) {
        return assetTypeRepository.findById(assetType.getId()).orElseThrow();
    }

    protected void assertPersistedAssetTypeToMatchAllProperties(AssetType expectedAssetType) {
        assertAssetTypeAllPropertiesEquals(expectedAssetType, getPersistedAssetType(expectedAssetType));
    }

    protected void assertPersistedAssetTypeToMatchUpdatableProperties(AssetType expectedAssetType) {
        assertAssetTypeAllUpdatablePropertiesEquals(expectedAssetType, getPersistedAssetType(expectedAssetType));
    }
}
