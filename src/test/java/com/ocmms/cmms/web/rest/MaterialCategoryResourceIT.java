package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialCategoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialCategory;
import com.ocmms.cmms.repository.MaterialCategoryRepository;
import com.ocmms.cmms.service.dto.MaterialCategoryDTO;
import com.ocmms.cmms.service.mapper.MaterialCategoryMapper;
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
 * Integration tests for the {@link MaterialCategoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialCategoryResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/material-categories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialCategoryRepository materialCategoryRepository;

    @Autowired
    private MaterialCategoryMapper materialCategoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialCategoryMockMvc;

    private MaterialCategory materialCategory;

    private MaterialCategory insertedMaterialCategory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialCategory createEntity() {
        return new MaterialCategory()
            .code(DEFAULT_CODE)
            .description(DEFAULT_DESCRIPTION)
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
    public static MaterialCategory createUpdatedEntity() {
        return new MaterialCategory()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        materialCategory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialCategory != null) {
            materialCategoryRepository.delete(insertedMaterialCategory);
            insertedMaterialCategory = null;
        }
    }

    @Test
    @Transactional
    void createMaterialCategory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);
        var returnedMaterialCategoryDTO = om.readValue(
            restMaterialCategoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialCategoryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialCategoryDTO.class
        );

        // Validate the MaterialCategory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialCategory = materialCategoryMapper.toEntity(returnedMaterialCategoryDTO);
        assertMaterialCategoryUpdatableFieldsEquals(returnedMaterialCategory, getPersistedMaterialCategory(returnedMaterialCategory));

        insertedMaterialCategory = returnedMaterialCategory;
    }

    @Test
    @Transactional
    void createMaterialCategoryWithExistingId() throws Exception {
        // Create the MaterialCategory with an existing ID
        materialCategory.setId(1L);
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialCategoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMaterialCategories() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getMaterialCategory() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get the materialCategory
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL_ID, materialCategory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialCategory.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getMaterialCategoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        Long id = materialCategory.getId();

        defaultMaterialCategoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialCategoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialCategoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where code equals to
        defaultMaterialCategoryFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where code in
        defaultMaterialCategoryFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where code is not null
        defaultMaterialCategoryFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where code contains
        defaultMaterialCategoryFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where code does not contain
        defaultMaterialCategoryFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description equals to
        defaultMaterialCategoryFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description in
        defaultMaterialCategoryFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description is not null
        defaultMaterialCategoryFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description contains
        defaultMaterialCategoryFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description does not contain
        defaultMaterialCategoryFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where memo equals to
        defaultMaterialCategoryFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where memo in
        defaultMaterialCategoryFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where memo is not null
        defaultMaterialCategoryFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where memo contains
        defaultMaterialCategoryFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where memo does not contain
        defaultMaterialCategoryFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where createdBy equals to
        defaultMaterialCategoryFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where createdBy in
        defaultMaterialCategoryFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where createdBy is not null
        defaultMaterialCategoryFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where createdBy contains
        defaultMaterialCategoryFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where createdBy does not contain
        defaultMaterialCategoryFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where createdDate equals to
        defaultMaterialCategoryFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where createdDate in
        defaultMaterialCategoryFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where createdDate is not null
        defaultMaterialCategoryFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where lastModifiedBy equals to
        defaultMaterialCategoryFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where lastModifiedBy in
        defaultMaterialCategoryFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where lastModifiedBy is not null
        defaultMaterialCategoryFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where lastModifiedBy contains
        defaultMaterialCategoryFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where lastModifiedBy does not contain
        defaultMaterialCategoryFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where lastModifiedDate equals to
        defaultMaterialCategoryFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where lastModifiedDate in
        defaultMaterialCategoryFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where lastModifiedDate is not null
        defaultMaterialCategoryFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultMaterialCategoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialCategoryShouldBeFound(shouldBeFound);
        defaultMaterialCategoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialCategoryShouldBeFound(String filter) throws Exception {
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialCategoryShouldNotBeFound(String filter) throws Exception {
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialCategory() throws Exception {
        // Get the materialCategory
        restMaterialCategoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialCategory() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialCategory
        MaterialCategory updatedMaterialCategory = materialCategoryRepository.findById(materialCategory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialCategory are not directly saved in db
        em.detach(updatedMaterialCategory);
        updatedMaterialCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(updatedMaterialCategory);

        restMaterialCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialCategoryToMatchAllProperties(updatedMaterialCategory);
    }

    @Test
    @Transactional
    void putNonExistingMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialCategory using partial update
        MaterialCategory partialUpdatedMaterialCategory = new MaterialCategory();
        partialUpdatedMaterialCategory.setId(materialCategory.getId());

        partialUpdatedMaterialCategory.code(UPDATED_CODE).createdBy(UPDATED_CREATED_BY);

        restMaterialCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialCategory))
            )
            .andExpect(status().isOk());

        // Validate the MaterialCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialCategoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialCategory, materialCategory),
            getPersistedMaterialCategory(materialCategory)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialCategory using partial update
        MaterialCategory partialUpdatedMaterialCategory = new MaterialCategory();
        partialUpdatedMaterialCategory.setId(materialCategory.getId());

        partialUpdatedMaterialCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaterialCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialCategory))
            )
            .andExpect(status().isOk());

        // Validate the MaterialCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialCategoryUpdatableFieldsEquals(
            partialUpdatedMaterialCategory,
            getPersistedMaterialCategory(partialUpdatedMaterialCategory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialCategoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialCategory() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialCategory
        restMaterialCategoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialCategory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialCategoryRepository.count();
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

    protected MaterialCategory getPersistedMaterialCategory(MaterialCategory materialCategory) {
        return materialCategoryRepository.findById(materialCategory.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialCategoryToMatchAllProperties(MaterialCategory expectedMaterialCategory) {
        assertMaterialCategoryAllPropertiesEquals(expectedMaterialCategory, getPersistedMaterialCategory(expectedMaterialCategory));
    }

    protected void assertPersistedMaterialCategoryToMatchUpdatableProperties(MaterialCategory expectedMaterialCategory) {
        assertMaterialCategoryAllUpdatablePropertiesEquals(
            expectedMaterialCategory,
            getPersistedMaterialCategory(expectedMaterialCategory)
        );
    }
}
