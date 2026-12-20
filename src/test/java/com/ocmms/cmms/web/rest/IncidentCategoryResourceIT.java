package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.IncidentCategoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.IncidentCategory;
import com.ocmms.cmms.repository.IncidentCategoryRepository;
import com.ocmms.cmms.service.dto.IncidentCategoryDTO;
import com.ocmms.cmms.service.mapper.IncidentCategoryMapper;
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
 * Integration tests for the {@link IncidentCategoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class IncidentCategoryResourceIT {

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

    private static final String ENTITY_API_URL = "/api/incident-categories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private IncidentCategoryRepository incidentCategoryRepository;

    @Autowired
    private IncidentCategoryMapper incidentCategoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restIncidentCategoryMockMvc;

    private IncidentCategory incidentCategory;

    private IncidentCategory insertedIncidentCategory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static IncidentCategory createEntity() {
        return new IncidentCategory()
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
    public static IncidentCategory createUpdatedEntity() {
        return new IncidentCategory()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        incidentCategory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedIncidentCategory != null) {
            incidentCategoryRepository.delete(insertedIncidentCategory);
            insertedIncidentCategory = null;
        }
    }

    @Test
    @Transactional
    void createIncidentCategory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the IncidentCategory
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(incidentCategory);
        var returnedIncidentCategoryDTO = om.readValue(
            restIncidentCategoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentCategoryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            IncidentCategoryDTO.class
        );

        // Validate the IncidentCategory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedIncidentCategory = incidentCategoryMapper.toEntity(returnedIncidentCategoryDTO);
        assertIncidentCategoryUpdatableFieldsEquals(returnedIncidentCategory, getPersistedIncidentCategory(returnedIncidentCategory));

        insertedIncidentCategory = returnedIncidentCategory;
    }

    @Test
    @Transactional
    void createIncidentCategoryWithExistingId() throws Exception {
        // Create the IncidentCategory with an existing ID
        incidentCategory.setId(1L);
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(incidentCategory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restIncidentCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentCategoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the IncidentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllIncidentCategories() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList
        restIncidentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(incidentCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getIncidentCategory() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get the incidentCategory
        restIncidentCategoryMockMvc
            .perform(get(ENTITY_API_URL_ID, incidentCategory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(incidentCategory.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getIncidentCategoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        Long id = incidentCategory.getId();

        defaultIncidentCategoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultIncidentCategoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultIncidentCategoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where code equals to
        defaultIncidentCategoryFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where code in
        defaultIncidentCategoryFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where code is not null
        defaultIncidentCategoryFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where code contains
        defaultIncidentCategoryFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where code does not contain
        defaultIncidentCategoryFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where description equals to
        defaultIncidentCategoryFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where description in
        defaultIncidentCategoryFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where description is not null
        defaultIncidentCategoryFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where description contains
        defaultIncidentCategoryFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where description does not contain
        defaultIncidentCategoryFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where createdBy equals to
        defaultIncidentCategoryFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where createdBy in
        defaultIncidentCategoryFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where createdBy is not null
        defaultIncidentCategoryFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where createdBy contains
        defaultIncidentCategoryFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where createdBy does not contain
        defaultIncidentCategoryFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where createdDate equals to
        defaultIncidentCategoryFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where createdDate in
        defaultIncidentCategoryFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where createdDate is not null
        defaultIncidentCategoryFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where lastModifiedBy equals to
        defaultIncidentCategoryFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where lastModifiedBy in
        defaultIncidentCategoryFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where lastModifiedBy is not null
        defaultIncidentCategoryFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where lastModifiedBy contains
        defaultIncidentCategoryFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where lastModifiedBy does not contain
        defaultIncidentCategoryFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where lastModifiedDate equals to
        defaultIncidentCategoryFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where lastModifiedDate in
        defaultIncidentCategoryFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentCategoriesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        // Get all the incidentCategoryList where lastModifiedDate is not null
        defaultIncidentCategoryFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultIncidentCategoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultIncidentCategoryShouldBeFound(shouldBeFound);
        defaultIncidentCategoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultIncidentCategoryShouldBeFound(String filter) throws Exception {
        restIncidentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(incidentCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restIncidentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultIncidentCategoryShouldNotBeFound(String filter) throws Exception {
        restIncidentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restIncidentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingIncidentCategory() throws Exception {
        // Get the incidentCategory
        restIncidentCategoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingIncidentCategory() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentCategory
        IncidentCategory updatedIncidentCategory = incidentCategoryRepository.findById(incidentCategory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedIncidentCategory are not directly saved in db
        em.detach(updatedIncidentCategory);
        updatedIncidentCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(updatedIncidentCategory);

        restIncidentCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, incidentCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentCategoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the IncidentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedIncidentCategoryToMatchAllProperties(updatedIncidentCategory);
    }

    @Test
    @Transactional
    void putNonExistingIncidentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentCategory.setId(longCount.incrementAndGet());

        // Create the IncidentCategory
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(incidentCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restIncidentCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, incidentCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchIncidentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentCategory.setId(longCount.incrementAndGet());

        // Create the IncidentCategory
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(incidentCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamIncidentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentCategory.setId(longCount.incrementAndGet());

        // Create the IncidentCategory
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(incidentCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentCategoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the IncidentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateIncidentCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentCategory using partial update
        IncidentCategory partialUpdatedIncidentCategory = new IncidentCategory();
        partialUpdatedIncidentCategory.setId(incidentCategory.getId());

        partialUpdatedIncidentCategory.lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restIncidentCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedIncidentCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedIncidentCategory))
            )
            .andExpect(status().isOk());

        // Validate the IncidentCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertIncidentCategoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedIncidentCategory, incidentCategory),
            getPersistedIncidentCategory(incidentCategory)
        );
    }

    @Test
    @Transactional
    void fullUpdateIncidentCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentCategory using partial update
        IncidentCategory partialUpdatedIncidentCategory = new IncidentCategory();
        partialUpdatedIncidentCategory.setId(incidentCategory.getId());

        partialUpdatedIncidentCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restIncidentCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedIncidentCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedIncidentCategory))
            )
            .andExpect(status().isOk());

        // Validate the IncidentCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertIncidentCategoryUpdatableFieldsEquals(
            partialUpdatedIncidentCategory,
            getPersistedIncidentCategory(partialUpdatedIncidentCategory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingIncidentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentCategory.setId(longCount.incrementAndGet());

        // Create the IncidentCategory
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(incidentCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restIncidentCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, incidentCategoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(incidentCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchIncidentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentCategory.setId(longCount.incrementAndGet());

        // Create the IncidentCategory
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(incidentCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(incidentCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamIncidentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentCategory.setId(longCount.incrementAndGet());

        // Create the IncidentCategory
        IncidentCategoryDTO incidentCategoryDTO = incidentCategoryMapper.toDto(incidentCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentCategoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(incidentCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the IncidentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteIncidentCategory() throws Exception {
        // Initialize the database
        insertedIncidentCategory = incidentCategoryRepository.saveAndFlush(incidentCategory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the incidentCategory
        restIncidentCategoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, incidentCategory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return incidentCategoryRepository.count();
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

    protected IncidentCategory getPersistedIncidentCategory(IncidentCategory incidentCategory) {
        return incidentCategoryRepository.findById(incidentCategory.getId()).orElseThrow();
    }

    protected void assertPersistedIncidentCategoryToMatchAllProperties(IncidentCategory expectedIncidentCategory) {
        assertIncidentCategoryAllPropertiesEquals(expectedIncidentCategory, getPersistedIncidentCategory(expectedIncidentCategory));
    }

    protected void assertPersistedIncidentCategoryToMatchUpdatableProperties(IncidentCategory expectedIncidentCategory) {
        assertIncidentCategoryAllUpdatablePropertiesEquals(
            expectedIncidentCategory,
            getPersistedIncidentCategory(expectedIncidentCategory)
        );
    }
}
