package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LotoPotentialHazardousAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LotoPotentialHazardous;
import com.ocmms.cmms.repository.LotoPotentialHazardousRepository;
import com.ocmms.cmms.service.dto.LotoPotentialHazardousDTO;
import com.ocmms.cmms.service.mapper.LotoPotentialHazardousMapper;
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
 * Integration tests for the {@link LotoPotentialHazardousResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class LotoPotentialHazardousResourceIT {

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

    private static final String ENTITY_API_URL = "/api/loto-potential-hazardous";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LotoPotentialHazardousRepository lotoPotentialHazardousRepository;

    @Autowired
    private LotoPotentialHazardousMapper lotoPotentialHazardousMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLotoPotentialHazardousMockMvc;

    private LotoPotentialHazardous lotoPotentialHazardous;

    private LotoPotentialHazardous insertedLotoPotentialHazardous;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LotoPotentialHazardous createEntity() {
        return new LotoPotentialHazardous()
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
    public static LotoPotentialHazardous createUpdatedEntity() {
        return new LotoPotentialHazardous()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        lotoPotentialHazardous = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedLotoPotentialHazardous != null) {
            lotoPotentialHazardousRepository.delete(insertedLotoPotentialHazardous);
            insertedLotoPotentialHazardous = null;
        }
    }

    @Test
    @Transactional
    void createLotoPotentialHazardous() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LotoPotentialHazardous
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);
        var returnedLotoPotentialHazardousDTO = om.readValue(
            restLotoPotentialHazardousMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoPotentialHazardousDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LotoPotentialHazardousDTO.class
        );

        // Validate the LotoPotentialHazardous in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLotoPotentialHazardous = lotoPotentialHazardousMapper.toEntity(returnedLotoPotentialHazardousDTO);
        assertLotoPotentialHazardousUpdatableFieldsEquals(
            returnedLotoPotentialHazardous,
            getPersistedLotoPotentialHazardous(returnedLotoPotentialHazardous)
        );

        insertedLotoPotentialHazardous = returnedLotoPotentialHazardous;
    }

    @Test
    @Transactional
    void createLotoPotentialHazardousWithExistingId() throws Exception {
        // Create the LotoPotentialHazardous with an existing ID
        lotoPotentialHazardous.setId(1L);
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLotoPotentialHazardousMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoPotentialHazardousDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LotoPotentialHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardouses() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList
        restLotoPotentialHazardousMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lotoPotentialHazardous.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getLotoPotentialHazardous() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get the lotoPotentialHazardous
        restLotoPotentialHazardousMockMvc
            .perform(get(ENTITY_API_URL_ID, lotoPotentialHazardous.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(lotoPotentialHazardous.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getLotoPotentialHazardousesByIdFiltering() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        Long id = lotoPotentialHazardous.getId();

        defaultLotoPotentialHazardousFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultLotoPotentialHazardousFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultLotoPotentialHazardousFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where code equals to
        defaultLotoPotentialHazardousFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where code in
        defaultLotoPotentialHazardousFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where code is not null
        defaultLotoPotentialHazardousFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where code contains
        defaultLotoPotentialHazardousFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where code does not contain
        defaultLotoPotentialHazardousFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where description equals to
        defaultLotoPotentialHazardousFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where description in
        defaultLotoPotentialHazardousFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where description is not null
        defaultLotoPotentialHazardousFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where description contains
        defaultLotoPotentialHazardousFiltering(
            "description.contains=" + DEFAULT_DESCRIPTION,
            "description.contains=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where description does not contain
        defaultLotoPotentialHazardousFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where createdBy equals to
        defaultLotoPotentialHazardousFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where createdBy in
        defaultLotoPotentialHazardousFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where createdBy is not null
        defaultLotoPotentialHazardousFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where createdBy contains
        defaultLotoPotentialHazardousFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where createdBy does not contain
        defaultLotoPotentialHazardousFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where createdDate equals to
        defaultLotoPotentialHazardousFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where createdDate in
        defaultLotoPotentialHazardousFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where createdDate is not null
        defaultLotoPotentialHazardousFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where lastModifiedBy equals to
        defaultLotoPotentialHazardousFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where lastModifiedBy in
        defaultLotoPotentialHazardousFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where lastModifiedBy is not null
        defaultLotoPotentialHazardousFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where lastModifiedBy contains
        defaultLotoPotentialHazardousFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where lastModifiedBy does not contain
        defaultLotoPotentialHazardousFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where lastModifiedDate equals to
        defaultLotoPotentialHazardousFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where lastModifiedDate in
        defaultLotoPotentialHazardousFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoPotentialHazardousesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        // Get all the lotoPotentialHazardousList where lastModifiedDate is not null
        defaultLotoPotentialHazardousFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultLotoPotentialHazardousFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultLotoPotentialHazardousShouldBeFound(shouldBeFound);
        defaultLotoPotentialHazardousShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultLotoPotentialHazardousShouldBeFound(String filter) throws Exception {
        restLotoPotentialHazardousMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lotoPotentialHazardous.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restLotoPotentialHazardousMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultLotoPotentialHazardousShouldNotBeFound(String filter) throws Exception {
        restLotoPotentialHazardousMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restLotoPotentialHazardousMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingLotoPotentialHazardous() throws Exception {
        // Get the lotoPotentialHazardous
        restLotoPotentialHazardousMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLotoPotentialHazardous() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoPotentialHazardous
        LotoPotentialHazardous updatedLotoPotentialHazardous = lotoPotentialHazardousRepository
            .findById(lotoPotentialHazardous.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedLotoPotentialHazardous are not directly saved in db
        em.detach(updatedLotoPotentialHazardous);
        updatedLotoPotentialHazardous
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(updatedLotoPotentialHazardous);

        restLotoPotentialHazardousMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lotoPotentialHazardousDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoPotentialHazardousDTO))
            )
            .andExpect(status().isOk());

        // Validate the LotoPotentialHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLotoPotentialHazardousToMatchAllProperties(updatedLotoPotentialHazardous);
    }

    @Test
    @Transactional
    void putNonExistingLotoPotentialHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoPotentialHazardous.setId(longCount.incrementAndGet());

        // Create the LotoPotentialHazardous
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLotoPotentialHazardousMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lotoPotentialHazardousDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoPotentialHazardousDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoPotentialHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLotoPotentialHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoPotentialHazardous.setId(longCount.incrementAndGet());

        // Create the LotoPotentialHazardous
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoPotentialHazardousMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoPotentialHazardousDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoPotentialHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLotoPotentialHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoPotentialHazardous.setId(longCount.incrementAndGet());

        // Create the LotoPotentialHazardous
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoPotentialHazardousMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoPotentialHazardousDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LotoPotentialHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLotoPotentialHazardousWithPatch() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoPotentialHazardous using partial update
        LotoPotentialHazardous partialUpdatedLotoPotentialHazardous = new LotoPotentialHazardous();
        partialUpdatedLotoPotentialHazardous.setId(lotoPotentialHazardous.getId());

        partialUpdatedLotoPotentialHazardous
            .code(UPDATED_CODE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLotoPotentialHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLotoPotentialHazardous.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLotoPotentialHazardous))
            )
            .andExpect(status().isOk());

        // Validate the LotoPotentialHazardous in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLotoPotentialHazardousUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLotoPotentialHazardous, lotoPotentialHazardous),
            getPersistedLotoPotentialHazardous(lotoPotentialHazardous)
        );
    }

    @Test
    @Transactional
    void fullUpdateLotoPotentialHazardousWithPatch() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoPotentialHazardous using partial update
        LotoPotentialHazardous partialUpdatedLotoPotentialHazardous = new LotoPotentialHazardous();
        partialUpdatedLotoPotentialHazardous.setId(lotoPotentialHazardous.getId());

        partialUpdatedLotoPotentialHazardous
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLotoPotentialHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLotoPotentialHazardous.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLotoPotentialHazardous))
            )
            .andExpect(status().isOk());

        // Validate the LotoPotentialHazardous in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLotoPotentialHazardousUpdatableFieldsEquals(
            partialUpdatedLotoPotentialHazardous,
            getPersistedLotoPotentialHazardous(partialUpdatedLotoPotentialHazardous)
        );
    }

    @Test
    @Transactional
    void patchNonExistingLotoPotentialHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoPotentialHazardous.setId(longCount.incrementAndGet());

        // Create the LotoPotentialHazardous
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLotoPotentialHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, lotoPotentialHazardousDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lotoPotentialHazardousDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoPotentialHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLotoPotentialHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoPotentialHazardous.setId(longCount.incrementAndGet());

        // Create the LotoPotentialHazardous
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoPotentialHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lotoPotentialHazardousDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoPotentialHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLotoPotentialHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoPotentialHazardous.setId(longCount.incrementAndGet());

        // Create the LotoPotentialHazardous
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoPotentialHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(lotoPotentialHazardousDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the LotoPotentialHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLotoPotentialHazardous() throws Exception {
        // Initialize the database
        insertedLotoPotentialHazardous = lotoPotentialHazardousRepository.saveAndFlush(lotoPotentialHazardous);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the lotoPotentialHazardous
        restLotoPotentialHazardousMockMvc
            .perform(delete(ENTITY_API_URL_ID, lotoPotentialHazardous.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return lotoPotentialHazardousRepository.count();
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

    protected LotoPotentialHazardous getPersistedLotoPotentialHazardous(LotoPotentialHazardous lotoPotentialHazardous) {
        return lotoPotentialHazardousRepository.findById(lotoPotentialHazardous.getId()).orElseThrow();
    }

    protected void assertPersistedLotoPotentialHazardousToMatchAllProperties(LotoPotentialHazardous expectedLotoPotentialHazardous) {
        assertLotoPotentialHazardousAllPropertiesEquals(
            expectedLotoPotentialHazardous,
            getPersistedLotoPotentialHazardous(expectedLotoPotentialHazardous)
        );
    }

    protected void assertPersistedLotoPotentialHazardousToMatchUpdatableProperties(LotoPotentialHazardous expectedLotoPotentialHazardous) {
        assertLotoPotentialHazardousAllUpdatablePropertiesEquals(
            expectedLotoPotentialHazardous,
            getPersistedLotoPotentialHazardous(expectedLotoPotentialHazardous)
        );
    }
}
