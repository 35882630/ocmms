package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.PurchaseRequestPriorityAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.PurchaseRequestPriority;
import com.ocmms.cmms.repository.PurchaseRequestPriorityRepository;
import com.ocmms.cmms.service.dto.PurchaseRequestPriorityDTO;
import com.ocmms.cmms.service.mapper.PurchaseRequestPriorityMapper;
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
 * Integration tests for the {@link PurchaseRequestPriorityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class PurchaseRequestPriorityResourceIT {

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

    private static final String ENTITY_API_URL = "/api/purchase-request-priorities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PurchaseRequestPriorityRepository purchaseRequestPriorityRepository;

    @Autowired
    private PurchaseRequestPriorityMapper purchaseRequestPriorityMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPurchaseRequestPriorityMockMvc;

    private PurchaseRequestPriority purchaseRequestPriority;

    private PurchaseRequestPriority insertedPurchaseRequestPriority;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PurchaseRequestPriority createEntity() {
        return new PurchaseRequestPriority()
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
    public static PurchaseRequestPriority createUpdatedEntity() {
        return new PurchaseRequestPriority()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        purchaseRequestPriority = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPurchaseRequestPriority != null) {
            purchaseRequestPriorityRepository.delete(insertedPurchaseRequestPriority);
            insertedPurchaseRequestPriority = null;
        }
    }

    @Test
    @Transactional
    void createPurchaseRequestPriority() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PurchaseRequestPriority
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);
        var returnedPurchaseRequestPriorityDTO = om.readValue(
            restPurchaseRequestPriorityMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(purchaseRequestPriorityDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PurchaseRequestPriorityDTO.class
        );

        // Validate the PurchaseRequestPriority in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPurchaseRequestPriority = purchaseRequestPriorityMapper.toEntity(returnedPurchaseRequestPriorityDTO);
        assertPurchaseRequestPriorityUpdatableFieldsEquals(
            returnedPurchaseRequestPriority,
            getPersistedPurchaseRequestPriority(returnedPurchaseRequestPriority)
        );

        insertedPurchaseRequestPriority = returnedPurchaseRequestPriority;
    }

    @Test
    @Transactional
    void createPurchaseRequestPriorityWithExistingId() throws Exception {
        // Create the PurchaseRequestPriority with an existing ID
        purchaseRequestPriority.setId(1L);
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPurchaseRequestPriorityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(purchaseRequestPriorityDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPriorities() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList
        restPurchaseRequestPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(purchaseRequestPriority.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getPurchaseRequestPriority() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get the purchaseRequestPriority
        restPurchaseRequestPriorityMockMvc
            .perform(get(ENTITY_API_URL_ID, purchaseRequestPriority.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(purchaseRequestPriority.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getPurchaseRequestPrioritiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        Long id = purchaseRequestPriority.getId();

        defaultPurchaseRequestPriorityFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPurchaseRequestPriorityFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPurchaseRequestPriorityFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where code equals to
        defaultPurchaseRequestPriorityFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where code in
        defaultPurchaseRequestPriorityFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where code is not null
        defaultPurchaseRequestPriorityFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where code contains
        defaultPurchaseRequestPriorityFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where code does not contain
        defaultPurchaseRequestPriorityFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where description equals to
        defaultPurchaseRequestPriorityFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where description in
        defaultPurchaseRequestPriorityFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where description is not null
        defaultPurchaseRequestPriorityFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where description contains
        defaultPurchaseRequestPriorityFiltering(
            "description.contains=" + DEFAULT_DESCRIPTION,
            "description.contains=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where description does not contain
        defaultPurchaseRequestPriorityFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where createdBy equals to
        defaultPurchaseRequestPriorityFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where createdBy in
        defaultPurchaseRequestPriorityFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where createdBy is not null
        defaultPurchaseRequestPriorityFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where createdBy contains
        defaultPurchaseRequestPriorityFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where createdBy does not contain
        defaultPurchaseRequestPriorityFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where createdDate equals to
        defaultPurchaseRequestPriorityFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where createdDate in
        defaultPurchaseRequestPriorityFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where createdDate is not null
        defaultPurchaseRequestPriorityFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where lastModifiedBy equals to
        defaultPurchaseRequestPriorityFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where lastModifiedBy in
        defaultPurchaseRequestPriorityFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where lastModifiedBy is not null
        defaultPurchaseRequestPriorityFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where lastModifiedBy contains
        defaultPurchaseRequestPriorityFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where lastModifiedBy does not contain
        defaultPurchaseRequestPriorityFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where lastModifiedDate equals to
        defaultPurchaseRequestPriorityFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where lastModifiedDate in
        defaultPurchaseRequestPriorityFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPurchaseRequestPrioritiesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        // Get all the purchaseRequestPriorityList where lastModifiedDate is not null
        defaultPurchaseRequestPriorityFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultPurchaseRequestPriorityFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPurchaseRequestPriorityShouldBeFound(shouldBeFound);
        defaultPurchaseRequestPriorityShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPurchaseRequestPriorityShouldBeFound(String filter) throws Exception {
        restPurchaseRequestPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(purchaseRequestPriority.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restPurchaseRequestPriorityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPurchaseRequestPriorityShouldNotBeFound(String filter) throws Exception {
        restPurchaseRequestPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPurchaseRequestPriorityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPurchaseRequestPriority() throws Exception {
        // Get the purchaseRequestPriority
        restPurchaseRequestPriorityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPurchaseRequestPriority() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the purchaseRequestPriority
        PurchaseRequestPriority updatedPurchaseRequestPriority = purchaseRequestPriorityRepository
            .findById(purchaseRequestPriority.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedPurchaseRequestPriority are not directly saved in db
        em.detach(updatedPurchaseRequestPriority);
        updatedPurchaseRequestPriority
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(updatedPurchaseRequestPriority);

        restPurchaseRequestPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, purchaseRequestPriorityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(purchaseRequestPriorityDTO))
            )
            .andExpect(status().isOk());

        // Validate the PurchaseRequestPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPurchaseRequestPriorityToMatchAllProperties(updatedPurchaseRequestPriority);
    }

    @Test
    @Transactional
    void putNonExistingPurchaseRequestPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestPriority.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestPriority
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPurchaseRequestPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, purchaseRequestPriorityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(purchaseRequestPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPurchaseRequestPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestPriority.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestPriority
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPurchaseRequestPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(purchaseRequestPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPurchaseRequestPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestPriority.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestPriority
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPurchaseRequestPriorityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(purchaseRequestPriorityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PurchaseRequestPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePurchaseRequestPriorityWithPatch() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the purchaseRequestPriority using partial update
        PurchaseRequestPriority partialUpdatedPurchaseRequestPriority = new PurchaseRequestPriority();
        partialUpdatedPurchaseRequestPriority.setId(purchaseRequestPriority.getId());

        partialUpdatedPurchaseRequestPriority
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPurchaseRequestPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPurchaseRequestPriority.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPurchaseRequestPriority))
            )
            .andExpect(status().isOk());

        // Validate the PurchaseRequestPriority in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPurchaseRequestPriorityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPurchaseRequestPriority, purchaseRequestPriority),
            getPersistedPurchaseRequestPriority(purchaseRequestPriority)
        );
    }

    @Test
    @Transactional
    void fullUpdatePurchaseRequestPriorityWithPatch() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the purchaseRequestPriority using partial update
        PurchaseRequestPriority partialUpdatedPurchaseRequestPriority = new PurchaseRequestPriority();
        partialUpdatedPurchaseRequestPriority.setId(purchaseRequestPriority.getId());

        partialUpdatedPurchaseRequestPriority
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPurchaseRequestPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPurchaseRequestPriority.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPurchaseRequestPriority))
            )
            .andExpect(status().isOk());

        // Validate the PurchaseRequestPriority in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPurchaseRequestPriorityUpdatableFieldsEquals(
            partialUpdatedPurchaseRequestPriority,
            getPersistedPurchaseRequestPriority(partialUpdatedPurchaseRequestPriority)
        );
    }

    @Test
    @Transactional
    void patchNonExistingPurchaseRequestPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestPriority.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestPriority
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPurchaseRequestPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, purchaseRequestPriorityDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(purchaseRequestPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPurchaseRequestPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestPriority.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestPriority
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPurchaseRequestPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(purchaseRequestPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PurchaseRequestPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPurchaseRequestPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        purchaseRequestPriority.setId(longCount.incrementAndGet());

        // Create the PurchaseRequestPriority
        PurchaseRequestPriorityDTO purchaseRequestPriorityDTO = purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPurchaseRequestPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(purchaseRequestPriorityDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the PurchaseRequestPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePurchaseRequestPriority() throws Exception {
        // Initialize the database
        insertedPurchaseRequestPriority = purchaseRequestPriorityRepository.saveAndFlush(purchaseRequestPriority);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the purchaseRequestPriority
        restPurchaseRequestPriorityMockMvc
            .perform(delete(ENTITY_API_URL_ID, purchaseRequestPriority.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return purchaseRequestPriorityRepository.count();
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

    protected PurchaseRequestPriority getPersistedPurchaseRequestPriority(PurchaseRequestPriority purchaseRequestPriority) {
        return purchaseRequestPriorityRepository.findById(purchaseRequestPriority.getId()).orElseThrow();
    }

    protected void assertPersistedPurchaseRequestPriorityToMatchAllProperties(PurchaseRequestPriority expectedPurchaseRequestPriority) {
        assertPurchaseRequestPriorityAllPropertiesEquals(
            expectedPurchaseRequestPriority,
            getPersistedPurchaseRequestPriority(expectedPurchaseRequestPriority)
        );
    }

    protected void assertPersistedPurchaseRequestPriorityToMatchUpdatableProperties(
        PurchaseRequestPriority expectedPurchaseRequestPriority
    ) {
        assertPurchaseRequestPriorityAllUpdatablePropertiesEquals(
            expectedPurchaseRequestPriority,
            getPersistedPurchaseRequestPriority(expectedPurchaseRequestPriority)
        );
    }
}
