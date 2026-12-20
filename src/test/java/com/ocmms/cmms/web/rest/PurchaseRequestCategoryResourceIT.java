package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.PurchaseRequestCategoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.PurchaseRequestCategory;
import com.ocmms.cmms.repository.PurchaseRequestCategoryRepository;
import com.ocmms.cmms.service.dto.PurchaseRequestCategoryDTO;
import com.ocmms.cmms.service.mapper.PurchaseRequestCategoryMapper;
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
 * Integration tests for the {@link PurchaseRequestCategoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class PurchaseRequestCategoryResourceIT {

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

    private static final String ENTITY_API_URL = "/api/purchase-request-categories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PurchaseRequestCategoryRepository purchaseRequestCategoryRepository;

    @Autowired
    private PurchaseRequestCategoryMapper purchaseRequestCategoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPurchaseRequestCategoryMockMvc;

    private PurchaseRequestCategory purchaseRequestCategory;

    private PurchaseRequestCategory insertedPurchaseRequestCategory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PurchaseRequestCategory createEntity() {
        return new PurchaseRequestCategory()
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
    public static PurchaseRequestCategory createUpdatedEntity() {
        return new PurchaseRequestCategory()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        purchaseRequestCategory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPurchaseRequestCategory != null) {
            purchaseRequestCategoryRepository.delete(insertedPurchaseRequestCategory);
            insertedPurchaseRequestCategory = null;
        }
    }

    @Test
    @Transactional
    void createPurchaseRequestCategory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PurchaseRequestCategory
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);
        var returnedPurchaseRequestCategoryDTO = om.readValue(
            restPurchaseRequestCategoryMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(purchaseRequestCategoryDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PurchaseRequestCategoryDTO.class
        );

        // Validate the PurchaseRequestCategory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPurchaseRequestCategory = purchaseRequestCategoryMapper.toEntity(returnedPurchaseRequestCategoryDTO);
        assertPurchaseRequestCategoryUpdatableFieldsEquals(
            returnedPurchaseRequestCategory,
            getPersistedPurchaseRequestCategory(returnedPurchaseRequestCategory)
        );

        insertedPurchaseRequestCategory = returnedPurchaseRequestCategory;
    }

    @Test
    @Transactional
    void createPurchaseRequestCategoryWithExistingId() throws Exception {
        // Create the PurchaseRequestCategory with an existing ID
        purchaseRequestCategory.setId(1L);
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPurchaseRequestCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(purchaseRequestCategoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategories() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList
        restPurchaseRequestCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(purchaseRequestCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getPurchaseRequestCategory() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get the purchaseRequestCategory
        restPurchaseRequestCategoryMockMvc
            .perform(get(ENTITY_API_URL_ID, purchaseRequestCategory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(purchaseRequestCategory.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getPurchaseRequestCategoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        Long id = purchaseRequestCategory.getId();

        defaultPurchaseRequestCategoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPurchaseRequestCategoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPurchaseRequestCategoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where code equals to
        defaultPurchaseRequestCategoryFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where code in
        defaultPurchaseRequestCategoryFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where code is not null
        defaultPurchaseRequestCategoryFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where code contains
        defaultPurchaseRequestCategoryFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where code does not contain
        defaultPurchaseRequestCategoryFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where description equals to
        defaultPurchaseRequestCategoryFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where description in
        defaultPurchaseRequestCategoryFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where description is not null
        defaultPurchaseRequestCategoryFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where description contains
        defaultPurchaseRequestCategoryFiltering(
            "description.contains=" + DEFAULT_DESCRIPTION,
            "description.contains=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where description does not contain
        defaultPurchaseRequestCategoryFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where createdBy equals to
        defaultPurchaseRequestCategoryFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where createdBy in
        defaultPurchaseRequestCategoryFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where createdBy is not null
        defaultPurchaseRequestCategoryFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where createdBy contains
        defaultPurchaseRequestCategoryFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where createdBy does not contain
        defaultPurchaseRequestCategoryFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where createdDate equals to
        defaultPurchaseRequestCategoryFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where createdDate in
        defaultPurchaseRequestCategoryFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where createdDate is not null
        defaultPurchaseRequestCategoryFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where lastModifiedBy equals to
        defaultPurchaseRequestCategoryFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where lastModifiedBy in
        defaultPurchaseRequestCategoryFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where lastModifiedBy is not null
        defaultPurchaseRequestCategoryFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where lastModifiedBy contains
        defaultPurchaseRequestCategoryFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where lastModifiedBy does not contain
        defaultPurchaseRequestCategoryFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where lastModifiedDate equals to
        defaultPurchaseRequestCategoryFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where lastModifiedDate in
        defaultPurchaseRequestCategoryFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestCategoriesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        // Get all the purchaseRequestCategoryList where lastModifiedDate is not null
        defaultPurchaseRequestCategoryFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultPurchaseRequestCategoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPurchaseRequestCategoryShouldBeFound(shouldBeFound);
        defaultPurchaseRequestCategoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPurchaseRequestCategoryShouldBeFound(String filter) throws Exception {
        restPurchaseRequestCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(purchaseRequestCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restPurchaseRequestCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPurchaseRequestCategoryShouldNotBeFound(String filter) throws Exception {
        restPurchaseRequestCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPurchaseRequestCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPurchaseRequestCategory() throws Exception {
        // Get the purchaseRequestCategory
        restPurchaseRequestCategoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPurchaseRequestCategory() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the purchaseRequestCategory
        PurchaseRequestCategory updatedPurchaseRequestCategory = purchaseRequestCategoryRepository
            .findById(purchaseRequestCategory.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedPurchaseRequestCategory are not directly saved in db
        em.detach(updatedPurchaseRequestCategory);
        updatedPurchaseRequestCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(updatedPurchaseRequestCategory);

        restPurchaseRequestCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, purchaseRequestCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(purchaseRequestCategoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the PurchaseRequestCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPurchaseRequestCategoryToMatchAllProperties(updatedPurchaseRequestCategory);
    }

    @Test
    @Transactional
    void putNonExistingPurchaseRequestCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestCategory.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestCategory
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPurchaseRequestCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, purchaseRequestCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(purchaseRequestCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPurchaseRequestCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestCategory.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestCategory
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPurchaseRequestCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(purchaseRequestCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPurchaseRequestCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestCategory.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestCategory
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPurchaseRequestCategoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(purchaseRequestCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PurchaseRequestCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePurchaseRequestCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the purchaseRequestCategory using partial update
        PurchaseRequestCategory partialUpdatedPurchaseRequestCategory = new PurchaseRequestCategory();
        partialUpdatedPurchaseRequestCategory.setId(purchaseRequestCategory.getId());

        partialUpdatedPurchaseRequestCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restPurchaseRequestCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPurchaseRequestCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPurchaseRequestCategory))
            )
            .andExpect(status().isOk());

        // Validate the PurchaseRequestCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPurchaseRequestCategoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPurchaseRequestCategory, purchaseRequestCategory),
            getPersistedPurchaseRequestCategory(purchaseRequestCategory)
        );
    }

    @Test
    @Transactional
    void fullUpdatePurchaseRequestCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the purchaseRequestCategory using partial update
        PurchaseRequestCategory partialUpdatedPurchaseRequestCategory = new PurchaseRequestCategory();
        partialUpdatedPurchaseRequestCategory.setId(purchaseRequestCategory.getId());

        partialUpdatedPurchaseRequestCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPurchaseRequestCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPurchaseRequestCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPurchaseRequestCategory))
            )
            .andExpect(status().isOk());

        // Validate the PurchaseRequestCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPurchaseRequestCategoryUpdatableFieldsEquals(
            partialUpdatedPurchaseRequestCategory,
            getPersistedPurchaseRequestCategory(partialUpdatedPurchaseRequestCategory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingPurchaseRequestCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestCategory.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestCategory
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPurchaseRequestCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, purchaseRequestCategoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(purchaseRequestCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPurchaseRequestCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestCategory.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestCategory
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPurchaseRequestCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(purchaseRequestCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPurchaseRequestCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestCategory.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestCategory
        PurchaseRequestCategoryDTO purchaseRequestCategoryDTO = purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPurchaseRequestCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(purchaseRequestCategoryDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the PurchaseRequestCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePurchaseRequestCategory() throws Exception {
        // Initialize the database
        insertedPurchaseRequestCategory = purchaseRequestCategoryRepository.saveAndFlush(purchaseRequestCategory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the purchaseRequestCategory
        restPurchaseRequestCategoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, purchaseRequestCategory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return purchaseRequestCategoryRepository.count();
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

    protected PurchaseRequestCategory getPersistedPurchaseRequestCategory(PurchaseRequestCategory purchaseRequestCategory) {
        return purchaseRequestCategoryRepository.findById(purchaseRequestCategory.getId()).orElseThrow();
    }

    protected void assertPersistedPurchaseRequestCategoryToMatchAllProperties(PurchaseRequestCategory expectedPurchaseRequestCategory) {
        assertPurchaseRequestCategoryAllPropertiesEquals(
            expectedPurchaseRequestCategory,
            getPersistedPurchaseRequestCategory(expectedPurchaseRequestCategory)
        );
    }

    protected void assertPersistedPurchaseRequestCategoryToMatchUpdatableProperties(
        PurchaseRequestCategory expectedPurchaseRequestCategory
    ) {
        assertPurchaseRequestCategoryAllUpdatablePropertiesEquals(
            expectedPurchaseRequestCategory,
            getPersistedPurchaseRequestCategory(expectedPurchaseRequestCategory)
        );
    }
}
