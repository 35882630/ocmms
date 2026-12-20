package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialType;
import com.ocmms.cmms.repository.MaterialTypeRepository;
import com.ocmms.cmms.service.dto.MaterialTypeDTO;
import com.ocmms.cmms.service.mapper.MaterialTypeMapper;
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
 * Integration tests for the {@link MaterialTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialTypeResourceIT {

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

    private static final String ENTITY_API_URL = "/api/material-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialTypeRepository materialTypeRepository;

    @Autowired
    private MaterialTypeMapper materialTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialTypeMockMvc;

    private MaterialType materialType;

    private MaterialType insertedMaterialType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialType createEntity() {
        return new MaterialType()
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
    public static MaterialType createUpdatedEntity() {
        return new MaterialType()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        materialType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialType != null) {
            materialTypeRepository.delete(insertedMaterialType);
            insertedMaterialType = null;
        }
    }

    @Test
    @Transactional
    void createMaterialType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialType
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(materialType);
        var returnedMaterialTypeDTO = om.readValue(
            restMaterialTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialTypeDTO.class
        );

        // Validate the MaterialType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialType = materialTypeMapper.toEntity(returnedMaterialTypeDTO);
        assertMaterialTypeUpdatableFieldsEquals(returnedMaterialType, getPersistedMaterialType(returnedMaterialType));

        insertedMaterialType = returnedMaterialType;
    }

    @Test
    @Transactional
    void createMaterialTypeWithExistingId() throws Exception {
        // Create the MaterialType with an existing ID
        materialType.setId(1L);
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(materialType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMaterialTypes() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList
        restMaterialTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getMaterialType() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get the materialType
        restMaterialTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, materialType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getMaterialTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        Long id = materialType.getId();

        defaultMaterialTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where code equals to
        defaultMaterialTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where code in
        defaultMaterialTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where code is not null
        defaultMaterialTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where code contains
        defaultMaterialTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where code does not contain
        defaultMaterialTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where description equals to
        defaultMaterialTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where description in
        defaultMaterialTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where description is not null
        defaultMaterialTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where description contains
        defaultMaterialTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where description does not contain
        defaultMaterialTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where createdBy equals to
        defaultMaterialTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where createdBy in
        defaultMaterialTypeFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where createdBy is not null
        defaultMaterialTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where createdBy contains
        defaultMaterialTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where createdBy does not contain
        defaultMaterialTypeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where createdDate equals to
        defaultMaterialTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where createdDate in
        defaultMaterialTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where createdDate is not null
        defaultMaterialTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where lastModifiedBy equals to
        defaultMaterialTypeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where lastModifiedBy in
        defaultMaterialTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where lastModifiedBy is not null
        defaultMaterialTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where lastModifiedBy contains
        defaultMaterialTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where lastModifiedBy does not contain
        defaultMaterialTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where lastModifiedDate equals to
        defaultMaterialTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where lastModifiedDate in
        defaultMaterialTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        // Get all the materialTypeList where lastModifiedDate is not null
        defaultMaterialTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultMaterialTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialTypeShouldBeFound(shouldBeFound);
        defaultMaterialTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialTypeShouldBeFound(String filter) throws Exception {
        restMaterialTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restMaterialTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialTypeShouldNotBeFound(String filter) throws Exception {
        restMaterialTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialType() throws Exception {
        // Get the materialType
        restMaterialTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialType() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialType
        MaterialType updatedMaterialType = materialTypeRepository.findById(materialType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialType are not directly saved in db
        em.detach(updatedMaterialType);
        updatedMaterialType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(updatedMaterialType);

        restMaterialTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialTypeToMatchAllProperties(updatedMaterialType);
    }

    @Test
    @Transactional
    void putNonExistingMaterialType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialType.setId(longCount.incrementAndGet());

        // Create the MaterialType
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(materialType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialType.setId(longCount.incrementAndGet());

        // Create the MaterialType
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(materialType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialType.setId(longCount.incrementAndGet());

        // Create the MaterialType
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(materialType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialTypeWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialType using partial update
        MaterialType partialUpdatedMaterialType = new MaterialType();
        partialUpdatedMaterialType.setId(materialType.getId());

        partialUpdatedMaterialType.createdDate(UPDATED_CREATED_DATE).lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restMaterialTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialType))
            )
            .andExpect(status().isOk());

        // Validate the MaterialType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialType, materialType),
            getPersistedMaterialType(materialType)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialTypeWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialType using partial update
        MaterialType partialUpdatedMaterialType = new MaterialType();
        partialUpdatedMaterialType.setId(materialType.getId());

        partialUpdatedMaterialType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaterialTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialType))
            )
            .andExpect(status().isOk());

        // Validate the MaterialType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialTypeUpdatableFieldsEquals(partialUpdatedMaterialType, getPersistedMaterialType(partialUpdatedMaterialType));
    }

    @Test
    @Transactional
    void patchNonExistingMaterialType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialType.setId(longCount.incrementAndGet());

        // Create the MaterialType
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(materialType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialType.setId(longCount.incrementAndGet());

        // Create the MaterialType
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(materialType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialType.setId(longCount.incrementAndGet());

        // Create the MaterialType
        MaterialTypeDTO materialTypeDTO = materialTypeMapper.toDto(materialType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialType() throws Exception {
        // Initialize the database
        insertedMaterialType = materialTypeRepository.saveAndFlush(materialType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialType
        restMaterialTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialTypeRepository.count();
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

    protected MaterialType getPersistedMaterialType(MaterialType materialType) {
        return materialTypeRepository.findById(materialType.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialTypeToMatchAllProperties(MaterialType expectedMaterialType) {
        assertMaterialTypeAllPropertiesEquals(expectedMaterialType, getPersistedMaterialType(expectedMaterialType));
    }

    protected void assertPersistedMaterialTypeToMatchUpdatableProperties(MaterialType expectedMaterialType) {
        assertMaterialTypeAllUpdatablePropertiesEquals(expectedMaterialType, getPersistedMaterialType(expectedMaterialType));
    }
}
